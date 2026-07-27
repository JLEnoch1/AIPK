package q2;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f12941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f12942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f12943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f12944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f12945i;

    public static final class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public c(Context context) {
        super(false);
        this.f12941e = context.getAssets();
    }

    @Override // q2.l
    public long b(o oVar) throws a {
        try {
            Uri uri = oVar.f13022a;
            this.f12942f = uri;
            String strSubstring = (String) com.google.android.exoplayer2.util.a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            s(oVar);
            InputStream inputStreamOpen = this.f12941e.open(strSubstring, 1);
            this.f12943g = inputStreamOpen;
            if (inputStreamOpen.skip(oVar.f13028g) < oVar.f13028g) {
                throw new EOFException();
            }
            long j6 = oVar.f13029h;
            if (j6 != -1) {
                this.f12944h = j6;
            } else {
                long jAvailable = this.f12943g.available();
                this.f12944h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f12944h = -1L;
                }
            }
            this.f12945i = true;
            t(oVar);
            return this.f12944h;
        } catch (IOException e6) {
            throw new a(e6);
        }
    }

    @Override // q2.l
    public void close() {
        this.f12942f = null;
        try {
            try {
                InputStream inputStream = this.f12943g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e6) {
                throw new a(e6);
            }
        } finally {
            this.f12943g = null;
            if (this.f12945i) {
                this.f12945i = false;
                r();
            }
        }
    }

    @Override // q2.l
    public Uri k() {
        return this.f12942f;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws a {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f12944h;
        if (j6 == 0) {
            return -1;
        }
        if (j6 != -1) {
            try {
                i7 = (int) Math.min(j6, i7);
            } catch (IOException e6) {
                throw new a(e6);
            }
        }
        int i8 = ((InputStream) s0.j(this.f12943g)).read(bArr, i6, i7);
        if (i8 == -1) {
            if (this.f12944h == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j7 = this.f12944h;
        if (j7 != -1) {
            this.f12944h = j7 - ((long) i8);
        }
        q(i8);
        return i8;
    }
}
