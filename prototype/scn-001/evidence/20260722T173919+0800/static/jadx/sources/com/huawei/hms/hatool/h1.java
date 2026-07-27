package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f12336b;

    public h1(String str) {
        this.f12335a = str;
        this.f12336b = new m(str);
        i.c().a(this.f12335a, this.f12336b);
    }

    public void a(int i) {
        y.a("hmsSdk", "HiAnalyticsInstance.onReport() is execute.TAG: %s,TYPE: %d", this.f12335a, Integer.valueOf(i));
        g1.a().a(this.f12335a, i);
    }

    public void a(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        y.a("hmsSdk", "HiAnalyticsInstance.onEvent(int type, String eventId, Map<String, String> mapValue) is execute.TAG: %s,TYPE: %d", this.f12335a, Integer.valueOf(i));
        if (q0.a(str) || !c(i)) {
            y.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f12335a + ", TYPE: " + i);
            return;
        }
        if (!q0.a(linkedHashMap)) {
            y.e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f12335a + ", TYPE: " + i);
            linkedHashMap = null;
        }
        g1.a().a(this.f12335a, i, str, linkedHashMap);
    }

    public void a(Context context, String str, String str2) {
        y.c("hmsSdk", "HiAnalyticsInstance.onEvent(eventId, mapValue) is execute.TAG : " + this.f12335a);
        if (context == null) {
            y.e("hmsSdk", "context is null in onevent ");
            return;
        }
        if (q0.a(str) || !c(0)) {
            y.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f12335a);
            return;
        }
        if (!q0.a("value", str2, 65536)) {
            y.e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f12335a);
            str2 = "";
        }
        g1.a().a(this.f12335a, context, str, str2);
    }

    public void a(k kVar) {
        y.c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f12335a);
        if (kVar != null) {
            this.f12336b.a(kVar);
        } else {
            y.e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.f12336b.a((k) null);
        }
    }

    public final k b(int i) {
        if (i == 0) {
            return this.f12336b.c();
        }
        if (i == 1) {
            return this.f12336b.b();
        }
        if (i == 2) {
            return this.f12336b.d();
        }
        if (i != 3) {
            return null;
        }
        return this.f12336b.a();
    }

    public void b(k kVar) {
        y.c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f12335a);
        if (kVar != null) {
            this.f12336b.b(kVar);
        } else {
            this.f12336b.b(null);
            y.e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    public final boolean c(int i) {
        String str;
        if (i != 2) {
            k kVarB = b(i);
            if (kVarB != null && !TextUtils.isEmpty(kVarB.h())) {
                return true;
            }
            str = "verifyURL(): URL check failed. type: " + i;
        } else {
            if ("_default_config_tag".equals(this.f12335a)) {
                return true;
            }
            str = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        y.e("hmsSdk", str);
        return false;
    }
}
