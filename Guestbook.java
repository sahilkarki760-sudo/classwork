import java.io.File;
class GuestBook {
    static void main(String[] args) {
        File file = new File("guestbook.txt");
        try{
            boolean value = file.createNewFile();
            if (value){
                System.out.println("guest file is created");
            }
            else {
                System.out.println("guest file already exists");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
