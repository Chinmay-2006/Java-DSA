public class admin extends user { // extends give us all functionalities of user functions
    
    public admin(String username, String email){
        super(username, email); // super automatically call parent class which is user

    }

    public void manageProduct(){
        System.out.println("Admin is managinng products");

    }

    
    @Override
    public void showDashboard(){
        System.out.println("Admin user personalised dashboard");
    }

    public static void main(String[] args){
        admin au = new admin("riya98", "riya98@gmail.com");
        au.login();
        au.showDashboard();
    }
}
