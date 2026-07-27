package com.bytedance.pangle.res.j;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final Logger m = Logger.getLogger(j.class.getName());
    private final ae cw;
    private final byte[] j;
    private final up r;
    private C0267j up;
    private final tl xt;

    /* JADX INFO: renamed from: com.bytedance.pangle.res.j.j$j, reason: collision with other inner class name */
    public static class C0267j {
        public final int cw;
        public final short j;
        public final int r;
        public final int up;
        public final int xt;

        public C0267j(short s, int i, int i2, int i3) {
            this.j = s;
            this.xt = i;
            this.cw = i2;
            this.r = i3;
            this.up = i3 + i2;
        }

        public static C0267j j(ae aeVar, up upVar) throws IOException {
            int iJ = upVar.j();
            try {
                return new C0267j(aeVar.readShort(), aeVar.readShort(), aeVar.readInt(), iJ);
            } catch (EOFException unused) {
                return new C0267j((short) -1, 0, 0, upVar.j());
            }
        }
    }

    public j(byte[] bArr, tl tlVar) {
        up upVar = new up(new ByteArrayInputStream(bArr));
        this.r = upVar;
        this.cw = new ae(new g(upVar));
        this.j = bArr;
        this.xt = tlVar;
    }

    private void ae() throws IOException {
        if (this.cw.readShort() < 0) {
            throw new RuntimeException("Entry size is under 0 bytes.");
        }
        short s = this.cw.readShort();
        this.cw.readInt();
        if ((s & 1) == 0) {
            g();
        } else {
            tl();
        }
    }

    private void cw() throws IOException {
        xt(515);
        int i = this.cw.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.cw.readInt();
            this.cw.skipBytes(256);
        }
        while (qv().j == 513) {
            r();
        }
    }

    private void g() throws IOException {
        this.cw.j((short) 8);
        this.cw.j((byte) 0);
        byte b2 = this.cw.readByte();
        int iJ = qv.j(this.cw);
        int i = this.cw.readInt();
        if (b2 == 1) {
            qv.j(this.j, i, iJ, this.xt);
        }
        if (b2 == 2) {
            qv.j(this.j, i, iJ, this.xt);
        }
    }

    private void m() throws IOException {
        xt(513);
        this.cw.readUnsignedByte();
        this.cw.readByte();
        this.cw.skipBytes(2);
        int i = this.cw.readInt();
        int i2 = this.cw.readInt();
        oq();
        int i3 = (this.up.r + i2) - (i * 4);
        if (i3 != this.r.j()) {
            m.warning("Invalid data detected. Skipping: " + (i3 - this.r.j()) + " byte(s)");
            this.cw.skipBytes(i3 - this.r.j());
        }
        int[] iArrJ = this.cw.j(i);
        HashSet hashSet = new HashSet();
        for (int i4 : iArrJ) {
            if (i4 != -1 && !hashSet.contains(Integer.valueOf(i4))) {
                ae();
                hashSet.add(Integer.valueOf(i4));
            }
        }
    }

    private void oq() throws IOException {
        int i = this.cw.readInt();
        int i2 = 28;
        if (i < 28) {
            throw new RuntimeException("Config size < 28");
        }
        this.cw.readShort();
        this.cw.readShort();
        this.cw.readByte();
        this.cw.readByte();
        this.cw.readByte();
        this.cw.readByte();
        this.cw.readByte();
        this.cw.readByte();
        this.cw.readUnsignedShort();
        this.cw.readByte();
        this.cw.readByte();
        this.cw.readByte();
        this.cw.skipBytes(1);
        this.cw.readShort();
        this.cw.readShort();
        this.cw.readShort();
        this.cw.skipBytes(2);
        if (i >= 32) {
            this.cw.readByte();
            this.cw.readByte();
            this.cw.readShort();
            i2 = 32;
        }
        if (i >= 36) {
            this.cw.readShort();
            this.cw.readShort();
            i2 = 36;
        }
        if (i >= 48) {
            j(4).toCharArray();
            j(8).toCharArray();
            i2 = 48;
        }
        if (i >= 52) {
            this.cw.readByte();
            this.cw.readByte();
            this.cw.skipBytes(2);
            i2 = 52;
        }
        if (i >= 56) {
            this.cw.skipBytes(4);
            i2 = 56;
        }
        int i3 = i - 56;
        if (i3 > 0) {
            byte[] bArr = new byte[i3];
            i2 += i3;
            this.cw.readFully(bArr);
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (bigInteger.equals(BigInteger.ZERO)) {
                m.fine(String.format("Config flags size > %d, but exceeding bytes are all zero, so it should be ok.", 56));
            } else {
                m.warning(String.format("Config flags size > %d. Size = %d. Exceeding bytes: 0x%X.", 56, Integer.valueOf(i), bigInteger));
            }
        }
        int i4 = i - i2;
        if (i4 > 0) {
            this.cw.skipBytes(i4);
        }
    }

    private C0267j qv() throws IOException {
        C0267j c0267jJ = C0267j.j(this.cw, this.r);
        this.up = c0267jJ;
        return c0267jJ;
    }

    private void r() throws IOException {
        up();
        short s = qv().j;
        while (s == 514) {
            up();
            s = qv().j;
        }
        while (s == 513) {
            m();
            if (this.r.j() < this.up.up) {
                m.warning("Unknown data detected. Skipping: " + (this.up.up - this.r.j()) + " byte(s)");
                up upVar = this.r;
                upVar.skip((long) (this.up.up - upVar.j()));
            }
            s = qv().j;
        }
    }

    private void tl() throws IOException {
        int iJ = qv.j(this.cw);
        qv.j(this.j, this.cw.readInt(), iJ, this.xt);
        int i = this.cw.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            int iJ2 = qv.j(this.cw);
            qv.j(this.j, this.cw.readInt(), iJ2, this.xt);
            g();
        }
    }

    private void up() throws IOException {
        xt(514);
        this.cw.readUnsignedByte();
        this.cw.skipBytes(3);
        this.cw.skipBytes(this.cw.readInt() * 4);
    }

    private void xt() throws IOException {
        xt(512);
        this.cw.readInt();
        this.cw.skipBytes(256);
        this.cw.j();
        this.cw.j();
        this.cw.j();
        this.cw.j();
        if (this.up.xt == 288 && this.cw.readInt() > 0) {
            throw new RuntimeException("don't support");
        }
        vl.j(this.cw);
        vl.j(this.cw);
        qv();
        boolean z = true;
        while (z) {
            short s = this.up.j;
            if (s == 514) {
                r();
            } else if (s != 515) {
                z = false;
            } else {
                cw();
            }
        }
    }

    public void j() throws IOException {
        cw(2);
        int i = this.cw.readInt();
        vl.j(this.cw);
        qv();
        for (int i2 = 0; i2 < i; i2++) {
            xt();
        }
    }

    private String j(int i) throws IOException {
        int i2;
        short s;
        StringBuilder sb = new StringBuilder(16);
        while (true) {
            i2 = i - 1;
            if (i == 0 || this.cw.readByte() == 0) {
                break;
            }
            sb.append((char) s);
            i = i2;
        }
        this.cw.skipBytes(i2);
        return sb.toString();
    }

    private void cw(int i) throws IOException {
        qv();
        xt(i);
    }

    private void xt(int i) {
        if (this.up.j != i) {
            throw new RuntimeException(String.format("Invalid chunk type: expected=0x%08x, got=0x%08x", Integer.valueOf(i), Short.valueOf(this.up.j)));
        }
    }
}
