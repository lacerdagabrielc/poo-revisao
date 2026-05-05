package br.edu.catolica.poo.collections.revisao;

public class TratamentoDeErros {


    public static void main(String[] args) {

        int[] dividendo = {4, 8, 16, 32, 64};
        int[] divisor = {2, 4, 0, 2, 0};


//        for (int i = 0; i < dividendo.length; i++) {
//            System.out.println(dividendo[i] + " / " + divisor[i] + " = " + (dividendo[i] / divisor[i]));
//        }

//        for (int i = 0; i < dividendo.length; i++) {
//            try {
//                System.out.println(dividendo[i] + " / " + divisor[i] + " = " + (dividendo[i] / divisor[i]));
//            } catch (Exception ex) {
//                System.out.println(ex.getMessage());
//            }
//
//
//        }

        var calculadora = new Calculadora();
        try{
            System.out.println(calculadora.divisaoPorZero(5,0));

        }catch (Exception ex){
        System.out.println("Erro: " + ex.getMessage());
        }finally {
            System.out.println("Essa linha será executada");
        }


   }
}
