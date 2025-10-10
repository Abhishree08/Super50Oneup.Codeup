
public class StringNumOperation {

    public static int countNum(String inputString) {
        int count = 0;
        for (int i = 0; i < inputString.length(); i++) {
            for (int j = i + 1; j <= inputString.length(); j++) {
                String subString = inputString.substring(i, j);

                if (subString.length() > 1 && isPalindrome(subString)) {
                    System.out.println(subString);
                    count++;
                }

            }
        }
        return count;
    }

    public static boolean isPalindrome(String input) {
        int l = 0, r = input.length() - 1;
        while (l < r) {
            if (input.charAt(l) != input.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    public static int fibonacci(int number){
        if(number<2){
return number;
        }
        return fibonacci(number-1)+fibonacci(number-2);
    }
public static String conversionSnakeToCamel(String SnakeCaseString){
    String[] words = SnakeCaseString.split("_");
String camelCaseString =words[0];
for (int i = 0; i < words.length; i++) {
  camelCaseString+=Character.toUpperCase(words[i].charAt(0))+words[i].substring(1);
}
return camelCaseString ;

}
public static int countConsonants(String str){
    return helper(str.toLowerCase(),0);
}
public static int helper(String up,int count){
    if(up.isEmpty()){
        return count;
    }
    char ch=up.charAt(0);

        if(ch >= 'a' && ch <= 'z'){
            
            if(!(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')){
                return helper(up.substring(1), count + 1);
            }
        }

        return helper(up.substring(1), count);
    }

    public static int binaryToDecimal(String binary){
        return helpers(binary, 0);
    }
    public static int helpers(String binary,int index){
        if(index==binary.length()){
            return 0;
        }
       char ch = binary.charAt(index);
        int bit = ch - '0';

        return bit * (int)Math.pow(2, binary.length()-1-index)+helpers(binary, index+1);

    }

    public static String expandString(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i += 2) {
            char ch = s.charAt(i);
            int count = s.charAt(i + 1) - '0';
            for (int j = 0; j < count; j++) {
                result += ch; // appending directly without StringBuilder
            }
        }
        return result;
    }

    public static String compress(String s) {
        String result = "";
        int count = 1;
        
        for (int i = 0; i < s.length(); i++) {
            if (i + 1 < s.length() && s.charAt(i) == s.charAt(i + 1)) {
                count++;
            } else {
                result += s.charAt(i);
                result += count;
                count = 1;
            }
        }
        return result;
    }
public static String checkPrime(int num) {
    if (num <= 1) {
        return "The given number is NOT prime";
    }
    for (int i = 2; i <= Math.sqrt(num); i++) {
        if (num % i == 0) {
            return "The given number is NOT prime";
        }
    }
    return "The given number is PRIME";
}
public static String numberToWords(int num) {
    if (num == 0) return "zero";

    String[] belowTwenty = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
                            "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", 
                            "seventeen", "eighteen", "nineteen"};
    String[] tens = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};

    String result = "";

    if (num >= 100) {
        result += belowTwenty[num / 100] + " hundred";
        num %= 100;
        if (num != 0) result += " ";
    }

    if (num >= 20) {
        result += tens[num / 10];
        num %= 10;
        if (num != 0) result += " " + belowTwenty[num];
    } else if (num > 0) {
        result += belowTwenty[num];
    }

    return result;
}

public static int lengthOfLongestSubstring(String s) {
    int maxLen = 0;
    String current = "";

    for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);

        // If the character already exists, remove from start to that character
        int index = current.indexOf(ch);
        if (index != -1) {
            current = current.substring(index + 1);
        }

        current += ch;
        maxLen = Math.max(maxLen, current.length());
    }

    return maxLen;
}




    public static void main(String[] args) {
        System.out.println(countNum("ababa"));
         System.out.println(fibonacci(6));
         System.out.println(conversionSnakeToCamel("hello_world_java"));
         System.out.println(countConsonants("hello world"));
         System.out.println("Decimal: " + binaryToDecimal("1011")); 
    }

   
}
