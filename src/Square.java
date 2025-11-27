import java.awt.*;

public class Square {
    private int size;
    private int xPosition, yPosition;
    private String color;
    private boolean isVisible;
    private boolean filled;

    public Square() {
        size = 60;
        xPosition = 0;
        yPosition = 0;
        color = "white";
        isVisible = false;
        filled = true;
    }

    public void makeVisible() { isVisible = true; draw(); }
    public void makeInvisible() { erase(); isVisible = false; }

    public void setXPosition(int x) { xPosition = x; draw(); }
    public void setYPosition(int y) { yPosition = y; draw(); }
    public void changeSize(int s) { size = s; draw(); }
    public void changeColor(String c) { color = c; draw(); }
    public void setFilled(boolean f) { filled = f; draw(); }

    private void draw() {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            if (filled) canvas.draw(this, color, new Rectangle(xPosition, yPosition, size, size));
            else canvas.drawOutline(this, color, new Rectangle(xPosition, yPosition, size, size));
            canvas.wait(10);
        }
    }

    private void erase() {
        if (isVisible) Canvas.getCanvas().erase(this);
    }
}
