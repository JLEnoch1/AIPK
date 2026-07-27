package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ta1 implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bd1 f26433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final URL f26434c;

    @Nullable
    private final String d;

    @Nullable
    private String e;

    @Nullable
    private URL f;

    @Nullable
    private volatile byte[] g;
    private int h;

    public ta1(URL url) {
        this(url, bd1.f2070b);
    }

    private byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(ct1.f19930a);
        }
        return this.g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) pz2.d(this.f26434c)).toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    private URL g() throws MalformedURLException {
        if (this.f == null) {
            this.f = new URL(f());
        }
        return this.f;
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.d;
        return str != null ? str : ((URL) pz2.d(this.f26434c)).toString();
    }

    public Map<String, String> e() {
        return this.f26433b.getHeaders();
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (!(obj instanceof ta1)) {
            return false;
        }
        ta1 ta1Var = (ta1) obj;
        return c().equals(ta1Var.c()) && this.f26433b.equals(ta1Var.f26433b);
    }

    public URL h() throws MalformedURLException {
        return g();
    }

    @Override // defpackage.ct1
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.f26433b.hashCode();
        }
        return this.h;
    }

    public String toString() {
        return c();
    }

    public ta1(String str) {
        this(str, bd1.f2070b);
    }

    public ta1(URL url, bd1 bd1Var) {
        this.f26434c = (URL) pz2.d(url);
        this.d = null;
        this.f26433b = (bd1) pz2.d(bd1Var);
    }

    public ta1(String str, bd1 bd1Var) {
        this.f26434c = null;
        this.d = pz2.b(str);
        this.f26433b = (bd1) pz2.d(bd1Var);
    }
}
