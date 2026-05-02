package com.klef.fsad.exam;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;
import org.hibernate.Session;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ClientDemo implements CommandLineRunner {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void run(String... args) {
        Shipment firstShipment = new Shipment(
                "Laptop Consignment",
                LocalDate.now(),
                "DISPATCHED",
                "Hyderabad",
                "Vijayawada",
                18.5,
                "TRK1001"
        );

        Shipment secondShipment = new Shipment(
                "Medical Supplies",
                LocalDate.now().plusDays(1),
                "PENDING",
                "Chennai",
                "Bengaluru",
                42.0,
                "TRK1002"
        );

        insertShipment(firstShipment);
        insertShipment(secondShipment);

        System.out.println("Records after insert:");
        displayShipments();

        deleteShipmentById(firstShipment.getId());

        System.out.println("Records after HQL delete by ID:");
        displayShipments();
    }

    private void insertShipment(Shipment shipment) {
        Session session = entityManager.unwrap(Session.class);
        session.persist(shipment);
        System.out.println("Inserted: " + shipment);
    }

    private void deleteShipmentById(Long shipmentId) {
        String hql = "delete from Shipment s where s.id = :shipmentId";
        int deletedRows = entityManager.createQuery(hql)
                .setParameter("shipmentId", shipmentId)
                .executeUpdate();

        System.out.println("Deleted rows for ID " + shipmentId + ": " + deletedRows);
    }

    private void displayShipments() {
        List<Shipment> shipments = entityManager
                .createQuery("from Shipment", Shipment.class)
                .getResultList();

        shipments.forEach(System.out::println);
    }
}
