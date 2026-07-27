package q2;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.s0;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o f13002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f13003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13005h;

    public i() {
        super(false);
    }

    @Override // q2.l
    public long b(o oVar) throws f1, m {
        s(oVar);
        this.f13002e = oVar;
        this.f13005h = (int) oVar.f13028g;
        Uri uri = oVar.f13022a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            String strValueOf = String.valueOf(scheme);
            throw new f1(strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "));
        }
        String[] strArrK0 = s0.K0(uri.getSchemeSpecificPart(), ",");
        if (strArrK0.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(strValueOf2.length() + 23);
            sb.append("Unexpected URI format: ");
            sb.append(strValueOf2);
            throw new f1(sb.toString());
        }
        String str = strArrK0[1];
        if (strArrK0[0].contains(";base64")) {
            try {
                this.f13003f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e6) {
                String strValueOf3 = String.valueOf(str);
                throw new f1(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e6);
            }
        } else {
            this.f13003f = s0.h0(URLDecoder.decode(str, com.google.common.base.b.f5711a.name()));
        }
        long j6 = oVar.f13029h;
        int length = j6 != -1 ? ((int) j6) + this.f13005h : this.f13003f.length;
        this.f13004g = length;
        if (length > this.f13003f.length || this.f13005h > length) {
            this.f13003f = null;
            throw new m(0);
        }
        t(oVar);
        return ((long) this.f13004g) - ((long) this.f13005h);
    }

    @Override // q2.l
    public void close() {
        if (this.f13003f != null) {
            this.f13003f = null;
            r();
        }
        this.f13002e = null;
    }

    @Override // q2.l
    public Uri k() {
        o oVar = this.f13002e;
        if (oVar != null) {
            return oVar.f13022a;
        }
        return null;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f13004g - this.f13005h;
        if (i8 == 0) {
            return -1;
        }
        int iMin = Math.min(i7, i8);
        System.arraycopy(s0.j(this.f13003f), this.f13005h, bArr, i6, iMin);
        this.f13005h += iMin;
        q(iMin);
        return iMin;
    }
}
