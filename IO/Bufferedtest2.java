package IO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;


public class Bufferedtest2 {
    public static void main(String[] args) throws Exception {
//        实现验证程序，3次
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\c.txt"));
        String  str = br.readLine();
        int count = Integer.parseInt(str.split("\\&")[2]);
        count++;
        if(count <= 3){
            System.out.println("第"+count+"次用");
        }else{
            System.out.println("会员");
        }
        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\c.txt"));
        bw.write(str.split("\\&")[0]+"&"+str.split("\\&")[1]+"&"+count);
        bw.close();
        br.close();
    }
}
