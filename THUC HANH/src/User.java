public class User {
    private String username, password;
    private int count;
    public void setUsername(String s){
        this.username = s;
    }
    public void setPassword(String s){
        this.password = s;
    }

    public String getPassword() {
        return password;
    }
    public String getUsername(){
        return username;
    }
    public int getCount(){
        return count;
    }
}
