package com.mik.scanner.reality.tls.fx.service;


import javafx.scene.image.Image;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@AllArgsConstructor
public class IconService {


    private static final String PATH = "icons/";

    private final ClassLoader classLoader = getClass().getClassLoader();

    private final Map<String, Image> cache = new ConcurrentHashMap<>();

    public Image get(String name) {
        return cache.computeIfAbsent(name, this::load);
    }

    private Image load(String name) {
        URL url = classLoader.getResource(PATH + name);
        if (url == null) {
            throw new IllegalArgumentException("Icon not found: " + name);
        }
        return new Image(url.toExternalForm());
    }



}
