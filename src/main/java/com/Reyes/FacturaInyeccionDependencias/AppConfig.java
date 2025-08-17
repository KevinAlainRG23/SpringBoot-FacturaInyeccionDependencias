package com.Reyes.FacturaInyeccionDependencias;

import com.Reyes.FacturaInyeccionDependencias.entities.Item;
import com.Reyes.FacturaInyeccionDependencias.entities.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Configuration
@PropertySource("classpath:data.properties")
public class AppConfig {

    @Bean
    List<Item>itemInvoice(){
        Product producto1=new Product("Monito", 1234);
        Product producto2=new Product("teclado",1234);



        List<Item>items= Arrays.asList(
               new Item(producto1,2),
                new Item(producto2, 1)


        );
        return items;
    }
}
