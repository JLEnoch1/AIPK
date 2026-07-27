package com.baidu.liantian.rp;

import android.content.Context;
import android.os.Message;
import com.baidu.liantian.b;
import com.baidu.liantian.g.e;
import com.baidu.liantian.g.g;

/* JADX INFO: loaded from: classes.dex */
public class Report {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Report f4010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4011b;

    private Report(Context context) {
        this.f4011b = context.getApplicationContext();
    }

    public static synchronized Report getInstance(Context context) {
        if (f4010a == null) {
            f4010a = new Report(context);
        }
        return f4010a;
    }

    public void fr() {
        try {
            g gVarA = g.a(this.f4011b);
            Message message = new Message();
            message.what = 9;
            gVarA.f3951a.a(message);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public void i(String str, String str2, String str3, String str4, String str5) {
        try {
            e.a(this.f4011b, str, str2, str3, str4, str5);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public void n() {
        try {
            g gVarA = g.a(this.f4011b);
            Message message = new Message();
            message.what = 6;
            gVarA.f3951a.a(message);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public void r(boolean z) {
        try {
            g.a(this.f4011b).a();
        } catch (Throwable unused) {
            e.a();
        }
    }

    public void s(String str) {
        try {
            b.a();
            e.a(this.f4011b, str);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public void sr(String str) {
        try {
            b.a();
            g gVarA = g.a(this.f4011b);
            Message message = new Message();
            message.what = 11;
            message.obj = str;
            gVarA.f3951a.a(message);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public void w(String str) {
        try {
            e.b(this.f4011b, str);
        } catch (Throwable unused) {
            e.a();
        }
    }
}
