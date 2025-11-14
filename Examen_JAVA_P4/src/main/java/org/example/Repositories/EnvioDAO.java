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
import org.hibernate.Session;


public class EnvioDAO {
    public List<Envios> ObtenerEnvios(double pesoMin, double pesoMax, String destino) {
        try (Session session = HibernateUtils.getSession()) {

            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Envios> query = builder.createQuery(Envios.class);
            Root<Envios> root = query.from(Envios.class);

            List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();

            // Fecha criteria
            if (pesoMin != 0 && pesoMax != 0) {
                predicates.add(builder.between(root.get("pesoKg"), pesoMin, pesoMax));
            } else if (pesoMin != 0) {
                predicates.add(builder.equal(root.get("pesoKg"), pesoMin));
            }

            // Estado criteria
            if (destino != null && !destino.isEmpty()) {
                predicates.add(builder.equal(root.get("destino"), destino));
            }


            // Add where clause only if there are predicates
            if (!predicates.isEmpty()) {
                query.where(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
            }

            // Usar TypedQuery en lugar de Query
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}