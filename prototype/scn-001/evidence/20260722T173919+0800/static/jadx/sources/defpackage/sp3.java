package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes3.dex */
final class sp3 implements ij {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f26285a;

    public sp3(v0 v0Var) {
        this.f26285a = v0Var;
    }

    @Nullable
    private static String a(int i) {
        switch (i) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    @Nullable
    private static String b(int i) {
        if (i == 1) {
            return "audio/raw";
        }
        if (i == 85) {
            return "audio/mpeg";
        }
        if (i == 255) {
            return "audio/mp4a-latm";
        }
        if (i == 8192) {
            return "audio/ac3";
        }
        if (i != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    @Nullable
    private static ij c(cq2 cq2Var) {
        cq2Var.T(4);
        int iS = cq2Var.s();
        int iS2 = cq2Var.s();
        cq2Var.T(4);
        int iS3 = cq2Var.s();
        String strA = a(iS3);
        if (strA != null) {
            v0.b bVar = new v0.b();
            bVar.n0(iS).S(iS2).g0(strA);
            return new sp3(bVar.G());
        }
        yy1.i("StreamFormatChunk", "Ignoring track with unsupported compression " + iS3);
        return null;
    }

    @Nullable
    public static ij d(int i, cq2 cq2Var) {
        if (i == 2) {
            return c(cq2Var);
        }
        if (i == 1) {
            return e(cq2Var);
        }
        yy1.i("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + p54.m0(i));
        return null;
    }

    @Nullable
    private static ij e(cq2 cq2Var) {
        int iX = cq2Var.x();
        String strB = b(iX);
        if (strB == null) {
            yy1.i("StreamFormatChunk", "Ignoring track with unsupported format tag " + iX);
            return null;
        }
        int iX2 = cq2Var.x();
        int iS = cq2Var.s();
        cq2Var.T(6);
        int iC0 = p54.c0(cq2Var.L());
        int iX3 = cq2Var.x();
        byte[] bArr = new byte[iX3];
        cq2Var.j(bArr, 0, iX3);
        v0.b bVar = new v0.b();
        bVar.g0(strB).J(iX2).h0(iS);
        if ("audio/raw".equals(strB) && iC0 != 0) {
            bVar.a0(iC0);
        }
        if ("audio/mp4a-latm".equals(strB) && iX3 > 0) {
            bVar.V(ImmutableList.of(bArr));
        }
        return new sp3(bVar.G());
    }

    @Override // defpackage.ij
    public int getType() {
        return 1718776947;
    }
}
