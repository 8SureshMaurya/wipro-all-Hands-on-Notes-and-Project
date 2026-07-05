package Assignment1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class DrawShape {
    private Shape shape;
    @Autowired
    public DrawShape(Shape shape) {
        this.shape = shape;
    }
    public void draw() {
        shape.draw();
    }
}