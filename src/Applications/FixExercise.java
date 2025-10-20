package Applications;

import Entities.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class FixExercise {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String path = "C:\\iego\\in.csv";

        System.out.print("Enter salary: ");
        double value = sc.nextDouble();

        try(BufferedReader br = new BufferedReader(new FileReader(path))){
            List<Employee> employees = new ArrayList<>();

            String line = br.readLine();

            while(line != null){
                String[] fields = line.split(",");
                employees.add(new Employee(fields[1], fields[0], Double.parseDouble(fields[2])));
                line = br.readLine();
            }


            List<String> emails = employees.stream()
                    .filter(e -> e.getSalary() > value)
                    .map(Employee::getEmail)
                    .filter(Objects::nonNull)
                    .sorted()
                    .collect(Collectors.toList());

            System.out.println("Email of people whose salary is more than " + String.format("%.2f", value) + ": ");
            System.out.println(String.join(", \n", emails));

            double sum = employees.stream()
                    .filter(e -> e.getName().toUpperCase().charAt(0) == 'M')
                    .map(Employee::getSalary)
                    .reduce(0.0, Double::sum);

            System.out.println("\nSum of salary of people whose name starts with 'M': " + String.format("%.2f", sum));

        } catch (IOException e) {
            System.out.print("Error: " + e.getMessage());
        }

        sc.close();
    }
}

