//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Strings string = new Strings();

    System.out.println("Trim");
    // Remove spaces from the beginning and end
    System.out.println(string.text.trim());

    System.out.println("Length");
    //Print the length of the String.
    System.out.println(string.text.length());

    System.out.println("upperCase");
    //Convert the String to uppercase.
    System.out.println(string.text.toUpperCase());

    System.out.println("lowerCase");
    //Convert the String to lowercase
    System.out.println(string.text.toLowerCase());

    System.out.println("Replace");
    //Replace "Java" with "Python".
    System.out.println(string.text.replace("Java" , "Python"));

    System.out.println("Contains");
    //Check whether the String contains "Programming".
    System.out.println(string.text.contains("Programming"));

    System.out.println("startWith");
    //Check whether the String starts with "Java".
    System.out.println(string.text.startsWith("Java"));

    System.out.println("endsWith");
    //Check whether the String ends with "!".
    System.out.println(string.text.endsWith("!"));

    System.out.println("Substring");
    //Extract "Programming" using substring().
    System.out.println(string.text.substring(6 , 17));

    System.out.println("indexOf");
    //Find the position of "is" using indexOf().
    System.out.println(string.text.indexOf("is"));
}
