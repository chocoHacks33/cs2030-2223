
class Task2 extends Task1 {
    
  private String assignee;
  public Task2(String desc, int deadline, String assignee) {
    super(desc, deadline);
    this.assignee = assignee;
  }

  
  @Override
  public String printTaskDetails() {
    String str = "";
    str += super.printTaskDetails();
    str += " | Assigned to " + this.assignee;
    return str;
  }


  @Override
  public String reminder() {
    return "Sending a reminder to complete " + this.printTaskDescriptions() + " to " + this.assignee;
  }

}
