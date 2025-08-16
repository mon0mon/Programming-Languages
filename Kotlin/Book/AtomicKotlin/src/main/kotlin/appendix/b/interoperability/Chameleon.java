package appendix.b.interoperability;

import java.io.Serializable;

//  appb02_Chameleon
public class Chameleon implements Serializable {
  private int size;
  private String color;

  public int getSize() {
    return size;
  }

  public void setSize(int size) {
    this.size = size;
  }

  public String getColor() {
    return color;
  }

  public void setColor(String color) {
    this.color = color;
  }
}
