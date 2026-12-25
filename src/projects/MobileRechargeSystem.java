
package projects;

import java.util.Scanner;

public class MobileRechargeSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean exitStatus = true;

        do {

            System.out.println("\n========== MOBILE RECHARGE SYSTEM ==========");
            System.out.println("1. Jio");
            System.out.println("2. Airtel");
            System.out.println("3. VI");
            System.out.println("4. BSNL");
            System.out.println("5. Exit");

            System.out.print("Select your network: ");
            int network = sc.nextInt();

            if (network == 5) {
                System.out.println("Thank you for using Mobile Recharge System!");
                break;
            }

            if (network < 1 || network > 4) {
                System.out.println("Invalid network selection!");
                continue;
            }

            System.out.print("Enter mobile number: ");
            String mobile = sc.next();

            String provider = "";
            String rechargeType = "";
            String rechargePlan = "";
            String paymentMode = "";

            int rechargeAmount = 0;

            boolean typeStatus = true;

            switch (network) {

                // ================= JIO =================

                case 1 -> {

                    provider = "Jio";

                    while (typeStatus) {

                        System.out.println("\n1. Data Plans");
                        System.out.println("2. Unlimited Plans");
                        System.out.println("3. Talktime Plans");
                        System.out.println("4. SMS Plans");
                        System.out.println("5. Exit");

                        System.out.print("Choose recharge type: ");
                        int type = sc.nextInt();

                        switch (type) {

                            case 1 -> {
                                rechargeType = "Data Plans";

                                boolean planStatus = true;

                                while (planStatus) {

                                    System.out.println("\nJIO DATA PLANS");
                                    System.out.println("1. ₹199 - 2GB/Day, 18 Days");
                                    System.out.println("2. ₹299 - 1.5GB/Day, 28 Days");
                                    System.out.println("3. ₹349 - 2GB/Day, 28 Days");
                                    System.out.println("4. ₹579 - 1.5GB/Day, 56 Days");
                                    System.out.println("5. ₹899 - 2GB/Day, 90 Days");
                                    System.out.println("6. Exit");

                                    System.out.print("Select plan: ");
                                    int plan = sc.nextInt();

                                    switch (plan) {
                                        case 1 -> {
                                            rechargePlan = "2GB/Day - 18 Days";
                                            rechargeAmount = 199;
                                        }
                                        case 2 -> {
                                            rechargePlan = "1.5GB/Day - 28 Days";
                                            rechargeAmount = 299;
                                        }
                                        case 3 -> {
                                            rechargePlan = "2GB/Day - 28 Days";
                                            rechargeAmount = 349;
                                        }
                                        case 4 -> {
                                            rechargePlan = "1.5GB/Day - 56 Days";
                                            rechargeAmount = 579;
                                        }
                                        case 5 -> {
                                            rechargePlan = "2GB/Day - 90 Days";
                                            rechargeAmount = 899;
                                        }
                                        case 6 -> planStatus = false;

                                        default -> {
                                            System.out.println("Invalid plan!");
                                            continue;
                                        }
                                    }

                                    if (plan >= 1 && plan <= 5) {
                                        paymentMode = payment(sc);

                                        if (!paymentMode.equals("CANCELLED")) {
                                            printReceipt(mobile, provider,
                                                    rechargeType, rechargePlan,
                                                    rechargeAmount, paymentMode);
                                        }

                                        System.out.print("Another plan? (y/n): ");
                                        planStatus = sc.next().equalsIgnoreCase("y");
                                    }
                                }
                            }

                            case 2 -> {
                                rechargeType = "Unlimited Plans";

                                System.out.println("\nJIO UNLIMITED PLANS");
                                System.out.println("1. ₹239 - 28 Days");
                                System.out.println("2. ₹479 - 56 Days");
                                System.out.println("3. ₹799 - 84 Days");
                                System.out.println("4. ₹1499 - 180 Days");
                                System.out.println("5. ₹2999 - 365 Days");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Unlimited - 28 Days";
                                        rechargeAmount = 239;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Unlimited - 56 Days";
                                        rechargeAmount = 479;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Unlimited - 84 Days";
                                        rechargeAmount = 799;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Unlimited - 180 Days";
                                        rechargeAmount = 1499;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Unlimited - 365 Days";
                                        rechargeAmount = 2999;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                if (plan >= 1 && plan <= 5) {
                                    paymentMode = payment(sc);
                                    if (!paymentMode.equals("CANCELLED")) {
                                        printReceipt(mobile, provider, rechargeType,
                                                rechargePlan, rechargeAmount, paymentMode);
                                    }
                                }
                            }

                            case 3 -> {
                                rechargeType = "Talktime Plans";

                                System.out.println("\nJIO TALKTIME PLANS");
                                System.out.println("1. ₹10");
                                System.out.println("2. ₹20");
                                System.out.println("3. ₹50");
                                System.out.println("4. ₹100");
                                System.out.println("5. ₹500");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Talktime ₹10";
                                        rechargeAmount = 10;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Talktime ₹20";
                                        rechargeAmount = 20;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Talktime ₹50";
                                        rechargeAmount = 50;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Talktime ₹100";
                                        rechargeAmount = 100;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Talktime ₹500";
                                        rechargeAmount = 500;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 4 -> {
                                rechargeType = "SMS Plans";

                                System.out.println("\nJIO SMS PLANS");
                                System.out.println("1. ₹10 - 100 SMS");
                                System.out.println("2. ₹20 - 200 SMS");
                                System.out.println("3. ₹50 - 500 SMS");
                                System.out.println("4. ₹100 - 1000 SMS");
                                System.out.println("5. ₹200 - 2000 SMS");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "100 SMS";
                                        rechargeAmount = 10;
                                    }
                                    case 2 -> {
                                        rechargePlan = "200 SMS";
                                        rechargeAmount = 20;
                                    }
                                    case 3 -> {
                                        rechargePlan = "500 SMS";
                                        rechargeAmount = 50;
                                    }
                                    case 4 -> {
                                        rechargePlan = "1000 SMS";
                                        rechargeAmount = 100;
                                    }
                                    case 5 -> {
                                        rechargePlan = "2000 SMS";
                                        rechargeAmount = 200;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 5 -> typeStatus = false;

                            default -> System.out.println("Invalid recharge type!");
                        }

                        if (typeStatus) {
                            System.out.print("Another recharge type? (y/n): ");
                            typeStatus = sc.next().equalsIgnoreCase("y");
                        }
                    }
                }

                // ================= AIRTEL =================

                case 2 -> {

                    provider = "Airtel";

                    boolean airtelStatus = true;

                    while (airtelStatus) {

                        System.out.println("\n1. Data Plans");
                        System.out.println("2. Unlimited Plans");
                        System.out.println("3. Talktime Plans");
                        System.out.println("4. SMS Plans");
                        System.out.println("5. Exit");

                        System.out.print("Choose recharge type: ");
                        int type = sc.nextInt();

                        switch (type) {

                            case 1 -> {
                                rechargeType = "Data Plans";

                                System.out.println("\nAIRTEL DATA PLANS");
                                System.out.println("1. ₹199 - 2GB/Day, 28 Days");
                                System.out.println("2. ₹299 - 1.5GB/Day, 28 Days");
                                System.out.println("3. ₹349 - 2GB/Day, 28 Days");
                                System.out.println("4. ₹579 - 1.5GB/Day, 56 Days");
                                System.out.println("5. ₹859 - 2GB/Day, 84 Days");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "2GB/Day - 28 Days";
                                        rechargeAmount = 199;
                                    }
                                    case 2 -> {
                                        rechargePlan = "1.5GB/Day - 28 Days";
                                        rechargeAmount = 299;
                                    }
                                    case 3 -> {
                                        rechargePlan = "2GB/Day - 28 Days";
                                        rechargeAmount = 349;
                                    }
                                    case 4 -> {
                                        rechargePlan = "1.5GB/Day - 56 Days";
                                        rechargeAmount = 579;
                                    }
                                    case 5 -> {
                                        rechargePlan = "2GB/Day - 84 Days";
                                        rechargeAmount = 859;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                if (plan >= 1 && plan <= 5) {
                                    paymentMode = payment(sc);
                                    if (!paymentMode.equals("CANCELLED")) {
                                        printReceipt(mobile, provider, rechargeType,
                                                rechargePlan, rechargeAmount, paymentMode);
                                    }
                                }
                            }

                            case 2 -> {
                                rechargeType = "Unlimited Plans";

                                System.out.println("\nAIRTEL UNLIMITED PLANS");
                                System.out.println("1. ₹249 - 28 Days");
                                System.out.println("2. ₹499 - 56 Days");
                                System.out.println("3. ₹799 - 84 Days");
                                System.out.println("4. ₹1599 - 180 Days");
                                System.out.println("5. ₹2999 - 365 Days");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Unlimited - 28 Days";
                                        rechargeAmount = 249;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Unlimited - 56 Days";
                                        rechargeAmount = 499;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Unlimited - 84 Days";
                                        rechargeAmount = 799;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Unlimited - 180 Days";
                                        rechargeAmount = 1599;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Unlimited - 365 Days";
                                        rechargeAmount = 2999;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                if (plan >= 1 && plan <= 5) {
                                    paymentMode = payment(sc);
                                    if (!paymentMode.equals("CANCELLED")) {
                                        printReceipt(mobile, provider, rechargeType,
                                                rechargePlan, rechargeAmount, paymentMode);
                                    }
                                }
                            }

                            case 3 -> {
                                rechargeType = "Talktime Plans";

                                System.out.println("\nAIRTEL TALKTIME PLANS");
                                System.out.println("1. ₹10");
                                System.out.println("2. ₹20");
                                System.out.println("3. ₹50");
                                System.out.println("4. ₹100");
                                System.out.println("5. ₹500");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Talktime ₹10";
                                        rechargeAmount = 10;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Talktime ₹20";
                                        rechargeAmount = 20;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Talktime ₹50";
                                        rechargeAmount = 50;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Talktime ₹100";
                                        rechargeAmount = 100;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Talktime ₹500";
                                        rechargeAmount = 500;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 4 -> {
                                rechargeType = "SMS Plans";

                                System.out.println("\nAIRTEL SMS PLANS");
                                System.out.println("1. ₹15 - 100 SMS");
                                System.out.println("2. ₹25 - 200 SMS");
                                System.out.println("3. ₹55 - 500 SMS");
                                System.out.println("4. ₹110 - 1000 SMS");
                                System.out.println("5. ₹220 - 2000 SMS");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "100 SMS";
                                        rechargeAmount = 15;
                                    }
                                    case 2 -> {
                                        rechargePlan = "200 SMS";
                                        rechargeAmount = 25;
                                    }
                                    case 3 -> {
                                        rechargePlan = "500 SMS";
                                        rechargeAmount = 55;
                                    }
                                    case 4 -> {
                                        rechargePlan = "1000 SMS";
                                        rechargeAmount = 110;
                                    }
                                    case 5 -> {
                                        rechargePlan = "2000 SMS";
                                        rechargeAmount = 220;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 5 -> airtelStatus = false;

                            default -> System.out.println("Invalid recharge type!");
                        }

                        if (airtelStatus) {
                            System.out.print("Another recharge type? (y/n): ");
                            airtelStatus = sc.next().equalsIgnoreCase("y");
                        }
                    }
                }

                // ================= VI =================

                case 3 -> {

                    provider = "VI";

                    boolean viStatus = true;

                    while (viStatus) {

                        System.out.println("\n1. Data Plans");
                        System.out.println("2. Unlimited Plans");
                        System.out.println("3. Talktime Plans");
                        System.out.println("4. SMS Plans");
                        System.out.println("5. Exit");

                        System.out.print("Choose recharge type: ");
                        int type = sc.nextInt();

                        switch (type) {

                            case 1 -> {
                                rechargeType = "Data Plans";

                                System.out.println("\nVI DATA PLANS");
                                System.out.println("1. ₹179 - 1GB/Day, 24 Days");
                                System.out.println("2. ₹299 - 1.5GB/Day, 28 Days");
                                System.out.println("3. ₹349 - 2GB/Day, 28 Days");
                                System.out.println("4. ₹579 - 1.5GB/Day, 56 Days");
                                System.out.println("5. ₹859 - 2GB/Day, 84 Days");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "1GB/Day - 24 Days";
                                        rechargeAmount = 179;
                                    }
                                    case 2 -> {
                                        rechargePlan = "1.5GB/Day - 28 Days";
                                        rechargeAmount = 299;
                                    }
                                    case 3 -> {
                                        rechargePlan = "2GB/Day - 28 Days";
                                        rechargeAmount = 349;
                                    }
                                    case 4 -> {
                                        rechargePlan = "1.5GB/Day - 56 Days";
                                        rechargeAmount = 579;
                                    }
                                    case 5 -> {
                                        rechargePlan = "2GB/Day - 84 Days";
                                        rechargeAmount = 859;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                if (plan >= 1 && plan <= 5) {
                                    paymentMode = payment(sc);
                                    if (!paymentMode.equals("CANCELLED")) {
                                        printReceipt(mobile, provider, rechargeType,
                                                rechargePlan, rechargeAmount, paymentMode);
                                    }
                                }
                            }

                            case 2 -> {
                                rechargeType = "Unlimited Plans";

                                System.out.println("\nVI UNLIMITED PLANS");
                                System.out.println("1. ₹239 - 28 Days");
                                System.out.println("2. ₹479 - 56 Days");
                                System.out.println("3. ₹799 - 84 Days");
                                System.out.println("4. ₹1499 - 180 Days");
                                System.out.println("5. ₹2999 - 365 Days");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Unlimited - 28 Days";
                                        rechargeAmount = 239;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Unlimited - 56 Days";
                                        rechargeAmount = 479;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Unlimited - 84 Days";
                                        rechargeAmount = 799;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Unlimited - 180 Days";
                                        rechargeAmount = 1499;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Unlimited - 365 Days";
                                        rechargeAmount = 2999;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                if (plan >= 1 && plan <= 5) {
                                    paymentMode = payment(sc);
                                    if (!paymentMode.equals("CANCELLED")) {
                                        printReceipt(mobile, provider, rechargeType,
                                                rechargePlan, rechargeAmount, paymentMode);
                                    }
                                }
                            }

                            case 3 -> {
                                rechargeType = "Talktime Plans";

                                System.out.println("\nVI TALKTIME PLANS");
                                System.out.println("1. ₹10");
                                System.out.println("2. ₹20");
                                System.out.println("3. ₹50");
                                System.out.println("4. ₹100");
                                System.out.println("5. ₹500");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Talktime ₹10";
                                        rechargeAmount = 10;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Talktime ₹20";
                                        rechargeAmount = 20;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Talktime ₹50";
                                        rechargeAmount = 50;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Talktime ₹100";
                                        rechargeAmount = 100;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Talktime ₹500";
                                        rechargeAmount = 500;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 4 -> {
                                rechargeType = "SMS Plans";

                                System.out.println("\nVI SMS PLANS");
                                System.out.println("1. ₹12 - 100 SMS");
                                System.out.println("2. ₹22 - 200 SMS");
                                System.out.println("3. ₹52 - 500 SMS");
                                System.out.println("4. ₹105 - 1000 SMS");
                                System.out.println("5. ₹210 - 2000 SMS");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "100 SMS";
                                        rechargeAmount = 12;
                                    }
                                    case 2 -> {
                                        rechargePlan = "200 SMS";
                                        rechargeAmount = 22;
                                    }
                                    case 3 -> {
                                        rechargePlan = "500 SMS";
                                        rechargeAmount = 52;
                                    }
                                    case 4 -> {
                                        rechargePlan = "1000 SMS";
                                        rechargeAmount = 105;
                                    }
                                    case 5 -> {
                                        rechargePlan = "2000 SMS";
                                        rechargeAmount = 210;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 5 -> viStatus = false;

                            default -> System.out.println("Invalid recharge type!");
                        }

                        if (viStatus) {
                            System.out.print("Another recharge type? (y/n): ");
                            viStatus = sc.next().equalsIgnoreCase("y");
                        }
                    }
                }

                // ================= BSNL =================

                case 4 -> {

                    provider = "BSNL";

                    boolean bsnlStatus = true;

                    while (bsnlStatus) {

                        System.out.println("\n1. Data Plans");
                        System.out.println("2. Unlimited Plans");
                        System.out.println("3. Talktime Plans");
                        System.out.println("4. SMS Plans");
                        System.out.println("5. Exit");

                        System.out.print("Choose recharge type: ");
                        int type = sc.nextInt();

                        switch (type) {

                            case 1 -> {
                                rechargeType = "Data Plans";

                                System.out.println("\nBSNL DATA PLANS");
                                System.out.println("1. ₹107 - 3GB Total, 35 Days");
                                System.out.println("2. ₹197 - 2GB/Day, 70 Days");
                                System.out.println("3. ₹247 - 2GB/Day, 35 Days");
                                System.out.println("4. ₹397 - 2GB/Day, 150 Days");
                                System.out.println("5. ₹797 - 2GB/Day, 300 Days");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "3GB Total - 35 Days";
                                        rechargeAmount = 107;
                                    }
                                    case 2 -> {
                                        rechargePlan = "2GB/Day - 70 Days";
                                        rechargeAmount = 197;
                                    }
                                    case 3 -> {
                                        rechargePlan = "2GB/Day - 35 Days";
                                        rechargeAmount = 247;
                                    }
                                    case 4 -> {
                                        rechargePlan = "2GB/Day - 150 Days";
                                        rechargeAmount = 397;
                                    }
                                    case 5 -> {
                                        rechargePlan = "2GB/Day - 300 Days";
                                        rechargeAmount = 797;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                if (plan >= 1 && plan <= 5) {
                                    paymentMode = payment(sc);
                                    if (!paymentMode.equals("CANCELLED")) {
                                        printReceipt(mobile, provider, rechargeType,
                                                rechargePlan, rechargeAmount, paymentMode);
                                    }
                                }
                            }

                            case 2 -> {
                                rechargeType = "Unlimited Plans";

                                System.out.println("\nBSNL UNLIMITED PLANS");
                                System.out.println("1. ₹147 - 28 Days");
                                System.out.println("2. ₹297 - 60 Days");
                                System.out.println("3. ₹497 - 90 Days");
                                System.out.println("4. ₹997 - 180 Days");
                                System.out.println("5. ₹1997 - 365 Days");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Unlimited - 28 Days";
                                        rechargeAmount = 147;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Unlimited - 60 Days";
                                        rechargeAmount = 297;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Unlimited - 90 Days";
                                        rechargeAmount = 497;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Unlimited - 180 Days";
                                        rechargeAmount = 997;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Unlimited - 365 Days";
                                        rechargeAmount = 1997;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                if (plan >= 1 && plan <= 5) {
                                    paymentMode = payment(sc);
                                    if (!paymentMode.equals("CANCELLED")) {
                                        printReceipt(mobile, provider, rechargeType,
                                                rechargePlan, rechargeAmount, paymentMode);
                                    }
                                }
                            }

                            case 3 -> {
                                rechargeType = "Talktime Plans";

                                System.out.println("\nBSNL TALKTIME PLANS");
                                System.out.println("1. ₹10");
                                System.out.println("2. ₹20");
                                System.out.println("3. ₹50");
                                System.out.println("4. ₹100");
                                System.out.println("5. ₹500");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "Talktime ₹10";
                                        rechargeAmount = 10;
                                    }
                                    case 2 -> {
                                        rechargePlan = "Talktime ₹20";
                                        rechargeAmount = 20;
                                    }
                                    case 3 -> {
                                        rechargePlan = "Talktime ₹50";
                                        rechargeAmount = 50;
                                    }
                                    case 4 -> {
                                        rechargePlan = "Talktime ₹100";
                                        rechargeAmount = 100;
                                    }
                                    case 5 -> {
                                        rechargePlan = "Talktime ₹500";
                                        rechargeAmount = 500;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 4 -> {
                                rechargeType = "SMS Plans";

                                System.out.println("\nBSNL SMS PLANS");
                                System.out.println("1. ₹10 - 100 SMS");
                                System.out.println("2. ₹20 - 200 SMS");
                                System.out.println("3. ₹50 - 500 SMS");
                                System.out.println("4. ₹100 - 1000 SMS");
                                System.out.println("5. ₹200 - 2000 SMS");

                                System.out.print("Select plan: ");
                                int plan = sc.nextInt();

                                switch (plan) {
                                    case 1 -> {
                                        rechargePlan = "100 SMS";
                                        rechargeAmount = 10;
                                    }
                                    case 2 -> {
                                        rechargePlan = "200 SMS";
                                        rechargeAmount = 20;
                                    }
                                    case 3 -> {
                                        rechargePlan = "500 SMS";
                                        rechargeAmount = 50;
                                    }
                                    case 4 -> {
                                        rechargePlan = "1000 SMS";
                                        rechargeAmount = 100;
                                    }
                                    case 5 -> {
                                        rechargePlan = "2000 SMS";
                                        rechargeAmount = 200;
                                    }
                                    default -> {
                                        System.out.println("Invalid plan!");
                                        continue;
                                    }
                                }

                                paymentMode = payment(sc);
                                if (!paymentMode.equals("CANCELLED")) {
                                    printReceipt(mobile, provider, rechargeType,
                                            rechargePlan, rechargeAmount, paymentMode);
                                }
                            }

                            case 5 -> bsnlStatus = false;

                            default -> System.out.println("Invalid recharge type!");
                        }

                        if (bsnlStatus) {
                            System.out.print("Another recharge type? (y/n): ");
                            bsnlStatus = sc.next().equalsIgnoreCase("y");
                        }
                    }
                }
            }

            if (network >= 1 && network <= 4) {
                System.out.print("\nDo you want to recharge another number? (y/n): ");
                exitStatus = sc.next().equalsIgnoreCase("y");
            }

        } while (exitStatus);

        System.out.println("\nApplication Closed.");
        sc.close();
    }


    // ================= PAYMENT METHOD =================

    public static String payment(Scanner sc) {

        boolean modeStatus = true;
        String paymentMode = "";

        while (modeStatus) {

            System.out.println("\n========== PAYMENT OPTIONS ==========");
            System.out.println("1. UPI");
            System.out.println("2. Debit Card");
            System.out.println("3. Credit Card");
            System.out.println("4. Wallet");
            System.out.println("5. Exit");

            System.out.print("Select payment mode: ");
            int mode = sc.nextInt();

            switch (mode) {

                case 1 -> {
                    paymentMode = "UPI";
                    modeStatus = false;
                }

                case 2 -> {
                    paymentMode = "Debit Card";
                    modeStatus = false;
                }

                case 3 -> {
                    paymentMode = "Credit Card";
                    modeStatus = false;
                }

                case 4 -> {
                    paymentMode = "Wallet";
                    modeStatus = false;
                }

                case 5 -> {
                    paymentMode = "CANCELLED";
                    modeStatus = false;
                }

                default -> System.out.println("Invalid payment mode!");
            }
        }

        return paymentMode;
    }


    // ================= RECEIPT METHOD =================

    public static void printReceipt(
            String mobile,
            String provider,
            String rechargeType,
            String rechargePlan,
            int rechargeAmount,
            String paymentMode) {

        System.out.println("\n========== RECHARGE RECEIPT ==========");
        System.out.println("Mobile Number : " + mobile);
        System.out.println("Provider      : " + provider);
        System.out.println("Recharge Type : " + rechargeType);
        System.out.println("Recharge Plan : " + rechargePlan);
        System.out.println("Amount        : ₹" + rechargeAmount);
        System.out.println("Payment Mode  : " + paymentMode);
        System.out.println("Status        : SUCCESSFUL");
        System.out.println("======================================");
    }
}
