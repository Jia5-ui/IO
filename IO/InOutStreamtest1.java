package IO;

import java.io.*;

public class InOutStreamtest1 {
    public static void main(String[] args) throws Exception {
//        将本地gbk转为utf-8
        FileInputStream fis = new FileInputStream("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\d.txt");
        InputStreamReader isr = new InputStreamReader(fis,"gbk");
        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\d.txt"),"utf-8");
        char[] ch = new char[5];
        int len;
        while((len = isr.read(ch))!=-1){
            osw.write(ch,0,len);
        }
        osw.close();
        isr.close();
    }
}
