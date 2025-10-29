package com.paymentchain.customer.controllers;


import com.paymentchain.customer.entities.Customer;
import com.paymentchain.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("customer")
public class CustomerRestController {

    //INYECTA LA DEPENDENCIA DEL REPOSITORIO
    @Autowired
    CustomerRepository customerRepository;

    @GetMapping("/getCustomers")
    public List<Customer> findAll(){

        List<Customer> customers = customerRepository.findAll();
        return customers;
    }

    @PostMapping("/postCustomers")
    public ResponseEntity<?> post(@RequestBody Customer input){

        Customer customer = customerRepository.save(input);
        return ResponseEntity.ok(customer);

    };

    @PutMapping("updateCustomer/{id}")
    public ResponseEntity<?> put(@PathVariable long id, @RequestBody Customer modifiedCustomer){

        Optional<Customer> customer = customerRepository.findById(id);

        if(customer.isPresent()){
            Customer newCustomer = customer.get();
            newCustomer.setName(modifiedCustomer.getName());
            newCustomer.setPhone(modifiedCustomer.getPhone());

            customerRepository.save(newCustomer);
            return new ResponseEntity<>("Modificado corrrectamente", HttpStatus.OK);
        }


        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("eliminarCustomer/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){

        if(id != 0){
          Optional <Customer> findedCustomer = customerRepository.findById(id);

          if(findedCustomer.isPresent()){
              customerRepository.delete(findedCustomer.get());

              return new ResponseEntity<>(HttpStatus.OK);
          }

          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }


}
