public class StringAnalyzer {

    private String str;

    public String getStr() {
        return str;
    }

    public void setStr(String str) {
        this.str = str;
    }

    public String reverseString(String str){
        StringBuilder sb=new StringBuilder(str);
       return sb.reverse().toString();
    }

    public void stringComparsion(){
        String str1="HDFC";
        String str2="hdfc";

        System.out.println("String Comparison: "+str1+" equals "+str2+" -> "+str1.equals(str2));
        System.out.println("String Comparison: "+str1+" compareTo "+str1+" ->"+str1.compareTo(str1));
        System.out.println();

        System.out.println("Some methods in String:");
        String str = "HDFC Life";
        System.out.println("charAt(5) of HDFC Life: " + str.charAt(5)); // L
        System.out.println("substring(5, 9) of HDFC Life: " + str.substring(5, 9)); // Life
        System.out.println("indexOf(\"Life\") in HDFC Life: " + str.indexOf("Life")); // 5
        System.out.println("HDFC Life.equals(\"HDFC Life\"): " + str.equals("HDFC Life")); // true
        System.out.println("HDFC Life.compareTo(\"HDFC Bank\"): " + str.compareTo("HDFC Bank")); // > 0 (positive)
        System.out.println();

    }
}
