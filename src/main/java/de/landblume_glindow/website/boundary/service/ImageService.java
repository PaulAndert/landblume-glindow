package de.landblumeglindow.website.boundary.service;

import de.landblumeglindow.website.store.entity.ImageEntity;
import de.landblumeglindow.website.store.repository.ImageRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ImageService {

    // TODO PANDERT 
    private final ImageRepository imageRepository;

    public List<ImageEntity> loadAllByCategoryId(long id){
        return imageRepository.findAllByCategoryId(id);
    }

    public ImageEntity loadbyId(long id){
        return imageRepository.findById(id);
    }

}