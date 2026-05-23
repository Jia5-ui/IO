package IO;

import java.io.*;
import java.util.*;

public class Bufferedtest1 {
    public static void main(String[] args) throws Exception {
//        把打乱的数据按序号排序
//        方法一：TreeMap
//        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\a.txt"));
//        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\b.txt",true));
//        TreeMap<String,String> tm = new TreeMap<>();
//        String str;
//        while((str = br.readLine())!=null){
//            System.out.println(str);
//            String key = str.split("\\.")[0];
//            String val = str.split("\\.")[1];
//            tm.put(key, val);
//        }
//        Set<Map .Entry<String, String>> entries = tm.entrySet();
//        for(Map.Entry<String, String> entry : entries){
//            bw.write(entry.getKey()+entry.getValue());
//            bw.newLine();
//        }
//        bw.close();
//        br.close();
//        方法二: ArrayList
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\a.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\b.txt",true));
        ArrayList<String> list = new ArrayList<>();
        String str ;
        while((str = br.readLine())!=null){
            list.add(str);
        }
        br.close();
        Collections.sort(list, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                Integer v1 = Integer.parseInt(o1.split("\\.")[0]);
                Integer v2 = Integer.parseInt(o2.split("\\.")[0]);
                return v1-v2;
            }
        });
        for (String str1: list){
            bw.write(str1);
            bw.newLine();
        }
        bw.close();
    }
}
