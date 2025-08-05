public class Order {

    public double calculate(int distance, boolean isLarge, boolean isFragile, Workload workload) {
        double price = 0;

        if (distance <= 0) {
            return -1;
        }
        else if (distance > 30) {
            price += 300;
        }
        else if (distance > 10) {
            price += 200;
        }
        else if (distance > 2) {
            price += 100;
        }
        else {
            price += 50;
        }

        if (isLarge) {
            price += 200;
        }
        else {
            price += 100;
        }

        if (isFragile) {
            if (distance > 30) {
                return -1;
            }
            else {
                price += 300;
            }
        }

        switch (workload) {
            case EXTRA_HIGH -> price *= 1.6;
            case HIGH -> price *= 1.4;
            case INCREASED -> price *= 1.2;
        }

        return price < 400 ? 400 : price;
    }
}
