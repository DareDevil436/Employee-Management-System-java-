import java.util.*;
class EMS
{
	static class employee{
		String name;
		long code;
		String designation;
		int exp;
		int age;
	}

static int num;
static int max = 20;

static employee emp[] = new employee[max];
static employee temp[] = new employee[max];
static employee sort[] = new employee[max];
static employee sort1[] = new employee[max];
static Scanner sc = new Scanner(System.in);
// Initialize employee arrays so emp[i] is not null when accessed
static {
	for (int i = 0; i < max; i++) {
		emp[i] = new employee();
		temp[i] = new employee();
		sort[i] = new employee();
		sort1[i] = new employee();
	}
}
static void build()
{
	System.out.println("Create a table \n");
	System.out.println("Maximum entries are "+max);

	System.out.println("Enter number of Entries required ");

	num=sc.nextInt();
	// consume newline left after nextInt so nextLine reads the name correctly
	sc.nextLine();

if(num>20)
{
	System.out.println("Maximum number of entries are 20.");
num=20;
}
System.out.println("Enter the following details :");
 for(int i=0; i<num; i++)
 {
	System.out.print("Name ");
	// read full line to allow spaces in name
	emp[i].name = sc.nextLine();
	System.out.print("Employee code ");
	emp[i].code = sc.nextLong();
	// consume newline after numeric input before reading nextLine
	sc.nextLine();
	System.out.print("Designation ");
	// read full line to allow spaces in designation
	emp[i].designation = sc.nextLine();
	System.out.print("Experience ");
	emp[i].exp = sc.nextInt();
	// consume newline
	sc.nextLine();
	System.out.print("Age ");
	emp[i].age = sc.nextInt();
	// consume newline
	sc.nextLine();
 }
showMenu();
}

static void insert()
{
	if(num<max)
	{
		int i = num;
		num++;
		System.out.println("Enter the information of the employee : ");
		System.out.print("Name ");
		emp[i].name = sc.nextLine();
		System.out.print("Employee code ");
		emp[i].code = sc.nextLong();
		System.out.print("Designation ");
		sc.nextLine();
		emp[i].designation = sc.nextLine();
		System.out.print("Experience ");
		emp[i].exp = sc.nextInt();
		System.out.print("Age ");
		emp[i].age = sc.nextInt();
		sc.nextLine();
	}
	else
	{
		System.out.println("Employee table full.");
	}
showMenu();
}

static void delete()
{
	System.out.print("Enter Employee ID to Delete Record.");
	long code = sc.nextLong();
	for(int i=0; i<num; i++)
	{
		if(emp[i].code==code)
		{
			deleteIndex(i);
			num--;
			break;
		}
	}
showMenu();
}
static void search()
{
	System.out.print("Enter the Employee ID to search record : ");
	long code = sc.nextLong();
	for(int i=0; i<num; i++)
	{
		if(emp[i].code==code)
		{
			System.out.print("Name "+emp[i].name);
			System.out.print("Employee code "+emp[i].code);
			System.out.print("Designation "+emp[i].designation);
			System.out.print("Experience "+emp[i].exp);
			System.out.print("Age "+emp[i].age);
			break;
		}
	}
showMenu();
}

// Remove the employee at index idx by shifting subsequent entries left
static void deleteIndex(int idx)
{
	if (idx < 0 || idx >= num) return;
	for (int j = idx; j < num - 1; j++) {
		emp[j] = emp[j+1];
	}
	// clear last slot
	emp[num-1] = new employee();
}
static void showMenu()
{
	System.out.println("|--------------------------"+"Devil's Employee "+" Management System"+"----------------------\n");
	System.out.println("Available options \n");
	System.out.println("1. Build new table \n");
	System.out.println("2. Insert new entries \n");
	System.out.println("3. Search records \n");
	System.out.println("4. Delete records \n");
	System.out.println("5. Exit \n");

	int option = sc.nextInt();
	// consume newline left after reading menu option
	sc.nextLine();

	if(option ==1)
	{
		build();
	}
	else if(option == 2)
	{
		insert();
	}
	else if(option==3)
	{
		search();
	}
	else if(option==4)
	{
		delete();
	}
	else if(option==5)
	{
		return;
	}
	else
	{
		System.out.println("Choose option between 1-5 ");
		showMenu();
	}
}
public static void main(String [] args)
{
	showMenu();
}
}
	