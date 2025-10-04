package vn.iotstar.controller;

import vn.iotstar.models.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController {

    private final List<Customer> customers = List.of(
            Customer.builder().id("001").name("Phạm Hàn Minh Chương").phoneNumber("0977692690")
                    .email("23110187@student.hcmute.edu.vn").build(),
            Customer.builder().id("002").name("Minh Chương").phoneNumber("0977692690")
                    .email("chuongminh3225@gmail.com").build()
    );
    
    @GetMapping("/")
    public String home() {
        return "Trang chủ API";
    }


    // Public API
    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("hello is Guest");
    }

    // Chỉ ADMIN mới xem được danh sách toàn bộ customer
    @GetMapping("/customer/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Customer>> getCustomerList() {
        return ResponseEntity.ok(customers);
    }

    // USER và ADMIN đều xem được customer theo ID
    @GetMapping("/customer/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") String id) {
        return customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
