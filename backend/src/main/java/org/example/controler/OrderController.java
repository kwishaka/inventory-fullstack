package org.example.controler;

import jakarta.validation.Valid;
import org.example.dto.OrderRequest;
import org.example.entity.PurchaseOrder;
import org.example.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }

    @GetMapping
    public List<PurchaseOrder> getAll() { return service.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrder create(@Valid @RequestBody OrderRequest req) { return service.create(req); }

    @PutMapping("/{id}/receive")
    public PurchaseOrder receive(@PathVariable Long id, @RequestParam Long managerId) {
        return service.receive(id, managerId);
    }
}
