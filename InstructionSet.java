import java.util.List;

public class InstructionSet {

    public static void execute(List<String> program, CPU cpu) {

        int pc = 0; // Program Counter

        while (pc < program.size()) {

            String line = program.get(pc).trim();

            if (line.isEmpty()) {
                pc++;
                continue;
            }

            String[] parts = line.split("\\s+");
            String instruction = parts[0];

            switch (instruction) {

                case "LXI":
                    // LXI H 2500
                    if (parts[1].equals("H")) {
                        cpu.reg.HL = Integer.parseInt(parts[2], 16);
                    }
                    pc++;
                    break;

                case "MVI":
                    // MVI B 00
                    if (parts[1].equals("B")) {
                        cpu.reg.B = Integer.parseInt(parts[2], 16);
                    }
                    pc++;
                    break;

                case "MOV":
                    // MOV A M
                    if (parts[1].equals("A") && parts[2].equals("M")) {
                        cpu.reg.A = cpu.memory.read(cpu.reg.HL);
                    }
                    // MOV M A
                    else if (parts[1].equals("M") && parts[2].equals("A")) {
                        cpu.memory.write(cpu.reg.HL, cpu.reg.A);
                    }
                    // MOV M B
                    else if (parts[1].equals("M") && parts[2].equals("B")) {
                        cpu.memory.write(cpu.reg.HL, cpu.reg.B);
                    }
                    pc++;
                    break;

                case "INX":
                    // INX H
                    if (parts[1].equals("H")) {
                        cpu.reg.HL++;
                    }
                    pc++;
                    break;

                case "ADD":
                    // ADD M (uses ALU now)
                    if (parts[1].equals("M")) {
                        int value = cpu.memory.read(cpu.reg.HL);
                        cpu.alu.add(value);
                    }
                    pc++;
                    break;

                case "JNC":
                    // Jump using line number
                    int lineNumber = Integer.parseInt(parts[1]);

                    if (!cpu.carry) {
                        pc = lineNumber;
                    } else {
                        pc++;
                    }
                    break;

                case "INR":
                    // INR B
                    if (parts[1].equals("B")) {
                        cpu.reg.B = (cpu.reg.B + 1) & 0xFF;
                    }
                    pc++;
                    break;

                case "HLT":
                    System.out.println("Program Halted");
                    return;

                default:
                    System.out.println("Unknown instruction: " + line);
                    pc++;
            }
        }
    }
}