package String_reversal;
import java.util.*;


public class Main {
    public static void main(String[] args) {

        String name="ayush_ki_jai";
        System.out.println(name);
        String[] str=name.split("_");
        System.out.println(Arrays.toString(str));

        String name2="";

        for(int i=0;i<str.length;i++){
            StringBuilder sc =new StringBuilder(str[i]);
            str[i]=sc.reverse().toString();
        }
        System.out.println(Arrays.toString(str));
        name=String.join("_",str);
        System.out.println(name);


    }
}
