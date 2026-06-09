public class Employee implements Comparable<Employee>
{
   private int num;
   private String name;

   public Employee(int num, String name)
   {
      this.num = num;
      this.name = name;
   }

   public String toString()
   {
      return num + ", " + name;
   }

   public int hashCode()
   {
      String cleanName = name.trim().toLowerCase();
      int sum = 0;
      for (int i = 0; i < cleanName.length(); i++)
      {
         char c = cleanName.charAt(i);
         sum += (int) c * (i + 1);
      }
      return sum;
   }

   public boolean isEqualTo(Employee e)
   {
      return this.name.trim().toLowerCase().equals(e.getName().trim().toLowerCase());
   }

   public int compareTo(Employee e)
   {
      return name.trim().toLowerCase().compareTo(e.getName().trim().toLowerCase());
   }

   public int getNum()
   {
      return num;
   }

   public String getName()
   {
      return name;
   }

   @Override
   public boolean equals(Object obj) // my genius is too genius ;)
   {
      if (this == obj) 
         return true;
      if (obj == null || getClass() != obj.getClass()) 
         return false;
         
      Employee other = (Employee) obj;
      return this.name.trim().toLowerCase().equals(other.name.trim().toLowerCase());
   }
}
