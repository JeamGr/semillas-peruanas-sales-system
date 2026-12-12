package InicioDeSistema;

import Vista.FrmLogin;
import javax.swing.UIManager;

public class Inicio {

    public static void main(String[] args) {
        try {
            // Establece el Look and Feel de Windows si está disponible
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("No se pudo aplicar Nimbus.");
        }
        FrmLogin frm = new FrmLogin();

        frm.setVisible(true);

    }
}
