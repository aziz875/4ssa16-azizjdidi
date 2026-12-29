package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTests {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl service;

    @Test
    void delegatesCrudOperations() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));
        when(equipeRepository.findByEntrepriseId(2L)).thenReturn(List.of(equipe));

        assertEquals(equipe, service.addEquipe(equipe));
        assertEquals(equipe, service.updateEquipe(equipe));
        assertEquals(equipe, service.getEquipeById(1L));
        assertEquals(List.of(equipe), service.getAllEquipes());
        assertEquals(List.of(equipe), service.getEquipesByEntreprise(2L));
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void assignsEquipeToEntrepriseAndProjet() {
        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());
        Entreprise entreprise = new Entreprise();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, service.assignEquipeToEntreprise(1L, 2L));
        assertEquals(entreprise, equipe.getEntreprise());
        assertEquals(equipe, service.assignEquipeToProjet(1L, 3L));
        assertEquals(List.of(projet), equipe.getProjets());
    }
}
