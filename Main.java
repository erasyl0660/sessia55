interface IDeliveryMethod {
    double calculateCost();
    String trackStatus();
}

interface IPaymentMethod {
    void processPayment();
    void refund();
    void confirmPayment();
}


class CourierDelivery implements IDeliveryMethod {
    public double calculateCost() {
        return 1500;
    }

    public String trackStatus() {
        return "Courier is on the way";
    }
}

class PickupDelivery implements IDeliveryMethod {
    public double calculateCost() {
        return 0;
    }

    public String trackStatus() {
        return "Order ready for pickup";
    }
}

class PostalDelivery implements IDeliveryMethod {
    public double calculateCost() {
        return 800;
    }

    public String trackStatus() {
        return "Delivered via post service";
    }
}


class CardPayment implements IPaymentMethod {
    public void processPayment() {
        System.out.println("Card payment processed");
    }

    public void refund() {
        System.out.println("Card payment refunded");
    }

    public void confirmPayment() {
        System.out.println("Card payment confirmed");
    }
}

class CashPayment implements IPaymentMethod {
    public void processPayment() {
        System.out.println("Cash payment will be collected on delivery");
    }

    public void refund() {
        System.out.println("Cash refund not available automatically");
    }

    public void confirmPayment() {
        System.out.println("Cash payment confirmed at delivery");
    }
}

class OnlinePayment implements IPaymentMethod {
    public void processPayment() {
        System.out.println("Online payment processed via service");
    }

    public void refund() {
        System.out.println("Online payment refunded");
    }

    public void confirmPayment() {
        System.out.println("Online payment confirmed");
    }
}


interface OrderFactory {
    IDeliveryMethod createDelivery();
    IPaymentMethod createPayment();
}

class CourierOrderFactory implements OrderFactory {
    public IDeliveryMethod createDelivery() {
        return new CourierDelivery();
    }

    public IPaymentMethod createPayment() {
        return new CardPayment();
    }
}

class PickupOrderFactory implements OrderFactory {
    public IDeliveryMethod createDelivery() {
        return new PickupDelivery();
    }

    public IPaymentMethod createPayment() {
        return new CashPayment();
    }
}

class PostalOrderFactory implements OrderFactory {
    public IDeliveryMethod createDelivery() {
        return new PostalDelivery();
    }

    public IPaymentMethod createPayment() {
        return new OnlinePayment();
    }
}


public class Main {
    public static void main(String[] args) {

        OrderFactory factory = new CourierOrderFactory();

        IDeliveryMethod delivery = factory.createDelivery();
        IPaymentMethod payment = factory.createPayment();

        System.out.println(delivery.trackStatus());
        System.out.println("Cost: " + delivery.calculateCost());

        payment.processPayment();
        payment.confirmPayment();
    }
}