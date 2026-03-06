class Task1 extends Task0 {
  
  private int deadline;
  public Task1(String desc, int deadline) {
    super(desc);
    this.deadline = deadline;
  }

  
  @Override
  public String printTaskDetails() {
    String str = "";
    str += super.printTaskDetails();
    str += " | Due in " + this.deadline + " days";
    return str;
  }
  
  public String reminder() {
    return "The task " + this.printTaskDescriptions() + " is due in " + this.deadline + " days";
  }
  
  @Override
  public void completeTask(int date) {
    super.setLeft(this.deadline - date);
  }
  
}
