abstract class Task {
    
  private boolean completed;
  private String desc;
  public Task(String desc) {
    this.completed = false; 
    this.desc = desc;
  }

  public void complete() {
    this.completed = true;
  }
  
  abstract public String printTaskDetails();
  
  public String printTaskDescriptions() {
    return this.toString();
  }
    
  public boolean isRemind() {
    return !this.completed;
  }
  
  public boolean isCompleted() {
    return this.completed;
  }
  
  @Override
  public String toString() {
    return this.desc;
  }

  abstract public void completeTask(int a);
  abstract public int getRewardPoints();
} 
