package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.jd2;
import defpackage.ky;
import defpackage.mf;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f9948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f9949b;

    public s(a aVar, Uri uri) {
        mf.a(aVar.i.containsKey("control"));
        this.f9948a = b(aVar);
        this.f9949b = a(uri, (String) p54.j(aVar.i.get("control")));
    }

    private static Uri a(Uri uri, String str) {
        Uri uri2 = Uri.parse(str);
        return uri2.isAbsolute() ? uri2 : str.equals(ProxyConfig.MATCH_ALL_SCHEMES) ? uri : uri.buildUpon().appendEncodedPath(str).build();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    @androidx.annotation.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.exoplayer2.source.rtsp.h b(com.google.android.exoplayer2.source.rtsp.a r10) {
        /*
            com.google.android.exoplayer2.v0$b r0 = new com.google.android.exoplayer2.v0$b
            r0.<init>()
            int r1 = r10.e
            if (r1 <= 0) goto Lc
            r0.I(r1)
        Lc:
            com.google.android.exoplayer2.source.rtsp.a$c r1 = r10.j
            int r2 = r1.f9870a
            java.lang.String r1 = r1.f9871b
            java.lang.String r1 = com.google.android.exoplayer2.source.rtsp.h.a(r1)
            r0.g0(r1)
            com.google.android.exoplayer2.source.rtsp.a$c r3 = r10.j
            int r3 = r3.f9872c
            java.lang.String r4 = "audio"
            java.lang.String r5 = r10.f9864a
            boolean r4 = r4.equals(r5)
            r5 = -1
            if (r4 == 0) goto L38
            com.google.android.exoplayer2.source.rtsp.a$c r4 = r10.j
            int r4 = r4.d
            int r4 = d(r4, r1)
            com.google.android.exoplayer2.v0$b r6 = r0.h0(r3)
            r6.J(r4)
            goto L39
        L38:
            r4 = -1
        L39:
            com.google.common.collect.ImmutableMap r10 = r10.a()
            int r6 = r1.hashCode()
            r7 = -53558318(0xfffffffffccec3d2, float:-8.588679E36)
            r8 = 0
            r9 = 1
            if (r6 == r7) goto L67
            r7 = 187078296(0xb269698, float:3.208373E-32)
            if (r6 == r7) goto L5d
            r7 = 1331836730(0x4f62373a, float:3.7952701E9)
            if (r6 == r7) goto L53
            goto L71
        L53:
            java.lang.String r6 = "video/avc"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L71
            r1 = 1
            goto L72
        L5d:
            java.lang.String r6 = "audio/ac3"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L71
            r1 = 2
            goto L72
        L67:
            java.lang.String r6 = "audio/mp4a-latm"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L71
            r1 = 0
            goto L72
        L71:
            r1 = -1
        L72:
            if (r1 == 0) goto L83
            if (r1 == r9) goto L77
            goto L96
        L77:
            boolean r1 = r10.isEmpty()
            r1 = r1 ^ r9
            defpackage.mf.a(r1)
            f(r0, r10)
            goto L96
        L83:
            if (r4 == r5) goto L87
            r1 = 1
            goto L88
        L87:
            r1 = 0
        L88:
            defpackage.mf.a(r1)
            boolean r1 = r10.isEmpty()
            r1 = r1 ^ r9
            defpackage.mf.a(r1)
            e(r0, r10, r4, r3)
        L96:
            if (r3 <= 0) goto L99
            r8 = 1
        L99:
            defpackage.mf.a(r8)
            com.google.android.exoplayer2.source.rtsp.h r1 = new com.google.android.exoplayer2.source.rtsp.h
            com.google.android.exoplayer2.v0 r0 = r0.G()
            r1.<init>(r0, r2, r3, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.rtsp.s.b(com.google.android.exoplayer2.source.rtsp.a):com.google.android.exoplayer2.source.rtsp.h");
    }

    private static byte[] c(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        int length = bArrDecode.length;
        byte[] bArr = jd2.f23021a;
        byte[] bArr2 = new byte[length + bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(bArrDecode, 0, bArr2, bArr.length, bArrDecode.length);
        return bArr2;
    }

    private static int d(int i, String str) {
        return i != -1 ? i : str.equals("audio/ac3") ? 6 : 1;
    }

    private static void e(v0.b bVar, ImmutableMap<String, String> immutableMap, int i, int i2) {
        mf.a(immutableMap.containsKey("profile-level-id"));
        String strValueOf = String.valueOf((String) mf.e(immutableMap.get("profile-level-id")));
        bVar.K(strValueOf.length() != 0 ? "mp4a.40.".concat(strValueOf) : new String("mp4a.40."));
        bVar.V(ImmutableList.of(defpackage.n.a(i2, i)));
    }

    private static void f(v0.b bVar, ImmutableMap<String, String> immutableMap) {
        mf.a(immutableMap.containsKey("sprop-parameter-sets"));
        String[] strArrW0 = p54.W0((String) mf.e(immutableMap.get("sprop-parameter-sets")), Constants.ACCEPT_TIME_SEPARATOR_SP);
        mf.a(strArrW0.length == 2);
        ImmutableList immutableListOf = ImmutableList.of(c(strArrW0[0]), c(strArrW0[1]));
        bVar.V(immutableListOf);
        byte[] bArr = immutableListOf.get(0);
        jd2.c cVarL = jd2.l(bArr, jd2.f23021a.length, bArr.length);
        bVar.c0(cVarL.h);
        bVar.S(cVarL.g);
        bVar.n0(cVarL.f);
        String str = immutableMap.get("profile-level-id");
        if (str != null) {
            bVar.K(str.length() != 0 ? "avc1.".concat(str) : new String("avc1."));
        } else {
            bVar.K(ky.a(cVarL.f23030a, cVarL.f23031b, cVarL.f23032c));
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return this.f9948a.equals(sVar.f9948a) && this.f9949b.equals(sVar.f9949b);
    }

    public int hashCode() {
        return ((217 + this.f9948a.hashCode()) * 31) + this.f9949b.hashCode();
    }
}
