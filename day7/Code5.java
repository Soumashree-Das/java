import java.util.*;

public class Code5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringBuilder str = new StringBuilder();
        String line;
        System.out.println("enter your paragraph:");
        while(true){
            line = sc.next();
            if(line.equalsIgnoreCase("end"))break;
            str.append(line).append(" ");
        }
        System.out.println(str);
        String para = str.toString().toLowerCase();

        // extract the words 
        String words[]= para.split("\\W+");

        //count and store in a hashmap
        HashMap<String,Integer> mp = new HashMap<>();
        for(String word:words){
            if(mp.containsKey(word)){
                int c = mp.get(word);
                mp.put(word,c+1);
            }else{
                mp.put(word,1);
            }
        }

        //alphabetically sorted->stores keys using self-balancing binary search tree mechanism in sorted order
        TreeMap<String,Integer> tmp = new TreeMap<>(mp);
        for(String word:tmp.keySet())
            System.out.print(word+"   ");
        
        System.out.println("original hashmap:");
        for(String word:mp.keySet())
            System.out.print(word+"   ");

        //get highest frequency
        int maxC=0;
        ArrayList<String> maxW= new ArrayList<>();
        for(String word:mp.keySet()){
            int c = mp.get(word);
            if(c>maxC){
                maxC=c;
                maxW.clear();
                maxW.add(word);
            }else if(c==maxC && maxC!=0){
                maxW.add(word);
            }
        }

        System.out.println("max freq word:"+maxW);

        //get unique values
        ArrayList<String> unique = new ArrayList<>();
        for(String w : mp.keySet()){
            if(mp.get(w)==1)unique.add(w);
        }
        for(String w : unique){
            System.out.print(w+"  ");
        }
        sc.close();
    }
}