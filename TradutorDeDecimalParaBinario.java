import java.util.Scanner;

public class TradutorDeDecimalParaBinario {
 
    
    public static String valorBinario(int num){

        String binario = "";

        if(num == 0){

            binario = "0";

        }
        else{

            while(num > 0){

                int resto = num % 2;
                binario = resto + binario;
                num = num / 2;

            }

        }

        return binario;

    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um valor decimal: ");
        int decimal = scanner.nextInt();

        String binario = valorBinario(decimal);

        System.out.println("A tradução de "+ decimal + " para binário: "+binario);

        scanner.close();
    }

}
