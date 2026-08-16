import java.util.Scanner;
import java.sql.*;

public class prepared {
    public static void main(String[] args) throws ClassNotFoundException {
        String url ="jdbc:mysql://127.0.0.1:3306/mydatabase";
        String username= "root";
        String password="root@123";
        String query="INSERT INTO employees (id, name, job_title, salary) values(?,?,?,?)";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver load succesfully");

        }catch(ClassNotFoundException e){
                System.out.println(e.getMessage());
        }
        try{
            Connection con= DriverManager.getConnection(url, username, password);
            System.out.println("connection established succesfully");
            Scanner scanner =new Scanner(System.in);
            int id = scanner.nextInt();
            scanner.nextLine();
            String name= scanner.nextLine();
            String job_title= scanner.nextLine();
            Double salary= scanner.nextDouble();
            

            PreparedStatement preparedStatement= con.prepareStatement(query);
            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, job_title);
            preparedStatement.setDouble(4, salary);
            
            int rowsaffected=preparedStatement.executeUpdate();
            if(rowsaffected>0){
                System.out.println("data inset Succesfully");
            }
            else{
                System.out.println("data insetion failed");
            }
           
            preparedStatement.close();
            con.close();
            System.out.println();
            System.out.println("connection close succesfully");

        }catch(SQLException e) {
            System.out.println(e.getMessage());

        }
        
    }
}
