package com.netease.nimlib.n;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.b> f15564a = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f15565a = new c();
    }

    public static c a() {
        return a.f15565a;
    }

    public void b(String str, String str2, boolean z) {
        a(str, str2, z, false);
    }

    public void a(String str, String str2, boolean z) {
        a(str, str2, z, true);
    }

    private void a(String str, String str2, boolean z, boolean z2) {
        try {
            com.netease.nimlib.n.e.b bVar = new com.netease.nimlib.n.e.b();
            bVar.a(z2);
            boolean zA = com.netease.nimlib.n.f.a.a();
            bVar.b(zA);
            bVar.c(Long.parseLong(str));
            bVar.d(com.netease.nimlib.n.f.a.a(zA));
            if (str2 == null) {
                str2 = com.netease.nimlib.e.b();
            }
            bVar.d(str2);
            bVar.g(com.netease.nimlib.o.p.i(com.netease.nimlib.c.b()));
            bVar.c(z ? "auto_login" : "manual_login");
            com.netease.nimlib.log.b.G("ChatRoomEventManager startTrackEvent model = " + bVar.n());
            this.f15564a.put(str, bVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ChatRoomEventManager", " startTrackEvent Exception", th);
        }
    }

    public void a(String str, List<String> list) {
        try {
            com.netease.nimlib.log.b.G("ChatRoomEventManager updateLinkAddressList linkList = " + list);
            com.netease.nimlib.n.e.b bVar = this.f15564a.get(str);
            if (bVar == null || list == null) {
                return;
            }
            bVar.e(com.netease.nimlib.o.f.f(list));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ChatRoomEventManager", " updateLinkAddressList Exception", th);
        }
    }

    public void a(String str, String str2) {
        try {
            com.netease.nimlib.log.b.G("ChatRoomEventManager updateSuccessLinkAddress currentLinkAddress = " + str2);
            com.netease.nimlib.n.e.b bVar = this.f15564a.get(str);
            if (bVar != null) {
                bVar.f(str2);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ChatRoomEventManager", " updateCurrentLinkAddress Exception", th);
        }
    }

    public void a(String str, int i) {
        try {
            com.netease.nimlib.log.b.G("ChatRoomEventManagerstopTrackEvent resultCode = " + i);
            com.netease.nimlib.n.e.b bVarRemove = this.f15564a.remove(str);
            if (bVarRemove != null) {
                bVarRemove.b(i);
                bVarRemove.b(com.netease.nimlib.n.f.a.a(bVarRemove.b()));
                if (i != 200) {
                    if (com.netease.nimlib.n.a.a.f15501b.containsKey(Integer.valueOf(i))) {
                        bVarRemove.h(com.netease.nimlib.n.a.a.f15501b.get(Integer.valueOf(i)));
                    } else {
                        bVarRemove.h(com.netease.nimlib.n.a.a.f15500a);
                    }
                }
                com.netease.nimlib.apm.a.a("chatroomLogin", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) bVarRemove);
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ChatRoomEventManager", " stopTrackEvent Exception", e);
        }
    }
}
