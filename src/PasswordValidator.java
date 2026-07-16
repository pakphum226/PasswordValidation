// ดูโจทย์ spec และวิธีทำใน README.md
public class PasswordValidator {

    static final int MIN_LEN = 8;
    static final int MAX_LEN = 20;

    static boolean validate(String pw) {
        // TODO: implement ตาม spec ใน README.md (R1-R6)
        if(pw == null) throw new IllegalArgumentException();
        
        if(pw.length() < MIN_LEN || pw.length() > MAX_LEN)return false ;
        
        
       
        boolean hasUpper = false ;
        boolean hasLower = false ;
        boolean hasDigit = false ;
        boolean hasspace = false ;
        

        for(int i = 0 ; i < pw.length(); i++){
            if(Character.isUpperCase(pw.charAt(i))) hasUpper  = true ;
            if(Character.isLowerCase(pw.charAt(i))) hasLower  = true ;
            if(Character.isDigit(pw.charAt(i))) hasDigit = true ;
            if(pw.charAt(i)== ' ') hasspace = true ;
            
        }
        return hasUpper && hasLower && hasDigit && !hasspace ;
        
        
        
    }
}

















