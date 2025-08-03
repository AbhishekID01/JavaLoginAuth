import java.util.HashMap;

public class AuthService {
    private HashMap<String, String > userDB = new HashMap<>();

    public AuthService() {
        userDB.put("admin", "admin123");
        userDB.put("user","user123");
    }

    public boolean authenticate(String username, String password){
        return userDB.containsKey(username) && userDB.get(username).equals(password);
    }

    public boolean register(String username, String password) {
        if(userDB.containsKey(username)) return false;
        userDB.put(username, password);
        return true;
    }

    public void showUser() {
        System.out.println("All registered users: ");
        for (String user: userDB.keySet()) {
            System.out.println("- " +user);
        }
    }
}
