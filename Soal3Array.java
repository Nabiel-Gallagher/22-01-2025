public class Soal3Array {
    public static void main(String[] args) {
        String[] Hewan = new String[5];
        Hewan[0]= "Anjing";
        Hewan[1]= "Biawak";
        Hewan[2]= "Singa";
        Hewan[3]= "Ikan";
        Hewan[4]= "Sapi";

        for(int i=0; i < Hewan.length; i++){
            if (Hewan[i].length() > 4)
                
            System.out.println(Hewan[i]);
        }
    }
}

