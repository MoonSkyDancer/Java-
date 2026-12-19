import java.io.File;
import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.sql.SQLOutput;

public class demo17 {
    public static void main(String[] args) {
        File dir=new File("test/a/b");
        if(!dir.exists()){
            System.out.println("创建目录" + dir + " " + dir.mkdirs());
        }

        File file = new File(dir,"hello.txt");
        try {
            if(!file.exists()){
                System.out.println("创建文件" + file + " " + file.createNewFile());
            }
        }catch (IOException e){
            e.printStackTrace();
        }

        System.out.println("目录是否存在" + dir.exists() + "是否目录" + dir.isDirectory());
        System.out.println("文件是否存在" + file.exists() + "是否文件" + file.isFile());

        File root = new File("test");
        System.out.println(root.getName() + "/");
        printTree(root,"");

        System.out.println("删除文件" + file.delete());
        System.out.println("删除目录 a/b" + dir.delete());
        System.out.println("删除目录 a:" + new File("test/a").delete());
        System.out.println("删除目录 test" + root.delete());
    }

    public static void printTree(File dir,String prefix){
        File[] files=dir.listFiles();
        if (files==null || files.length==0){
            return;
        }

        for (int i=0;i<files.length;i++){
            boolean last = (i== files.length-1);
            System.out.println(prefix + (last ? "└──" : "├── ") + files[i].getName());
            if (files[i].isDirectory()){
                printTree(files[i],prefix + (last ? " " : "| "));
            }
        }
    }
}
