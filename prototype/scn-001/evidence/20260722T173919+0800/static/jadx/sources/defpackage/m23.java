package defpackage;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class m23 {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UUID f24083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f24084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f24085c;

        public a(UUID uuid, int i, byte[] bArr) {
            this.f24083a = uuid;
            this.f24084b = i;
            this.f24085c = bArr;
        }
    }

    public static byte[] a(UUID uuid, @Nullable byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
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

    @Nullable
    private static a d(byte[] bArr) {
        cq2 cq2Var = new cq2(bArr);
        if (cq2Var.g() < 32) {
            return null;
        }
        cq2Var.S(0);
        if (cq2Var.o() != cq2Var.a() + 4 || cq2Var.o() != 1886614376) {
            return null;
        }
        int iC = pg.c(cq2Var.o());
        if (iC > 1) {
            yy1.i("PsshAtomUtil", "Unsupported pssh version: " + iC);
            return null;
        }
        UUID uuid = new UUID(cq2Var.y(), cq2Var.y());
        if (iC == 1) {
            cq2Var.T(cq2Var.J() * 16);
        }
        int iJ = cq2Var.J();
        if (iJ != cq2Var.a()) {
            return null;
        }
        byte[] bArr2 = new byte[iJ];
        cq2Var.j(bArr2, 0, iJ);
        return new a(uuid, iC, bArr2);
    }

    @Nullable
    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f24083a)) {
            return aVarD.f24085c;
        }
        yy1.i("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f24083a + ".");
        return null;
    }

    @Nullable
    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f24083a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f24084b;
    }
}
