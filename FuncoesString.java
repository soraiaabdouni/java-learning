public class FuncoesString {
    
    public static void main (String[] args){
        //formatar: toLowerCase(), toUpperCase(), trim() para remover espaços
        //recortar: substring(inicio), substring(inicio, fim)
        //substituir: Replace(char, char), Replace(string, string)
        //buscar: IndexOf, LastIndexOf
        //str.Split("")
        
        String original = "abcde FGHIJ ABC abc DEFG    ";
        
        //convertendo para minusculas:
        String s01 = original.toLowerCase();
        //convertendo para maiuscula:
        String s02 = original.toUpperCase();
        //sem espaços:
        String s03 = original.trim();     
        //cria uma nova string a partir do caractere que eu defino:
        String s04 = original.substring(2); 
        //cria uma nova string a partir e até os caracteres que eu defino:
        String s05 = original.substring(2, 9);
        //troca um caractere por outro:
        String s06 = original.replace('a', 'x');
        //troca uma string por outra:
        String s07 = original.replace("abcde", "Soraia");
        //index mostra a primeira posição da substring, e lastindex a ultima posição
        int i = original.indexOf("bc");
        int j = original.lastIndexOf("bc");
        //split separa string em partes em um vetor
        // String s = "potato apple lemon";
        // String[] vect = s.split(" ");
        // String word1 = vect[0];
        // String word2 = vect[1];
        // String word3 = vect[2];
        String s = "potato apple lemon";
        String[] vect = s.split(" ");
        System.out.println(vect[0]);
        System.out.println(vect[1]);
        System.out.println(vect[2]);

        System.out.println("-" + original + "-");
        System.out.println("-" + s01 + "-");
        System.out.println("-" + s02 + "-");
        System.out.println("-" + s03 + "-");
        System.out.println("-" + s04 + "-");
        System.out.println("-" + s05 + "-");
        System.out.println("-" + s06 + "-");
        System.out.println("-" + s07 + "-");
        System.out.println("index of 'bc': " + i);
        System.out.println("Last index of 'bc': " + j);
    }
}
