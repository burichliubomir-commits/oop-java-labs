package L09.P2;

import java.io.*;

public class Typpotik {
    public static void main(String[] args) throws Exception {
        try {
            DataOutputStream out = new DataOutputStream(new FileOutputStream("f1.txt"));
            out.writeBoolean(true);
            out.writeChar('A');
            out.writeByte(126);
            out.writeShort(658);
            out.writeInt(6732);
            out.writeLong(1234567890);
            out.writeFloat(5.895f);
            out.writeDouble(1.234567);
            out.flush();
            out.close();

            DataInputStream in = new DataInputStream(new FileInputStream("f1.txt"));
            System.out.println(in.readBoolean());
            System.out.println(in.readChar());
            System.out.println(in.readByte());
            System.out.println(in.readShort());
            System.out.println(in.readInt());
            System.out.println(in.readLong());
            System.out.println(in.readFloat());
            System.out.println(in.readDouble());
            in.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}