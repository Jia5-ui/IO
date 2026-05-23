package IO;

import java.io.*;

public class MyBuffered {
    public static void main(String[] args) throws Exception {
//        BufferedReader bfr = new BufferedReader(new FileReader("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\a.txt"));
//        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\b.txt",true));
//        String str;
//        while((str = bfr.readLine())!=null){
//            bw.write(str);
//            bw.newLine();
//            bw.write("123");
//        }
//        bw.close();
//        bfr.close();

        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\a.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("C:\\Users\\lzzd\\OneDrive\\Desktop\\陈-代码\\APP\\src\\IO\\b.txt", true));
//        int b;
//        while((b = bis.read())!=-1){
//            bos.write(b);
//        }
//        bos.write(6+'0');
        byte[] bs = new byte[1024];
        int len;
        while ((len = bis.read(bs)) != -1) {
            bos.write(bs, 0, len);
        }
        bos.close();
        bis.close();
    }
}
