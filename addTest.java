package Assignment2_JUnit;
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
        Assert.assertTrue(add_var.addnumbers(5, 5) == 10);
        Assert.assertFalse(add_var.addnumbers(5, 5) == 11);
        Assert.assertNotNull(add_var.addnumbers(9, 5));
        Assert.assertNotEquals(45, add_var.addnumbers(30, 5));
        Assert.assertSame(add_var.addnumbers(5, 5), add_var.addnumbers(8, 2));
        Assert.assertNotSame(add_var.addnumbers(11, 5), add_var.addnumbers(8, 3));
        Assert.assertArrayEquals(new int[]{1, 2, 3}, new int[]{1, 2, 3});
    }
}