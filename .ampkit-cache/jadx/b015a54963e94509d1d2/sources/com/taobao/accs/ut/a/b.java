package com.taobao.accs.ut.a;

import com.alibaba.sdk.android.error.ErrorCode;
import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18035c;
    public String d;
    public String e;
    private boolean f = false;

    private void b(String str) {
        String str2;
        String strValueOf;
        if (this.f) {
            return;
        }
        this.f = true;
        HashMap map = new HashMap();
        try {
            str2 = this.f18033a;
            try {
                strValueOf = String.valueOf(222);
                try {
                    map.put("device_id", this.f18033a);
                    map.put("bind_date", this.f18034b);
                    map.put("ret", this.f18035c ? "y" : "n");
                    map.put("fail_reasons", this.d);
                    map.put("user_id", this.e);
                    if (ALog.isPrintLog(ALog.Level.D)) {
                        ALog.d("accs.BindUserStatistic", UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map), new Object[0]);
                    }
                    UTMini.getInstance().commitEvent(66001, str, str2, (Object) null, strValueOf, map);
                } catch (Throwable th) {
                    th = th;
                    ALog.d("accs.BindUserStatistic", UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
                }
            } catch (Throwable th2) {
                th = th2;
                strValueOf = null;
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = null;
            strValueOf = null;
        }
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(ErrorCode errorCode) {
        if (errorCode.getCodeInt() != AccsErrorCode.SUCCESS.getCodeInt()) {
            a(errorCode.getMsg());
        }
    }

    public void a() {
        b("BindUser");
    }
}
