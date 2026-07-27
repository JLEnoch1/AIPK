package com.bytedance.pangle.m;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class tl implements Closeable {
    private xt[] cw;
    private final FileInputStream j;
    private cw[] r;
    private final Map<String, cw> up = new HashMap();
    private j xt;

    private static class cw {
        public final int ae;
        public final long cw;
        public final long g;
        public final int j;
        public final long m;
        public final long oq;
        public String qv;
        public final long r;
        public final int tl;
        public final long up;
        public final int xt;

        private cw(ByteBuffer byteBuffer, int i) throws IOException {
            if (i == 1) {
                this.j = byteBuffer.getInt();
                this.xt = byteBuffer.getInt();
                this.cw = byteBuffer.getInt();
                this.r = byteBuffer.getInt();
                this.up = byteBuffer.getInt();
                this.m = byteBuffer.getInt();
                this.ae = byteBuffer.getInt();
                this.tl = byteBuffer.getInt();
                this.g = byteBuffer.getInt();
                this.oq = byteBuffer.getInt();
            } else {
                if (i != 2) {
                    throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
                }
                this.j = byteBuffer.getInt();
                this.xt = byteBuffer.getInt();
                this.cw = byteBuffer.getLong();
                this.r = byteBuffer.getLong();
                this.up = byteBuffer.getLong();
                this.m = byteBuffer.getLong();
                this.ae = byteBuffer.getInt();
                this.tl = byteBuffer.getInt();
                this.g = byteBuffer.getLong();
                this.oq = byteBuffer.getLong();
            }
            this.qv = null;
        }
    }

    private static class j {
        public final long ae;
        public final short cw;
        public final short g;
        public final byte[] j;
        public final short jy;
        public final long m;
        public final short oq;
        public final short qv;
        public final int r;
        public final int tl;
        public final long up;
        public final short vl;
        public final short ws;
        public final short xt;

        private j(FileChannel fileChannel) throws IOException {
            byte[] bArr = new byte[16];
            this.j = bArr;
            fileChannel.position(0L);
            fileChannel.read(ByteBuffer.wrap(bArr));
            if (bArr[0] != 127 || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                throw new IOException(String.format("bad elf magic: %x %x %x %x.", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3])));
            }
            tl.xt(bArr[4], 1, 2, "bad elf class: " + ((int) bArr[4]));
            tl.xt(bArr[5], 1, 2, "bad elf data encoding: " + ((int) bArr[5]));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr[4] == 1 ? 36 : 48);
            byteBufferAllocate.order(bArr[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
            tl.xt(fileChannel, byteBufferAllocate, "failed to read rest part of ehdr.");
            this.xt = byteBufferAllocate.getShort();
            this.cw = byteBufferAllocate.getShort();
            int i = byteBufferAllocate.getInt();
            this.r = i;
            tl.xt(i, 1, 1, "bad elf version: " + i);
            byte b2 = bArr[4];
            if (b2 == 1) {
                this.up = byteBufferAllocate.getInt();
                this.m = byteBufferAllocate.getInt();
                this.ae = byteBufferAllocate.getInt();
            } else {
                if (b2 != 2) {
                    throw new IOException("Unexpected elf class: " + ((int) bArr[4]));
                }
                this.up = byteBufferAllocate.getLong();
                this.m = byteBufferAllocate.getLong();
                this.ae = byteBufferAllocate.getLong();
            }
            this.tl = byteBufferAllocate.getInt();
            this.g = byteBufferAllocate.getShort();
            this.oq = byteBufferAllocate.getShort();
            this.qv = byteBufferAllocate.getShort();
            this.vl = byteBufferAllocate.getShort();
            this.jy = byteBufferAllocate.getShort();
            this.ws = byteBufferAllocate.getShort();
        }
    }

    private static class xt {
        public final long ae;
        public final long cw;
        public final int j;
        public final long m;
        public final long r;
        public final long tl;
        public final long up;
        public final int xt;

        private xt(ByteBuffer byteBuffer, int i) throws IOException {
            if (i == 1) {
                this.j = byteBuffer.getInt();
                this.cw = byteBuffer.getInt();
                this.r = byteBuffer.getInt();
                this.up = byteBuffer.getInt();
                this.m = byteBuffer.getInt();
                this.ae = byteBuffer.getInt();
                this.xt = byteBuffer.getInt();
                this.tl = byteBuffer.getInt();
                return;
            }
            if (i != 2) {
                throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
            }
            this.j = byteBuffer.getInt();
            this.xt = byteBuffer.getInt();
            this.cw = byteBuffer.getLong();
            this.r = byteBuffer.getLong();
            this.up = byteBuffer.getLong();
            this.m = byteBuffer.getLong();
            this.ae = byteBuffer.getLong();
            this.tl = byteBuffer.getLong();
        }
    }

    private tl(File file) throws IOException {
        cw[] cwVarArr;
        this.xt = null;
        this.cw = null;
        this.r = null;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.j = fileInputStream;
        FileChannel channel = fileInputStream.getChannel();
        this.xt = new j(channel);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
        byteBufferAllocate.limit(this.xt.oq);
        byteBufferAllocate.order(this.xt.j[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        channel.position(this.xt.m);
        this.cw = new xt[this.xt.qv];
        for (int i = 0; i < this.cw.length; i++) {
            xt(channel, byteBufferAllocate, "failed to read phdr.");
            this.cw[i] = new xt(byteBufferAllocate, this.xt.j[4]);
        }
        channel.position(this.xt.ae);
        byteBufferAllocate.limit(this.xt.vl);
        this.r = new cw[this.xt.jy];
        int i2 = 0;
        while (true) {
            cwVarArr = this.r;
            if (i2 >= cwVarArr.length) {
                break;
            }
            xt(channel, byteBufferAllocate, "failed to read shdr.");
            this.r[i2] = new cw(byteBufferAllocate, this.xt.j[4]);
            i2++;
        }
        short s = this.xt.ws;
        if (s > 0) {
            ByteBuffer byteBufferJ = j(cwVarArr[s]);
            for (cw cwVar : this.r) {
                byteBufferJ.position(cwVar.j);
                String strJ = j(byteBufferJ);
                cwVar.qv = strJ;
                this.up.put(strJ, cwVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(FileChannel fileChannel, ByteBuffer byteBuffer, String str) throws IOException {
        byteBuffer.rewind();
        int i = fileChannel.read(byteBuffer);
        if (i == byteBuffer.limit()) {
            byteBuffer.flip();
            return;
        }
        throw new IOException(str + " Rest bytes insufficient, expect to read " + byteBuffer.limit() + " bytes but only " + i + " bytes were read.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j.close();
        this.up.clear();
        this.cw = null;
        this.r = null;
    }

    public static boolean j(File file) {
        try {
            com.bytedance.pangle.util.ae.j(new tl(file));
            return true;
        } catch (IOException unused) {
            com.bytedance.pangle.util.ae.j((Closeable) null);
            return false;
        } catch (Throwable th) {
            com.bytedance.pangle.util.ae.j((Closeable) null);
            throw th;
        }
    }

    private static String j(ByteBuffer byteBuffer) {
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position();
        while (byteBuffer.hasRemaining() && bArrArray[byteBuffer.position()] != 0) {
            byteBuffer.position(byteBuffer.position() + 1);
        }
        byteBuffer.position(byteBuffer.position() + 1);
        return new String(bArrArray, iPosition, (byteBuffer.position() - iPosition) - 1, Charset.forName("ASCII"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(int i, int i2, int i3, String str) throws IOException {
        if (i < i2 || i > i3) {
            throw new IOException(str);
        }
    }

    private ByteBuffer j(cw cwVar) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) cwVar.m);
        this.j.getChannel().position(cwVar.up);
        xt(this.j.getChannel(), byteBufferAllocate, "failed to read section: " + cwVar.qv);
        return byteBufferAllocate;
    }
}
