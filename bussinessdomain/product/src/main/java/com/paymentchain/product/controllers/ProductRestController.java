package com.paymentchain.product.controllers;



import com.paymentchain.product.entities.Product;
import com.paymentchain.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("product")
public class ProductRestController {

    //INYECTA LA DEPENDENCIA DEL REPOSITORIO
    @Autowired
    ProductRepository productRepository;

    @GetMapping("/getProducts")
    public List<Product> findAll(){

        List<Product> customers = productRepository.findAll();
        return customers;
    }

    @PostMapping("/postProduct")
    public ResponseEntity<?> post(@RequestBody Product input){

        Product product = productRepository.save(input);
        return ResponseEntity.ok(product);

    };

    @PutMapping("updateProduct/{id}")
    public ResponseEntity<?> put(@PathVariable long id, @RequestBody Product modifiedProduct){

        Optional<Product> product = productRepository.findById(id);

        if(product.isPresent()){
            Product newProduct = product.get();
            newProduct.setName(modifiedProduct.getName());
            newProduct.setCode(modifiedProduct.getCode());

            productRepository.save(newProduct);
            return new ResponseEntity<>("Modificado corrrectamente", HttpStatus.OK);
        }


        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("eliminarProduct/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){

        if(id != 0){
          Optional <Product> findedCustomer = productRepository.findById(id);

          if(findedCustomer.isPresent()){
              productRepository.delete(findedCustomer.get());

              return new ResponseEntity<>(HttpStatus.OK);
          }

          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }


}
