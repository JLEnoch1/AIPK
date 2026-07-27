package com.baidu.mshield.x6.e;

import android.content.Context;
import com.baidu.mshield.x6.f.l;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f5669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f5670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.baidu.mshield.x6.b.b f5671c;
    public int d;

    public c(Context context, int i) {
        this.f5669a = context;
        this.d = i;
        this.f5670b = new g(context, i);
        this.f5671c = new com.baidu.mshield.x6.b.b(this.f5669a);
    }

    public final long a() {
        long j = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        try {
            int i = h.d;
            if (i == 0 || i == 1 || i == 2) {
                j = PushUIConfig.dismissTime;
            } else if ((i < 3 || i >= 10) && i >= 10) {
                j = -1;
            }
            h.d = i + 1;
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
        return j;
    }

    public void b() {
        JSONObject jSONObjectA;
        try {
            com.baidu.mshield.b.c.a.a("report static alive for start");
            JSONObject jSONObjectA2 = this.f5670b.a();
            if (jSONObjectA2 != null) {
                jSONObjectA = com.baidu.mshield.x6.f.f.a(this.f5669a, jSONObjectA2, com.baidu.mshield.x6.f.g.f5696c, true);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("11111", "-1");
                jSONObjectA = com.baidu.mshield.x6.f.f.a(this.f5669a, jSONObject, com.baidu.mshield.x6.f.g.f5696c, true);
            }
            com.baidu.mshield.b.c.a.a("sendJson:" + jSONObjectA);
        } finally {
            try {
            } finally {
            }
        }
        if (!com.baidu.mshield.b.a.d.b(this.f5669a)) {
            h.f5683c = false;
            return;
        }
        int iA = l.a(this.f5669a, jSONObjectA.toString());
        com.baidu.mshield.b.c.a.c("result: " + iA);
        if (iA == 0) {
            this.f5671c.s(com.baidu.mshield.x6.f.f.c());
            this.f5671c.b(true);
            this.f5671c.e(false);
        } else {
            long jA = a();
            if (com.baidu.mshield.b.a.d.b(this.f5669a) && jA > 0) {
                f.b(this.f5669a).a(jA);
            }
        }
    }
}
