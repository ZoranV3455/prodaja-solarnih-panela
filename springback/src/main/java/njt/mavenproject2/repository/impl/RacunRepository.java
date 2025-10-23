package njt.mavenproject2.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.mavenproject2.entity.impl.Racun;
import njt.mavenproject2.repository.MyAppRepository;
import org.springframework.stereotype.Repository;

@Repository
public class RacunRepository implements MyAppRepository<Racun, Long> {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Racun> findAll() {
        return em.createQuery("SELECT r FROM Racun r", Racun.class).getResultList();
    }

    @Override
    public Racun findById(Long id) throws Exception {
        Racun r = em.find(Racun.class, id);
        if (r == null) throw new Exception("Racun not found: " + id);
        return r;
    }

    @Override
    @Transactional
    public void save(Racun entity) {
        if (entity.getId() == null) em.persist(entity);
        else em.merge(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Racun r = em.find(Racun.class, id);
        if (r != null) em.remove(r); // orphanRemoval briše i stavke
    }
}
