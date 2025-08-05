import org.junit.Assert;
import org.junit.Test;

public class OrderTests {
    @Test
    public void positiveFlow_1() {
        double price = new Order().calculate(35, true, false, Workload.EXTRA_HIGH);

        Assert.assertEquals(800, price, 0.0);
    }

    @Test
    public void positiveFlow_2() {
        double price = new Order().calculate(25, true, true, Workload.NORMAL);

        Assert.assertEquals(700, price, 0.0);
    }

    @Test
    public void positiveFlow_3() {
        double price = new Order().calculate(10, false, false, Workload.HIGH);

        Assert.assertEquals(400, price, 0.0);
    }

    @Test
    public void positiveFlow_4() {
        double price = new Order().calculate(2, false, true, Workload.NORMAL);

        Assert.assertEquals(450, price, 0.0);
    }

    @Test
    public void positiveFlow_5() {
        double price = new Order().calculate(1, false, false, Workload.INCREASED);

        Assert.assertEquals(400, price, 0.0);
    }

    @Test
    public void negativeFlow_1() {
        double price = new Order().calculate(35, true, true, Workload.EXTRA_HIGH);

        Assert.assertEquals(-1, price, 0.0);
    }

    @Test
    public void negativeFlow_2() {
        double price = new Order().calculate(0, true, false, Workload.HIGH);

        Assert.assertEquals(-1, price, 0.0);
    }
}
