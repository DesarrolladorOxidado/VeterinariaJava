package com.guille.configuracion;

import com.guille.controladores.*;
import com.guille.persistencia.ConexionBD;
import com.guille.persistencia.GestorTransacciones;
import com.guille.persistencia.dao.*;
import com.guille.servicios.RegistrarConsultaService;
import com.guille.servicios.RegistroMascotaService;
import com.guille.vistas.Aplicacion;
import org.springframework.context.ApplicationContext;

public class FabricaAplicacion {

    public static Aplicacion crear( ApplicationContext contexto){

        ConexionBD conexionBD = contexto.getBean(ConexionBD.class);

        GestorTransacciones gestorTransacciones = new GestorTransacciones(conexionBD);

        VeterinarioDAO veterinarioDAO = contexto.getBean(VeterinarioDAO.class);
        DuenioDAO duenioDAO = contexto.getBean(DuenioDAO.class);
        MascotaDAO mascotaDAO = contexto.getBean(MascotaDAO.class);
        HistoriaClinicaDAO historiaClinicaDAO = contexto.getBean(HistoriaClinicaDAO.class);
        ConsultaDAO consultaDAO = contexto.getBean(ConsultaDAO.class);
        CatalogosDAO catalogosDAO = contexto.getBean(CatalogosDAO.class);

        RegistroMascotaService registroMascotaService = new RegistroMascotaService(mascotaDAO,historiaClinicaDAO,gestorTransacciones);
        RegistrarConsultaService registrarConsultaService = new RegistrarConsultaService(consultaDAO,historiaClinicaDAO,gestorTransacciones);

        ControladorVeterinarios controladorVeterinarios = new ControladorVeterinarios(veterinarioDAO);
        ControladorDuenios controladorDuenios = new ControladorDuenios(duenioDAO);
        ControladorMascotas controladorMascotas = new ControladorMascotas(mascotaDAO, registroMascotaService);
        ControladorHistoriasClinicas controladorHistoriasClinicas = new ControladorHistoriasClinicas(historiaClinicaDAO);
        ControladorConsultas controladorConsultas = new ControladorConsultas(registrarConsultaService);
        ControladorCatalogos controladorCatalogos = new ControladorCatalogos(catalogosDAO);

        Controladores controladores = new Controladores();

        controladores.setControladorVeterinarios(controladorVeterinarios);
        controladores.setControladorDuenios(controladorDuenios);
        controladores.setControladorMascotas(controladorMascotas);
        controladores.setControladorHistoriasClinicas(controladorHistoriasClinicas);
        controladores.setControladorConsultas(controladorConsultas);
        controladores.setControladorCatalogos(controladorCatalogos);

        return new Aplicacion(controladores);
    }

}
