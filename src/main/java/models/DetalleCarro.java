package models;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Esta clase gestiona los detalles del carrito
 * de compras, es decir una lista de ItemCarro
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DetalleCarro {
    private List<ItemCarro> items;

    /* Constructor que inicializa la lista de items */
    public DetalleCarro() {
        this.items = new ArrayList<>();
    }

    /* Método para agregar un item al carrito */
    public void addItemCarro(ItemCarro itemCarro){
        if(items.contains(itemCarro)){
            Optional<ItemCarro> optionalItemCarro=items.stream()
                    .filter(i -> i.equals(itemCarro))
                    .findAny();
            if(optionalItemCarro.isPresent()){
                ItemCarro i = optionalItemCarro.get();
                i.setCantidad(i.getCantidad()+1);
            }
        }else{
            this.items.add(itemCarro);
        }
    }

    /* Método para obtener los items del carrito */
    public List<ItemCarro> getItem() {
        return items;
    }

    /* Método para calcular el total del carrito */
    public double getTotal(){
        return  items.stream().mapToDouble(ItemCarro::getSubtotal).sum();
    }
}
