package com.mycompany.concesionaria.persistencia;

import com.mycompany.concesionaria.logica.Automovil;
import com.mycompany.concesionaria.persistencia.exceptions.NonexistentEntityException;
import java.util.List;

public class ControladorPersistencia {
    
    AutomovilJpaController autoJpa = new AutomovilJpaController();

    public void agregarAutomovil(Automovil auto) {
        
        autoJpa.create(auto);
        
    }

    public List<Automovil> traerAutomoviles() {
        
       return autoJpa.findAutomovilEntities();
        
    }

    public void eliminarAutomovil(int idAutomovil) {
        
        try {
            autoJpa.destroy(idAutomovil);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControladorPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }

    public Automovil traerAutomovil(int idAutomovil) {
        
        return autoJpa.findAutomovil(idAutomovil);
        
    }

    public void modificarAutomovil(Automovil auto) {
        
        try {
            autoJpa.edit(auto);
        } catch (Exception ex) {
            System.getLogger(ControladorPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
    
}
