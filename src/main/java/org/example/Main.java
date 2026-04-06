
package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        public class UC6 {
            public static void main(String[] args) {
                if (args.length == 0) {
                    System.out.println("Hello, World!");
                }
                else {
                    String result = "Hello, ";
                    for (String name : args) {
                        result += name + ", ";
                    }
                    result = result.substring(0, result.length() - 2);
                    result += "!";
                    System.out.println(result);
                }
            }
        }