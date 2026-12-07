class Person {
    protected String name;
    protected int age;

    public void setPersonDetails(String n, int a) {
        name = n;
        age = a;
    }
}

class Employee extends Person {
      protected int empId;

      public void setEmpId(int id) {
          empId = id;
      }
  }

  class Manager extends Employee {
      protected int teamSize;

      public void setTeamSize(int size) {
          teamSize = size;
      }

      public void display() {
          System.out.println(name + " " + age + " " + empId + " " + teamSize);
      }
  }