package springboot.exercise.repository;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import springboot.exercise.model.entity.Medicine;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        // Cấp một Session từ EntityManager của JPA
        Session session = entityManager.unwrap(Session.class);

        // HQL truy vấn trên thực thể Medicine
        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        return session.createQuery(hql, Medicine.class)
                .setParameter("currentDate", currentDate)
                .list();
    }
}
