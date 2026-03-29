/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Isabel Montaño
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AgendarContactosSem15 {
    public static void main(String[] args) {
      
        HashMap<String, String> contactos = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        
        contactos.put("Martha Pineda", "0998734567");
        contactos.put("Maria Zambrano", "0987548321");
        contactos.put("Alberto Acosta", "0975874923");
        contactos.put("Isabel Montaño", "0999032381");
        
System.out.println("--------Agenda de Contactos Personales--------");

System.out.println("Ingrese el Nombre de Contactos a Encontrar: ");
String NombreEncontrar= scanner.nextLine();

if(contactos.containsKey(NombreEncontrar)){
    System.out.println("Numero de Celular de: " + NombreEncontrar + ": " + contactos.get(NombreEncontrar));
} else {
    System.out.println("Contacto no Encontrado");
}

System.out.println("\nEliminado a 'Maria Zambrano'..." );
contactos.remove("Maria Zambrano");


System.out.println("\n ----Lista de Contactos Actualizada----");
for (Map.Entry<String, String> contacto : contactos.entrySet()){
    System.out.println("Nombre: "  + contacto.getKey() + "    Telefono: " + contacto.getValue());
}

  scanner.close();
}
}



         
