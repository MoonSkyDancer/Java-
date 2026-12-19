import java.io.*;

public class demo19 {
    public static void main(String[] args) throws IOException {
        String src="a.jpg";

        long t1=System.currentTimeMillis();
        try (FileInputStream in=new FileInputStream(src);
        FileOutputStream out=new FileOutputStream("copy1.jpg");)
        {
             int b;
             while ((b=in.read())!=-1){
                 out.write(b);
             }
        }
        long t2=System.currentTimeMillis();
        System.out.println("耗时" + (t2-t1));


        long t3=System.currentTimeMillis();
        try (FileInputStream in=new FileInputStream(src);
             FileOutputStream out=new FileOutputStream("copy2.jpg");)
        {
            byte[] buf=new byte[1024];
            int len;
            while((len = in.read())!=-1){
                out.write(buf,0,len);
            }
        }
        long t4=System.currentTimeMillis();
        System.out.println("耗时" + (t4-t3));


        long t5=System.currentTimeMillis();
        try (BufferedInputStream in=new BufferedInputStream(new FileInputStream(src));
             BufferedOutputStream out=new BufferedOutputStream(new FileOutputStream("copy3.jpg")))
        {
            int b;
            while ((b = in.read()) != -1) {
                out.write(b);
            }
        }
        long t6=System.currentTimeMillis();
        System.out.println("耗时" + (t6-t5));
    }
}
