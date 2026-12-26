package campusclue;
import java.time.LocalDate;
public class LostItem extends Item {
    private static final long serialVersionUID = 1L;
    public LostItem(String n,String c,String d,String l,LocalDate date,String r,String contact) {
        super(n,c,d,l,date,r,contact);
    }
    @Override public String getType(){ return "LOST"; }
}
