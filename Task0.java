class Task0 extends Task {
  
  private int leftDate;
  public Task0(String desc) {
    super(desc);
    this.leftDate = -1;
  }

  @Override
  public String printTaskDetails() {
    String str = "";
    if (super.isCompleted()) {
      str += "[X] ";
    } else {
      str += "[] ";
    }
    
    str += super.toString();
    return str;
  }

  public boolean dueToday() {
    if (this.leftDate == 0) {
      return true;
    }
    return false;
  }
  
  @Override
  public void completeTask(int date) {
    this.leftDate = 0;
  }
  
  @Override
  public int getRewardPoints() {
    if (this.leftDate == -1) {
      return 0;
    }
    return this.leftDate;
  }

  public void setLeft(int date) {
    this.leftDate = date;
  }

}
