import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        System.out.println("enter the number of integers:");
        int n= s.nextInt();
        for(int i=0;i<n;i++){
            System.out.println(i+1+" integer:");
            if(s.hasNextInt()){
                int a=s.nextInt();
                list.add(a);}
            else {
                System.out.println("not an integer");
                s.next();
                i--;
            }}
        s.close();
        System.out.println("list:"+list);
        Set<Integer> set= new HashSet<>(list);
        System.out.println("set is : " +set);
        Set<Integer> set2 = new TreeSet<>(Comparator.reverseOrder());
        set2.addAll(set);
        System.out.println("Descending order set: " + set2);
    }}