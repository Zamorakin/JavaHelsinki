
/**
 *
 * @author 13198
 */
public class Cube {
    
    private int edgeL;
            
    public Cube (int edgeLength) {
        this.edgeL = edgeLength;
    }
    
    public int volume() {
        return this.edgeL * this.edgeL * this.edgeL;
    }
    @Override
    public String toString() {
        return "The length of the edge is " + this.edgeL + " and the volume " + volume();
                
    }
}
