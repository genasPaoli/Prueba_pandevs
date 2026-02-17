package org.generation.pandevs.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name="orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name =  "id_order")
    private Long idOrder;
    @Column(name = "date_order", nullable = false, columnDefinition = "DATETIME")
    private LocalDateTime dateOrder;
    @Column(name = "total_order", nullable = false, columnDefinition = "DECIMAL(10, 2)")
    private Double totalOrder;

    // ------------------ Relación con User (N:1)

@ManyToOne
@JoinColumn(name = "order")
private User user;
    public Order() {

    }
    public Order(Long idOrder, LocalDateTime dateOrder, Double totalOrder) {
        this.idOrder = idOrder;
        this.dateOrder = dateOrder;
        this.totalOrder = totalOrder;
    }

    public Long getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(Long idOrder) {
        this.idOrder = idOrder;
    }

    public LocalDateTime getDateOrder() {
        return dateOrder;
    }

    public void setDateOrder(LocalDateTime dateOrder) {
        this.dateOrder = dateOrder;
    }

    public Double getTotalOrder() {
        return totalOrder;
    }

    public void setTotalOrder(Double totalOrder) {
        this.totalOrder = totalOrder;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order order)) return false;
        return Objects.equals(idOrder, order.idOrder) && Objects.equals(dateOrder, order.dateOrder) && Objects.equals(totalOrder, order.totalOrder);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOrder, dateOrder, totalOrder);
    }

    @Override
    public String toString() {
        return "Order{" +
                "idOrder=" + idOrder +
                ", dateOrder=" + dateOrder +
                ", totalOrder=" + totalOrder +
                '}';
    }
}
