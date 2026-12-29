package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTests {

    @Mock
    private IEquipeService service;

    @InjectMocks
    private EquipeController controller;

    @Test
    void delegatesEquipeRequests() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        when(service.addEquipe(equipe)).thenReturn(equipe);
        when(service.updateEquipe(equipe)).thenReturn(equipe);
        when(service.getEquipeById(1L)).thenReturn(equipe);
        when(service.getAllEquipes()).thenReturn(List.of(equipe));
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(equipe));
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(equipe);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(equipe);

        assertEquals(equipe, controller.addEquipe(equipe));
        assertEquals(equipe, controller.updateEquipe(equipe));
        assertEquals(equipe, controller.getEquipeById(1L));
        assertEquals(List.of(equipe), controller.getAllEquipes());
        assertEquals(List.of(equipe), controller.getEquipesByEntreprise(2L));
        assertEquals(equipe, controller.assignEquipeToEntreprise(1L, 2L));
        assertEquals(equipe, controller.assignEquipeToProjet(1L, 3L));
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }
}
