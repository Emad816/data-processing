package com.pluralsight.streams;

import com.pluralsight.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Program {
    public static void main(String[] args) {

        // List of 10 people
        List<Person> people = new ArrayList<>();
        people.add(new Person("Ahmed", "Ali", 30));
        people.add(new Person("Sara", "Khan", 17));
        people.add(new Person("Omar", "Hassan", 25));
        people.add(new Person("Anna", "Smith", 15));
        people.add(new Person("Lina", "Brown", 42));
        people.add(new Person("James", "Smith", 38));
        people.add(new Person("Maria", "Garcia", 29));
        people.add(new Person("David", "Brown", 51));
        people.add(new Person("Fatima", "Noor", 22));
        people.add(new Person("Daniel", "Lee", 19));

        // Prompt the user to search by first or last name
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a first or last name to search: ");
        String search = input.nextLine().trim();

        // Adding people whose name was a match to matches list
        List<Person> matches = people.stream()
                .filter(p -> p.getFirstName().equalsIgnoreCase(search) ||
                        p.getLastName().equalsIgnoreCase(search))
                        .collect(Collectors.toList());

        // Display the names of the people in the matches list
        System.out.println("\nMatches:");
        if (matches.isEmpty()) {
            System.out.println("No one found with the name " + search);
        } else {
            for (Person match : matches) {
                System.out.println(match.getFirstName() + " " + match.getLastName());
            }
        }

        // Calculate the average, oldest, and youngest age
        int totalAge = 0;
        int oldestPersonAge = people.get(0).getAge();
        int youngestPersonAge = people.get(0).getAge();

        for (Person person : people) {

            // Sum people age and store in total age
            totalAge += person.getAge();

            if (person.getAge() > oldestPersonAge) {
                oldestPersonAge = person.getAge();
            }

            if (person.getAge() < youngestPersonAge) {
                youngestPersonAge = person.getAge();
            }
        }
        double averageAge = (double) totalAge / people.size();

        // Display the results
        System.out.println("===Age statistics===");
        System.out.printf("Average age: %.1f\n", averageAge);
        System.out.println("Oldest age: " + oldestPersonAge);
        System.out.println("Youngest age: " + youngestPersonAge);
    }
}
