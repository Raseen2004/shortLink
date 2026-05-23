package dev.raseen.shortLink.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.raseen.shortLink.entity.ShortUrl;

@Repository
public interface ShortUrlRepository  extends JpaRepository<ShortUrl,Long>{
    Optional<ShortUrl> findByShortCode(String shortCode);

    boolean existsByShortCode(String shortCode);

    Optional<ShortUrl> findByOriginalUrl(String originalUrl);

    List<ShortUrl> findByUserId(Long userId);
}
