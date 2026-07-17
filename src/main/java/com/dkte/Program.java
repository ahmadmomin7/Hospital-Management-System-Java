package com.dkte;
import java.sql.Date;
import java.sql.Time;
import java.util.List;
import java.util.Scanner;
public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int choice=0;
		
		do{
			
			System.out.println();
			System.out.println("----Hospital Management System----");
			System.out.println("1.Add Departments ");
			System.out.println("2.Display Departments ");
			System.out.println("3.Search Departments ");
			System.out.println("4.Update Departments ");
			System.out.println("5.Delete Departments ");
			System.out.println();
			System.out.println("6.Add Doctor ");
			System.out.println("7.Display Doctor");
			System.out.println("8.Search Doctor");
			System.out.println("9.Search by Specialization");
			System.out.println("10.Update Doctor");
			System.out.println("11.Update Doctor Fee");
			System.out.println("12.Delete Doctor");
			System.out.println();
			System.out.println("13.Add Patient");
			System.out.println("14.Display Patient");
			System.out.println("15.Search Patient");
			System.out.println("16.Update Patient");
			System.out.println("17.Delete Patient");
			System.out.println();
			System.out.println("18.Book Appointment");
			System.out.println("19.Display Appointments");
			System.out.println("20.Search Appointment");
			System.out.println("21.Update Appointment");
			System.out.println("22.Cancel Appointment");
			System.out.println("0.EXIT");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			
			switch(choice)
			{
			case 1:
			
			    try (DepartmentDao dao = new DepartmentDaoImpl()) 
			    {

			        

			        System.out.print("Enter Department Id : ");
			        int id =sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter Department Name : ");
			        String name=sc.nextLine();
			        Department d= new Department(id,name);
			        int cnt = dao.addDepartment(d);

			        if(cnt > 0 )
			        {
			        	System.out.println("Department Added Successfully.");
			        }
			        else
			        {
			        	System.out.println("Department Not Added.");
			        }    

			    } 
			    catch (Exception e) 
			    {
			        e.printStackTrace();
			    }
			    break;
				
			case 2:
			    try (DepartmentDao dao = new DepartmentDaoImpl()) {

			        List<Department> list = dao.forAll();

			        for (Department d : list)
			            System.out.println(d);

			    } 
			    catch (Exception e) 
			    {
			        e.printStackTrace();
			    }
			    break;
			case 3:
			    try (DepartmentDao dao = new DepartmentDaoImpl()) {

			        System.out.print("Enter Department Id : ");
			        int id = sc.nextInt();

			        Department d = dao.getDepartById(id);

			        if (d != null)
			            System.out.println(d);
			        else
			            System.out.println("Department Not Found.");

			    }
			    catch (Exception e) 
			    {
			        e.printStackTrace();
			    }
			    break;
			
			case 4:
			    try (DepartmentDao dao = new DepartmentDaoImpl()) {



			        System.out.print("Enter Department Id : ");
			        int id = sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter New Department Name : ");
			        String name=sc.nextLine();
			        Department d = new Department(id,name);
			        int cnt = dao.updateDepartment(d);

			        System.out.println(cnt > 0 ?
			                "Department Updated." :
			                "Department Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 5:
			    try (DepartmentDao dao = new DepartmentDaoImpl()) {

			        System.out.print("Enter Department Id : ");
			        int id = sc.nextInt();

			        int cnt = dao.deleteById(id);

			        if(cnt > 0 )
			        {
			        	System.out.println("Department Deleted Successfully.");
			        }
			        else
			        {
			        	System.out.println("Department Not Deleted.");
			        }    

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 6:
			    try (DoctorDao dao = new DoctorDaoImpl()) {

			        

			        System.out.print("Enter Doctor Id : ");
			        int doctorId = sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter Doctor Name : ");
			        String doctorName = sc.nextLine();

			        System.out.print("Enter Specialization : ");
			        String specialization = sc.nextLine();

			        System.out.print("Enter Experience : ");
			        int experience= sc.nextInt();

			        System.out.print("Enter Consultant Fee : ");
			        double consultantFee=sc.nextDouble();

			        System.out.print("Enter Department Id : ");
			        int departmentId = sc.nextInt();

			        Doctor d = new Doctor(doctorId,doctorName,specialization,experience,consultantFee,departmentId);
			        int count = dao.addDoctor(d);

			        if (count > 0)
			            System.out.println("Doctor Added Successfully.");
			        else
			            System.out.println("Doctor Not Added.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 7:
			    try (DoctorDao dao = new DoctorDaoImpl()) {

			        List<Doctor> list = dao.forAll();

			        for (Doctor d : list)
			            System.out.println(d);

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 8:
			    try (DoctorDao dao = new DoctorDaoImpl()) {

			        System.out.print("Enter Doctor Id : ");
			        int id = sc.nextInt();

			        Doctor d = dao.findDocById(id);

			        if (d != null)
			            System.out.println(d);
			        else
			            System.out.println("Doctor Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 9:
			    try (DoctorDao dao = new DoctorDaoImpl()) {

			        sc.nextLine();

			        System.out.print("Enter Specialization : ");
			        String spec = sc.nextLine();

			        List<Doctor> list = dao.findBySpec(spec);

			        if (list.isEmpty())
			            System.out.println("No Doctors Found.");
			        else
			            for (Doctor d : list)
			                System.out.println(d);

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 10:
			    try (DoctorDao dao = new DoctorDaoImpl()) {

			       

			        System.out.print("Enter Doctor Id : ");
			        int doctorId=sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter Doctor Name : ");
			        String doctorName = sc.nextLine();

			        System.out.print("Enter Specialization : ");
			        String specialization = sc.nextLine();

			        System.out.print("Enter Experience : ");
			        int experience = sc.nextInt();

			        System.out.print("Enter Consultant Fee : ");
			        double consultantFee = sc.nextDouble();

			        System.out.print("Enter Department Id : ");
			        int departmentId = sc.nextInt();
			        Doctor d = new Doctor(doctorId,doctorName,specialization,experience,consultantFee,departmentId);
			        int count = dao.updateDoc(d);

			        if (count > 0)
			            System.out.println("Doctor Updated Successfully.");
			        else
			            System.out.println("Doctor Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 11:
			    try (DoctorDao dao = new DoctorDaoImpl()) {

			        System.out.print("Enter Doctor Id : ");
			        int id = sc.nextInt();

			        System.out.print("Enter New Consultant Fee : ");
			        double fee = sc.nextDouble();

			        int count = dao.updateDocFee(id, fee);

			        if (count > 0)
			            System.out.println("Consultant Fee Updated.");
			        else
			            System.out.println("Doctor Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			    
			    
			case 12:
			    try (DoctorDao dao = new DoctorDaoImpl()) {

			        System.out.print("Enter Doctor Id : ");
			        int id = sc.nextInt();

			        int count = dao.deleteById(id);

			        if (count > 0)
			            System.out.println("Doctor Deleted Successfully.");
			        else
			            System.out.println("Doctor Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			
			case 13:
			    try (PatientDao dao = new PatientDaoImpl()) {

			       

			        System.out.print("Enter Patient Id : ");
			        int patientId= sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter Patient Name : ");
			        String patientName=sc.nextLine();

			        System.out.print("Enter Age : ");
			        int age = sc.nextInt();
			        
			        sc.nextLine();
			        System.out.println("Enter Gender :");
			        String gender=sc.next();

			        System.out.print("Enter Mobile Number : ");
			        long mobile =sc.nextLong();

			        sc.nextLine();

			        System.out.print("Enter Address : ");
			        String address = sc.nextLine();

			        Patient p = new Patient(patientId,patientName,age,gender,mobile,address);
			        int count = dao.addPatient(p);

			        if (count > 0)
			            System.out.println("Patient Added Successfully.");
			        else
			            System.out.println("Patient Not Added.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			    
			case 14:
			    try (PatientDao dao = new PatientDaoImpl()) {

			        List<Patient> list = dao.forAll();

			        for (Patient p : list)
			            System.out.println(p);

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 15:
			    try (PatientDao dao = new PatientDaoImpl()) {

			        System.out.print("Enter Patient Id : ");
			        int id = sc.nextInt();

			        Patient p = dao.getPatById(id);

			        if (p != null)
			            System.out.println(p);
			        else
			            System.out.println("Patient Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			    
			case 16:
			    try (PatientDao dao = new PatientDaoImpl()) {

			        

			        System.out.print("Enter Patient Id : ");
			        int patientId = sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter Patient Name : ");
			        String patientName = sc.nextLine();

			        System.out.print("Enter Age : ");
			        int age = sc.nextInt();
			        sc.nextLine();
			        System.out.println("Enter Gender :");
			        String gender = sc.next();
			        

			        System.out.print("Enter Mobile Number : ");
			        long mobile = sc.nextLong();

			        sc.nextLine();

			        System.out.print("Enter Address : ");
			        String address = sc.nextLine();

			        Patient p = new Patient(patientId,patientName,age,gender,mobile,address);
			        int count = dao.updatePatient(p);

			        if (count > 0)
			            System.out.println("Patient Updated Successfully.");
			        else
			            System.out.println("Patient Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			    
			case 17:
			    try (PatientDao dao = new PatientDaoImpl()) {

			        System.out.print("Enter Patient Id : ");
			        int id = sc.nextInt();

			        int count = dao.deleteById(id);

			        if (count > 0)
			            System.out.println("Patient Deleted Successfully.");
			        else
			            System.out.println("Patient Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			    
			case 18:
			    try (AppointmentDao dao = new AppointmentDaoImpl()) {

			        

			        System.out.print("Enter Appointment Id : ");
			        int appointment = sc.nextInt();

			        System.out.print("Enter Doctor Id : ");
			        int doctorId = sc.nextInt();

			        System.out.print("Enter Patient Id : ");
			        int patientId = sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter Appointment Date (yyyy-mm-dd) : ");
			        String date = sc.next();

			        System.out.print("Enter Appointment Time (hh:mm:ss) : ");
			        String time = sc.next();
			        sc.nextLine();
			        System.out.print("Enter Status : ");
			         String status = sc.next();
			        
			        Appointment a = new Appointment(appointment,doctorId,patientId,Date.valueOf(date),Time.valueOf(time),status);
			        int count = dao.bookAppointment(a);

			        if (count > 0)
			            System.out.println("Appointment Booked Successfully.");
			        else
			            System.out.println("Appointment Booking Failed.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			    
			case 19:
			    try (AppointmentDao dao = new AppointmentDaoImpl()) {

			        List<Appointment> list = dao.forAll();

			        for (Appointment a : list)
			            System.out.println(a);

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 20:
			    try (AppointmentDao dao = new AppointmentDaoImpl()) {

			        System.out.print("Enter Appointment Id : ");
			        int id = sc.nextInt();

			        Appointment a = dao.findById(id);

			        if (a != null)
			            System.out.println(a);
			        else
			            System.out.println("Appointment Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 21:
			    try (AppointmentDao dao = new AppointmentDaoImpl()) {

			        

			        System.out.print("Enter Appointment Id : ");
			        int appointment = sc.nextInt();

			        System.out.print("Enter Doctor Id : ");
			        int doctorId = sc.nextInt();

			        System.out.print("Enter Patient Id : ");
			        int patientId = sc.nextInt();

			        sc.nextLine();

			        System.out.print("Enter Appointment Date (yyyy-mm-dd) : ");
			        String date = sc.next();

			        System.out.print("Enter Appointment Time (hh:mm:ss) : ");
			        String time = sc.next();
			        sc.nextLine();
			        System.out.print("Enter Status : ");
			        String status = sc.next();

			        Appointment a = new Appointment(appointment,doctorId,patientId,Date.valueOf(date),Time.valueOf(time),status);
			        int count = dao.updateAppointment(a);

			        if (count > 0)
			            System.out.println("Appointment Updated Successfully.");
			        else
			            System.out.println("Appointment Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 22:
			    try (AppointmentDao dao = new AppointmentDaoImpl()) {

			        System.out.print("Enter Appointment Id : ");
			        int id = sc.nextInt();

			        int count = dao.cancelAppointment(id);

			        if (count > 0)
			            System.out.println("Appointment Cancelled Successfully.");
			        else
			            System.out.println("Appointment Not Found.");

			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    break;
			case 0:
				System.out.println("Hope you like our services");
				break;
			default:
				System.out.println("Invalid Choice");
			}
		}while(choice!=0);
		
		
		
		
	}

}
