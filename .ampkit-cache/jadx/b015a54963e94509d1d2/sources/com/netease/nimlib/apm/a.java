package com.netease.nimlib.apm;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>> f14210a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.netease.nimlib.apm.c.a f14211b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List<String> f14212c = new LinkedList();
    private static final Object d = new Object();

    public static void a(Context context) {
        com.netease.nimlib.apm.event.a.b().a(context);
    }

    public static void b() {
        com.netease.nimlib.apm.event.a.b().e();
    }

    public static void c() {
        com.netease.nimlib.apm.event.a.b().f();
    }

    public static void a(com.netease.nimlib.apm.c.a aVar) {
        f14211b = aVar;
    }

    public static void a(Map<String, String> map, Map<String, Object> map2) {
        com.netease.nimlib.apm.event.a.c().a(map);
        com.netease.nimlib.apm.event.a.c().b(map2);
    }

    public static void a(String str, Object obj) {
        Map<String, Object> mapC = com.netease.nimlib.apm.event.a.c().c();
        if (mapC == null) {
            return;
        }
        mapC.put(str, obj);
    }

    public static void a(Map<String, Object> map) {
        Map<String, Object> mapC = com.netease.nimlib.apm.event.a.c().c();
        if (mapC == null) {
            return;
        }
        for (String str : map.keySet()) {
            mapC.put(str, map.get(str));
        }
    }

    public static void a(com.netease.nimlib.apm.event.c.b bVar) {
        com.netease.nimlib.apm.event.a.c().a(bVar);
    }

    public static void a() {
        com.netease.nimlib.apm.event.a.b().d();
    }

    public static <T extends com.netease.nimlib.apm.b.a> void a(com.netease.nimlib.apm.b.b<T> bVar, T t) {
        if (bVar == null || t == null) {
            return;
        }
        com.netease.nimlib.log.b.G("updateTrackEventExtension eventKey = " + bVar.p() + ",extension = " + t.d());
        List<T> listM = bVar.m();
        if (listM == null) {
            listM = new ArrayList<>();
            bVar.a(listM);
        }
        if (listM.size() == 0) {
            listM.add(t);
            return;
        }
        for (T t2 : listM) {
            if (t2 != null && t2.a(t)) {
                return;
            }
        }
        listM.add(t);
    }

    public static <T extends com.netease.nimlib.apm.b.a> void a(com.netease.nimlib.apm.b.b<T> bVar, com.netease.nimlib.apm.b.b<T> bVar2) {
        boolean z;
        if (bVar == null) {
            return;
        }
        bVar.a(bVar2.e());
        bVar.c(bVar2.g());
        bVar.c(bVar2.i());
        List<T> listM = bVar.m();
        if (listM == null) {
            listM = new ArrayList<>();
            bVar.a(listM);
        }
        List<T> listM2 = bVar2.m();
        if (listM2 != null) {
            ArrayList arrayList = new ArrayList();
            for (T t : listM2) {
                Iterator<T> it = listM.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    T next = it.next();
                    if (next != null && next.a(t)) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    arrayList.add(t);
                }
            }
            if (arrayList.size() > 0) {
                listM.addAll(arrayList);
            }
        }
    }

    public static void a(String str, com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a> bVar) {
        if (bVar == null) {
            return;
        }
        if (com.netease.nimlib.n.d.a.a().a(bVar)) {
            com.netease.nimlib.log.b.G("filter recordEvent eventKey = " + str + ", map = " + bVar.n());
            return;
        }
        Map<String, Object> mapN = bVar.n();
        com.netease.nimlib.log.b.G("recordEvent eventKey = " + str + ",eventModel = " + mapN);
        com.netease.nimlib.apm.event.a.b().a(str, mapN, bVar.o());
    }
}
