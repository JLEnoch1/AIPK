package com.bytedance.embedapplog;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class rr implements cw {
    private static volatile rr j;
    private final CopyOnWriteArraySet<cw> xt = new CopyOnWriteArraySet<>();

    private rr() {
    }

    public static rr j() {
        if (j == null) {
            synchronized (rr.class) {
                if (j == null) {
                    j = new rr();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.embedapplog.cw
    public void xt(boolean z, JSONObject jSONObject) {
        Iterator<cw> it = this.xt.iterator();
        while (it.hasNext()) {
            it.next().xt(z, jSONObject);
        }
    }

    @Override // com.bytedance.embedapplog.cw
    public void j(String str, String str2, String str3) {
        Iterator<cw> it = this.xt.iterator();
        while (it.hasNext()) {
            it.next().j(str, str2, str3);
        }
    }

    @Override // com.bytedance.embedapplog.cw
    public void j(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<cw> it = this.xt.iterator();
        while (it.hasNext()) {
            it.next().j(z, str, str2, str3, str4, str5, str6);
        }
    }

    @Override // com.bytedance.embedapplog.cw
    public void j(boolean z, JSONObject jSONObject) {
        Iterator<cw> it = this.xt.iterator();
        while (it.hasNext()) {
            it.next().j(z, jSONObject);
        }
    }
}
