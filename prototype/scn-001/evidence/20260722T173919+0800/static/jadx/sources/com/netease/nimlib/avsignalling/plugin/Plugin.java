package com.netease.nimlib.avsignalling.plugin;

import android.content.Context;
import com.netease.nimlib.avsignalling.a.c;
import com.netease.nimlib.avsignalling.f.d;
import com.netease.nimlib.avsignalling.f.e;
import com.netease.nimlib.avsignalling.f.f;
import com.netease.nimlib.avsignalling.g.b;
import com.netease.nimlib.i.k;
import com.netease.nimlib.plugin.a;
import com.netease.nimlib.plugin.interact.ISignallingInteract;
import com.netease.nimlib.sdk.avsignalling.SignallingService;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class Plugin implements a {
    @Override // com.netease.nimlib.plugin.a
    public MsgAttachment a(int i, JSONObject jSONObject) {
        return null;
    }

    @Override // com.netease.nimlib.plugin.a
    public Map<Class<?>, Class<? extends k>> a() {
        HashMap map = new HashMap();
        map.put(SignallingService.class, b.class);
        return map;
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context, boolean z, boolean z2) {
    }

    @Override // com.netease.nimlib.plugin.a
    public Map<Class<? extends com.netease.nimlib.biz.e.a>, com.netease.nimlib.biz.c.a> b() {
        HashMap map = new HashMap();
        map.put(com.netease.nimlib.avsignalling.f.a.class, new com.netease.nimlib.avsignalling.a.a());
        map.put(e.class, new c());
        map.put(d.class, new com.netease.nimlib.avsignalling.a.d());
        map.put(com.netease.nimlib.avsignalling.f.c.class, new com.netease.nimlib.avsignalling.a.e());
        map.put(com.netease.nimlib.avsignalling.f.b.class, new com.netease.nimlib.avsignalling.a.b());
        map.put(f.class, new com.netease.nimlib.avsignalling.a.f());
        return map;
    }

    @Override // com.netease.nimlib.plugin.a
    public void c(Context context) {
        SignallingInteract.a();
        com.netease.nimlib.avsignalling.c.a.a().b();
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context) {
        com.netease.nimlib.plugin.interact.b.a().a(ISignallingInteract.class, SignallingInteract.class);
    }

    @Override // com.netease.nimlib.plugin.a
    public void b(Context context) {
        SignallingInteract.a();
        com.netease.nimlib.avsignalling.c.a.a().b();
    }
}
