package lab4programs;

import java.util.*;

class EmployeeDetails {
    int id;
    String name;
    String insuranceScheme;

    EmployeeDetails(int id, String name, String insuranceScheme) {
        this.id = id;
        this.name = name;
        this.insuranceScheme = insuranceScheme;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Scheme: " + insuranceScheme;
    }
}

public class EmployeeHashMap {
    public static void main(String[] args) {
        HashMap<Integer, EmployeeDetails> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Insurance Scheme: ");
            String scheme = sc.nextLine();

            map.put(id, new EmployeeDetails(id, name, scheme));
        }

        
        System.out.print("Enter scheme to search: ");
        String searchScheme = sc.nextLine();
        System.out.println("Employees with scheme '" + searchScheme + "':");
        for (EmployeeDetails emp : map.values()) {
            if (emp.insuranceScheme.equalsIgnoreCase(searchScheme)) {
                System.out.println(emp);
            }
        }

        
        System.out.print("Enter ID to delete: ");
        int deleteId = sc.nextInt();
        map.remove(deleteId);

        System.out.println("Remaining Employees: " + map.values());
        sc.close();
    }
}
