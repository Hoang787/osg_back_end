package webshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.PagingAndSortingRepository;

import webshop.models.Taps;
import webshop.models.Video;

public interface VideoRepository extends JpaRepository<Video, Integer> {

}
