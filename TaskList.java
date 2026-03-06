/**
 * CS2030S AY22/23 Sem 2 PE1
 * @author: STUDENT ID
 * */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Encapsulate a list of TODO tasks.
 */
class TaskList {
  private int numOfTasks; // The number of tasks in the list.
  private Array<Task> tasks; // Store the num of days before Task i is due (if any).
  private String errorMsg; // Store an error message.

  // The types of tasks
  private static final int ANYTIME = 0;
  private static final int DEADLINE = 1;
  private static final int ASSIGNABLE = 2;

  /**
   * A constructor that reads in the list from the standard input.
   **/
  public TaskList() {
    this(new Scanner(System.in));
  }

  /**
   * A constructor that reads in the list from the standard input.
   * @throws FileNotFoundException
   **/
  public TaskList(String filename) throws FileNotFoundException {
    this(new Scanner(new File(filename)));
  }

  /**
   * A constructor that reads in the list using the given scanner.
   * If the input contains an invalid type, print an error message.
   * @param sc The Scanner to read from.
   **/
  private TaskList(Scanner sc) {
    boolean success = this.loadTasks(sc);
    if (!success) {
      System.out.println(this.errorMsg);
    }
  }

  /**
   * Load the tasks from the given scanner.
   * @param sc The scanner to load from.
   * @return false if the input contains a wrong type; true otherwise.
   **/
  private boolean loadTasks(Scanner sc) {
    this.numOfTasks = Integer.parseInt(sc.nextLine().trim());
    this.tasks = new Array<>(numOfTasks);
    int i = 0;
    while (sc.hasNext()) {
      String text = sc.nextLine().trim();
      String[] arguments = text.split(",");
      boolean success = this.createTask(tasks, i, arguments);
      if (!success) {
        sc.close();
        return false;
      }
      i = i + 1;
    }
    return true;
  }

  /**
   * Create Task i with the given arguments.
   * @param i The index of the task.
   * @param args The arguments read from the input.
   * @return false if the input contains a wrong type; true otherwise.
   **/
  private boolean createTask(Array<Task> tasks, int i, String[] args) {
    int type = Integer.parseInt(args[0]);
    String description = args[1];
    
    if (type == TaskList.ANYTIME) {
      
      this.tasks.set(i, Task0(description));

    } else if (type == TaskList.DEADLINE) {

      int dueInDays = Integer.parseInt(args[2]);
      this.tasks.set(i, Task1(description, dueInDays));

    } else if (type == TaskList.ASSIGNABLE) {
      int dueInDays = Integer.parseInt(args[2]);
      String assignees = args[3];
      this.tasks.set(i, Task2(description, dueInDays, assignees));

    } else {
      this.errorMsg = "Invalid task type in input: " + type;
      return false;
    }
    return true;
  }

  /**
   * Print the description of all tasks.
   **/
  public void printTaskDescriptions() {
    for (int i = 0; i < this.numOfTasks; i++) {
      String description = this.tasks.get(i).printTaskDescriptions();
      System.out.println(i + " " + description);
    }
  }

  /**
   * Return a string representation of a task.
   * @param i The index of the task.
   * @return The string representation of Task i.
   **/
  private String taskDetailsOf(int i) {
    String s = "";
    s += tasks[i].printTaskDetails();
    return s;
  }

  /**
   * Print the details of all tasks.
   **/
  public void printTaskDetails() {
    for (int i = 0; i < this.numOfTasks; i++) {
      System.out.println(i + " " + this.taskDetailsOf(i));
    }
  }

  /**
   * Calculate the total reward points earned.
   * @return The reward points.
   **/
  public int getRewardPoints() {
    int sum = 0;
    for (int i = 0; i < this.numOfTasks; i++) {
      sum += this.tasks.get(i).getRewardPoints();
    }
    return sum;
  }

  /**
   * Print all the tasks that are due today.
   **/
  public void printDueToday() {
    for (int i = 0; i < this.numOfTasks; i++) {
        if (this.tasks.get(i).dueToday()) {
          System.out.println(i + " " + this.taskDetailsOf(i));
        }
    }
  }

  /**
   * Remind users about all incomplete tasks with deadline.
   */
  public void remindAll() {
    for (int i = 0; i < this.numOfTasks; i++) {
      if (this.tasks.get(i).isRemind()) {
        System.out.println(this.tasks.get(i).reminder());
      }
    }
  }

  /**
   * Mark a task as complete.
   * @param i The index of the task to complete.
   */
  public void completeTask(int i) {
    this.tasks.get(i).complete();
  }
}
