//Clarence James D. Agena - BSIT 2105

package InfoData;

public class Profiler {
    public Profiler(int t, String u, String p, Double s){
        SocialMediaType = t;
        Username = u;
        Password = p;
        SocialID = s;
    }


    public void information(){
        System.out.println( SocialMediaType + " " + Username + " " + Password + " " + SocialID);
    }

    public void InputSocialMediaType(int t){
        SocialMediaType = t;
    }

    public void InputUsername(String u){
        Username = u;
    }

    public void InputPassword(String p){
        Password = p;
    }

    public void InputSocialID(Double s){
        SocialID = s;
    }

    public String seralized(){
        return SocialMediaType+ "/" + Username + "/" + Password + "/" + SocialID + "\n";
    }

    private int SocialMediaType;
    private String Username;
    private String Password;
    private Double SocialID;
}
