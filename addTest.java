import java.beans.Transient;
import org.junit.*;

public class addTest
{
    @Test
    public void test1forAdd()
    {
        add add_var = new add();
        Assert.assertEquals(5, add_var.addnumbers(3, 2));
        Assert.assertEquals(-7, add_var.addnumbers(-3, -4));
        Assert.assertEquals(932, add_var.addnumbers(0, 932));
        Assert.assertEquals(0, add_var.addnumbers(-6, 6));
        Assert.assertEquals(-44, add_var.addnumbers(-88, 44));
    }
}