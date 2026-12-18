import java.util.ArrayList;

public class FirstSteps {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // exemplos para uso
        byte b = 100;
        short s = 10000;
        int i = 100000;
        long l = 100000L;   // todo long precisa de um L no final
        float f = 10.5f;    // todo float precisa de um f no final
        double d = 20.5;
        char c = 'A';
        String str = "Eduarda";
        boolean bool = true;

        // estruturas de seleção (condicionais)
        if(bool) {
            System.out.println("Verdadeiro");
        } else {
            System.out.println("Falso");
        }

        // VETOR: declara junto com o TIPO
        int[] vet_inteiros = {1, 2, 3, 4, 5};
        // ou
        int[] vetInteiros = new int[5];

        // listas encadeadas (ARRAY LISTS) - remove e add itens de forma DINÂMICA
        // é uma CLASSE!!!!! - precisa importar do java.util.ArrayList
        // declaração: ArrayList<tipo> nome = new ArrayList<>();
        // adiciona elementos com: nome.add(elemento);
        // acesso: nome.get(idx)
        // remoção: nome.remove(index: idx); - por indice
        //          nome.remove(o: valor);   - por valor
        // tamanho: nome.size();
        // *não aceita tipos primitivos, apenas objetos! Deve-se usar uma wrapper class para cada tipo:
        /*
        int => Integer
        double => Double
        boolean => Boolean
        char => Character
         */
        ArrayList<Integer> meusInteiros = new ArrayList<>();
        meusInteiros.add(2);
        meusInteiros.add(4);
        meusInteiros.add(6);
        meusInteiros.add(8);
        System.out.println(meusInteiros.get(0));

        // LOOPS: for
        for(int j = 0; j < meusInteiros.size(); j++) {
            System.out.println(meusInteiros.get(j));
        }
        // outro tipo de for loop:
        // declara o tipo de cada item que será iterado e variável a iterar sobre
        for(Integer num : meusInteiros) {
            System.out.println(num); // NÃO PRECISA PEGAR O ELEMENTO DA LISTA, O LOOP JÁ FAZ ISSO!
        }
        // LOOP: while
        int contador = 10;
        while(contador > 0) {
            System.out.println(contador);
            contador--;
        }

        /*
        CASTING: conversão de um tipo para outro
        *não converte o tipo da variável, apenas o tipo do valor
            ou seja, deve-se criar uma variável nova para guardar o valor pós casting

        exemplo a seguir:
         */
        double resultado = 1.1;
        int resultadoInt = (int) resultado; // não arredonda, apenas pega o inteiro
        // *casting EXPLÍCITO

        // exemplo mais cabuloso: usando 'parseInt'
        String numeroStr = "10";
        int numeroInt = Integer.parseInt(numeroStr);
        // inverso: usando 'valueOf'
        String int2str = String.valueOf(numeroInt);




    }

}

// vetor.length -> retorna tamanho do vetor

/*
SWITCH CASE:
switch(opcao) {
    case 1 -> faz algo;
    case 2 -> faz algo2;
    default -> invalido;
};
 */

// var1.equals(var2) -> retorna booleano
// str.isBlank() -> verifica se string é vazia

/*
DECLARAÇÃO DE VARIÁVEIS:
forma 1:
'tipo nome = valor;'

forma 2:
'var nome = valor;' --> próprio java vai inferir o tipo!

TIPOS PRIMITIVOS:
inteiros => byte (8bits = -128 a 127), short (16 bits = -32.768 a 32.767), int (32 bits = 2 trilhoes), long (64 bits)
decimais => float(32 bits), double(64 bits - dupla precisão)
String => palavras/frases (aspas duplas)
char => caracteres (aspas simples)
boolean => valores lógicos (true ou false)
*/

/*
Printando na tela: 'System.out.print("texto"); *sem quebra de linha
Printando COM QUEBRA DE LINHA (add "ln"): 'System.out.println("texto");
 */