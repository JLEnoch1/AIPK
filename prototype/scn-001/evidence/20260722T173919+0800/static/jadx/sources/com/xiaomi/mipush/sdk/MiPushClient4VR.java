package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.hs;
import com.xiaomi.push.ie;

/* JADX INFO: loaded from: classes5.dex */
public class MiPushClient4VR {
    public static void uploadData(Context context, String str) {
        ie ieVar = new ie();
        ieVar.c(hp.VRUpload.f652a);
        ieVar.b(b.m189a(context).m190a());
        ieVar.d(context.getPackageName());
        ieVar.a("data", str);
        ieVar.a(com.xiaomi.push.service.at.a());
        an.a(context).a(ieVar, hf.Notification, (hs) null);
    }
}
