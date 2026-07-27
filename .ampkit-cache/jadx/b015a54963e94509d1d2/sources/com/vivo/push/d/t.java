package com.vivo.push.d;

import android.text.TextUtils;
import com.vivo.push.d.r;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class t implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s f19073a;

    t(s sVar) {
        this.f19073a = sVar;
    }

    @Override // com.vivo.push.d.r.a
    public final void a() {
        long jL = com.vivo.push.e.a().l();
        if (jL < 1400 && jL != 1340) {
            com.vivo.push.util.p.b("OnNotificationArrivedTask", "引擎版本太低，不支持正向展示功能，pushEngineSDKVersion：".concat(String.valueOf(jL)));
            return;
        }
        HashMap map = new HashMap();
        map.put("srt", "1");
        map.put("message_id", String.valueOf(this.f19073a.f19071b.f()));
        String strB = com.vivo.push.util.z.b(((com.vivo.push.l) this.f19073a.f19072c).f19104a, ((com.vivo.push.l) this.f19073a.f19072c).f19104a.getPackageName());
        if (!TextUtils.isEmpty(strB)) {
            map.put("app_id", strB);
        }
        map.put("type", "1");
        map.put("dtp", "1");
        com.vivo.push.util.e.a(6L, map);
    }

    @Override // com.vivo.push.d.r.a
    public final void b() {
        HashMap map = new HashMap();
        map.put("messageID", String.valueOf(this.f19073a.f19071b.f()));
        String strB = com.vivo.push.util.z.b(((com.vivo.push.l) this.f19073a.f19072c).f19104a, ((com.vivo.push.l) this.f19073a.f19072c).f19104a.getPackageName());
        if (!TextUtils.isEmpty(strB)) {
            map.put("remoteAppId", strB);
        }
        com.vivo.push.util.e.a(2122L, map);
    }
}
