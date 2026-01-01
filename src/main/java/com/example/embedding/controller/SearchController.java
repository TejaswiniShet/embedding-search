package com.example.embedding.controller;

import com.example.embedding.service.TfIdfSearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SearchController {

    private final TfIdfSearchService service;

    public SearchController(TfIdfSearchService service) {
        this.service = service;
    }

    @GetMapping("/search")
    public List<TfIdfSearchService.Result> search(
            @RequestParam String query
    ) {
        return service.search(query);
    }
}
