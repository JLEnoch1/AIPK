package com.ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.sdk.SDKOptions;
import com.ta.a.b.h;
import com.ta.a.c.f;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f17886a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f17887c = SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
    private String d = "";

    private a() {
    }

    public static a a() {
        return f17886a;
    }

    private void f() {
        f.e();
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        try {
            final Context context = com.ta.a.a.a().getContext();
            boolean zM138c = c.m138c(context);
            f.m136a("", "isMainProcess", Boolean.valueOf(zM138c));
            if (zM138c) {
                new Thread(new Runnable() { // from class: com.ta.utdid2.device.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(a.f17887c);
                        } catch (Exception unused) {
                        }
                        if (com.ta.a.b.e.m134a(context)) {
                            new h(context).run();
                        } else {
                            f.m136a("", "unable upload!");
                        }
                    }
                }).start();
            }
        } catch (Throwable th) {
            f.m136a("", th);
        }
    }

    private String l() {
        if (com.ta.a.a.a().getContext() == null) {
            return "";
        }
        String strD = com.ta.a.b.e.d();
        if (!d.m139c(strD)) {
            return null;
        }
        f.m136a("AppUtdid", "read utdid from V5AppFile");
        d.setType(7);
        return strD;
    }

    synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        try {
            com.ta.a.c.c.c();
            String strL = l();
            if (TextUtils.isEmpty(strL)) {
                strL = d.a(context).getValue();
            }
            if (TextUtils.isEmpty(strL)) {
                return "ffffffffffffffffffffffff";
            }
            this.d = strL;
            f();
            return this.d;
        } catch (Throwable th) {
            try {
                f.a("AppUtdid", th, new Object[0]);
                return "ffffffffffffffffffffffff";
            } finally {
                com.ta.a.c.c.d();
            }
        }
    }

    public synchronized String m() {
        return this.d;
    }
}
