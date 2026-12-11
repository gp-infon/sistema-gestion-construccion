package proyecto;

import modelo.Acceso;
import vista.FrmDiagLogin;
import vista.FrmMain;

public class Main {

    public static void main(String[] args) {
        Acceso objAcceso = new Acceso();
        
        FrmDiagLogin objFrmLogin = new FrmDiagLogin(null,true,objAcceso);        
        objFrmLogin.setVisible(true);
        
        if(objAcceso.isAcceder()){
            FrmMain objFrmMain = new FrmMain();

            objFrmMain.setVisible(true);
            objFrmMain.setLocationRelativeTo(null);
        }
        
    }
    
}