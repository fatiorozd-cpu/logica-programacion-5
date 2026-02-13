import java.util.*;

public class Dictionary {

    public static void main(String[] args){
        HashMap<String,String>animals = new HashMap<String, String>();
        animals.put("ballena","whale");
        animals.put("delfín","dolphin");
        animals.put("cebra","zebra");
        animals.put("jirafa","giraffe");
        animals.put("canguro","kangaroo");
        animals.put("mono","monkey");
        animals.put("mapache","reccoon");
        animals.put("oso","bear");
        animals.put("leopardo","leopard");
        animals.put("león","lion");
        animals.put("lobo","wolf");
        animals.put("zorro","fox");
        animals.put("cerdo","pig");
        animals.put("cabra","goat");
        animals.put("vaca","cow");
        animals.put("oveja","sheep");
        animals.put("burro","donkey");
        animals.put("conejo","rabbit");
        animals.put("pato","duck");
        animals.put("ganso","goose");

        List<String>spanish = new ArrayList<>(animals.keySet());
        Collections.shuffle(spanish);

        Scanner scanner = new Scanner(System.in);
        int rigth = 0;
        int wrong = 0;

        System.out.println("Hola, aprenderemos los animales en ingles. Te daré 5 animales en español y tendrás que traducirlos al inglés. Cuando termines recibirás tu resultados. ¡Comencemos!");


        for (int i = 0; i < 5; i++) {
            String word= spanish.get(i);
            String answerOk = animals.get(word);

            System.out.print((i + 1) + ". " + word + ": ");
            String respuestaUsuario = scanner.nextLine().trim().toLowerCase();

            if (respuestaUsuario.equals(answerOk)) {
                System.out.println("¡Correcto!");
                rigth++;
            } else {
                System.out.println("Incorrecto.La respuesta corresta es:" + answerOk);
                wrong++;
            }
        }


        System.out.println("Respuestas correctas: " + rigth);
        System.out.println("Respuestas incorrectas: " + wrong);


    }
}



