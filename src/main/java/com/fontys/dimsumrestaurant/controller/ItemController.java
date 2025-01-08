package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.ItemUseCase;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.business.DTO.ItemRequest;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Item")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*")
public class ItemController {
    private final ItemUseCase itemUseCase;

    @PostMapping()
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<ItemResponse> createItem(@RequestBody @Valid ItemRequest request) {
        ItemResponse response = itemUseCase.CreateItem(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<List<ItemResponse>> getAllItem() {
        return ResponseEntity.ok(itemUseCase.getAllItem());
    }

    @DeleteMapping("{id}")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<Void> deleteItem(@PathVariable long id){
        itemUseCase.DeleteItem(id);
        return  ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<List<ItemResponse>> searchItemByName(@RequestParam String name) {
        List<ItemResponse> result = itemUseCase.searchByName(name);
        return ResponseEntity.ok(result);
    }

    @PutMapping("{id}")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<ItemResponse> updateItem(@PathVariable long id, @RequestBody @Valid ItemRequest request) {
        ItemResponse response = itemUseCase.updateItem(id, request);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<ItemResponse> getItemById(@PathVariable long id) {
        try {
            ItemResponse itemResponse = itemUseCase.getById(id);
            return ResponseEntity.ok(itemResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
