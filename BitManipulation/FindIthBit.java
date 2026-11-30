
public class FindIthBit {
    public static void main(String args[]) {
        int num = 0b0101110;
        int i = 2;

        int result = Bit(num, i);

        System.out.println(result);
    }

    private static int Bit(int num, int i) {
        int mask = 1 << i;

        int ans = num & mask;

        if (ans == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
