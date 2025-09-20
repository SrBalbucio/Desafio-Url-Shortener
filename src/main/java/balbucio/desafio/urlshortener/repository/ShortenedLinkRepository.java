package balbucio.desafio.urlshortener.repository;

import balbucio.desafio.urlshortener.entities.ShortenedLink;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShortenedLinkRepository extends JpaRepository<ShortenedLink, String> {

    @Query("select link from ShortenedLink link where link.code = :code and link.expiresAt > CURRENT_TIMESTAMP")
    public ShortenedLink findByCode(String code);

    @Modifying
    @Transactional
    @Query("delete from ShortenedLink link where link.expiresAt < CURRENT_TIMESTAMP")
    public void deleteAllExpired();
}
