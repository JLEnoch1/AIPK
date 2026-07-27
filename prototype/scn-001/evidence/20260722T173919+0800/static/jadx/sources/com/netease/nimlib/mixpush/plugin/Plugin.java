package com.netease.nimlib.mixpush.plugin;

import android.content.Context;
import com.netease.nimlib.c;
import com.netease.nimlib.i.k;
import com.netease.nimlib.mixpush.e;
import com.netease.nimlib.mixpush.e.b;
import com.netease.nimlib.plugin.a;
import com.netease.nimlib.plugin.d;
import com.netease.nimlib.plugin.interact.IMixPushInteract;
import com.netease.nimlib.sdk.mixpush.MixPushService;
import com.netease.nimlib.sdk.mixpush.QChatPushService;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@d
public class Plugin implements a {
    @Override // com.netease.nimlib.plugin.a
    public MsgAttachment a(int i, JSONObject jSONObject) {
        return null;
    }

    @Override // com.netease.nimlib.plugin.a
    public Map<Class<?>, Class<? extends k>> a() {
        HashMap map = new HashMap(1);
        map.put(MixPushService.class, com.netease.nimlib.mixpush.e.a.class);
        map.put(QChatPushService.class, b.class);
        return map;
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context, boolean z, boolean z2) {
    }

    @Override // com.netease.nimlib.plugin.a
    public Map<Class<? extends com.netease.nimlib.biz.e.a>, com.netease.nimlib.biz.c.a> b() {
        return new HashMap();
    }

    @Override // com.netease.nimlib.plugin.a
    public void c(Context context) {
        e.i();
    }

    @Override // com.netease.nimlib.plugin.a
    public void b(Context context) {
        com.netease.nimlib.mixpush.b.a(c.f().mixPushConfig);
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context) {
        com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class, MixPushInteract.class);
        com.netease.nimlib.log.b.z("PluginInteractManager add MixPushInteract");
    }
}
