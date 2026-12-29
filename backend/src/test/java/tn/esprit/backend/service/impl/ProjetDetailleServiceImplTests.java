package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTests {

    @Mock
    private ProjetDetailleRepository detailRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl service;

    @Test
    void delegatesCrudOperations() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);
        when(detailRepository.save(detail)).thenReturn(detail);
        when(detailRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(detailRepository.findAll()).thenReturn(List.of(detail));
        when(detailRepository.findByProjetId(2L)).thenReturn(List.of(detail));

        assertEquals(detail, service.addProjetDetaille(detail));
        assertEquals(detail, service.updateProjetDetaille(detail));
        assertEquals(detail, service.getProjetDetailleById(1L));
        assertEquals(List.of(detail), service.getAllProjetsDetailles());
        assertEquals(List.of(detail), service.getProjetDetaillesByProjet(2L));
        service.deleteProjetDetaille(1L);
        verify(detailRepository).deleteById(1L);
    }

    @Test
    void assignsProjetDetailleToProjet() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();
        projet.setId(2L);
        when(detailRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(detailRepository.save(detail)).thenReturn(detail);

        assertEquals(detail, service.assignProjetDetailleToProjet(1L, 2L));
        assertEquals(projet, detail.getProjet());
    }
}
