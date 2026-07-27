package com.netease.nimlib.superteam.plugin;

import android.content.Context;
import com.netease.nimlib.i.k;
import com.netease.nimlib.plugin.a;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.superteam.SuperTeamService;
import com.netease.nimlib.superteam.a.g;
import com.netease.nimlib.superteam.a.i;
import com.netease.nimlib.superteam.a.o;
import com.netease.nimlib.superteam.a.p;
import com.netease.nimlib.superteam.a.q;
import com.netease.nimlib.superteam.a.r;
import com.netease.nimlib.superteam.a.s;
import com.netease.nimlib.superteam.a.u;
import com.netease.nimlib.superteam.a.v;
import com.netease.nimlib.superteam.a.w;
import com.netease.nimlib.superteam.a.x;
import com.netease.nimlib.superteam.a.y;
import com.netease.nimlib.superteam.b.aa;
import com.netease.nimlib.superteam.b.ab;
import com.netease.nimlib.superteam.b.ac;
import com.netease.nimlib.superteam.b.ad;
import com.netease.nimlib.superteam.b.ae;
import com.netease.nimlib.superteam.b.af;
import com.netease.nimlib.superteam.b.ag;
import com.netease.nimlib.superteam.b.ah;
import com.netease.nimlib.superteam.b.ai;
import com.netease.nimlib.superteam.b.aj;
import com.netease.nimlib.superteam.b.c;
import com.netease.nimlib.superteam.b.d;
import com.netease.nimlib.superteam.b.e;
import com.netease.nimlib.superteam.b.f;
import com.netease.nimlib.superteam.b.h;
import com.netease.nimlib.superteam.b.j;
import com.netease.nimlib.superteam.b.l;
import com.netease.nimlib.superteam.b.m;
import com.netease.nimlib.superteam.b.n;
import com.netease.nimlib.superteam.b.t;
import com.netease.nimlib.superteam.b.z;
import com.netease.nimlib.superteam.c.b;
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
        HashMap map = new HashMap(1);
        map.put(SuperTeamService.class, b.class);
        return map;
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context) {
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context, boolean z, boolean z2) {
    }

    @Override // com.netease.nimlib.plugin.a
    public Map<Class<? extends com.netease.nimlib.biz.e.a>, com.netease.nimlib.biz.c.a> b() {
        HashMap map = new HashMap();
        map.put(aa.class, new s());
        map.put(ac.class, new u());
        map.put(ad.class, new v());
        map.put(j.class, new g());
        map.put(z.class, new r());
        map.put(ah.class, null);
        map.put(d.class, new com.netease.nimlib.superteam.a.d());
        map.put(n.class, new com.netease.nimlib.superteam.a.j());
        map.put(e.class, new com.netease.nimlib.superteam.a.e());
        map.put(l.class, new i());
        map.put(com.netease.nimlib.superteam.b.g.class, null);
        map.put(f.class, new com.netease.nimlib.superteam.a.f());
        map.put(af.class, new x());
        map.put(ai.class, new com.netease.nimlib.superteam.a.z());
        map.put(ag.class, new y());
        map.put(ae.class, new w());
        map.put(m.class, new com.netease.nimlib.biz.c.i.b());
        p pVar = new p();
        map.put(com.netease.nimlib.superteam.b.u.class, pVar);
        map.put(t.class, pVar);
        map.put(com.netease.nimlib.superteam.b.v.class, pVar);
        q qVar = new q();
        map.put(com.netease.nimlib.superteam.b.y.class, qVar);
        map.put(com.netease.nimlib.superteam.b.x.class, qVar);
        map.put(com.netease.nimlib.superteam.b.r.class, new o());
        map.put(com.netease.nimlib.superteam.b.p.class, new com.netease.nimlib.superteam.a.m());
        map.put(com.netease.nimlib.superteam.b.q.class, new com.netease.nimlib.superteam.a.n());
        map.put(com.netease.nimlib.superteam.b.s.class, new com.netease.nimlib.superteam.a.k());
        map.put(c.class, new com.netease.nimlib.superteam.a.c());
        map.put(com.netease.nimlib.superteam.b.a.class, new com.netease.nimlib.superteam.a.a());
        com.netease.nimlib.superteam.a.b bVar = new com.netease.nimlib.superteam.a.b();
        map.put(com.netease.nimlib.superteam.b.b.class, bVar);
        map.put(com.netease.nimlib.superteam.b.w.class, bVar);
        map.put(h.class, null);
        map.put(com.netease.nimlib.superteam.b.i.class, null);
        map.put(aj.class, new com.netease.nimlib.superteam.a.aa());
        map.put(ab.class, new com.netease.nimlib.superteam.a.t());
        map.put(com.netease.nimlib.superteam.b.o.class, new com.netease.nimlib.superteam.a.l());
        map.put(com.netease.nimlib.superteam.b.k.class, new com.netease.nimlib.superteam.a.h());
        map.put(com.netease.nimlib.superteam.b.a.a.class, null);
        return map;
    }

    @Override // com.netease.nimlib.plugin.a
    public void b(Context context) {
    }

    @Override // com.netease.nimlib.plugin.a
    public void c(Context context) {
    }
}
