package com.guille;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import com.guille.configuracion.FabricaAplicacion;
import com.guille.persistencia.ConexionBD;
import com.guille.vistas.Aplicacion;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class Main{

        public static void main(String[] args){

                ConfigurableApplicationContext context = SpringApplication.run(Main.class,args);

                ConexionBD conexionBD = context.getBean(ConexionBD.class);

                Aplicacion aplicacion = FabricaAplicacion.crear(conexionBD);
                aplicacion.ejecutar();
        }
}



