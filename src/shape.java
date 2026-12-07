public class shape {

    private String color;
    private boolean filled;

    public shape(){
        color = "green";
        filled = true;
    }

    public shape (String color, boolean filled){
        this.color = color;
        this.filled = filled;
    }

    public void setColor( String color){ this.color = color;}

    public String getColor(){ return color;}

    public void setFilled (boolean filled) { this.filled = filled;}

    public boolean isFilled() { return filled; }

    public String toString(){
        if (filled){
            return "A Shape with color of " + color + " and filled";
        }
        else {
            return "A Shape with color of " + color + " and Not filled";
        }
    }
}
