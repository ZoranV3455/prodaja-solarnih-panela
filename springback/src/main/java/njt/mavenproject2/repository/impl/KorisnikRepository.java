package njt.mavenproject2.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.mavenproject2.entity.impl.Korisnik;
import njt.mavenproject2.repository.MyAppRepository;
import org.springframework.stereotype.Repository;

@Repository
public class KorisnikRepository implements MyAppRepository<Korisnik, Long> {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Korisnik> findAll() {
        return em.createQuery("SELECT k FROM Korisnik k", Korisnik.class).getResultList();
    }

    @Override
    public Korisnik findById(Long id) throws Exception {
        Korisnik k = em.find(Korisnik.class, id);
        if (k == null) throw new Exception("Korisnik nije pronađen!");
        return k;
    }

    @Transactional
    @Override
    public void save(Korisnik entity) {
        if (entity.getId() == null) em.persist(entity);
        else em.merge(entity);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        Korisnik k = em.find(Korisnik.class, id);
        if (k != null) em.remove(k);
    }

    // --- Custom metode ---
    public Korisnik findByKorisnickoIme(String korisnickoIme) {
        List<Korisnik> list = em.createQuery("SELECT k FROM Korisnik k WHERE k.korisnickoIme = :ki", Korisnik.class)
                .setParameter("ki", korisnickoIme)
                .getResultList();
        return list.isEmpty() ? null : list.get(0);
    }

    public boolean existsByKorisnickoIme(String korisnickoIme) {
        Long c = em.createQuery("SELECT COUNT(k) FROM Korisnik k WHERE k.korisnickoIme = :ki", Long.class)
                .setParameter("ki", korisnickoIme)
                .getSingleResult();
        return c > 0;
    }

    public boolean existsByEmail(String email) {
        Long c = em.createQuery("SELECT COUNT(k) FROM Korisnik k WHERE k.email = :em", Long.class)
                .setParameter("em", email)
                .getSingleResult();
        return c > 0;
    }

    public Korisnik findByEmail(String email) {
        List<Korisnik> list = em.createQuery("SELECT k FROM Korisnik k WHERE k.email = :email", Korisnik.class)
                .setParameter("email", email)
                .getResultList();
        return list.isEmpty() ? null : list.get(0);
    }
}
