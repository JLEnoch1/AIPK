package com.huawei.hms.hatool;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12321a = 1800000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f12322b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f12323c = null;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12324a = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f12326c;

        public a(long j) {
            this.f12324a += HXBridgeUtil.UNDERLINE_STR + j;
            this.f12326c = j;
            this.f12325b = true;
            f0.this.f12322b = false;
        }

        public void a(long j) {
            if (f0.this.f12322b) {
                f0.this.f12322b = false;
                b(j);
            } else if (b(this.f12326c, j) || a(this.f12326c, j)) {
                b(j);
            } else {
                this.f12326c = j;
                this.f12325b = false;
            }
        }

        public final boolean a(long j, long j2) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j2);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        public final void b(long j) {
            y.c("hmsSdk", "getNewSession() session is flush!");
            String string = UUID.randomUUID().toString();
            this.f12324a = string;
            this.f12324a = string.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
            this.f12324a += HXBridgeUtil.UNDERLINE_STR + j;
            this.f12326c = j;
            this.f12325b = true;
        }

        public final boolean b(long j, long j2) {
            return j2 - j >= f0.this.f12321a;
        }
    }

    public String a() {
        a aVar = this.f12323c;
        if (aVar != null) {
            return aVar.f12324a;
        }
        y.f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    public void a(long j) {
        a aVar = this.f12323c;
        if (aVar != null) {
            aVar.a(j);
        } else {
            y.c("hmsSdk", "Session is first flush");
            this.f12323c = new a(j);
        }
    }

    public boolean b() {
        a aVar = this.f12323c;
        if (aVar != null) {
            return aVar.f12325b;
        }
        y.f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
