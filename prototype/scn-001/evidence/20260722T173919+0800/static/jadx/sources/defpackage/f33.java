package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class f33 implements Closeable, Iterable<byte[]> {
    private static final byte[] m = new byte[4096];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RandomAccessFile f20681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final File f20682b;
    long d;
    int e;
    b f;
    private b g;
    private final boolean j;
    private final int k;
    boolean l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f20683c = 32;
    private final byte[] h = new byte[32];
    int i = 0;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final File f20684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f20685b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20686c = -1;

        public a(File file) {
            if (file == null) {
                throw new NullPointerException("file == null");
            }
            this.f20684a = file;
        }

        public f33 a() throws IOException {
            RandomAccessFile randomAccessFileU = f33.U(this.f20684a);
            try {
                return new f33(this.f20684a, randomAccessFileU, this.f20685b, this.f20686c);
            } catch (Throwable th) {
                randomAccessFileU.close();
                throw th;
            }
        }

        public a b(int i) {
            this.f20686c = i;
            return this;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final b f20687c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f20688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f20689b;

        b(long j, int i) {
            this.f20688a = j;
            this.f20689b = i;
        }

        public String toString() {
            return b.class.getSimpleName() + "[position=" + this.f20688a + ", length=" + this.f20689b + "]";
        }
    }

    private final class c implements Iterator<byte[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20690a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f20691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20692c;

        c() {
            this.f20691b = f33.this.f.f20688a;
            this.f20692c = f33.this.i;
        }

        private void a() {
            if (f33.this.i != this.f20692c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public byte[] next() {
            if (f33.this.l) {
                throw new IllegalStateException("closed");
            }
            a();
            if (f33.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            int i = this.f20690a;
            f33 f33Var = f33.this;
            if (i >= f33Var.e) {
                throw new NoSuchElementException();
            }
            try {
                try {
                    b bVarL0 = f33Var.l0(this.f20691b);
                    byte[] bArr = new byte[bVarL0.f20689b];
                    long jM0 = f33.this.M0(bVarL0.f20688a + 4);
                    this.f20691b = jM0;
                    if (!f33.this.I0(jM0, bArr, 0, bVarL0.f20689b)) {
                        this.f20690a = f33.this.e;
                        return f33.m;
                    }
                    this.f20691b = f33.this.M0(bVarL0.f20688a + 4 + ((long) bVarL0.f20689b));
                    this.f20690a++;
                    return bArr;
                } catch (IOException e) {
                    throw ((Error) f33.T(e));
                }
            } catch (IOException e2) {
                throw ((Error) f33.T(e2));
            } catch (OutOfMemoryError unused) {
                f33.this.C0();
                this.f20690a = f33.this.e;
                return f33.m;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (f33.this.l) {
                throw new IllegalStateException("closed");
            }
            a();
            return this.f20690a != f33.this.e;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            if (f33.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            if (this.f20690a != 1) {
                throw new UnsupportedOperationException("Removal is only permitted from the head.");
            }
            try {
                f33.this.y0();
                this.f20692c = f33.this.i;
                this.f20690a--;
            } catch (IOException e) {
                throw ((Error) f33.T(e));
            }
        }
    }

    f33(File file, RandomAccessFile randomAccessFile, boolean z, int i) throws IOException {
        this.f20682b = file;
        this.f20681a = randomAccessFile;
        this.j = z;
        this.k = i;
        o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() throws IOException {
        this.f20681a.close();
        this.f20682b.delete();
        this.f20681a = U(this.f20682b);
        o0();
    }

    private void F0(long j, long j2) throws IOException {
        while (j2 > 0) {
            byte[] bArr = m;
            int iMin = (int) Math.min(j2, bArr.length);
            J0(j, bArr, 0, iMin);
            long j3 = iMin;
            j2 -= j3;
            j += j3;
        }
    }

    private void J0(long j, byte[] bArr, int i, int i2) throws IOException {
        long jM0 = M0(j);
        long j2 = ((long) i2) + jM0;
        long j3 = this.d;
        if (j2 <= j3) {
            this.f20681a.seek(jM0);
            this.f20681a.write(bArr, i, i2);
            return;
        }
        int i3 = (int) (j3 - jM0);
        this.f20681a.seek(jM0);
        this.f20681a.write(bArr, i, i3);
        this.f20681a.seek(32L);
        this.f20681a.write(bArr, i + i3, i2 - i3);
    }

    private void K0(long j) throws IOException {
        this.f20681a.setLength(j);
        this.f20681a.getChannel().force(true);
    }

    private long L0() {
        if (this.e == 0) {
            return 32L;
        }
        b bVar = this.g;
        long j = bVar.f20688a;
        long j2 = this.f.f20688a;
        return j >= j2 ? (j - j2) + 4 + ((long) bVar.f20689b) + 32 : (((j + 4) + ((long) bVar.f20689b)) + this.d) - j2;
    }

    private void N0(long j, int i, long j2, long j3) throws IOException {
        this.f20681a.seek(0L);
        O0(this.h, 0, -2147483647);
        P0(this.h, 4, j);
        O0(this.h, 12, i);
        P0(this.h, 16, j2);
        P0(this.h, 24, j3);
        this.f20681a.write(this.h, 0, 32);
    }

    private static void O0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private void P(long j) throws IOException {
        long j2;
        long j3;
        long j4 = j + 4;
        long jV0 = v0();
        if (jV0 >= j4) {
            return;
        }
        long j5 = this.d;
        while (true) {
            jV0 += j5;
            j2 = j5 << 1;
            if (jV0 >= j4) {
                break;
            } else {
                j5 = j2;
            }
        }
        K0(j2);
        b bVar = this.g;
        long jM0 = M0(bVar.f20688a + 4 + ((long) bVar.f20689b));
        if (jM0 <= this.f.f20688a) {
            FileChannel channel = this.f20681a.getChannel();
            channel.position(this.d);
            j3 = jM0 - 32;
            if (channel.transferTo(32L, j3, channel) != j3) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        } else {
            j3 = 0;
        }
        long j6 = j3;
        long j7 = this.g.f20688a;
        long j8 = this.f.f20688a;
        if (j7 < j8) {
            long j9 = (this.d + j7) - 32;
            N0(j2, this.e, j8, j9);
            this.g = new b(j9, this.g.f20689b);
        } else {
            N0(j2, this.e, j8, j7);
        }
        this.d = j2;
        if (this.j) {
            F0(32L, j6);
        }
    }

    private static void P0(byte[] bArr, int i, long j) {
        bArr[i] = (byte) (j >> 56);
        bArr[i + 1] = (byte) (j >> 48);
        bArr[i + 2] = (byte) (j >> 40);
        bArr[i + 3] = (byte) (j >> 32);
        bArr[i + 4] = (byte) (j >> 24);
        bArr[i + 5] = (byte) (j >> 16);
        bArr[i + 6] = (byte) (j >> 8);
        bArr[i + 7] = (byte) j;
    }

    static <T extends Throwable> T T(Throwable th) throws Throwable {
        throw th;
    }

    static RandomAccessFile U(File file) throws IOException {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFileB0 = b0(file2);
            try {
                randomAccessFileB0.setLength(4096L);
                randomAccessFileB0.seek(0L);
                randomAccessFileB0.writeInt(-2147483647);
                randomAccessFileB0.writeLong(4096L);
                randomAccessFileB0.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFileB0.close();
                throw th;
            }
        }
        return b0(file);
    }

    private static RandomAccessFile b0(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private void o0() throws IOException {
        this.f20681a.seek(0L);
        this.f20681a.readFully(this.h);
        this.d = t0(this.h, 4);
        this.e = p0(this.h, 12);
        long jT0 = t0(this.h, 16);
        long jT02 = t0(this.h, 24);
        if (this.d > this.f20681a.length()) {
            throw new IOException("File is truncated. Expected length: " + this.d + ", Actual length: " + this.f20681a.length());
        }
        if (this.d > 32) {
            this.f = l0(jT0);
            this.g = l0(jT02);
        } else {
            throw new IOException("File is corrupt; length stored in header (" + this.d + ") is invalid.");
        }
    }

    private static int p0(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    private static long t0(byte[] bArr, int i) {
        return ((((long) bArr[i]) & 255) << 56) + ((((long) bArr[i + 1]) & 255) << 48) + ((((long) bArr[i + 2]) & 255) << 40) + ((((long) bArr[i + 3]) & 255) << 32) + ((((long) bArr[i + 4]) & 255) << 24) + ((((long) bArr[i + 5]) & 255) << 16) + ((((long) bArr[i + 6]) & 255) << 8) + (((long) bArr[i + 7]) & 255);
    }

    private long v0() {
        return this.d - L0();
    }

    public void A0(int i) throws IOException {
        if (i < 0) {
            throw new IllegalArgumentException("Cannot remove negative (" + i + ") number of elements.");
        }
        if (i == 0) {
            return;
        }
        if (i == this.e) {
            clear();
            return;
        }
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        if (i > this.e) {
            throw new IllegalArgumentException("Cannot remove more elements (" + i + ") than present in queue (" + this.e + ").");
        }
        b bVar = this.f;
        long j = bVar.f20688a;
        int iP0 = bVar.f20689b;
        long j2 = 0;
        long j3 = j;
        int i2 = 0;
        while (i2 < i) {
            j2 += (long) (iP0 + 4);
            long jM0 = M0(j3 + 4 + ((long) iP0));
            if (!I0(jM0, this.h, 0, 4)) {
                return;
            }
            iP0 = p0(this.h, 0);
            i2++;
            j3 = jM0;
        }
        N0(this.d, this.e - i, j3, this.g.f20688a);
        this.e -= i;
        this.i++;
        this.f = new b(j3, iP0);
        if (this.j) {
            F0(j, j2);
        }
    }

    boolean I0(long j, byte[] bArr, int i, int i2) throws IOException {
        try {
            long jM0 = M0(j);
            long j2 = ((long) i2) + jM0;
            long j3 = this.d;
            if (j2 <= j3) {
                this.f20681a.seek(jM0);
                this.f20681a.readFully(bArr, i, i2);
                return true;
            }
            int i3 = (int) (j3 - jM0);
            this.f20681a.seek(jM0);
            this.f20681a.readFully(bArr, i, i3);
            this.f20681a.seek(32L);
            this.f20681a.readFully(bArr, i + i3, i2 - i3);
            return true;
        } catch (EOFException unused) {
            C0();
            return false;
        } catch (IOException e) {
            throw e;
        } catch (Throwable unused2) {
            C0();
            return false;
        }
    }

    public void M(byte[] bArr, int i, int i2) throws IOException {
        long jM0;
        if (bArr == null) {
            throw new NullPointerException("data == null");
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        if (V()) {
            y0();
        }
        P(i2);
        boolean zIsEmpty = isEmpty();
        if (zIsEmpty) {
            jM0 = 32;
        } else {
            b bVar = this.g;
            jM0 = M0(bVar.f20688a + 4 + ((long) bVar.f20689b));
        }
        b bVar2 = new b(jM0, i2);
        O0(this.h, 0, i2);
        J0(bVar2.f20688a, this.h, 0, 4);
        J0(bVar2.f20688a + 4, bArr, i, i2);
        N0(this.d, this.e + 1, zIsEmpty ? bVar2.f20688a : this.f.f20688a, bVar2.f20688a);
        this.g = bVar2;
        this.e++;
        this.i++;
        if (zIsEmpty) {
            this.f = bVar2;
        }
    }

    long M0(long j) {
        long j2 = this.d;
        return j < j2 ? j : (j + 32) - j2;
    }

    public boolean V() {
        return this.k != -1 && size() == this.k;
    }

    public void clear() throws IOException {
        if (this.l) {
            throw new IllegalStateException("closed");
        }
        N0(4096L, 0, 0L, 0L);
        if (this.j) {
            this.f20681a.seek(32L);
            this.f20681a.write(m, 0, 4064);
        }
        this.e = 0;
        b bVar = b.f20687c;
        this.f = bVar;
        this.g = bVar;
        if (this.d > 4096) {
            K0(4096L);
        }
        this.d = 4096L;
        this.i++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.l = true;
        this.f20681a.close();
    }

    public boolean isEmpty() {
        return this.e == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<byte[]> iterator() {
        return new c();
    }

    b l0(long j) throws IOException {
        return j == 0 ? b.f20687c : !I0(j, this.h, 0, 4) ? b.f20687c : new b(j, p0(this.h, 0));
    }

    public int size() {
        return this.e;
    }

    public String toString() {
        return "QueueFile{file=" + this.f20682b + ", zero=" + this.j + ", length=" + this.d + ", size=" + this.e + ", first=" + this.f + ", last=" + this.g + '}';
    }

    public void y0() throws IOException {
        A0(1);
    }
}
