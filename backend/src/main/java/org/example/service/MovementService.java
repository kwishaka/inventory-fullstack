package org.example.service;

import org.example.controler.AuthController;
import org.example.exceptionhandling.ApiException;
import org.example.entity.Product;
import org.example.entity.stockmovement;
import org.example.repository.ProductRepository;
import org.example.repository.StockMovementRepository;
import org.example.repository.UserRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class MovementService {

    private static final Set<String> STATUSES = Set.of("Pending", "Approved", "Rejected");

    private final StockMovementRepository movements;
    private final ProductRepository products;
    private final UserRepository users;

    public MovementService(StockMovementRepository movements,
                           ProductRepository products,
                           UserRepository users) {
        this.movements = movements;
        this.products = products;
        this.users = users;
    }

    public List<stockmovement> findAll(Long employeeId) {
        return employeeId == null
                ? movements.findAll(Sort.by(Sort.Direction.DESC, "id"))
                : movements.findByEmployeeIdOrderByIdDesc(employeeId);
    }

    public stockmovement submit(stockmovement req) {
        if (!req.type().equals("Stock In") && !req.type().equals("Stock Out")) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Type must be Stock In or Stock Out.");
        }
        stockmovement m= new stockmovement();
        m.setProduct((Product) products.findById(req.productId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Product not found.")));
        m.setEmployee(users.findById(req.getId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Employee not found.")));
        m.gettype();
        m.getquantity();
        m.setMovementDate(LocalDate.now());
        return movements.save(m);   // status stays Pending
    }

    @Transactional
    public stockmovement updateStatus(Long id, String newStatus) {
        if (!STATUSES.contains(newStatus)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Invalid status.");
        }
        stockmovement m = movements.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Movement not found."));
        Product p = m.getProduct();
        int delta = m.gettype().equals("Stock In") ? m.getQuantity() : -m.getQuantity();

        if (m.getStatus().equals("Approved")) {
            p.setQuantity(p.getQuantity() - delta);          // undo the old effect
        }
        if (newStatus.equals("Approved")) {
            if (p.getQuantity() + delta < 0) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Not enough stock for this Stock Out.");
            }
            p.setQuantity(p.getQuantity() + delta);
        }
        m.setStatus(newStatus);
        products.save(p);
        return movements.save(m);
    }
}