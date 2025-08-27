import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

public class RandomWord {
  public RandomWord() {
  }

  public static void main(String[] args) {
    String champ = "";
    for (double i = 1; !StdIn.isEmpty(); i++) {
      String tmp = StdIn.readString();
      if (StdRandom.bernoulli(1.00/i)) {
        champ = tmp;
      }
    }
    StdOut.println(champ);
  }
  }

