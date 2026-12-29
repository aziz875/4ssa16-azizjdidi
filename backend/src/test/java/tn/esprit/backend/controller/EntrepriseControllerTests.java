package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTests {

    @Mock
    private IEntrepriseService service;

    @InjectMocks
    private EntrepriseController controller;

    @Test
    void delegatesEntrepriseRequests() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        when(service.addEntreprise(entreprise)).thenReturn(entreprise);
        when(service.updateEntreprise(entreprise)).thenReturn(entreprise);
        when(service.getEntrepriseById(1L)).thenReturn(entreprise);
        when(service.getAllEntreprises()).thenReturn(List.of(entreprise));

        assertEquals(entreprise, controller.addEntreprise(entreprise));
        assertEquals(entreprise, controller.updateEntreprise(entreprise));
        assertEquals(entreprise, controller.getEntrepriseById(1L));
        assertEquals(List.of(entreprise), controller.getAllEntreprises());

        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }
}
