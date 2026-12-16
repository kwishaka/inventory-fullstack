package org.example.controler;

import jakarta.validation.Valid;
import org.example.entity.stockmovement;
import org.example.service.MovementService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
@CrossOrigin(origins = "http://localhost:5173")
public class MovementController {

    private final MovementService service;

    public MovementController(MovementService service) {
        this.service = service;
    }

    @GetMapping
    public List<stockmovement> getAll(@RequestParam(required = false) Long employeeId) {
        return service.findAll(employeeId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public stockmovement submit(@Valid @RequestBody stockmovement req) {
        return service.submit(req);
    }

    @PutMapping("/{id}/status")
    public stockmovement updateStatus(@PathVariable Long id,
                                      @Valid @RequestBody stockmovement req) {
        return service.updateStatus(id, req.getStatus());
    }
}