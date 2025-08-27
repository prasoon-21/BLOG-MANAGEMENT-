import model.blogPost;
import storage.blogServices;
import userManagement.user;
import userServices.userService;
import service.blogService;
import util.inputhelper;
import java.util.*;
public class Main{
    public static void main(String[] args) {
        user loggedInUser = null;
        blogServices storage = new blogServices();
        blogService blogManager = new blogService(storage);

        Scanner xy = new Scanner(System.in);

        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("******************j*************************************************************************************************************************************************************");
        System.out.println("                                                                                BLOG MANAGEMENT                                                                                ");
        System.out.println("*******************************************************************************************************************************************************************************");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------\n");
        userService userService = new userService();
        System.out.println("USER Panel : \n");
        while(true) {
            System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("1) Sign Up                          " + "2) Sign In                            " + "*) Admin                            ");
            System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println();
            System.out.println();
            String select;
            System.out.println("Select your account first : ");
            select = xy.nextLine();
            switch (select) {
                case "1": {
                    String uid = inputhelper.readLine("Enter your UiD ");
                    String password = inputhelper.readLine("Enter your password ");
                    String role = inputhelper.readLine("Enter your role (user/admin) ");
                    if (userService.registerUsers(uid, password, role)) {
                        System.out.println("User registered successfully!");
                    } else {
                        System.out.println("Username already exists.");
                    }
                    break;
                }
                case "2": {
                    String uid = inputhelper.readLine("Enter your UiD ");
                    String password = inputhelper.readLine("Enter your password ");
                    loggedInUser = userService.login(uid, password);
                    if (loggedInUser != null) {
                        System.out.println("Login successful " + loggedInUser.getUid());
                        blogMenu(loggedInUser, blogManager);
                    } else {
                        System.out.println("Invalid uid & password ");
                    }
                    break;
                }

                case "*": {
                    System.out.println("Admin Login ");
                    String uid = inputhelper.readLine("Admin UiD: ");
                    String password = inputhelper.readLine("Password: ");
                    loggedInUser = userService.login(uid, password);
                    if (loggedInUser != null && "admin".equals(loggedInUser.getRole())) {
                        adminMenu(blogManager, userService);
                    } else {
                        System.out.println("Invalid admin credentials!");
                    }
                    break;
                }
                default:
                    System.out.println("Wanna play football !! ");
            }
        }
    }

    public static  void  blogMenu(user user, blogService blogManager){
//        blogService service=new blogService(new blogServices());


        while(true) {

            System.out.println("Registered User Panel : ");
            System.out.println("1) Create Post "+"                     "+"2) Read All Post "+"                     "+"3) View Post "+"                    "+"4) Delete Post "+"                    "+" 5) Exit ");
            System.out.println();
            System.out.println();

            int choice = inputhelper.readInt("Enter your choice");
            System.out.println();
            switch (choice) {
                case 1: {
                    String title = inputhelper.readLine("Title");
                    String content = inputhelper.readLine("Content");
                    String author = inputhelper.readLine("Author");
                    blogManager.createPost(title, content, author);
                    break;
                }
                case 2:
                    blogManager.listPost();
                    break;
                case 3: {
                    List<String> postName = new blogServices().getAllPostNames();
                    if (postName.isEmpty()) {
                        System.out.println("No post to view !!!");
                        break;
                    }
                    blogManager.listPost();
                    int index = inputhelper.readInt("Enter the post number to view");
                    blogManager.viewPost(index-1);
                    break;
                }
                case 4: {
                    List<String> postName = new blogServices().getAllPostNames();
                    if (postName.isEmpty()) {
                        System.out.println("No post to view !!!");
                        break;
                    }
                    blogManager.listPost();
                    int index = inputhelper.readInt("Enter the post number to delete");
                    blogManager.deletePost(index-1);
                    break;
                }
                case 5:
                    System.out.println("Exiting the" + "BLOG MANAGEMENT SYSTEM" + " ");
                    break;
                default:
                    System.out.println("are you kidding ");
            }

        }
    }
    public static void  adminMenu(blogService blogManager, userService userService){

        while(true){
            System.out.println("ADMINISTRATOR Panel");
            System.out.println("1. View All Users");
            System.out.println("2. Delete User");
            System.out.println("3. View All Blog Posts");
            System.out.println("4. Delete Any Blog Post");
            System.out.println("5. Exit Admin Panel");
            int choice = inputhelper.readInt("Enter your choice");

            switch (choice) {
                case 1:
                    List<user> users = userService.getAllUsers();
                    if (users.isEmpty()) {
                        System.out.println("No users found!");
                        break;
                    }
                    System.out.println("\nREGISTERED USERS:");
                    System.out.println("---------------------------------------------------");
                    for (int i = 0; i < users.size(); i++) {
                        user u = users.get(i);
                        System.out.printf("",i + 1, u.getUid(), u.getRole());
                    }
                    break;

                case 2:
                    List<user> userList = userService.getAllUsers();
                    if (userList.isEmpty()) {
                        System.out.println("No users to delete!");
                        break;
                    }

                    // Display users
                    System.out.println("\nSELECT USER TO DELETE:");
                    for (int i = 0; i < userList.size(); i++) {
                        System.out.printf(" ", i + 1, userList.get(i).getUid());
                    }

                    int userIndex = inputhelper.readInt("Enter user number to delete") - 1;
                    if (userIndex < 0 || userIndex >= userList.size()) {
                        System.out.println("Invalid user number!");
                        break;
                    }

                    String deleteUid = userList.get(userIndex).getUid();
                    if (deleteUser(userService, deleteUid)) {
                        System.out.println("User '" + deleteUid + "' deleted successfully!");
                    } else {
                        System.out.println("Failed to delete user!");
                    }
                    break;

                case 3: // View all posts
                    blogManager.listPost();
                    break;

                case 4: // Delete any post
                    List<String> postNames = blogManager.getStorage().getAllPostNames();
                    if (postNames.isEmpty()) {
                        System.out.println("No posts available to delete!");
                        break;
                    }

                    System.out.println("\nSELECT POST TO DELETE:");
                    for (int i = 0; i < postNames.size(); i++) {
                        System.out.printf("%d) %s%n", i + 1, postNames.get(i));
                    }

                    int postIndex = inputhelper.readInt("Enter post number to delete") - 1;
                    if (postIndex < 0 || postIndex >= postNames.size()) {
                        System.out.println("Invalid post number!");
                        break;
                    }

                    blogManager.deletePost(postIndex);
                    break;

                case 5: // Exit
                    System.out.println("Returning to main menu...");
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Helper method to delete users
    private static boolean deleteUser(userService userService, String uid) {
        List<user> users = userService.getAllUsers();
        Iterator<user> iterator = users.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            user u = iterator.next();
            if (u.getUid().equals(uid)) {
                iterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            // Update storage
            try {
                userService.saveUsers(users);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }


}
