package i1;

import com.google.android.exoplayer2.util.y;
import java.nio.ByteBuffer;
import java.util.UUID;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UUID f11188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f11190c;

        public a(UUID uuid, int i6, byte[] bArr) {
            this.f11188a = uuid;
            this.f11189b = i6;
            this.f11190c = bArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    private static a d(byte[] bArr) {
        y yVar = new y(bArr);
        if (yVar.e() < 32) {
            return null;
        }
        yVar.M(0);
        if (yVar.k() != yVar.a() + 4 || yVar.k() != 1886614376) {
            return null;
        }
        int iC = i1.a.c(yVar.k());
        if (iC > 1) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Unsupported pssh version: ");
            sb.append(iC);
            com.google.android.exoplayer2.util.n.h("PsshAtomUtil", sb.toString());
            return null;
        }
        UUID uuid = new UUID(yVar.t(), yVar.t());
        if (iC == 1) {
            yVar.N(yVar.E() * 16);
        }
        int iE = yVar.E();
        if (iE != yVar.a()) {
            return null;
        }
        byte[] bArr2 = new byte[iE];
        yVar.i(bArr2, 0, iE);
        return new a(uuid, iC, bArr2);
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid == null || uuid.equals(aVarD.f11188a)) {
            return aVarD.f11190c;
        }
        String strValueOf = String.valueOf(uuid);
        String strValueOf2 = String.valueOf(aVarD.f11188a);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb.append("UUID mismatch. Expected: ");
        sb.append(strValueOf);
        sb.append(", got: ");
        sb.append(strValueOf2);
        sb.append(".");
        com.google.android.exoplayer2.util.n.h("PsshAtomUtil", sb.toString());
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f11188a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f11189b;
    }
}
