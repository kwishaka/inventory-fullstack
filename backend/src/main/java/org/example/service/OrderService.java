package org.example.service;

import org.example.dto.OrderRequest;
import org.example.entity.Product;
import org.example.entity.PurchaseOrder;
import org.example.entity.stockmovement;
import org.example.exceptionhandling.ApiException;
import org.example.repository.ProductRepository;
import org.example.repository.PurchaseOrderRepository;
import org.example.repository.StockMovementRepository;
import org.example.repository.UserRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    private final PurchaseOrderRepository orders;
    private final ProductRepository products;
    private final StockMovementRepository movements;
    private final UserRepository users;
    private final OrderEmailService emailService;

    public OrderService(PurchaseOrderRepository orders, ProductRepository products,
                        StockMovementRepository movements, UserRepository users,
                        OrderEmailService emailService) {
        this.orders = orders;
        this.products = products;
        this.movements = movements;
        this.users = users;
        this.emailService = emailService;
    }

    public List<PurchaseOrder> findAll() {
        return orders.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public PurchaseOrder create(OrderRequest req) {
        if (orders.existsByProductIdAndStatus(req.productId(), "Ordered")) {
            throw new ApiException(HttpStatus.CONFLICT, "This product already has an open order.");
        }
        PurchaseOrder o = new PurchaseOrder();
        o.setProduct(products.findById(req.productId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Product not found.")));
        o.setQuantity(req.quantity());
        o.setExternalOrderNumber(req.externalOrderNumber());
        o.setOrderDate(LocalDate.now());
        o.setPlatform("Inventory Management");
        PurchaseOrder saved = orders.save(o);
        emailService.sendOrderCreated(saved);
        return saved;
    }

    @Transactional
    public PurchaseOrder receive(Long id, Long managerId) {
        PurchaseOrder o = orders.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Order not found."));
        if (!o.getStatus().equals("Ordered")) {
            throw new ApiException(HttpStatus.CONFLICT, "This order was already received.");
        }

        Product p = o.getProduct();
        p.setQuantity(p.getQuantity() + o.getQuantity());
        products.save(p);

        stockmovement m = new stockmovement();
        m.setProduct(p);
        m.setEmployee(users.findById(managerId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found.")));
        m.setType("Stock In");
        m.setQuantity(o.getQuantity());
        m.setMovementDate(LocalDate.now());
        m.setStatus("Approved");
        movements.save(m);

        o.setStatus("Received");
        o.setReceivedDate(LocalDate.now());
        return orders.save(o);
    }
}
