package Passenger_Payment_Tracker;

import java.util.*;

// 1. Payment class
class Payment {

    int paymentId;
    String paymentStatus;
    double paymentAmount;

    Payment(int paymentId, String paymentStatus, double paymentAmount) {

        this.paymentId = paymentId;
        this.paymentStatus = paymentStatus;
        this.paymentAmount = paymentAmount;
    }
}


// 2. Passenger class
class Passenger {

    int passengerId;
    String passengerName;
    int noOfPayment;
    List<Payment> paymentList;

    Passenger(int passengerId, String passengerName,
              int noOfPayment, List<Payment> paymentList) {

        this.passengerId = passengerId;
        this.passengerName = passengerName;
        this.noOfPayment = noOfPayment;
        this.paymentList = paymentList;
    }
}


// 3. PaymentService class
class PaymentService {

    //Find payments using passenger ID
    List<Payment> getPaymentsbyPassengerId(
            int passengerId, List<Passenger> PassengerList) {

        for (Passenger p : PassengerList) {

            if (p.passengerId == passengerId) {

                return p.paymentList;
            }
        }

        System.out.println("No Passenger Details Available.");

        return new ArrayList<>();
    }


    //Calculate average of successful payments
    void calculateAverage(
            String passengerName, List<Passenger> PassengerList) {

        for (Passenger p : PassengerList) {

            if (p.passengerName.equals(passengerName)) {

                double sum = 0;
                int count = 0;

                for (Payment pay : p.paymentList) {

                    if (pay.paymentStatus.equals("SUCCESSFUL")) {

                        sum = sum + pay.paymentAmount;
                        count++;
                    }
                }

                if (count > 0) {

                    System.out.println(sum / count);

                    return;
                }
            }
        }

        System.out.println("No Payment Details Available.");
    }
}


public class PaymentTester {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        List<Passenger> PassengerList = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            int passengerId =
                    Integer.parseInt(sc.nextLine());

            String passengerName = sc.nextLine();

            int noOfPayment =
                    Integer.parseInt(sc.nextLine());

            List<Payment> paymentList = new ArrayList<>();

            for (int j = 0; j < noOfPayment; j++) {

                int paymentId =
                        Integer.parseInt(sc.nextLine());

                String paymentStatus = sc.nextLine();

                double paymentAmount =
                        Double.parseDouble(sc.nextLine());

                paymentList.add(
                        new Payment(paymentId, paymentStatus, paymentAmount)
                );
            }

            PassengerList.add(
                    new Passenger(
                            passengerId,
                            passengerName,
                            noOfPayment,
                            paymentList
                    )
            );
        }

        int searchId = Integer.parseInt(sc.nextLine());

        String searchName = sc.nextLine();

        PaymentService service = new PaymentService();

        // Call Method 1
        List<Payment> answer =
                service.getPaymentsbyPassengerId(searchId, PassengerList);

        for (Payment pays : answer) {

            System.out.println(pays.paymentId);

            System.out.println(pays.paymentStatus);
        }

        // Call Method 2
        service.calculateAverage(searchName, PassengerList);

        sc.close();
    }
}
