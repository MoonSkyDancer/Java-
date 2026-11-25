import java.util.Scanner;

public class demo3 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("欢迎进入自助借阅系统!");
        Library library=new Library();
        System.out.println("系统功能如下:");
        System.out.println("1.陈列所有图书:");
        System.out.println("2.借阅图书:");
        System.out.println("3.归还图书:");
        System.out.println("4.退出图书:");
        while (true){
            System.out.println("请输入您的需求(只需输入功能的数字):");
            int option=scanner.nextInt();
            switch (option){
                case 1:
                    library.displayBooks();
                    break;
                case 2:
                    library.borrowBook();
                    break;
                case 3:
                    library.returnBook();
                    break;
                case 4:
                    System.out.println("退出图书捡阅系统...");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("输入选项无效,请再次确认!");
                    break;
            }
        }
    }
    //图书类
    static public class Book{
        private String title;
        private String author;
        private boolean borrowed;

        public Book() {
        }

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
            this.borrowed = false;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public void setBorrowed(boolean borrowed) {
            this.borrowed = borrowed;
        }

        public boolean isBorrowed(){
            return borrowed;
        }
    }
    //图书馆类
    static public class Library{
        Scanner scanner=new Scanner(System.in);
        private static Book[] books;
        static {
            books=new Book[10];
            for(int i=0;i<10;i++){
                Book book=new Book("图书" + (i+1),"作者" + (i+1));
                books[i]=book;
            }
        }
        //陈列
        public void displayBooks(){
            System.out.println("编号 图书名称 图书作者 状态");
            for (int i=0;i<10;i++){
                System.out.print((i+1)+"    ");
                System.out.print("<<"+books[i].getTitle()+">>");
                System.out.print(books[i].getAuthor()+"    ");
                String isBorrowed =books[i].isBorrowed() ? "已被借走":
                        "未被借走";
                System.out.print(isBorrowed);
                System.out.println();
            }
        }
        //借阅
        public void borrowBook(){
            System.out.print("请输入图书名称");
            String title=scanner.next();
            for (int i=0;i<10;i++){
                if (books[i].getTitle().equals(title)){
                    if (!books[i].isBorrowed()){
                        books[i].setBorrowed(true);
                        System.out.println("成功捡阅图书:<<"+title+">>");
                    }else{
                        System.out.println("图书:<<"+title+">>已被借走");
                    }
                    return;
                }
            }
            System.out.println("馆内没有图书<<"+title+">>");
        }
        //归还
        public void returnBook(){
            System.out.print("请输入图书名称");
            String title=scanner.next();
            for (int i=0;i<10;i++){
                if (books[i].getTitle().equals(title)){
                    if (books[i].isBorrowed()){
                        books[i].setBorrowed(false);
                        System.out.println("成功归还图书:<<"+title+">>");
                    }else{
                        System.out.println("您未借阅图书<<"+title+">>");
                    }
                    return;
                }
            }
            System.out.println("馆内没有图书<<"+title+">>");
        }
    }
}
