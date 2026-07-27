package com.bytedance.sdk.openadsdk.tools;

import com.bytedance.component.sdk.annotation.Keep;
import com.bytedance.sdk.openadsdk.api.TTILog;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.wq.j.cw;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class LogAdapter implements com.bytedance.sdk.component.j {
    public static LogAdapter j;
    private cw.j xt;

    private LogAdapter() {
    }

    @Keep
    public static void zzz(TTILog tTILog) {
        if (h.xt > 5300 && j == null && tTILog != null) {
            j((cw.j) new cw.xt(tTILog), false);
        }
    }

    @Override // com.bytedance.sdk.component.j
    public void cw(String str, String str2) {
        cw.j jVar = this.xt;
        if (jVar != null) {
            jVar.up(str, str2);
        }
    }

    public cw.j j() {
        return this.xt;
    }

    public void r(String str, String str2) {
        cw.j jVar = this.xt;
        if (jVar != null) {
            jVar.xt(str, str2);
        }
    }

    @Override // com.bytedance.sdk.component.j
    public void xt(String str, String str2) {
        cw.j jVar = this.xt;
        if (jVar != null) {
            jVar.r(str, str2);
        }
    }

    public static void j(cw.j jVar, boolean z) {
        LogAdapter logAdapter = new LogAdapter();
        j = logAdapter;
        if (z) {
            logAdapter.xt = new j(jVar);
        } else {
            logAdapter.xt = jVar;
        }
    }

    @Override // com.bytedance.sdk.component.j
    public void xt(String str, String str2, Throwable th) {
        cw.j jVar = this.xt;
        if (jVar != null) {
            jVar.xt(str, str2, th);
        }
    }

    @Override // com.bytedance.sdk.component.j
    public void j(String str, String str2) {
        cw.j jVar = this.xt;
        if (jVar != null) {
            jVar.cw(str, str2);
        }
    }

    @Override // com.bytedance.sdk.component.j
    public void j(String str, String str2, Throwable th) {
        cw.j jVar = this.xt;
        if (jVar != null) {
            jVar.j(str, str2, th);
        }
    }

    @Override // com.bytedance.sdk.component.j
    public void j(String str, Throwable th) {
        cw.j jVar = this.xt;
        if (jVar != null) {
            jVar.j(str, th);
        }
    }
}
