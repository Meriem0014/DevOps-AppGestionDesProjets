
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = Entreprise.builder()
                .id(1L)
                .nom("Punic Pulse")
                .adresse("Tunis")
                .build();
    }

    @Test
    void testAddEntreprise() {
        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        Entreprise result = entrepriseService.addEntreprise(entreprise);

        assertNotNull(result);
        assertEquals("Punic Pulse", result.getNom());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        Entreprise result = entrepriseService.updateEntreprise(entreprise);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void testGetEntrepriseByIdFound() {
        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.of(entreprise));

        Entreprise result = entrepriseService.getEntrepriseById(1L);

        assertNotNull(result);
        assertEquals("Punic Pulse", result.getNom());
        verify(entrepriseRepository).findById(1L);
    }

    @Test
    void testGetEntrepriseByIdNotFound() {
        when(entrepriseRepository.findById(99L))
                .thenReturn(Optional.empty());

        Entreprise result = entrepriseService.getEntrepriseById(99L);

        assertNull(result);
        verify(entrepriseRepository).findById(99L);
    }

    @Test
    void testGetAllEntreprises() {
        List<Entreprise> entreprises = List.of(entreprise);

        when(entrepriseRepository.findAll())
                .thenReturn(entreprises);

        List<Entreprise> result = entrepriseService.getAllEntreprises();

        assertEquals(1, result.size());
        assertEquals("Punic Pulse", result.get(0).getNom());
        verify(entrepriseRepository).findAll();
    }
}
