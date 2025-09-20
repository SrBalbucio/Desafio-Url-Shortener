package balbucio.desafio.urlshortener.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Random;

@Entity
@Table(name = "shortenedlinks", indexes = {
        @Index(name = "idx_code", columnList = "url"),
        @Index(name = "idx_expires", columnList = "expiresAt")
})
@Getter
@NoArgsConstructor
@ToString
@EqualsAndHashCode
public class ShortenedLink {

    @Id
    @Column(unique = true, nullable = false)
    private String code;
    @JsonProperty
    @Column(unique = false, nullable = false)
    private String url;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(unique = false, nullable = false)
    private LocalDateTime expiresAt;

    public ShortenedLink(String url) {
        this.code = createToken();
        this.url = url;
        this.expiresAt = LocalDateTime.now().plusHours(1);
    }

    private String createToken() {
        int leftLimit = 48;
        int rightLimit = 122;

        return new Random().ints(leftLimit, rightLimit + 1)
                .filter(i -> (i <= 57 || i >= 65) && (i <= 90 || i >= 97))
                .limit(10)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
    }
}
