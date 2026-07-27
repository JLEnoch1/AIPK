package defpackage;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.a;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes3.dex */
public final class u70 extends rk {

    @Nullable
    private a e;

    @Nullable
    private byte[] f;
    private int g;
    private int h;

    public u70() {
        super(false);
    }

    @Override // defpackage.x70
    public long a(a aVar) throws IOException {
        r(aVar);
        this.e = aVar;
        Uri uri = aVar.f10131a;
        String scheme = uri.getScheme();
        mf.b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrW0 = p54.W0(uri.getSchemeSpecificPart(), Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrW0.length != 2) {
            throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + uri, null);
        }
        String str = strArrW0[1];
        if (strArrW0[0].contains(";base64")) {
            try {
                this.f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw ParserException.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f = p54.n0(URLDecoder.decode(str, iw.f22874a.name()));
        }
        long j = aVar.g;
        byte[] bArr = this.f;
        if (j > bArr.length) {
            this.f = null;
            throw new DataSourceException(2008);
        }
        int i = (int) j;
        this.g = i;
        int length = bArr.length - i;
        this.h = length;
        long j2 = aVar.h;
        if (j2 != -1) {
            this.h = (int) Math.min(length, j2);
        }
        s(aVar);
        long j3 = aVar.h;
        return j3 != -1 ? j3 : this.h;
    }

    @Override // defpackage.x70
    public void close() {
        if (this.f != null) {
            this.f = null;
            q();
        }
        this.e = null;
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        a aVar = this.e;
        if (aVar != null) {
            return aVar.f10131a;
        }
        return null;
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.h;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(p54.j(this.f), this.g, bArr, i, iMin);
        this.g += iMin;
        this.h -= iMin;
        p(iMin);
        return iMin;
    }
}
