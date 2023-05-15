package tp09;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class LoginManagement{
    public static final String LOGIN="boby";
    public static final String PWD="ybob";

    public LoginManagement(){
    }

    public boolean getUserPwd() throws Exception{
        return true;
    }

    public static void main(String[] args){
        try{
            BufferedReader entree = new BufferedReader(new InputStreamReader((System.in)));
            String ulogin;
            String upwd;
            while(true){//ligne!=isCorrect()){
                System.out.print("\nEntrer votre nom d'utilisateur :\n->");
                ulogin = entree.readLine();
                if (ulogin.length()>10){
                    throw new WrongInputLengthException();
                }
                System.out.print("\nEntrer votre mot de passe :\n->");
                upwd= entree.readLine();
                if(ulogin.equals(LOGIN)){
                    if (upwd.equals(PWD)){
                        break;
                    }else{
                        throw new WrongPwdException();
                    }
                }else{
                    throw new WrongLoginException();
                }
            }
            System.out.print("\nConnexion réussie !");
            
        }catch(WrongLoginException loginex){
            System.out.print("\nPseudo incorrect.");
        }catch(WrongPwdException pwdex){
            System.out.print("\nMot de passe incorrect.");
        }catch(WrongInputLengthException inputplengthex){
            System.out.print("\nLongueur du pseudo incorrecte");
        }
        catch(Exception e){
            System.out.print("\nUne erreur est survenue...");
        }
    }
}