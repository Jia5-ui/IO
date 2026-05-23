package IO;

import java.io.*;

public class InOutStreamtest2 {
    public static void main(String[] args) throws Exception {
//        用字节流读取数据，每次一行且无乱码
        FileInputStream fis = new FileInputStream("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\c.txt");
        InputStreamReader isr = new InputStreamReader(fis);
        BufferedReader br = new BufferedReader(isr);
        String str ;
        while((str = br.readLine())!=null){
            System.out.println(str);
        }
        br.close();
    }
}
