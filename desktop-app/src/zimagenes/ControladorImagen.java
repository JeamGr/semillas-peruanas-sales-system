
package zimagenes;

import java.awt.Image;
import java.awt.Toolkit;


public class ControladorImagen {
    
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("zimagenes/trigo.png"));
        return retValue;
    }
}
