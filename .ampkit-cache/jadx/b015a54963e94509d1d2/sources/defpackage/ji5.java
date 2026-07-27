package defpackage;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.up.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class ji5 {
    public String e;
    public boolean g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f23088a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23089b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f23090c = -1;
    public long d = -1;
    public int f = 0;

    public void a(cw cwVar) {
        if (cwVar == null) {
            return;
        }
        this.f23088a = cwVar.ae();
        this.f23089b = cwVar.i();
        this.d = cwVar.uq();
        this.f23090c = cwVar.ka();
        this.e = cwVar.ws();
        j jVarHk = cwVar.hk();
        if (jVarHk != null) {
            this.f = jVarHk.j();
        } else {
            this.f = 0;
        }
        this.g = cwVar.x();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ji5) || obj == null) {
            return super.equals(obj);
        }
        ji5 ji5Var = (ji5) obj;
        return ((this.f23088a > ji5Var.f23088a ? 1 : (this.f23088a == ji5Var.f23088a ? 0 : -1)) == 0) && (this.f23089b == ji5Var.f23089b) && ((this.f23090c > ji5Var.f23090c ? 1 : (this.f23090c == ji5Var.f23090c ? 0 : -1)) == 0) && ((TextUtils.isEmpty(this.e) && TextUtils.isEmpty(ji5Var.e)) || (!TextUtils.isEmpty(this.e) && !TextUtils.isEmpty(ji5Var.e) && this.e.equals(ji5Var.e)));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f23088a), Integer.valueOf(this.f23089b), Long.valueOf(this.f23090c), this.e});
    }
}
