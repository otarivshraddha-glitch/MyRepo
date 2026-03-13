package OOPS;
       //06/03/2026

class Employee
{
	int eid;   //default
	String name;
	private float sal=67890.56f;


void setSal(float sal)
{
	this.sal=sal;
}

float getSal()
{
	return sal;
}

}

public class DemoEncapsuation {

	public static void main(String[] args)
	{
		 Employee obj1=new Employee();
		 
		 obj1.eid=12;
		 obj1.name="Rajesh";
		 
		 //obj1.sal=54000.56f;
		 
		 //System.out.println(obj1.eid + "" +obj1.name +"" + obj1.sal);
		 
		 obj1.setSal(78000.55f);
		 
		 float updatedsal=obj1.getSal();
		 
		 System.out.println("updated salary = " + updatedsal);
		 
	}

}
