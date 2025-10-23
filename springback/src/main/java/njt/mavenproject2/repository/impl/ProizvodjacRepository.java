/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.mavenproject2.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.mavenproject2.entity.impl.Proizvodjac;
import njt.mavenproject2.repository.MyAppRepository;
import org.springframework.stereotype.Repository;

 @Repository
public class ProizvodjacRepository implements MyAppRepository<Proizvodjac, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Proizvodjac> findAll() {
        return entityManager.createQuery("SELECT p FROM Proizvodjac p", Proizvodjac.class).getResultList();
    }

    @Override
    public Proizvodjac findById(Long id) throws Exception {
        Proizvodjac p = entityManager.find(Proizvodjac.class, id);
        if (p == null) {
            throw new Exception("Proizvođač nije pronađen!");
        }
        return p;
    }

    @Override
    @Transactional
    public void save(Proizvodjac entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Proizvodjac p = entityManager.find(Proizvodjac.class, id);
        if (p != null) {
            entityManager.remove(p);
        }
    }
}
