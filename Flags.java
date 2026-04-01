public class Flags {

    boolean Z; // Zero
    boolean CY; // Carry
    boolean S; // Sign
    boolean P; // Parity

    public void update(int result) {
        Z = (result & 0xFF) == 0;
        S = (result & 0x80) != 0;
        P = Integer.bitCount(result & 0xFF) % 2 == 0;
    }
}