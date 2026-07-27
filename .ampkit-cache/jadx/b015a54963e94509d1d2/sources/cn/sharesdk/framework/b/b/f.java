package cn.sharesdk.framework.b.b;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import cn.sharesdk.framework.utils.SSDKLog;
import com.baidu.mapapi.http.HttpClient;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class f extends c {
    private static int o;
    private static long p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2711c;
    public a d = new a();
    public String m;
    public String[] n;

    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2713b;
        public HashMap<String, Object> g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2712a = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<String> f2714c = new ArrayList<>();
        public ArrayList<String> d = new ArrayList<>();
        public ArrayList<String> e = new ArrayList<>();
        public ArrayList<Bitmap> f = new ArrayList<>();

        public String toString() {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(this.f2713b)) {
                String strReplaceAll = this.f2713b.trim().replaceAll("\r", "");
                this.f2713b = strReplaceAll;
                String strReplaceAll2 = strReplaceAll.trim().replaceAll("\n", "");
                this.f2713b = strReplaceAll2;
                this.f2713b = strReplaceAll2.trim().replaceAll(HttpClient.NEWLINE, "");
            }
            map.put("text", this.f2713b);
            map.put("url", this.f2714c);
            ArrayList<String> arrayList = this.d;
            if (arrayList != null && arrayList.size() > 0) {
                map.put("imgs", this.d);
            }
            if (this.g != null) {
                map.put("attch", new Hashon().fromHashMap(this.g));
            }
            return new Hashon().fromHashMap(map);
        }
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected String a() {
        return "[SHR]";
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void a(long j) {
        p = j;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int c() {
        return 30;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long d() {
        return o;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long e() {
        return p;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void f() {
        o++;
    }

    @Override // cn.sharesdk.framework.b.b.c
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('|');
        sb.append(this.f2709a);
        sb.append('|');
        sb.append(this.f2710b);
        sb.append('|');
        sb.append(TextUtils.isEmpty(this.f2711c) ? "" : this.f2711c);
        String[] strArr = this.n;
        if (strArr == null || strArr.length <= 0) {
            str = "";
        } else {
            str = "[\"" + TextUtils.join("\",\"", this.n) + "\"]";
        }
        sb.append('|');
        sb.append(str);
        sb.append('|');
        a aVar = this.d;
        if (aVar != null) {
            try {
                String strEncodeToString = Base64.encodeToString(Data.AES128Encode(this.f.substring(0, 16), aVar.toString()), 0);
                if (strEncodeToString.contains("\n")) {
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
        if (!TextUtils.isEmpty(this.m)) {
            try {
                String strEncodeToString2 = Base64.encodeToString(Data.AES128Encode(this.f.substring(0, 16), this.m), 0);
                if (!TextUtils.isEmpty(strEncodeToString2) && strEncodeToString2.contains("\n")) {
                    strEncodeToString2 = strEncodeToString2.replace("\n", "");
                }
                sb.append(strEncodeToString2);
            } catch (Throwable th2) {
                SSDKLog.b().w(th2);
            }
        }
        return sb.toString();
    }
}
