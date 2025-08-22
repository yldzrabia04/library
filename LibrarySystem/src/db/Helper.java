package db;
import javax.swing.*;
import java.awt.*;

/*proje ile ilgili yardımcı metodlara ihtiyaç duyunca burayı çağıracağım
* mesela email kontrolü , dosyalar dolu mu değil mi gibi bazı yerler için bu sınıfı kullanacağım */

public class Helper {
    public static void setThema(){  //temayı değiştirmeye yarıyor

        for(UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()){
            if(info.getName().equals("Nimbus")){
                try {
                    UIManager.setLookAndFeel(info.getClassName());
                }catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e){
                    e.printStackTrace();
                }
               break;
            }
        }
    }
    public static boolean isFieldEmpty(JTextField field){ //email ve şifre girilmiş mi kontrol et
        return field.getText().trim().isEmpty();//trim sağdan soldan boşluk olursa onu da kabul etmememiz için konuldu
    }
    public static boolean isFieldListEmpty (JTextField[] fields){
        for(JTextField field : fields){
            if(isFieldEmpty(field)) return true;
        }
        return false;
    }
    public static boolean isEmailValid(String mail){ //mail doğru mu girilmiş bak
        // email olması için @ olmalı, @ ten önce bir değer olmalı, @ ten sonranokta olacak  ve sonra bir değer olmalı
        if(mail == null || mail.trim().isEmpty()) {
            return false;
        }
        if(!mail.contains("@")) return false;
        String[] parts = mail.split("@");
        if (parts.length != 2) return false;
        if (parts[0].trim().isEmpty()||parts[1].trim().isEmpty()) return false;
        if (!parts[1].contains(".")) return false;
        return true;
    }
    public static void optionPaneDialogTR(){
        UIManager.put("OptionPane.okButtonText", "Tamam");
        UIManager.put("OptionPane.yesButtonText", "Evet");
        UIManager.put("OptionPane.noButtonText", "Hayır");

    }

    public static void showMsg(String message) {
        String msg;
        String title;
        optionPaneDialogTR();

        switch (message) {
            case "fill": {
                msg = "Lütfen tüm alanları doldurunuz!";
                title = "HATA!";
            }    break;
            case "done":{
                msg = "işlem başarılı ";
                title = "Sonuç";
            }    break;
            case "error": {
                msg = "Bir hata oluştu!";
                title = "HATA!";
            }    break;
            default: {
                msg = message;
                title = "Mesaj";
            }
        }

        JOptionPane.showMessageDialog(null, msg, title, JOptionPane.INFORMATION_MESSAGE);
    }
    public static boolean confirm(String str) {
        optionPaneDialogTR();
        String msg;

        if (str.equals("sure")) {
            msg = "Bu işlemi gerçekleştirmek istediğinize emin misiniz ?";
        } else {
            msg = str;
        }
        return JOptionPane.showConfirmDialog(null, msg, "Emin misin ?" , JOptionPane.YES_NO_OPTION) == 0 ;
    }
}









