package br.edu.catolica.poo.collections.revisao;

import java.util.*;

public class Colecoes {

    public static void main(String[] args) {
//        clientesList();
//        setClientes();
//        mapClientes();
//        ehPar();
//        mapStream();
        somar();

    }

    //list
//    public static void clientesList(){
//
//        List<String> nomes = new ArrayList<>();
//        nomes.add("Ana");
//        nomes.add("Bruno");
//        nomes.add("Ana");

//        System.out.println(nomes);

        //expressaoLambda
//        nomes.forEach(n -> System.out.println(n));
//
//    }
//
//    //set
//    public static void setClientes(){
//        Set<String> nomes = new HashSet<>();
//        nomes.add("Ana");
//        nomes.add("Bruno");
//        nomes.add("Ana");
//        System.out.println(nomes.size());
//        System.out.println(nomes);
//
//    }
//
//    //Map
//    public static void mapClientes(){
//        Map<Integer, String> clientes = new HashMap<>();
//        clientes.put(123, "Jose");
//        clientes.put(187, "Jose");
//        clientes.put(169, "Jose");
//
//        System.out.println(clientes);
//
//    }

    public static void ehPar(){
        var numeros = List.of(1,2,3,4,5,6);
        List<Integer> pares = new ArrayList<>();

        List<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Amelia");
        nomes.add("Antonio");

        nomes.stream().filter(p -> p.startsWith("A")).forEach(System.out::println);

//        numeros.stream().filter(n -> n % 2 ==0).forEach(System.out::println);

    }

    //MapStream

    public static void mapStream(){
        List<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Amelia");
        nomes.add("Antonio");

        nomes.stream().map(String::toUpperCase).filter(n -> n.startsWith("A")).forEach(System.out::println);

    }

    public static void somar(){
        var numeros = List.of(10,20,30);

       double total = numeros.stream().mapToDouble(Integer::intValue).average().getAsDouble();

        System.out.println(total);
    }





}
