package com.mob.commons.a;

import android.content.pm.ApplicationInfo;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.MobProduct;
import com.mob.commons.ab;
import com.mob.commons.u;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import com.mob.tools.utils.DH;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class m extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f13291c = com.mob.commons.m.a("016:dcdbcjdabfciejdcefdbdjbfdaccfaeg");
    private static final String d = com.mob.commons.m.a("0168dcdbcjdabfeadbccdcegdjbfdjdbdadb");

    public m() {
        super(com.mob.commons.m.a("002he"), 0L, com.mob.commons.m.a("005heVchRbh"), 86400L, c.a(com.mob.commons.m.a("002he"), (Long) 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object b(HashMap<String, Object> map) {
        try {
            map.put(com.mob.commons.m.a("005ahe^dbFg"), Long.valueOf(System.currentTimeMillis()));
            return b(map, com.mob.commons.i.a().a("gclg") + com.mob.commons.m.a("004jahe"));
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return null;
        }
    }

    private void n() {
        DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.commons.a.m.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                final List list;
                HashMap<String, Object> map = new HashMap<>();
                String strA = u.a();
                String strA2 = com.mob.commons.e.a((MobProduct) null);
                map.put(com.mob.commons.m.a("006bhh)cfGd3ca"), strA);
                map.put(com.mob.commons.m.a("006bhhhCcfch"), DH.SyncMtd.getPackageName());
                map.put(com.mob.commons.m.a("006bhh9bb;dZbh"), Integer.valueOf(DH.SyncMtd.getAppVersion()));
                map.put(com.mob.commons.m.a("004.babebgba"), strA2);
                map.put(com.mob.commons.m.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                map.put(com.mob.commons.m.a("011cdg,debibhcfOgBcaYhd"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(com.mob.commons.m.a("009ebZdg;g!ei[he'db8g"), Long.valueOf(ab.a().b(m.f13291c, 0L)));
                String strEncodeToString = Base64.encodeToString((strA + Constants.COLON_SEPARATOR + strA2).getBytes("utf-8"), 2);
                map.put(com.mob.commons.m.a("009eb(dgPgWeiHhe!ccba"), strEncodeToString);
                HashMap map2 = (HashMap) m.b(map, com.mob.commons.i.a().a("gclg") + com.mob.commons.m.a("004jTbb!he"));
                if (map2 == null || map2.size() == 0 || (list = (List) map2.get(com.mob.commons.m.a("004hWcfchdg"))) == null || list.size() <= 0) {
                    return;
                }
                ab.a().a(m.f13291c, System.currentTimeMillis());
                final ArrayList arrayList = new ArrayList();
                MobLog.getInstance().d("[dhss] vpl", new Object[0]);
                DH.RequestBuilder requestBuilderRequester = DH.requester(MobSDK.getContext());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    requestBuilderRequester.getMpfos(DH.GPI_STRATEGY_VALIDITY_3_MINUTE, (String) it.next(), 0);
                }
                requestBuilderRequester.request(new DH.DHResponder() { // from class: com.mob.commons.a.m.1.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse2) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            boolean z = true;
                            try {
                                Object mpfos = dHResponse2.getMpfos(i);
                                if (mpfos != null) {
                                    String str = (String) list.get(i);
                                    ApplicationInfo applicationInfoA = com.mob.tools.c.a(mpfos, str);
                                    HashMap map3 = new HashMap();
                                    map3.put(com.mob.commons.m.a("006bhhhZcfch"), str);
                                    map3.put(com.mob.commons.m.a("006bhhLbb;dAbh"), com.mob.tools.c.c(mpfos, str));
                                    if (applicationInfoA != null) {
                                        int i2 = applicationInfoA.flags;
                                        boolean z2 = (i2 & 1) == 1;
                                        boolean z3 = (i2 & 128) != 0;
                                        String strA3 = com.mob.commons.m.a("0053bgdgdgcadg");
                                        if (!z2 && !z3) {
                                            z = false;
                                        }
                                        map3.put(strA3, Boolean.valueOf(z));
                                    }
                                    arrayList.add(map3);
                                }
                            } catch (Throwable th) {
                                MobLog.getInstance().d(th);
                            }
                        }
                    }
                });
                map.remove(com.mob.commons.m.a("011cdg7debibhcf*g;ca:hd"));
                map.remove(com.mob.commons.m.a("009eb1dg'gYeiJhe1dbXg"));
                map.remove(com.mob.commons.m.a("009eb1dg<g*eiYhe!ccba"));
                map.put(com.mob.commons.m.a("005;bdbibaQde"), DH.SyncMtd.getModel());
                map.put(com.mob.commons.m.a("008<baNbgdg-bgbd@d"), Long.valueOf(System.currentTimeMillis()));
                map.put(com.mob.commons.m.a("002Ebgba"), strEncodeToString);
                map.put(com.mob.commons.m.a("004h_cfchdg"), arrayList);
                Object objB = m.this.b(map);
                if (objB == null) {
                    objB = m.this.b(map);
                }
                if (objB == null) {
                    m.this.a(map);
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            try {
                Thread.sleep(((Long) a(d(), 0L)).longValue() * 1000);
                HashMap<String, Object> map = (HashMap) ab.a().c(d, null);
                if (map != null && !map.isEmpty() && b(map) != null) {
                    a((HashMap<String, Object>) null);
                }
            } catch (Throwable unused) {
            }
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object b(HashMap<String, Object> map, String str) throws Throwable {
        if (!com.mob.commons.b.c()) {
            return null;
        }
        return new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b67" + com.mob.commons.m.a("023VfdUb@fbHab%fgbagifb$dYcd4d.ba!d4fjfb)dXfcfhfd0b0hdcd"), "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1").requestSynchronized(map, str, false);
    }

    public synchronized void a(HashMap<String, Object> map) {
        if (map == null) {
            ab.a().b(d);
        } else {
            ab.a().b(d, map);
        }
    }
}
