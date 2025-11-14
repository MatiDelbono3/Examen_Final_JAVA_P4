package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.LocalDate;

import org.example.Connections.HibernateUtils;
import org.example.DTO.Envios;
import org.example.DTO.Vehiculos;
import org.hibernate.Session;




public class VehiculoDAO {
    public void CrearVehiculo(Vehiculos vehiculo) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            session.save(vehiculo);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Vehiculos> ObtenerVehiculos() {
        try (Session session = HibernateUtils.getSession()) {
            CriteriaBuilder builder =  session.getCriteriaBuilder();
            CriteriaQuery<Vehiculos> criteria = builder.createQuery(Vehiculos.class);
            Root<Vehiculos> root = criteria.from(Vehiculos.class);
            criteria.select(root);
            return session.createQuery(criteria).getResultList();
        }
    }

    public void ActualizarVehiculo(Integer idVehiculo, String patente, String marca, double capacidadKg) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Vehiculos vehiculo = session.get(Vehiculos.class, idVehiculo);
            if (vehiculo != null) {
                vehiculo.setPatente(patente);
                vehiculo.setMarca(marca);
                vehiculo.setCapacidadKg(capacidadKg);
                session.update(vehiculo);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void EliminarVehiculo(Integer idVehiculo) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Vehiculos vehiculo = session.get(Vehiculos.class, idVehiculo);
            if (vehiculo != null) {
                session.delete(vehiculo);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}