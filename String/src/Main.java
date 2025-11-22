import java.util.*;
class Main{
    public static void main(String[] args){
       String name ="ayush_ki_jai";

        //manupulation

        System.out.println(name.length());

        //charAt
        System.out.println(name.charAt(0));

        //toUpperCase
        System.out.println(name.toUpperCase());

        //tolowercase
        System.out.println(name.toLowerCase());

        //substring
        System.out.println(name.substring(0,2));

        //contains
        System.out.println(name.contains("yu"));

        //equal
        System.out.println("ayush_ki_jai".equals(name));

        //s.replace
        System.out.println(name.replace("ayush","ayush_ji_ki"));

        //split
        String[] str=name.split("_");
        System.out.println(Arrays.toString(str));

        name="    ayush_ki_jai";
        System.out.println(name.trim());
        name=name.trim();

        for(String x:str){
            System.out.println(x);
        }


        // stringbuilder
        StringBuilder sc=new StringBuilder(name);

        //append
        System.out.println(sc.append("_jai_do_bar"));
        //insert
        System.out.println(sc.insert(0,"A"));
        //replace
        System.out.println(sc.replace(1,5,"ayush"));
        //sb.delete
        System.out.println(sc.delete(0,0));
        //sout
        System.out.println(sc.reverse());
        //length
        System.out.println(sc.length());


    }
}