package com.netease.nimlib.v2.c;

import android.net.Uri;
import android.text.TextUtils;
import com.netease.nimlib.biz.d.d.i;
import com.netease.nimlib.biz.e.d.h;
import com.netease.nimlib.plugin.interact.IV2ChatRoomInteract;
import com.netease.nimlib.v2.c.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f16919a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, List<e>> f16920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, g> f16921c;
    private com.netease.nimlib.c.b.b d;
    private final com.netease.nimlib.v2.e.b e;
    private int f;

    private class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f16927c;
        private long d;
        private com.netease.nimlib.v2.c.a e;
        private int f;

        public a(int i, String str, String str2, long j, com.netease.nimlib.v2.c.a aVar) {
            this.f = i;
            this.f16926b = str;
            this.f16927c = str2;
            this.d = j;
            this.e = aVar;
        }

        public void a(int i) {
            this.f = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f, this.f16926b, this.f16927c, this.d, this.e);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("RES", "Download exception: " + th);
            }
        }
    }

    public c(int i, com.netease.nimlib.v2.e.b bVar) {
        this.f = i;
        this.e = bVar;
        b();
    }

    private void b() {
        this.f16920b = new HashMap();
        this.f16921c = new HashMap();
        this.d = new com.netease.nimlib.c.b.b("V2HttpDownloadManager", com.netease.nimlib.c.b.b.f14873b, true);
    }

    public static boolean c(String str) {
        String queryParameter;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(d(str));
        String queryParameter2 = null;
        try {
            queryParameter = uri.getQueryParameter("createTime");
        } catch (Throwable th) {
            th = th;
            queryParameter = null;
        }
        try {
            queryParameter2 = uri.getQueryParameter("survivalTime");
        } catch (Throwable th2) {
            th = th2;
            th.printStackTrace();
        }
        return (TextUtils.isEmpty(queryParameter) || TextUtils.isEmpty(queryParameter2) || (System.currentTimeMillis() / 1000) - Long.valueOf(queryParameter).longValue() <= Long.valueOf(queryParameter2).longValue()) ? false : true;
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("http://") || str.startsWith("https://")) {
            return str;
        }
        return "http://" + str;
    }

    public static boolean e(String str) {
        String queryParameter;
        try {
            queryParameter = Uri.parse(str).getQueryParameter("_im_url");
        } catch (Throwable th) {
            th.printStackTrace();
            queryParameter = null;
        }
        return com.netease.nimlib.o.b.a(queryParameter) == 1;
    }

    private void f(String str) {
        this.f16920b.remove(str);
        g gVar = this.f16921c.get(str);
        if (gVar != null) {
            gVar.f16942a.a();
            this.f16921c.remove(str);
            b(gVar);
        }
    }

    public void a(e eVar) {
        if (eVar instanceof com.netease.nimlib.v2.e.a) {
            this.e.a((com.netease.nimlib.v2.e.a) eVar);
        } else {
            a(true, eVar);
        }
    }

    g b(String str) {
        g gVar;
        synchronized (this.f16919a) {
            gVar = this.f16921c.get(str);
        }
        return gVar;
    }

    private void a(boolean z, e eVar) {
        g gVar;
        String strA = eVar.a();
        synchronized (this.f16919a) {
            List<e> linkedList = this.f16920b.get(strA);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                this.f16920b.put(strA, linkedList);
            }
            if (!linkedList.contains(eVar)) {
                linkedList.add(eVar);
            }
            gVar = this.f16921c.get(strA);
        }
        if (z) {
            if (gVar == null) {
                a(eVar.h(), strA, eVar.c(), eVar.d());
            }
        } else {
            if (gVar == null) {
                a aVar = new a(eVar.h(), strA, eVar.c(), eVar.d(), new b(this, strA, eVar.c()));
                aVar.a(eVar.h());
                aVar.run();
                return;
            }
            a(gVar);
        }
    }

    private void b(g gVar) {
        synchronized (gVar) {
            gVar.notifyAll();
        }
    }

    public void a() {
        this.e.b(this.f);
        synchronized (this.f16919a) {
            for (Object obj : this.f16920b.keySet().toArray()) {
                List<e> list = this.f16920b.get(obj);
                if (list != null) {
                    Iterator<e> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().e();
                    }
                }
                f((String) obj);
            }
        }
    }

    List<e> a(String str) {
        List<e> list;
        synchronized (this.f16919a) {
            list = this.f16920b.get(str);
        }
        return list;
    }

    private void a(int i, String str, String str2, long j) {
        this.d.execute(new a(i, str, str2, j, new b(this, str, str2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, String str2, long j, com.netease.nimlib.v2.c.a aVar) {
        synchronized (this.f16919a) {
            if (this.f16920b.containsKey(str) && !this.f16921c.containsKey(str)) {
                g gVar = new g(d.a(i));
                this.f16921c.put(str, gVar);
                if (e(str)) {
                    a(i, str, j, aVar, str2, gVar);
                } else {
                    a(str, (String) null, j, aVar, str2, gVar);
                }
            }
        }
    }

    private void a(int i, final String str, final long j, final com.netease.nimlib.v2.c.a aVar, final String str2, final g gVar) {
        i iVar = new i(str);
        iVar.b(true);
        com.netease.nimlib.biz.g.c cVar = new com.netease.nimlib.biz.g.c(iVar) { // from class: com.netease.nimlib.v2.c.c.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                if (aVar2.n()) {
                    String strA = ((h) aVar2).a();
                    if (!TextUtils.isEmpty(strA)) {
                        c.this.a(strA, str, j, aVar, str2, gVar);
                        return;
                    }
                }
                c.this.a(str, (String) null, j, aVar, str2, gVar);
            }
        };
        if (i != 0) {
            IV2ChatRoomInteract iV2ChatRoomInteract = (IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class);
            if (iV2ChatRoomInteract != null) {
                iV2ChatRoomInteract.addSendTask(i, cVar);
                return;
            } else {
                com.netease.nimlib.biz.i.a().a(cVar);
                return;
            }
        }
        com.netease.nimlib.biz.i.a().a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, long j, com.netease.nimlib.v2.c.a aVar, String str3, g gVar) {
        gVar.f16942a.a(new d.a.C0583a(str, str3).a(str2).a(aVar).a(j).a());
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        synchronized (this.f16919a) {
            if (this.f16921c.get(str) == gVar) {
                this.f16921c.remove(str);
                this.f16920b.remove(str);
            }
        }
        b(gVar);
    }

    private void a(g gVar) {
        synchronized (gVar) {
            try {
                gVar.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
