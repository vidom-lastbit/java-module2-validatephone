public class PhoneNumberExampleTest {
    private static PhoneNumberExample phoneNumberExample;
    public static final String[] VALID_PHONE = new String[]{"(84)-(0978489648)", "(01)-(0123456789)", "(99)-(0000000000)"};
    public static final String[] INVALID_PHONE = new String[]{"(a8)-(22222222)", "(84)-(22b22222)", "(84)-(9978489648)", "(84)-(012345678)", "84-0978489648"};

    public static void main(String args[]) {
        phoneNumberExample = new PhoneNumberExample();
        System.out.println("--- Kiểm thử Số Điện Thoại Hợp Lệ ---");
        for (String phone : VALID_PHONE) {
            boolean isvalid = phoneNumberExample.validate(phone);
            System.out.println("Số điện thoại " + phone + " hợp lệ: " + isvalid);
        }
        System.out.println("\n--- Kiểm thử Số Điện Thoại KHÔNG Hợp Lệ ---");
        for (String phone : INVALID_PHONE) {
            boolean isvalid = phoneNumberExample.validate(phone);
            System.out.println("Số điện thoại " + phone + " hợp lệ: " + isvalid);
        }
    }
}