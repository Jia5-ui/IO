package IO;

import java.io.*;
import java.nio.charset.Charset;

public class InOutStream {
    public static void main(String[] args) throws Exception {
//        用指定编码读写
        InputStream is = new FileInputStream("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\c.txt");
        InputStreamReader isr = new InputStreamReader(is, "GBK");
        int ch;
        while((ch = isr.read())!=-1){
            System.out.print((char)ch+" ");
        }
        isr.close();
//        FileReader fr = new FileReader("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\c.txt", Charset.forName("GBK"));
//        int ch;
//        while((ch = fr.read())!=-1){
//            System.out.print((char)ch+" ");
//        }
//        fr.close();

        OutputStream os = new FileOutputStream("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\c.txt",true);
        OutputStreamWriter osw = new OutputStreamWriter(os,"GBK");
        osw.write("你好");
        osw.close();

//        FileWriter fw = new FileWriter("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\c.txt",Charset.forName("GBK"));
//        fw.write("好");
//        fw.close();
    }
}
