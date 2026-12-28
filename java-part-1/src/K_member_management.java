import java.util.Scanner;

public class K_member_management {
    static final Scanner scint = new Scanner(System.in);
    static int totalCount = 0;
    static int memberCount = 0;

    public static int getInt() {
        System.out.print("> ");

        while (true) {
            if (!scint.hasNextInt()) {
                System.out.println("숫자만 입력해 주세요.");
                String next = scint.nextLine();

                continue;
            }

            return scint.nextInt();
        }
    }

    public static int printPricePlan() {
        System.out.println("[요금제를 선택하세요]");
        System.out.println("[1] Lite : 10명 / [2] Basic : 20명 / [3] Premium : 30명");

        return getInt();
    }

    public static int printMenu() {
        /*
        [수행할 업무를 선택하세요 - 현재 회원수 : 0/20]
        [1]회원추가 [2]회원조회(메일) [3]회원조회(이름)
        [4]회원전체조회 [5]회원정보 수정 [6]회원삭제
        [7]프로그램 종료
         */

        System.out.printf("\n[수행할 업무를 선택하세요 - 현재 회원수 : %d/%d]\n", memberCount, totalCount);
        System.out.println("[1] 회원추가 / [2] 회원조회(메일) / [3] 회원조회(이름)");
        System.out.println("[4] 회원전체조회 / [5] 회원정보 수정 / [6] 회원삭제");
        System.out.println("[7] 프로그램 종료");

        return getInt();
    }

    public static boolean checkEmail(String[][] members, String email) {
        for (int i = 0; i < memberCount; i++) {
            // String str = "Hello";
            // null.equals(str) -> error
            // str.equals(null) -> 괜찮음

            if (email.equals(members[i][1])) {
                return true;
            }
        }

        return false;
    }

    public static void addMember(String[][] members) {
        if (memberCount >= totalCount) {
            System.out.println("회원이 꽉 찼습니다.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("새로운 회원 정보를 입력합니다.");
        System.out.println("이름을 입력해 주세요.");
        String name = sc.nextLine();
        System.out.println("이메일을 입력해 주세요.");
        String email = sc.nextLine();
        System.out.println("연락처를 입력해 주세요.");
        String phone = sc.nextLine();

        if (checkEmail(members, email)) {
            System.out.println("이미 존재하는 회원입니다.");
            return;
        }


        members[memberCount][0] = name;
        members[memberCount][1] = email;
        members[memberCount][2] = phone;

        memberCount++;

    }

    public static void selectByEmail(String[][] members) {
        Scanner sc = new Scanner(System.in);

        System.out.println("[조회] 이메일로 회원을 검색합니다.");
        String email = sc.nextLine();

        for (int i = 0; i < memberCount; i++) {
            if (email.equals(members[i][1])) {
                System.out.printf("[이름] %s, [이메일] %s, [연락처] %s \n",
                        members[i][0], members[i][1], members[i][2]);

                return;
            }
        }

        System.out.println("등록되지 않은 이메일입니다.");
    }

    public static void selectByName(String[][] members) {
        Scanner sc = new Scanner(System.in);

        System.out.println("[조회] 이름으로 회원을 검색합니다.");
        String name = sc.nextLine();
        int nameCount = 0;

        for (int i = 0; i < memberCount; i++) {
            if (name.equals(members[i][0])) {
                System.out.printf("[이름] %s, [이메일] %s, [연락처] %s \n",
                        members[i][0], members[i][1], members[i][2]);

                nameCount++;
            }
        }

        if (nameCount == 0)
            System.out.println("등록되지 않은 회원입니다.");
    }

    public static void selectAll(String[][] members) {
        for (int i = 0; i < memberCount; i++) {
            System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n",
                    members[i][0], members[i][1], members[i][2]);
        }
    }

    public static void updateMember(String[][] members) {
        Scanner sc = new Scanner(System.in);

        System.out.println("[수정] 이메일을 입력해 주세요.");
        String email = sc.nextLine();
        int idx = -1;

        if (!checkEmail(members, email)) {
            System.out.println("존재하지 않는 회원입니다.");
            return;
        }

        for (int i = 0; i < memberCount; i++) {
            if (email.equals(members[i][1])) {
                idx = i;
                break;
            }
        }

        System.out.println("변경할 이름을 입력해 주세요.");
        members[idx][0] = sc.nextLine();
        System.out.println("변경할 이메일을 입력해 주세요.");
        members[idx][1] = sc.nextLine();
        System.out.println("변경할 연락처를 입력해 주세요.");
        members[idx][2] = sc.nextLine();

        System.out.printf("수정된 정보 : [이름] %s, [이메일] %s, [연락처] %s",
                members[idx][0], members[idx][1], members[idx][2]);
    }

    public static void deleteMember(String[][] members) {
        Scanner sc = new Scanner(System.in);

        System.out.println("[삭제] 이메일을 입력해 주세요.");
        String email = sc.nextLine();
        int idx = -1;

        if (!checkEmail(members, email)) {
            System.out.println("존재하지 않는 회원입니다.");
            return;
        }

        for (int i = 0; i < memberCount; i++) {
            if (email.equals(members[i][1]))
                idx = i;
        }

        for (int i = idx; i < memberCount - 1; i++) {
            for (int j = 0; j < 3; j++) {
                members[i][j] = members[i + 1][j];
            }
        }

        memberCount--;

        for (int i = 0; i < 3; i++)
            members[memberCount][i] = null;
    }

    public static void run(){
        int pricePlan = printPricePlan();
        totalCount = pricePlan * 10;

        String[][] members = new String[totalCount][3];
        System.out.println(totalCount);

        while (true) {
            int menu = printMenu();

            switch (menu) {
                case 1:
                    addMember(members);
                    break;
                case 2:
                    selectByEmail(members);
                    break;
                case 3:
                    selectByName(members);
                    break;
                case 4:
                    selectAll(members);
                    break;
                case 5:
                    updateMember(members);
                    break;
                case 6:
                    deleteMember(members);
                    break;
                case 7:
                    System.out.println("이용해 주셔서 감사합니다.");
                    return;
                default:
                    System.out.println("잘못 눌렀습니다.");

            }
        }
    }

    static void main(String[] args) {
        run();
    }
}
