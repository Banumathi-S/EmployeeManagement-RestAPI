package model;
public class Employee {
    private Integer id;
    private String name;
    private String department;
    private String designation;
    private Double salary;
    private String salaryBand; // Backend will generate this [cite: 25]

    // Setters
    public void setSalary(Double salary) {
        this.salary = salary;
        
        // AUTOMATIC CALCULATION LOGIC [cite: 22, 23, 24]
        if (salary == null) {
            this.salaryBand = null;
        } else if (salary < 30000) {
            this.salaryBand = "LOW"; // Salary < 30,000 
        } else if (salary >= 30000 && salary <= 70000) {
            this.salaryBand = "MEDIUM"; // 30,000 to 70,000 [cite: 24]
        } else {
            this.salaryBand = "HIGH"; // Salary > 70,000 [cite: 24]
        }
    }

    // Other Getters and Setters...
    public Double getSalary() { return salary; }
    public String getSalaryBand() { return salaryBand; }
    public Integer getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
}