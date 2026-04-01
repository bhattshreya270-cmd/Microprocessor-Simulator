public class ALU {

    private CPU cpu;

    public ALU(CPU cpu) {
        this.cpu = cpu;
    }

    // 8-bit addition with carry
    public void add(int value) {

        int sum = cpu.reg.A + value;

        if (sum > 255) {
            cpu.carry = true;
            sum = sum & 0xFF; // keep only 8 bits
        } else {
            cpu.carry = false;
        }

        cpu.reg.A = sum;
    }
}