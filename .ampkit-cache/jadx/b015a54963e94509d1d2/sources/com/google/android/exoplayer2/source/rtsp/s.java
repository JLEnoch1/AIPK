package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.ProxyConfig;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.exoplayer2.source.rtsp.a;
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
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static h b(a aVar) {
        int iD;
        byte b2;
        v0.b bVar = new v0.b();
        int i = aVar.e;
        if (i > 0) {
            bVar.I(i);
        }
        a.c cVar = aVar.j;
        int i2 = cVar.f9870a;
        String strA = h.a(cVar.f9871b);
        bVar.g0(strA);
        int i3 = aVar.j.f9872c;
        if (MediaFormat.KEY_AUDIO.equals(aVar.f9864a)) {
            iD = d(aVar.j.d, strA);
            bVar.h0(i3).J(iD);
        } else {
            iD = -1;
        }
        ImmutableMap<String, String> immutableMapA = aVar.a();
        int iHashCode = strA.hashCode();
        if (iHashCode != -53558318) {
            if (iHashCode != 187078296) {
                b2 = (iHashCode == 1331836730 && strA.equals("video/avc")) ? (byte) 1 : (byte) -1;
            } else if (strA.equals("audio/ac3")) {
                b2 = 2;
            }
        } else if (strA.equals("audio/mp4a-latm")) {
            b2 = 0;
        }
        if (b2 == 0) {
            mf.a(iD != -1);
            mf.a(!immutableMapA.isEmpty());
            e(bVar, immutableMapA, iD, i3);
        } else if (b2 == 1) {
            mf.a(!immutableMapA.isEmpty());
            f(bVar, immutableMapA);
        }
        mf.a(i3 > 0);
        return new h(bVar.G(), i2, i3, immutableMapA);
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
