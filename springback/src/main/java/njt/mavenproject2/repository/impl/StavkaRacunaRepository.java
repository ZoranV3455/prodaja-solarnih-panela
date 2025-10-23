package njt.mavenproject2.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.mavenproject2.entity.impl.StavkaRacuna;
import njt.mavenproject2.repository.MyAppRepository;
import org.springframework.stereotype.Repository;

@Repository
public class StavkaRacunaRepository implements MyAppRepository<StavkaRacuna, Long> {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<StavkaRacuna> findAll() {
        return em.createQuery("SELECT s FROM StavkaRacuna s", StavkaRacuna.class).getResultList();
    }

    @Override
    public StavkaRacuna findById(Long id) throws Exception {
        StavkaRacuna s = em.find(StavkaRacuna.class, id);
        if (s == null) throw new Exception("Stavka računa nije pronađena: " + id);
        return s;
    }

    @Override
    @Transactional
    public void save(StavkaRacuna entity) {
        if (entity.getId() == null) em.persist(entity);
        else em.merge(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        StavkaRacuna s = em.find(StavkaRacuna.class, id);
        if (s != null) em.remove(s);
    }

    //Dodatno: pronalazenje svih stavki za konkretan račun
    public List<StavkaRacuna> findByRacun(Long racunId) {
        return em.createQuery("SELECT s FROM StavkaRacuna s WHERE s.racun.id = :rid", StavkaRacuna.class)
                .setParameter("rid", racunId)
                .getResultList();
    }
}
