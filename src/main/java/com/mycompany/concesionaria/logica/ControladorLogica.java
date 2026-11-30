package com.mycompany.concesionaria.logica;

import com.mycompany.concesionaria.persistencia.ControladorPersistencia;
import java.util.List;

public class ControladorLogica {
        
    ControladorPersistencia controlPersis = new ControladorPersistencia();
    
    public void agregarAutomovil(String modelo, String marca, String color, String motor, String patente, int cantPuertas) {
        
        Automovil auto = new Automovil();
        auto.setModelo(modelo);
        auto.setMarca(marca);
        auto.setColor(color);
        auto.setMotor(motor);
        auto.setPatente(patente);
        auto.setCantPuertas(cantPuertas);
        
        controlPersis.agregarAutomovil(auto);
        
    }

    public List<Automovil> traerAutomoviles() {
        
        return controlPersis.traerAutomoviles();
        
    }

    public void eliminarAutomovil(int idAutomovil) {
        
        controlPersis.eliminarAutomovil(idAutomovil);
        
    }

    public Automovil traerAutomovil(int idAutomovil) {
        
        return controlPersis.traerAutomovil(idAutomovil);
        
    }

    public void modificarAutomovil(Automovil auto, String modelo, String marca, String color, String motor, String patente, int cantPuertas) {
        
        auto.setModelo(modelo);
        auto.setMarca(marca);
        auto.setColor(color);
        auto.setMotor(motor);
        auto.setPatente(patente);
        auto.setCantPuertas(cantPuertas);
        
        controlPersis.modificarAutomovil(auto);
        
    }
    
}
