public class Main {
    public static void main(String[] args) {
        User user = new User("gemini_user", "my_secret_pass", 30, "xyz-token");
        
        JsonSerializer serializer = new JsonSerializer();
        
        try {
            String json = serializer.serialize(user);
            
            // Kết quả:
            // { "user_name": "gemini_user", "user_password": "my_secret_pass" }
            //
            // Chú ý: 
            // - 'age' bị bỏ qua vì không có annotation.
            // - 'sessionToken' bị bỏ qua vì serialize = false.
            System.out.println(json); 
            
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}