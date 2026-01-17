package com.example.cache.controller;

import com.example.cache.service.CacheService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLOutput;
import java.util.Map;

@RestController
@RequestMapping("/cache")
public class CacheController {
    private final CacheService cacheService;

    public CacheController(CacheService cacheService){
        this.cacheService = cacheService;
        System.out.println("Cache Controller intialized");
    }

    @PutMapping
    // Request Body -> call service -> return response
    //Response Entity lets you control HTTP Status codes
    public ResponseEntity<Void> put(@RequestBody Map<String, String> body){
        String key = body.get("key");
        String value = body.get("value");
        System.out.println("key : " + key + "value : " + value);
        cacheService.put(key, value);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{key}")
    public ResponseEntity<String> get(@PathVariable String key){
        String value = cacheService.get(key);
        System.out.println("get (key):  " + key);
        if(value == null)       return ResponseEntity.notFound().build();

        return ResponseEntity.ok(value);
    }
    //use path variable -> return response

    @DeleteMapping("/{key}")
    public ResponseEntity<Void> delete(@PathVariable key){
        boolean deleted = cacheService.delete(key);

        if(!deleted){
            return ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok().build();
        }
    }
}
