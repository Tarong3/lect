import java.util.ArrayList;
import java.util.Scanner;

public class budget_261230 {
    static final Scanner sc = new Scanner(System.in);

    public static int getInt() {
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.print("정수만 입력해 주세요 > ");
                sc.nextLine();

                continue;
            }

            int num = sc.nextInt();
            sc.nextLine();

            return num;
        }
    }

    public static int getMenu() {
        System.out.println("[1] 작성 / [2] 조회 / [3] 수정 / [4] 삭제 / [5] 종료");
        System.out.print("원하는 기능을 입력하세요 > ");

        return getInt();
    }

    public static void add(ArrayList<String[]> budget) {
        System.out.println("[작성] 날짜를 YYMMDD 형식으로 입력해 주세요.");
        System.out.print(" > ");

        int intDate = getInt();
        String strDate = Integer.toString(intDate);

        System.out.println("구매한 제품명을 입력해 주세요.");
        String prod = sc.nextLine();

        System.out.println("제품의 가격을 입력해 주세요.");

        int intPrice;

        while (true) {
            intPrice = getInt();

            if (intPrice > 0)
                break;

            System.out.println("0원 초과의 금액을 입력해 주세요.");
        }
        String strPrice = Integer.toString(intPrice);

        String[] newBuy = {strDate, prod, strPrice};

        budget.add(newBuy);
    }

    public static void addByParameter(ArrayList<String[]> budget,
                                      int intDate, String prod, int intPrice) {
        String strDate = Integer.toString(intDate);
        String strPrice = Integer.toString(intPrice);

        String[] newBuy = {strDate, prod, strPrice};

        budget.add(newBuy);
    }

    public static void view(ArrayList<String[]> budget) {
        int total = 0;
        int idx = 1;

        System.out.println("[조회] 날짜를 YYMMDD 형식으로 입력해 주세요.");
        System.out.print(" > ");

        int intDate = getInt();
        String strDate = Integer.toString(intDate);

        for (int i = 0; i < budget.size(); i++) {
            if (strDate.equals(budget.get(i)[0])) {
                System.out.printf("(%d) %s / %s원\n", idx++, budget.get(i)[1], budget.get(i)[2]);

                total += Integer.parseInt(budget.get(i)[2]);
            }
        }

        if (total == 0) {
            System.out.println("날짜에 해당하는 기록이 없습니다.");
        }
        else {
            System.out.println(strDate + " 총 소비 : " + total + "원");
        }

        System.out.println();
    }

    public static void edit(ArrayList<String[]> budget) {
        int idx = 1;
        int total = 0;
        int editIdx;

        System.out.println("[수정] 날짜를 YYMMDD 형식으로 입력해 주세요.");
        System.out.print(" > ");

        int intDate = getInt();
        String strDate = Integer.toString(intDate);

        for (int i = 0; i < budget.size(); i++) {
            if (strDate.equals(budget.get(i)[0])) {
                System.out.printf("(%d) %s / %s원\n", idx++, budget.get(i)[1], budget.get(i)[2]);

                total += Integer.parseInt(budget.get(i)[2]);
            }
        }

        if (total == 0) {
            System.out.println("날짜에 해당하는 기록이 없습니다.");
            return;
        }

        System.out.println("수정하고자 하는 기록의 번호를 입력해 주세요.");
        System.out.print(" > ");

        while (true) {
            editIdx = getInt();

            if (editIdx >= 1 && editIdx < idx) {
                break;
            } else {
                System.out.println("올바른 번호를 입력해 주세요.");
            }
        }

        idx = 1;
        int intPrice;
        String strPrice;

        for (int i = 0; i < budget.size(); i++) {
            if (strDate.equals(budget.get(i)[0])) {
                if (idx == editIdx)
                {
                    System.out.println("변경할 제품 이름을 입력해 주세요. 현재 : " + budget.get(i)[1]);
                    System.out.print(" > ");
                    budget.get(i)[1] = sc.nextLine();

                    System.out.println("변경할 제품 가격을 입력해 주세요. 현재 : " + budget.get(i)[2] + "원");
                    System.out.print(" > ");

                    while (true) {
                        intPrice = getInt();

                        if (intPrice > 0)
                            break;

                        System.out.println("0원 초과의 금액을 입력해 주세요.");
                    }
                    strPrice = Integer.toString(intPrice);
                    budget.get(i)[2] = strPrice;
                }

                idx++;
            }
        }

        System.out.println();
    }

    public static void delete(ArrayList<String[]> budget) {
        int idx = 1;
        int total = 0;

        System.out.println("[삭제] 날짜를 YYMMDD 형식으로 입력해 주세요.");
        System.out.print(" > ");

        int intDate = getInt();
        String strDate = Integer.toString(intDate);

        for (int i = 0; i < budget.size(); i++) {
            if (strDate.equals(budget.get(i)[0])) {
                System.out.printf("(%d) %s / %s원\n", idx++, budget.get(i)[1], budget.get(i)[2]);

                total += Integer.parseInt(budget.get(i)[2]);
            }
        }

        if (total == 0) {
            System.out.println("날짜에 해당하는 기록이 없습니다.");
            return;
        }

        System.out.println("[1] 날짜 삭제 / [2] 특정 기록 삭제");
        while (true) {
            switch (getInt()) {
                case 1:
                    deleteDate(budget, strDate);
                    return;
                case 2:
                    deleteOne(budget, strDate, idx);
                    return;
                default:
                    System.out.println("올바른 번호를 입력해 주세요.");
            }
        }
    }

    public static void deleteDate(ArrayList<String[]> budget, String strDate) {
        for (int i = budget.size() - 1; i >= 0; i--) {
            if (strDate.equals(budget.get(i)[0])) {
                budget.remove(i);
            }
        }

        System.out.println();
    }

    public static void deleteOne(ArrayList<String[]> budget, String strDate, int idx) {
        int delIdx;

        System.out.println("삭제하고자 하는 기록의 번호를 입력해 주세요.");
        System.out.print(" > ");

        while (true) {
            delIdx = getInt();

            if (delIdx >= 1 && delIdx < idx) {
                break;
            } else {
                System.out.println("올바른 번호를 입력해 주세요.");
            }
        }

        idx = 1;
        for (int i = 0; i < budget.size(); i++) {
            if (strDate.equals(budget.get(i)[0])) {
                if (idx == delIdx)
                {
                    budget.remove(i);
                }

                idx++;
            }
        }

        System.out.println();
    }

    public static void printAll(ArrayList<String[]> budget) {
        System.out.println("============== 현재 가계부 ==============");
        for (int i = 0; i < budget.size(); i++) {
            System.out.printf("날짜 %s / 제품명 %s / 가격 %s원\n", budget.get(i)[0], budget.get(i)[1], budget.get(i)[2]);
        }

        System.out.println();
    }

    public static void run(ArrayList<String[]> budget) {
        System.out.println("================ 가계부 ================");

        while (true) {
            switch (getMenu()) {
                case 5:
                    System.out.println("가계부를 종료합니다.");
                    return;
                case 1:
                    add(budget);
                    break;
                case 2:
                    view(budget);
                    break;
                case 3:
                    edit(budget);
                    break;
                case 4:
                    delete(budget);
                    break;
                case 6:
                    printAll(budget);
                    break;
                default:
                    System.out.println("이상하다? 이상하다? 이상하다? 이상하다?\n");
            }
        }
    }

    static void main(String[] args) {
        ArrayList<String[]> budget = new ArrayList<>();

        addByParameter(budget, 1201, "문준협", 2000);
        addByParameter(budget, 1214, "홍세민", 3500);
        addByParameter(budget, 1201, "이종엽", 100);
        addByParameter(budget, 1214, "박상현", 10000);
        addByParameter(budget, 1231, "정원영", 2500000);
        addByParameter(budget, 1214, "이서택", 7000);

        run(budget);
    }
}
