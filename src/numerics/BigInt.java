package numerics;

public class BigInt {

    private final long partial;

    // TODO: Write tests for this
    public static BigInt parse(String s) {
        return new BigInt(0L);
    }

    // TODO: Write tests for this
    public BigInt(long num) {
        this.partial = Long.MIN_VALUE;
    }

    private BigInt(byte signum, byte[] bytes) {
        this.partial = Long.MAX_VALUE;
    }

}
