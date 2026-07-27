package anet.channel.bytes;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Arrays;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final int MAX_POOL_SIZE = 524288;
    public static final String TAG = "awcn.ByteArrayPool";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TreeSet<ByteArray> f1516a = new TreeSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteArray f1517b = ByteArray.create(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Random f1518c = new Random();
    private long d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: anet.channel.bytes.a$a, reason: collision with other inner class name */
    public static class C0014a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f1519a = new a();

        C0014a() {
        }
    }

    public synchronized void a(ByteArray byteArray) {
        if (byteArray != null) {
            int i = byteArray.bufferLength;
            if (i < 524288) {
                this.d += (long) i;
                this.f1516a.add(byteArray);
                while (this.d > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.d -= (long) (this.f1518c.nextBoolean() ? this.f1516a.pollFirst() : this.f1516a.pollLast()).bufferLength;
                }
            }
        }
    }

    public synchronized ByteArray a(int i) {
        if (i >= 524288) {
            return ByteArray.create(i);
        }
        ByteArray byteArray = this.f1517b;
        byteArray.bufferLength = i;
        ByteArray byteArrayCeiling = this.f1516a.ceiling(byteArray);
        if (byteArrayCeiling == null) {
            byteArrayCeiling = ByteArray.create(i);
        } else {
            Arrays.fill(byteArrayCeiling.buffer, (byte) 0);
            byteArrayCeiling.dataLength = 0;
            this.f1516a.remove(byteArrayCeiling);
            this.d -= (long) byteArrayCeiling.bufferLength;
        }
        return byteArrayCeiling;
    }

    public ByteArray a(byte[] bArr, int i) {
        ByteArray byteArrayA = a(i);
        System.arraycopy(bArr, 0, byteArrayA.buffer, 0, i);
        byteArrayA.dataLength = i;
        return byteArrayA;
    }
}
