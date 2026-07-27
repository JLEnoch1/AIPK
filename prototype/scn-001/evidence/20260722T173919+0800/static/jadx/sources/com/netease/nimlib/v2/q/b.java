package com.netease.nimlib.v2.q;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.biz.e.d.j;
import com.netease.nimlib.biz.e.d.k;
import com.netease.nimlib.d.g;
import com.netease.nimlib.n.b.h;
import com.netease.nimlib.n.i;
import com.netease.nimlib.n.o;
import com.netease.nimlib.net.a.b.c;
import com.netease.nimlib.net.a.b.c.d;
import com.netease.nimlib.net.a.b.c.e;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.plugin.interact.IV2ChatRoomInteract;
import com.netease.nimlib.sdk.NosTokenSceneConfig;
import com.netease.nimlib.sdk.util.NIMUtil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final Set<String> i = new HashSet<String>() { // from class: com.netease.nimlib.v2.q.b.1
        {
            add("aac");
            add("abw");
            add("arc");
            add("avif");
            add("avi");
            add("azw");
            add("bin");
            add("bmp");
            add("bz");
            add("bz2");
            add("cda");
            add("csh");
            add("css");
            add("csv");
            add("doc");
            add("docx");
            add("eot");
            add("epub");
            add("gz");
            add("gif");
            add("htm");
            add("html");
            add("ico");
            add("ics");
            add("jar");
            add("jpeg");
            add("jpg");
            add("js");
            add(BodyData.TYPE_JSON);
            add("jsonld");
            add("mid");
            add("midi");
            add("mjs");
            add("mp3");
            add("mp4");
            add("mpeg");
            add("mpkg");
            add("odp");
            add("ods");
            add("odt");
            add("oga");
            add("ogv");
            add("ogx");
            add("opus");
            add("otf");
            add("png");
            add("pdf");
            add("php");
            add("ppt");
            add("pptx");
            add("rar");
            add("rtf");
            add("sh");
            add("svg");
            add("swf");
            add("tar");
            add("tif");
            add("tiff");
            add("ts");
            add("ttf");
            add("txt");
            add("vsd");
            add("wav");
            add("weba");
            add("webm");
            add("webp");
            add("woff");
            add("woff2");
            add("xhtml");
            add("xls");
            add("xlsx");
            add("xml");
            add("xul");
            add("zip");
            add("3gp");
            add("3g2");
            add("7z");
            add("amr");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.v2.q.a f17537a;
    private final com.netease.nimlib.v2.q.a.b k;
    private final com.netease.nimlib.v2.e.b l;
    private Context m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, Long> f17538b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, ArrayList<d>> f17539c = new HashMap<>();
    private final HashMap<String, AtomicBoolean> d = new HashMap<>();
    private final HashMap<String, ArrayList<RunnableC0593b>> e = new HashMap<>();
    private final Object f = new Object();
    private long h = 0;
    private final List<WeakReference<RunnableC0593b>> n = new LinkedList();
    private final com.netease.nimlib.v2.q.c.a j = new com.netease.nimlib.v2.q.c.a();
    private final Set<RunnableC0593b> g = new HashSet();

    /* JADX INFO: renamed from: com.netease.nimlib.v2.q.b$b, reason: collision with other inner class name */
    public class RunnableC0593b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f17549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17550c;
        private String d;
        private String e;
        private String f;
        private Object g;
        private c<Object> h;
        private com.netease.nimlib.v2.q.c.b i;
        private String j;
        private d k;

        RunnableC0593b(Context context, int i, String str, String str2, final String str3, Object obj, String str4, final c<Object> cVar) {
            this.f17549b = context;
            this.f17550c = i;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = obj;
            this.h = new c<Object>() { // from class: com.netease.nimlib.v2.q.b.b.1
                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2, long j, long j2) {
                    c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2, j, j2);
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2, String str5) {
                    RunnableC0593b runnableC0593b = RunnableC0593b.this;
                    b.this.b(runnableC0593b);
                    o oVarA = o.a();
                    String str6 = str3;
                    h hVar = h.kSucceed;
                    oVarA.a(str6, hVar.a(), str5);
                    i.a().b(str3, hVar.a());
                    c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2, str5);
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2, int i2, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str5) {
                    RunnableC0593b runnableC0593b = RunnableC0593b.this;
                    b.this.b(runnableC0593b);
                    o oVarA = o.a();
                    String str6 = str3;
                    h hVar = h.kFailed;
                    oVarA.a(str6, hVar.a(), null);
                    i.a().b(str3, hVar.a());
                    c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2, i2, hAvailableFCSErrorCode, str5);
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2) {
                    RunnableC0593b runnableC0593b = RunnableC0593b.this;
                    b.this.b(runnableC0593b);
                    o oVarA = o.a();
                    String str5 = str3;
                    h hVar = h.kCanceled;
                    oVarA.a(str5, hVar.a(), null);
                    i.a().b(str3, hVar.a());
                    c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2);
                }
            };
            this.j = str4;
            i.a().a(this.f);
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVarC;
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "V2NosUploadManager run md5 = " + this.f + " path = " + this.d);
            String strA = b.this.f17537a.a(this.d);
            if (!TextUtils.isEmpty(strA) && (dVarC = b.this.f17537a.c(this.d)) != null) {
                this.k = dVarC;
            }
            e eVar = new e(this.k.b(), this.k.c(), this.k.d(), this.f, null);
            if (w.g(this.e)) {
                eVar.b(this.e);
            } else {
                eVar.b(w.f(this.d));
            }
            try {
                this.i = b.this.j.a(b.this.k, this.f17549b, new File(this.d), this.g, strA, eVar, b.this.new a(this.f17549b, this.f17550c, this.d, this.k, this.j, this.h));
            } catch (Exception e) {
                c<Object> cVar = this.h;
                if (cVar != null) {
                    cVar.a(this.g, 1000, null, "exception: " + e.getMessage());
                }
            }
        }

        public void a(boolean z) {
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "V2HighAvailableManager upload md5 = " + this.f);
            this.i = b.this.l.a(this.d, this.e, this.j, this.f, this.g, z, this.h);
        }

        public void a() {
            com.netease.nimlib.v2.q.c.b bVar = this.i;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public b(Context context, String str) {
        this.m = context;
        this.l = com.netease.nimlib.v2.e.b.a(str);
        this.k = a(context, str);
        this.f17537a = new com.netease.nimlib.v2.q.a(str);
    }

    private class a implements com.netease.nimlib.net.a.b.c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f17546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17547c;
        private String d;
        private c<Object> e;
        private d f;
        private String g;

        a(Context context, int i, String str, d dVar, String str2, c<Object> cVar) {
            this.f17546b = context;
            this.f17547c = i;
            this.d = str;
            this.f = dVar;
            this.e = cVar;
            this.g = str2;
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void a(Object obj, String str, String str2) {
            b.this.f17537a.a(this.d, str2);
            b.this.f17537a.a(this.d, this.f);
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void b(com.netease.nimlib.net.a.b.c.a aVar) {
            c<Object> cVar = this.e;
            if (cVar != null) {
                cVar.a(aVar.a(), aVar.b(), null, aVar.c());
            }
            if (aVar.b() != 403) {
                b.this.k.e().c(this.f17546b);
                return;
            }
            b bVar = b.this;
            int i = this.f17547c;
            d dVar = this.f;
            bVar.a(i, dVar != null ? dVar.f() : null, this.g);
            b.this.f17537a.b(this.d);
            b.this.f17537a.d(this.d);
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void c(com.netease.nimlib.net.a.b.c.a aVar) {
            c<Object> cVar = this.e;
            if (cVar != null) {
                cVar.a(aVar.a());
            }
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void a(Object obj, long j, long j2) {
            c<Object> cVar = this.e;
            if (cVar != null) {
                cVar.a(obj, j, j2);
            }
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void a(com.netease.nimlib.net.a.b.c.a aVar) {
            b.this.f17537a.b(this.d);
            b.this.f17537a.d(this.d);
            c<Object> cVar = this.e;
            if (cVar != null) {
                cVar.a(aVar.a(), com.netease.nimlib.net.a.c.d.a(this.f, com.netease.nimlib.net.a.b.d.a.f15736a));
            }
        }
    }

    private void d(RunnableC0593b runnableC0593b) {
        d dVarC = c(runnableC0593b.f17550c, runnableC0593b.j);
        if (dVarC != null) {
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "reallyUpload token is not null");
            runnableC0593b.k = dVarC;
            runnableC0593b.run();
        } else {
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "reallyUpload token is null");
            synchronized (this.g) {
                this.g.add(runnableC0593b);
            }
        }
    }

    public synchronized RunnableC0593b b(RunnableC0593b runnableC0593b) {
        if (runnableC0593b == null) {
            return null;
        }
        Iterator<WeakReference<RunnableC0593b>> it = this.n.iterator();
        while (it.hasNext()) {
            RunnableC0593b runnableC0593b2 = it.next().get();
            if (runnableC0593b2 != null && runnableC0593b2.equals(runnableC0593b)) {
                it.remove();
                return runnableC0593b2;
            }
        }
        return null;
    }

    public void c(RunnableC0593b runnableC0593b) {
        synchronized (this.e) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                if (this.e.get(it.next()).remove(runnableC0593b)) {
                    if (runnableC0593b.h != null) {
                        runnableC0593b.h.a(runnableC0593b.g);
                    }
                    return;
                }
            }
            synchronized (this.g) {
                if (!this.g.remove(runnableC0593b)) {
                    runnableC0593b.a();
                } else {
                    if (runnableC0593b.h != null) {
                        runnableC0593b.h.a(runnableC0593b.g);
                    }
                }
            }
        }
    }

    private com.netease.nimlib.v2.q.a.b a(Context context, String str) {
        com.netease.nimlib.v2.q.b.a aVar = new com.netease.nimlib.v2.q.b.a();
        aVar.a(g.h());
        aVar.b(g.i());
        aVar.c(g.j());
        aVar.a(com.netease.nimlib.net.a.b.d.a.f15736a);
        return new com.netease.nimlib.v2.q.a.b(context, str, aVar);
    }

    public void a(String str, List<d> list, int i2) {
        synchronized (this.d) {
            AtomicBoolean atomicBoolean = this.d.get(str);
            if (atomicBoolean != null) {
                atomicBoolean.set(false);
            }
        }
        if (list.isEmpty()) {
            c(str, i2);
            return;
        }
        synchronized (this.f) {
            ArrayList<d> arrayList = this.f17539c.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f17539c.put(str, arrayList);
            }
            arrayList.addAll(list);
            a(str);
        }
        synchronized (this.g) {
            Iterator<RunnableC0593b> it = this.g.iterator();
            while (it.hasNext()) {
                RunnableC0593b next = it.next();
                if (TextUtils.equals(next.j, str)) {
                    next.k = c(next.f17550c, next.j);
                    if (next.k == null) {
                        b(next.f17550c, next.j);
                    } else {
                        next.run();
                        it.remove();
                    }
                }
            }
        }
    }

    private void b(String str, int i2) {
        if (this.f17538b.isEmpty()) {
            HashMap<String, Long> nosTokenScene = NosTokenSceneConfig.defaultConfig().getNosTokenScene();
            this.f17538b = nosTokenScene;
            Set<Map.Entry<String, Long>> setEntrySet = nosTokenScene.entrySet();
            synchronized (this.f) {
                for (Map.Entry<String, Long> entry : setEntrySet) {
                    String key = entry.getKey();
                    this.f17539c.put(key, d.g(this.f17537a.a(key, entry.getValue())));
                    a(str, i2, key);
                }
            }
            return;
        }
        Set<Map.Entry<String, Long>> setEntrySet2 = this.f17538b.entrySet();
        synchronized (this.f) {
            Iterator<Map.Entry<String, Long>> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                a(str, i2, it.next().getKey());
            }
        }
    }

    private d c(int i2, String str) {
        synchronized (this.f) {
            a(i2, str);
            ArrayList<d> arrayList = this.f17539c.get(str);
            d dVarRemove = null;
            if (NIMUtil.isEmpty(arrayList)) {
                return null;
            }
            String strA = i2 > 0 ? a(i2) : null;
            if (!TextUtils.isEmpty(strA)) {
                Iterator<d> it = arrayList.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    if (TextUtils.equals(next.f(), strA)) {
                        it.remove();
                        dVarRemove = next;
                    }
                }
            } else {
                dVarRemove = arrayList.remove(0);
                a(str);
            }
            return dVarRemove;
        }
    }

    private void b(int i2, String str) {
        com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "fetchTokensByScene roomClientId = " + i2 + " sceneKey = " + str);
        if (i2 <= 0) {
            return;
        }
        Long l = this.f17538b.get(str);
        if (l == null) {
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "fetchTokensByScene expireTime is null");
        } else {
            a(i2, str, l.longValue());
        }
    }

    private void c(String str, int i2) {
        if (NIMUtil.isEmpty(this.f17539c.get(str)) && !this.g.isEmpty()) {
            synchronized (this.g) {
                Iterator<RunnableC0593b> it = this.g.iterator();
                while (it.hasNext()) {
                    RunnableC0593b next = it.next();
                    if (str.equals(next.j)) {
                        if (next.h != null) {
                            next.h.a(next.g, i2, null, "get nos token failed");
                        }
                        it.remove();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.netease.nimlib.v2.q.b.RunnableC0593b a(boolean r13, int r14, com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment r15, java.lang.Object r16, com.netease.nimlib.net.a.b.c<java.lang.Object> r17) {
        /*
            r12 = this;
            r0 = r15
            java.lang.String r1 = r15.getPath()
            java.lang.String r1 = com.netease.nimlib.o.w.c(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L17
            java.util.Set<java.lang.String> r2 = com.netease.nimlib.v2.q.b.i
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L2c
        L17:
            boolean r1 = r0 instanceof com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAudioAttachment
            if (r1 == 0) goto L1e
            java.lang.String r1 = "audio/aac"
            goto L2e
        L1e:
            boolean r1 = r0 instanceof com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageImageAttachment
            if (r1 == 0) goto L25
            java.lang.String r1 = "image/jpeg"
            goto L2e
        L25:
            boolean r1 = r0 instanceof com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment
            if (r1 == 0) goto L2c
            java.lang.String r1 = "video/mp4"
            goto L2e
        L2c:
            java.lang.String r1 = ""
        L2e:
            r6 = r1
            java.lang.String r5 = r15.getPath()
            java.lang.String r7 = r15.getMd5()
            java.lang.String r9 = r15.getSceneName()
            r10 = 0
            r2 = r12
            r3 = r13
            r4 = r14
            r8 = r16
            r11 = r17
            com.netease.nimlib.v2.q.b$b r0 = r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.v2.q.b.a(boolean, int, com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment, java.lang.Object, com.netease.nimlib.net.a.b.c):com.netease.nimlib.v2.q.b$b");
    }

    public RunnableC0593b a(boolean z, int i2, String str, String str2, String str3, Object obj, String str4, boolean z2, c cVar) {
        IV2ChatRoomInteract iV2ChatRoomInteract;
        if (!TextUtils.isEmpty(str4) && this.f17538b.get(str4) != null) {
            File file = new File(str);
            if (!file.exists()) {
                String str5 = "the file " + str + " not exists";
                if (cVar != null) {
                    cVar.a(obj, 6, null, str5);
                }
                com.netease.nimlib.log.c.b.a.f("V2NosUploadManager", str5);
                return null;
            }
            String strB = TextUtils.isEmpty(str3) ? m.b(str) : str3;
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "upload md5:" + strB + " path:" + str + " mimeType:" + str2 + " forceUpload:" + z2);
            String strB2 = com.netease.nimlib.e.b();
            if (i2 != 0 && (iV2ChatRoomInteract = (IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class)) != null) {
                strB2 = iV2ChatRoomInteract.getAccountByRoomClientId(i2);
            }
            o.a().a(strB2, strB);
            RunnableC0593b runnableC0593b = new RunnableC0593b(this.m, i2, str, str2, strB, obj, str4, cVar);
            a(runnableC0593b);
            if (z) {
                runnableC0593b.a(z2);
                return runnableC0593b;
            }
            long length = file.length();
            if (length >= this.h && !z2) {
                synchronized (this.e) {
                    ArrayList<RunnableC0593b> arrayList = this.e.get(strB);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.e.put(strB, arrayList);
                    }
                    arrayList.add(runnableC0593b);
                }
                i.a().c(strB);
                final com.netease.nimlib.biz.d.d.b bVar = new com.netease.nimlib.biz.d.d.b(strB, length);
                a(i2, new com.netease.nimlib.biz.g.c(bVar) { // from class: com.netease.nimlib.v2.q.b.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        super.a(aVar);
                        b.this.a((j) aVar, aVar.r(), bVar.d());
                    }
                });
            } else {
                com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "reallyUpload fileSize:" + length + " thresholdSize:" + this.h);
                d(runnableC0593b);
            }
            return runnableC0593b;
        }
        String str6 = "the [" + str4 + "] sceneKey must not null and added to NosTokenSceneConfig before use it";
        if (cVar != null) {
            cVar.a(obj, 5, null, str6);
        }
        com.netease.nimlib.log.c.b.a.f("V2NosUploadManager", str6);
        return null;
    }

    public synchronized boolean a(RunnableC0593b runnableC0593b) {
        return this.n.add(new WeakReference<>(runnableC0593b));
    }

    public synchronized void a() {
        Iterator<WeakReference<RunnableC0593b>> it = this.n.iterator();
        while (it.hasNext()) {
            RunnableC0593b runnableC0593b = it.next().get();
            if (runnableC0593b != null) {
                c(runnableC0593b);
            }
        }
    }

    public void a(j jVar, int i2, String str) {
        ArrayList<RunnableC0593b> arrayListRemove;
        synchronized (this.e) {
            arrayListRemove = this.e.remove(str);
        }
        if (NIMUtil.isEmpty(arrayListRemove)) {
            com.netease.nimlib.log.c.b.a.f("V2NosUploadManager", "judgeQuickTransFile runnableArrayList is empty");
            return;
        }
        String strA = jVar.a();
        if (i2 != 200) {
            i.a().a(str, i2);
        }
        if (TextUtils.isEmpty(strA)) {
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "judgeQuickTransFile reallyUpload size = " + arrayListRemove.size());
            a(arrayListRemove);
        } else {
            com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "judgeQuickTransFile quickUploadSuccess");
            a(arrayListRemove, strA);
        }
        if (i2 == 200) {
            this.h = jVar.b();
        }
    }

    public void a(int i2, NosTokenSceneConfig nosTokenSceneConfig) {
        synchronized (this.f) {
            HashMap<String, Long> nosTokenScene = nosTokenSceneConfig.getNosTokenScene();
            Set<Map.Entry<String, Long>> setEntrySet = nosTokenScene.entrySet();
            HashMap<String, Long> map = new HashMap<>();
            for (Map.Entry<String, Long> entry : setEntrySet) {
                String key = entry.getKey();
                Long value = entry.getValue();
                if (value.equals(this.f17538b.get(key))) {
                    this.f17538b.remove(key);
                } else {
                    map.put(key, value);
                }
            }
            Iterator<String> it = this.f17538b.keySet().iterator();
            while (it.hasNext()) {
                this.f17539c.remove(it.next());
            }
            this.f17538b = nosTokenScene;
            a(i2, map);
        }
    }

    public void a(String str, int i2) {
        com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "fetchToken");
        b(str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str, String str2) {
        synchronized (this.f) {
            this.f17539c.remove(str2);
        }
        if (!TextUtils.isEmpty(str)) {
            if (((IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class)) != null) {
                b(i2, str2);
                return;
            } else {
                b(0, str2);
                return;
            }
        }
        b(0, str2);
    }

    private void a(int i2, HashMap<String, Long> map) {
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            a(i2, entry.getKey(), entry.getValue().longValue());
        }
    }

    private void a(final int i2, String str, long j) {
        com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "requestTokens roomClientId = " + i2 + " sceneKey = " + str);
        synchronized (this.d) {
            AtomicBoolean atomicBoolean = this.d.get(str);
            if (atomicBoolean == null) {
                atomicBoolean = new AtomicBoolean(false);
                this.d.put(str, atomicBoolean);
            }
            if (atomicBoolean.compareAndSet(false, true)) {
                com.netease.nimlib.log.c.b.a.d("V2NosUploadManager", "request nos tokens");
                final com.netease.nimlib.biz.d.d.h hVar = new com.netease.nimlib.biz.d.d.h(30, str, j);
                a(i2, new com.netease.nimlib.biz.g.c(hVar) { // from class: com.netease.nimlib.v2.q.b.3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        super.a(aVar);
                        ArrayList arrayList = new ArrayList();
                        String strD = hVar.d();
                        if (aVar.n()) {
                            String strA = b.this.a(i2);
                            for (com.netease.nimlib.push.packet.b.c cVar : ((k) aVar).a()) {
                                d dVar = new d();
                                dVar.c(cVar.c(3));
                                dVar.b(cVar.c(2));
                                dVar.d(cVar.c(1));
                                dVar.a(cVar.d(4));
                                dVar.a(cVar.e(7));
                                dVar.a(cVar.c(8));
                                dVar.e(cVar.c(9));
                                dVar.f(strA);
                                arrayList.add(dVar);
                            }
                        }
                        b.this.a(strD, arrayList, aVar.r());
                    }
                });
            }
        }
    }

    private void a(String str) {
        ArrayList<d> arrayList = this.f17539c.get(str);
        this.f17537a.a(str, this.f17538b.get(str), d.a(arrayList));
    }

    private void a(int i2, String str) {
        a(a(i2), i2, str);
    }

    private void a(String str, int i2, String str2) {
        ArrayList<d> arrayList = this.f17539c.get(str2);
        if (TextUtils.isEmpty(str)) {
            if (arrayList == null || arrayList.size() <= 10) {
                b(i2, str2);
                return;
            }
            return;
        }
        int i3 = 0;
        if (arrayList != null) {
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().f(), str)) {
                    i3++;
                }
            }
        }
        if (i3 <= 10) {
            b(i2, str2);
        }
    }

    private boolean a(int i2, com.netease.nimlib.biz.g.d dVar) {
        if (i2 == 0) {
            com.netease.nimlib.biz.i.a().a(dVar);
            return true;
        }
        IV2ChatRoomInteract iV2ChatRoomInteract = (IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class);
        if (iV2ChatRoomInteract != null) {
            iV2ChatRoomInteract.addSendTask(i2, dVar);
            return true;
        }
        com.netease.nimlib.biz.i.a().a(dVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i2) {
        IV2ChatRoomInteract iV2ChatRoomInteract;
        if (i2 == 0 || (iV2ChatRoomInteract = (IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class)) == null) {
            return null;
        }
        return iV2ChatRoomInteract.getAppKeyByRoomClientId(i2);
    }

    private void a(ArrayList<RunnableC0593b> arrayList) {
        Iterator<RunnableC0593b> it = arrayList.iterator();
        while (it.hasNext()) {
            d(it.next());
        }
    }

    private void a(ArrayList<RunnableC0593b> arrayList, String str) {
        for (RunnableC0593b runnableC0593b : arrayList) {
            if (runnableC0593b.h != null) {
                runnableC0593b.h.a(runnableC0593b.g, str);
            }
        }
    }
}
