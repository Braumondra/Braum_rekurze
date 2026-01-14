import java.util.Objects;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(mocnina(10,2));
        System.out.println(reverse("johA"));
        System.out.println(spoctiOstrovy("0 1 1 0 0 0\n" +
                                            "1 1 0 0 1 0\n" +
                                            "0 1 0 0 1 0\n" +
                                            "0 0 0 1 1 0\n" +
                                            "1 1 0 0 0 0",25)
        );
       /*  String a="0 1 1 0 0 0\n" +
                 "1 1 0 0 1 0\n" +
                 "0 1 0 0 1 0\n" +s
                 "0 0 0 1 1 0\n" +
                 "1 1 0 0 0 0";

       System.out.println(a.length());
        String[] pole=a.split(" ");*/

        /*for (int i=0;i< pole.length;i++){
            for (int j=0;j< pole.length;j++){
                if (Objects.equals(pole[i], "1") && Objects.equals(pole[j], "1")){
                    System.out.println(pole[i]+" "+pole[j]);
                }
            }

        }*/
    }

    static int mocnina(int a,int n){
        if (n<=1){
            return a;
        }
        return a*mocnina(a,n-1);
    }

    static String reverse(String s){
        if (s.length()==1){
            return s;
        }
        return reverse(s.substring(1)) + s.charAt(0);
    }

    static String spoctiOstrovy(String a,int n){
        if (a.isEmpty()){
            return ("Pocet ostrovů "+" s"+String.valueOf(n));
        }
        else {
            String[] pole=a.split(" ");
            for (int i=0;i< 5;i++){
                for (int j=1;j<5;j++){
                    if (Objects.equals(pole[i], "1") && Objects.equals(pole[j], "1")){
                        n++;
                    }
                }
            }

            if (a.length()==12){
                a="";
            }
            else {
                a=a.substring(0,12);
            }
            return spoctiOstrovy(a,n);
        }





    }
}

