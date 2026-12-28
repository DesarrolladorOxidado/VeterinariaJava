package com.guille.configuracion;

import com.guille.persistencia.ConexionBD;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracionSpring {

    @Bean
    public ConexionBD conexionBD(){
        return new ConexionBD(ConexionBD.Ambiente.DESARROLLO);
    }
}
