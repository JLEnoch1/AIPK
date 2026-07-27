package com.netease.nimlib.biz.e.d;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"27"})
public class b extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14619c = false;
    private long d = 0;
    private boolean e = false;
    private boolean f = false;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ GetAppGrayConfigResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ GetAppGrayConfigResponse end ****************");
        }
        String strC = cVarA.c(0);
        this.d = cVarA.e(1);
        if (TextUtils.isEmpty(strC)) {
            this.f14619c = false;
            this.e = false;
            this.d = 0L;
            this.f = false;
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strC);
            this.f14619c = jSONObject.optBoolean("mixStoreEnable");
            this.e = jSONObject.optBoolean("eidEnable");
            this.f = jSONObject.optBoolean("abTestIntervalFlag");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            this.f14619c = false;
            this.e = false;
            this.d = 0L;
            this.f = false;
            return null;
        }
    }

    public boolean b() {
        return this.f;
    }

    public long c() {
        return this.d;
    }

    public boolean d() {
        return this.e;
    }

    public boolean a() {
        return this.f14619c;
    }
}
