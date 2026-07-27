package com.mob.commons.a;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.ab;
import com.mob.tools.MobLog;
import com.mob.tools.b.h;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f extends c {

    public static class a {
        private static volatile a d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f13274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AtomicInteger f13276c = new AtomicInteger(0);

        private a() {
            com.mob.tools.utils.f.a().a(new f.a() { // from class: com.mob.commons.a.f.a.1
                @Override // com.mob.tools.utils.f.a
                public void a() {
                    if (com.mob.commons.b.c()) {
                        if (System.currentTimeMillis() - a.this.f13274a >= ((Integer) com.mob.commons.b.a("gpdi", 120)).intValue() * 1000) {
                            MobLog.getInstance().d("[cl] tme > ", new Object[0]);
                            a.this.b();
                            a.this.f13274a = System.currentTimeMillis();
                        }
                        a.this.c();
                    }
                }
            });
        }

        private void d() {
            float fA;
            Object objC = com.mob.tools.utils.f.a().c();
            this.f13276c.getAndIncrement();
            this.f13275b = System.currentTimeMillis();
            Object objB = com.mob.tools.utils.f.a().b();
            if (objC == null || objB == null) {
                fA = 0.0f;
            } else {
                try {
                    fA = new h.a(objC).a(objB);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                    return;
                }
            }
            if (objC != null) {
                if (objB == null || fA > ((Float) com.mob.commons.b.a("gped", Float.valueOf(10.0f))).floatValue()) {
                    MobLog.getInstance().d("[cl] cur != las", new Object[0]);
                    com.mob.tools.utils.f.a().a(objC);
                    f fVar = new f();
                    fVar.a(true).a(objC).b(false);
                    d.a().a(fVar, 0L, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            this.f13276c.getAndSet(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            if (this.f13276c.get() >= 3 || System.currentTimeMillis() - this.f13275b < ((Integer) com.mob.commons.b.a("gpdi", 120)).intValue() * 1000) {
                return;
            }
            d();
        }

        public static a a() {
            if (d == null) {
                synchronized (a.class) {
                    if (d == null) {
                        d = new a();
                    }
                }
            }
            return d;
        }
    }

    public f() {
        super(com.mob.commons.l.a("002Ofm%i"), 0L, com.mob.commons.l.a("006;fm;i-gl+flj"), 60L, c.a(com.mob.commons.l.a("002Ofm%i"), (Long) 0L));
    }

    private void m() {
        DH.requester(MobSDK.getContext()).getPosCommForce(0, 0, true, false).getMbcdi().getMcdi().request(new DH.DHResponder() { // from class: com.mob.commons.a.f.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                List<HashMap<String, Object>> listA;
                JSONObject jSONObject;
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty() || (listA = f.this.a(dHResponse.getPosCommForce(new int[0]))) == null || listA.isEmpty()) {
                    return;
                }
                HashMap<String, Object> map = listA.get(listA.size() - 1);
                if (map == null || map.isEmpty()) {
                    return;
                }
                f.this.a(map, map);
                HashMap map2 = map.get("nl") != null ? (HashMap) map.get("nl") : null;
                String mcdi = dHResponse.getMcdi();
                String mbcdi = dHResponse.getMbcdi();
                if (!TextUtils.isEmpty(mbcdi)) {
                    map.put("cbsmt", mbcdi);
                }
                if (!TextUtils.isEmpty(mcdi)) {
                    map.put("cssmt", mcdi);
                }
                if (map2 == null || map2.isEmpty()) {
                    jSONObject = new JSONObject(f.this.b(dHResponse.getPosCommForce(new int[0]).get(listA.size() - 1)));
                } else {
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("ltdmt", map2.get("ltdmt"));
                    treeMap.put("lndmt", map2.get("lndmt"));
                    jSONObject = new JSONObject(treeMap);
                }
                String strMD5 = Data.MD5(jSONObject.toString());
                ab abVarA = ab.a();
                String str = ab.g;
                String strB = abVarA.b(str, (String) null);
                ab abVarA2 = ab.a();
                String str2 = ab.h;
                long jB = abVarA2.b(str2, 0L);
                long jLongValue = ((Long) f.this.a(com.mob.commons.l.a("0066fmYiDgl6fli"), 3600L)).longValue() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strB) || !strB.equals(strMD5) || jCurrentTimeMillis - jB >= jLongValue) {
                    int i = f.this.g() ? 1 : jCurrentTimeMillis - jB >= jLongValue ? 2 : 3;
                    map.put("pt", Integer.valueOf(i));
                    if (map2 != null && !map2.isEmpty()) {
                        map2.put("pt", Integer.valueOf(i));
                    }
                    f.this.a("O_LCMT", map);
                    ab.a().a(str, strMD5);
                    ab.a().a(str2, jCurrentTimeMillis);
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        HashMap<String, Object> map;
        if (this.f13252b == null) {
            m();
            return;
        }
        MobLog.getInstance().d("[cl] paramObj not null", new Object[0]);
        Object obj = this.f13252b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        List<HashMap<String, Object>> listA = a((List) arrayList);
        if (listA == null || listA.isEmpty() || (map = listA.get(listA.size() - 1)) == null || map.isEmpty()) {
            return;
        }
        map.put("pt", 4);
        a("O_LCMT", map);
    }

    @Override // com.mob.commons.a.c
    protected void c() {
        a.a();
    }
}
