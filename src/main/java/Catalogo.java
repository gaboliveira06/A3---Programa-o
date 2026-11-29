import java.util.ArrayList;

public class Catalogo {

    ArrayList<ParteCima> partesCimas = new ArrayList<ParteCima>();
    ArrayList<ParteBaixo> partesBaixos = new ArrayList<ParteBaixo>();

    public Catalogo() {
        produtos();
        
    }

    public void produtos() {
        
        //produtos já cadastrados no sistema
        partesBaixos.add(new ParteBaixo("Bermuda", "Azul", "20,25", "G", "Jeans","baixa","sem ziper"));   
        partesCimas.add(new ParteCima("Camisa", "Preta", "21,00", "G", "Algodão","baixa","curta"));
        partesCimas.add(new ParteCima("Blusa", "Preta", "16,69", "GG", "Algodão","baixa","curta"));
        partesBaixos.add(new ParteBaixo("Short", "Preta", "30,49", "P", "Jeans","Alta","com ziper"));
        partesBaixos.add(new ParteBaixo("Saia", "Preta", "60,00", "M", "Bordado","alta","sem ziper"));
        partesCimas.add(new ParteCima("Vestido", "Preta", "80,00", "M", "Algodão","Alta","longa"));
        partesCimas.add(new ParteCima(  "Camisa de time", "Preta e vermelha", "100,00", "P", "Cetim","Alta","curta"));
 
    }

   

        
    
}