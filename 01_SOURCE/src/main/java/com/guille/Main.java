package com.guille;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import com.guille.configuracion.FabricaAplicacion;
import com.guille.persistencia.ConexionBD;
import com.guille.vistas.Aplicacion;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class Main{

        public static void main(String[] args){

                SpringApplication.run(Main.class,args);

                Aplicacion aplicacion = FabricaAplicacion.crear(ConexionBD.Ambiente.DESARROLLO);
                aplicacion.ejecutar();
        }
}



