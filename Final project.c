#include <stdio.h>

// Function prototypes
void ManagersPay(int index);
void HourlyWorkers(int index);
void CommisonPay(int index);

// The arrays 
int employeeId[100];  // Array to store employee IDs
float hoursWorked[100]; // Array to store hours worked (only for Hourly Workers)
float grossPay[100];  // Array to store gross pay
float taxesPaid[100];  // Array to store taxes paid
float netPay[100];  // Array to store net pay
float totalPay[100]; // Array to store total pay for each employee

int i;
int choice; 
float totalPayAllEmployees = 0; // Variable to hold the total pay of all employees

int main() {
   // set the loop to take users input and loop how many time the input is used.  
    int n;
    printf("How many employees?: ");
    scanf("%d", &n);
    for (i = 0; i < n; i++) {
        printf("\nEmployee %d\n", i + 1); // Indicate which employee is being entered
        printf("Enter the employee type (1: Manager, 2: Hourly Worker, 3: Commission Worker): ");
        scanf("%d", &choice);

        switch(choice) { // the choices for the different workers
            case 1:
                ManagersPay(i);
                break;
            case 2:
                HourlyWorkers(i);
                break;
            case 3:
                CommisonPay(i);
                break;
            default:
                printf("Invalid choice\n");
        }
        
        // Add the gross pay to the total pay counter
        totalPayAllEmployees += grossPay[i];
        totalPay[i] = grossPay[i]; // Store individual total pay in the array
    }

    // Display the results for each employee
    printf("\nEmployee Summary:\n");
    for (i = 0; i < n; i++) {
        printf("Employee ID: %d, Gross Pay: %.2f, Taxes Paid: %.2f, Net Pay: %.2f, Total Pay: %.2f\n", 
               employeeId[i], grossPay[i], taxesPaid[i], netPay[i], totalPay[i]);
    }
    
    // Display total pay for all employees
    printf("\nTotal pay for all employees: %.2f\n", totalPayAllEmployees);
    
    return 0;
}

void ManagersPay(int index) {
    float Tax_Rate = 0.08625;
    float mSalary, Taxes, Netpay, Gross;
    
    printf("Enter Manager ID: ");
    scanf("%d", &employeeId[index]);
    printf("Input the Manager's annual salary: ");
    scanf("%f", &mSalary);
    
    Gross = mSalary / 12;
    Taxes = mSalary * Tax_Rate;
    Netpay = mSalary - Taxes;
    
    // Store values in arrays
    grossPay[index] = Gross;
    taxesPaid[index] = Taxes;
    netPay[index] = Netpay;
}

void HourlyWorkers(int index) {
    float Tax_Rate = 0.08625;
    float HourlyWage, HourlyWorked, Taxes, Gross, Netpay;
    
    // Inputs
    printf("Enter Worker ID: ");
    scanf("%d", &employeeId[index]);
    printf("Enter Hourly Wage: ");
    scanf("%f", &HourlyWage);
    printf("Enter hours worked: ");
    scanf("%f", &HourlyWorked);
    
    // Store hours worked in the array
    hoursWorked[index] = HourlyWorked;

    // If worked hours > 40, apply overtime
    if (HourlyWorked > 40) {
        Gross = (40 * HourlyWage) + ((HourlyWorked - 40) * 1.5 * HourlyWage);
    } else {
        Gross = HourlyWage * HourlyWorked;
    }
    
    Taxes = Gross * Tax_Rate;
    Netpay = Gross - Taxes;
    
    // Store values in arrays
    grossPay[index] = Gross;
    taxesPaid[index] = Taxes;
    netPay[index] = Netpay;
}

void CommisonPay(int index) { // calculate the commission worker's pay
    float Tax_Rate = 0.08625;
    float Taxes, Gross, Netpay, Weeklysale;
    
    // Inputs
    printf("Enter Commission Worker ID: ");
    scanf("%d", &employeeId[index]);
    printf("Enter Weekly Sales: ");
    scanf("%f", &Weeklysale);
    
    // Calculate Gross pay for commission worker
    Gross = 335 + Weeklysale * 0.0825;
    
    // Calculate Taxes and Netpay
    Taxes = Gross * Tax_Rate;
    Netpay = Gross - Taxes;
    
    // Store values in arrays
    grossPay[index] = Gross;
    taxesPaid[index] = Taxes;
    netPay[index] = Netpay;
}