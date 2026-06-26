
package pratikum3;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

        
public class Pratikum3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Masukan nama anda : ");
        String nama = br.readLine();
        System.out.println("Masukan umur anda : ");
        int umur = Integer.parseInt(br.readLine());
        System.out.println("Masukan nilai IPK :");
        double ipk = Double.parseDouble(br.readLine());
        System.out.println();
        System.out.println("==== DATA MAHASISWA ====");
        System.out.println("nama : " + nama);
        System.out.println("Umur : " + umur + "tahun");
        System.out.printf("IPK : %.2f%n", ipk);
        br.close();
    
    
    
    
    
    
    
    
    
    
    
    
    }
    
}
