package cn.sharesdk.framework.b.b;

import android.text.TextUtils;
import android.util.Base64;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.tools.utils.Data;

/* JADX INFO: loaded from: classes.dex */
public class b extends c {
    private static int m;
    private static long n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2702c;
    public String d;

    @Override // cn.sharesdk.framework.b.b.c
    protected String a() {
        return "[AUT]";
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void a(long j) {
        n = j;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int c() {
        return 5;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long d() {
        return m;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long e() {
        return n;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void f() {
        m++;
    }

    @Override // cn.sharesdk.framework.b.b.c
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('|');
        sb.append(this.f2700a);
        sb.append('|');
        sb.append(this.f2701b);
        sb.append('|');
        if (!TextUtils.isEmpty(this.d)) {
            try {
                String strEncodeToString = Base64.encodeToString(Data.AES128Encode(this.f.substring(0, 16), this.d), 0);
                if (!TextUtils.isEmpty(strEncodeToString) && strEncodeToString.contains("\n")) {
                    strEncodeToString = strEncodeToString.replace("\n", "");
                }
                sb.append(strEncodeToString);
            } catch (Throwable th) {
                SSDKLog.b().d(th);
            }
        }
        sb.append('|');
        if (!TextUtils.isEmpty(this.l)) {
            sb.append(this.l);
        }
        sb.append('|');
        if (!TextUtils.isEmpty(this.f2702c)) {
            sb.append(this.f2702c);
        }
        return sb.toString();
    }
}
