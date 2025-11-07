package org.ecom.inventoryservice.controller;

import lombok.RequiredArgsConstructor;
import org.ecom.inventoryservice.entities.Product;
import org.ecom.inventoryservice.repositories.ProductRepository;
import org.springframework.data.web.JsonPath;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin("http://localhost:4200")
public class ProductRestController {

   private  final   ProductRepository productRepository;

   @GetMapping("/products")
   public List<Product> getAllProducts(){
       return this.productRepository.findAll();
   }

   @DeleteMapping("/products/{id}")
   public void deleteProduct( @PathVariable  String id){
       this.productRepository.findById(id).ifPresent(this.productRepository::delete);
   }




}
