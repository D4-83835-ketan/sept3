package com.manas;

import java.util.Scanner;

public class Demo1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input full name
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine().trim();

        // Split the name into words
        String[] parts = fullName.split("\\s+");

        // Initialize a StringBuilder for initials
        StringBuilder initials = new StringBuilder();

        // Get the first character of each word
        for (String part : parts) {
            if (!part.isEmpty()) {
                initials.append(Character.toLowerCase(part.charAt(0)));
            }
        }

        // Output the result
        System.out.println("Initials: " + initials.toString());

        scanner.close();
    }
}
