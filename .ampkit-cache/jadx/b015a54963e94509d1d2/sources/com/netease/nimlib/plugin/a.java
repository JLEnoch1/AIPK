package com.netease.nimlib.plugin;

import android.content.Context;
import com.netease.nimlib.i.k;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface a {
    MsgAttachment a(int i, JSONObject jSONObject);

    Map<Class<?>, Class<? extends k>> a();

    void a(Context context);

    void a(Context context, boolean z, boolean z2);

    Map<Class<? extends com.netease.nimlib.biz.e.a>, com.netease.nimlib.biz.c.a> b();

    void b(Context context);

    void c(Context context);
}
