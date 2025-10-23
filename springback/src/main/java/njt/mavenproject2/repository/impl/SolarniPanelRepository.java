/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.mavenproject2.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.mavenproject2.entity.impl.SolarniPanel;
import njt.mavenproject2.repository.MyAppRepository;
import org.springframework.stereotype.Repository;

 @Repository
public class SolarniPanelRepository implements MyAppRepository<SolarniPanel, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<SolarniPanel> findAll() {
        return entityManager.createQuery("SELECT s FROM SolarniPanel s", SolarniPanel.class).getResultList();
    }

    @Override
    public SolarniPanel findById(Long id) throws Exception {
        SolarniPanel panel = entityManager.find(SolarniPanel.class, id);
        if (panel == null) {
            throw new Exception("Solarni panel nije pronađen!");
        }
        return panel;
    }

    @Override
    @Transactional
    public void save(SolarniPanel entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        SolarniPanel panel = entityManager.find(SolarniPanel.class, id);
        if (panel != null) {
            entityManager.remove(panel);
        }
    }

    public List<SolarniPanel> findByProizvodjac(Long proizvodjacId) {
        return entityManager.createQuery("SELECT s FROM SolarniPanel s WHERE s.proizvodjac.id = :pid", SolarniPanel.class)
                .setParameter("pid", proizvodjacId)
                .getResultList();
    }
}
