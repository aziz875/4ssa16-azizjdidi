package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTests {

    @Mock
    private IProjetService service;

    @InjectMocks
    private ProjetController controller;

    @Test
    void delegatesProjetRequests() {
        Projet projet = new Projet();
        projet.setId(1L);
        when(service.addProjet(projet)).thenReturn(projet);
        when(service.updateProjet(projet)).thenReturn(projet);
        when(service.getProjetById(1L)).thenReturn(projet);
        when(service.getAllProjets()).thenReturn(List.of(projet));

        assertEquals(projet, controller.addProjet(projet));
        assertEquals(projet, controller.updateProjet(projet));
        assertEquals(projet, controller.getProjetById(1L));
        assertEquals(List.of(projet), controller.getAllProjets());
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }
}
