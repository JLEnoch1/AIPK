package com.netease.nimlib.net.a.a;

import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.netease.nimlib.biz.d.d.i;
import com.netease.nimlib.net.a.a.c;
import com.netease.nimlib.plugin.interact.IChatRoomInteract;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, List<e>> f15687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, h> f15688c;
    private com.netease.nimlib.c.b.b d;

    private class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f15694c;
        private long d;
        private com.netease.nimlib.net.a.a.a e;
        private String f;

        public a(String str, String str2, long j, com.netease.nimlib.net.a.a.a aVar) {
            this.f15693b = str;
            this.f15694c = str2;
            this.d = j;
            this.e = aVar;
        }

        public void a(String str) {
            this.f = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g.this.a(this.f, this.f15693b, this.f15694c, this.d, this.e);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("RES", "Download exception: " + th);
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f15695a = new g();
    }

    private void c() {
        this.f15687b = new HashMap();
        this.f15688c = new HashMap();
        this.d = new com.netease.nimlib.c.b.b("HttpDownloadManager", com.netease.nimlib.c.b.b.f14873b, true);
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
        this.f15687b.remove(str);
        h hVar = this.f15688c.get(str);
        if (hVar != null) {
            hVar.f15696a.b();
            this.f15688c.remove(str);
            b(hVar);
        }
    }

    private boolean g(String str) {
        IChatRoomInteract iChatRoomInteract;
        if (TextUtils.isEmpty(str) || (iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class)) == null) {
            return false;
        }
        return iChatRoomInteract.independent(str);
    }

    public void b(e eVar) {
        synchronized (this.f15686a) {
            String strB = eVar.b();
            List<e> list = this.f15687b.get(strB);
            if (list != null) {
                eVar.f();
                list.remove(eVar);
                if (list.size() == 0) {
                    f(strB);
                }
            }
        }
    }

    private g() {
        this.f15686a = new Object();
        c();
    }

    public static g a() {
        return b.f15695a;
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

    public void a(e eVar) {
        a(true, eVar);
    }

    public void a(boolean z, e eVar) {
        h hVar;
        String strB = eVar.b();
        synchronized (this.f15686a) {
            List<e> linkedList = this.f15687b.get(strB);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                this.f15687b.put(strB, linkedList);
            }
            if (!linkedList.contains(eVar)) {
                linkedList.add(eVar);
            }
            hVar = this.f15688c.get(strB);
        }
        if (z) {
            if (hVar == null) {
                a(strB, eVar.d(), eVar.e());
            }
        } else {
            if (hVar == null) {
                a aVar = new a(strB, eVar.d(), eVar.e(), new com.netease.nimlib.net.a.a.b(strB, eVar.d()));
                aVar.a(eVar.i());
                aVar.run();
                return;
            }
            a(hVar);
        }
    }

    public void b() {
        synchronized (this.f15686a) {
            for (Object obj : this.f15687b.keySet().toArray()) {
                List<e> list = this.f15687b.get(obj);
                if (list != null) {
                    Iterator<e> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().f();
                    }
                }
                f((String) obj);
            }
        }
    }

    h b(String str) {
        h hVar;
        synchronized (this.f15686a) {
            hVar = this.f15688c.get(str);
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2, long j, com.netease.nimlib.net.a.a.a aVar, String str3, h hVar) {
        hVar.f15696a.a(new c.a.C0562a(str, str3).a(str2).a(aVar).a(j).a());
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        synchronized (this.f15686a) {
            if (this.f15688c.get(str) == hVar) {
                this.f15688c.remove(str);
                this.f15687b.remove(str);
            }
        }
        b(hVar);
    }

    List<e> a(String str) {
        List<e> list;
        synchronized (this.f15686a) {
            list = this.f15687b.get(str);
        }
        return list;
    }

    private void a(String str, String str2, long j) {
        this.d.execute(new a(str, str2, j, new com.netease.nimlib.net.a.a.b(str, str2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3, long j, com.netease.nimlib.net.a.a.a aVar) {
        synchronized (this.f15686a) {
            if (this.f15687b.containsKey(str2) && !this.f15688c.containsKey(str2)) {
                h hVar = new h(c.a());
                this.f15688c.put(str2, hVar);
                if (e(str2)) {
                    a(str, str2, j, aVar, str3, hVar);
                } else {
                    b(str2, null, j, aVar, str3, hVar);
                }
            }
        }
    }

    private void b(h hVar) {
        synchronized (hVar) {
            hVar.notifyAll();
        }
    }

    private void a(String str, final String str2, final long j, final com.netease.nimlib.net.a.a.a aVar, final String str3, final h hVar) {
        com.netease.nimlib.biz.g.c cVar = new com.netease.nimlib.biz.g.c(new i(str2)) { // from class: com.netease.nimlib.net.a.a.g.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                if (aVar2.n()) {
                    String strA = ((com.netease.nimlib.biz.e.d.h) aVar2).a();
                    if (!TextUtils.isEmpty(strA)) {
                        g.this.b(strA, str2, j, aVar, str3, hVar);
                        return;
                    }
                }
                g.this.b(str2, null, j, aVar, str3, hVar);
            }
        };
        if (g(str)) {
            ((IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class)).addSendTask(cVar, str);
        } else {
            com.netease.nimlib.biz.i.a().a(cVar);
        }
    }

    private void a(h hVar) {
        synchronized (hVar) {
            try {
                hVar.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static String a(long j, boolean z) {
        if (j <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        sb.append("createTime");
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb.append(System.currentTimeMillis() / 1000);
        sb.append("&");
        sb.append("survivalTime");
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb.append(j);
        return sb.toString();
    }
}
