package com.Reyes.FacturaInyeccionDependencias.entities;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Invoice {
    private Client cliente;
    @Value("${invoice.description}")
    private String Description;
    @Autowired
    private List<Item> item;

    public Client getCliente() {
        return cliente;
    }

    public void setCliente(Client cliente) {
        this.cliente = cliente;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public List<Item> getItem() {
        return item;
    }

    public void setItem(List<Item> item) {
        this.item = item;
    }

    public int getTotal(){
        int total=0;

        for(Item item: item){
            total += item.getImporte();
        }
        return total;
    }
}


