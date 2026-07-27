package com.netease.nimlib.net.a.b;

import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.biz.e.d.j;
import com.netease.nimlib.biz.e.d.k;
import com.netease.nimlib.n.b.h;
import com.netease.nimlib.n.i;
import com.netease.nimlib.n.o;
import com.netease.nimlib.net.a.b.c.d;
import com.netease.nimlib.net.a.b.c.e;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.plugin.interact.IChatRoomInteract;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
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
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f15698a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.netease.nimlib.net.a.b.d.a f15699b;
    private static final Set<String> l = new HashSet<String>() { // from class: com.netease.nimlib.net.a.b.a.1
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

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.net.a.b.b f15700c;
    private HashMap<String, Long> d;
    private final HashMap<String, ArrayList<d>> e;
    private final HashMap<String, AtomicBoolean> f;
    private final HashMap<String, ArrayList<c>> g;
    private final Object h;
    private final Set<c> i;
    private final List<WeakReference<c>> j;
    private long k;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f15708a = new a();
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f15711c;
        private String d;
        private String e;
        private Object f;
        private com.netease.nimlib.net.a.b.c<Object> g;
        private com.netease.nimlib.net.a.b.f.b h;
        private String i;
        private d j;

        c(String str, String str2, String str3, final String str4, Object obj, String str5, final com.netease.nimlib.net.a.b.c<Object> cVar) {
            this.f15710b = str;
            this.f15711c = str2;
            this.d = str3;
            this.e = str4;
            this.f = obj;
            this.g = new com.netease.nimlib.net.a.b.c<Object>() { // from class: com.netease.nimlib.net.a.b.a.c.1
                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2, long j, long j2) {
                    com.netease.nimlib.net.a.b.c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2, j, j2);
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2, String str6) {
                    a.a().b(c.this);
                    o oVarA = o.a();
                    String str7 = str4;
                    h hVar = h.kSucceed;
                    oVarA.a(str7, hVar.a(), str6);
                    i.a().b(str4, hVar.a());
                    com.netease.nimlib.net.a.b.c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2, str6);
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str6) {
                    a.a().b(c.this);
                    o oVarA = o.a();
                    String str7 = str4;
                    h hVar = h.kFailed;
                    oVarA.a(str7, hVar.a(), null);
                    i.a().b(str4, hVar.a());
                    com.netease.nimlib.net.a.b.c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2, i, hAvailableFCSErrorCode, str6);
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj2) {
                    a.a().b(c.this);
                    o oVarA = o.a();
                    String str6 = str4;
                    h hVar = h.kCanceled;
                    oVarA.a(str6, hVar.a(), null);
                    i.a().b(str4, hVar.a());
                    com.netease.nimlib.net.a.b.c cVar2 = cVar;
                    if (cVar2 == null) {
                        return;
                    }
                    cVar2.a(obj2);
                }
            };
            this.i = str5;
            i.a().a(this.e);
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVarC;
            String strA = a.this.f15700c.a(this.f15711c);
            if (!TextUtils.isEmpty(strA) && (dVarC = a.this.f15700c.c(this.f15711c)) != null) {
                this.j = dVarC;
            }
            e eVar = new e(this.j.b(), this.j.c(), this.j.d(), this.e, null);
            if (w.g(this.d)) {
                eVar.b(this.d);
            } else {
                eVar.b(w.f(this.f15711c));
            }
            try {
                this.h = com.netease.nimlib.net.a.b.f.a.a(com.netease.nimlib.c.b(), new File(this.f15711c), this.f, strA, eVar, a.this.new C0563a(this.f15711c, this.j, this.i, this.g));
            } catch (Exception e) {
                com.netease.nimlib.net.a.b.c<Object> cVar = this.g;
                if (cVar != null) {
                    cVar.a(this.f, 1000, null, "exception: " + e.getMessage());
                }
            }
        }

        public void a(boolean z) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "HighAvailableManager upload md5 = " + this.e);
            this.h = com.netease.nimlib.biz.b.b.a().a(this.f15711c, this.d, this.i, this.e, this.f, z, this.g);
        }

        public void a() {
            com.netease.nimlib.net.a.b.f.b bVar = this.h;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public static com.netease.nimlib.net.a.b.d.a d() {
        if (f15699b == null) {
            f15699b = new com.netease.nimlib.net.a.b.d.a();
        }
        return f15699b;
    }

    private d f(String str, String str2) {
        synchronized (this.h) {
            d(str, str2);
            ArrayList<d> arrayList = this.e.get(str2);
            d dVarRemove = null;
            if (NIMUtil.isEmpty(arrayList)) {
                return null;
            }
            String strC = com.netease.nimlib.e.c(str);
            if (TextUtils.isEmpty(strC)) {
                dVarRemove = arrayList.remove(0);
                a(str2);
            } else {
                Iterator<d> it = arrayList.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    if (TextUtils.equals(next.f(), strC)) {
                        it.remove();
                        dVarRemove = next;
                    }
                }
            }
            return dVarRemove;
        }
    }

    public void b() {
        synchronized (this.i) {
            this.i.clear();
        }
        synchronized (this.e) {
            this.e.clear();
        }
        synchronized (this.f) {
            this.f.clear();
        }
        synchronized (this.g) {
            this.g.clear();
        }
        com.netease.nimlib.net.a.b.f.a.a();
        this.k = 0L;
    }

    public synchronized void c() {
        Iterator<WeakReference<c>> it = this.j.iterator();
        while (it.hasNext()) {
            c cVar = it.next().get();
            if (cVar != null) {
                c(cVar);
            }
        }
    }

    public void e() {
        synchronized (this.h) {
            HashMap<String, Long> nosTokenScene = com.netease.nimlib.e.q().getNosTokenScene();
            Set<Map.Entry<String, Long>> setEntrySet = nosTokenScene.entrySet();
            HashMap<String, Long> map = new HashMap<>();
            for (Map.Entry<String, Long> entry : setEntrySet) {
                String key = entry.getKey();
                Long value = entry.getValue();
                if (value.equals(this.d.get(key))) {
                    this.d.remove(key);
                } else {
                    map.put(key, value);
                }
            }
            Iterator<String> it = this.d.keySet().iterator();
            while (it.hasNext()) {
                this.e.remove(it.next());
            }
            this.d = nosTokenScene;
            a(map);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.net.a.b.a$a, reason: collision with other inner class name */
    private class C0563a implements com.netease.nimlib.net.a.b.c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.netease.nimlib.net.a.b.c<Object> f15707c;
        private d d;
        private String e;

        C0563a(String str, d dVar, String str2, com.netease.nimlib.net.a.b.c<Object> cVar) {
            this.f15706b = str;
            this.d = dVar;
            this.f15707c = cVar;
            this.e = str2;
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void a(Object obj, String str, String str2) {
            a.this.f15700c.a(this.f15706b, str2);
            a.this.f15700c.a(this.f15706b, this.d);
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void b(com.netease.nimlib.net.a.b.c.a aVar) {
            com.netease.nimlib.net.a.b.c<Object> cVar = this.f15707c;
            if (cVar != null) {
                cVar.a(aVar.a(), aVar.b(), null, aVar.c());
            }
            if (aVar.b() != 403) {
                com.netease.nimlib.net.a.b.a.b.d(com.netease.nimlib.c.b());
                return;
            }
            a aVarA = a.a();
            d dVar = this.d;
            aVarA.c(dVar != null ? dVar.f() : null, this.e);
            a.this.f15700c.b(this.f15706b);
            a.this.f15700c.d(this.f15706b);
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void c(com.netease.nimlib.net.a.b.c.a aVar) {
            com.netease.nimlib.net.a.b.c<Object> cVar = this.f15707c;
            if (cVar != null) {
                cVar.a(aVar.a());
            }
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void a(Object obj, long j, long j2) {
            com.netease.nimlib.net.a.b.c<Object> cVar = this.f15707c;
            if (cVar != null) {
                cVar.a(obj, j, j2);
            }
        }

        @Override // com.netease.nimlib.net.a.b.c.b
        public void a(com.netease.nimlib.net.a.b.c.a aVar) {
            a.this.f15700c.b(this.f15706b);
            a.this.f15700c.d(this.f15706b);
            com.netease.nimlib.net.a.b.c<Object> cVar = this.f15707c;
            if (cVar != null) {
                cVar.a(aVar.a(), com.netease.nimlib.net.a.c.d.a(this.d, com.netease.nimlib.net.a.b.d.a.f15736a));
            }
        }
    }

    private a() {
        this.d = new HashMap<>();
        this.e = new HashMap<>();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
        this.h = new Object();
        this.j = new LinkedList();
        this.k = 0L;
        this.f15700c = new com.netease.nimlib.net.a.b.b();
        this.i = new HashSet();
        b(null, null);
        f15698a = true;
    }

    public static a a() {
        return b.f15708a;
    }

    private void d(String str, String str2) {
        a(com.netease.nimlib.e.c(str), str, str2);
    }

    public void a(String str, List<d> list) {
        synchronized (this.f) {
            AtomicBoolean atomicBoolean = this.f.get(str);
            if (atomicBoolean != null) {
                atomicBoolean.set(false);
            }
        }
        if (list.size() == 0) {
            b(str);
            return;
        }
        synchronized (this.h) {
            ArrayList<d> arrayList = this.e.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.e.put(str, arrayList);
            }
            arrayList.addAll(list);
            a(str);
        }
        synchronized (this.i) {
            Iterator<c> it = this.i.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (TextUtils.equals(next.i, str)) {
                    next.j = f(next.f15710b, next.i);
                    if (next.j == null) {
                        e(next.f15710b, next.i);
                    } else {
                        next.run();
                        it.remove();
                    }
                }
            }
        }
    }

    public void c(c cVar) {
        synchronized (this.g) {
            Iterator<String> it = this.g.keySet().iterator();
            while (it.hasNext()) {
                if (this.g.get(it.next()).remove(cVar)) {
                    if (cVar.g != null) {
                        cVar.g.a(cVar.f);
                    }
                    return;
                }
            }
            synchronized (this.i) {
                if (this.i.remove(cVar)) {
                    if (cVar.g != null) {
                        cVar.g.a(cVar.f);
                    }
                } else {
                    cVar.a();
                }
            }
        }
    }

    private void d(c cVar) {
        d dVarF = f(cVar.f15710b, cVar.i);
        if (dVarF != null) {
            cVar.j = dVarF;
            cVar.run();
        } else {
            synchronized (this.i) {
                this.i.add(cVar);
            }
        }
    }

    public static boolean f() {
        return f15698a;
    }

    private void e(String str, String str2) {
        Long l2 = this.d.get(str2);
        if (l2 == null) {
            return;
        }
        a(str, str2, l2.longValue());
    }

    public synchronized c b(c cVar) {
        if (cVar == null) {
            return null;
        }
        Iterator<WeakReference<c>> it = this.j.iterator();
        while (it.hasNext()) {
            c cVar2 = it.next().get();
            if (cVar2 != null && cVar2.equals(cVar)) {
                it.remove();
                return cVar2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, String str2) {
        synchronized (this.h) {
            this.e.remove(str2);
        }
        if (!TextUtils.isEmpty(str)) {
            IChatRoomInteract iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class);
            if (iChatRoomInteract != null) {
                e(iChatRoomInteract.getRoomIdByAppKey(str), str2);
                return;
            } else {
                e(null, str2);
                return;
            }
        }
        e(null, str2);
    }

    private void b(String str, String str2) {
        if (this.d.isEmpty()) {
            HashMap<String, Long> nosTokenScene = com.netease.nimlib.e.q().getNosTokenScene();
            this.d = nosTokenScene;
            Set<Map.Entry<String, Long>> setEntrySet = nosTokenScene.entrySet();
            synchronized (this.h) {
                for (Map.Entry<String, Long> entry : setEntrySet) {
                    String key = entry.getKey();
                    this.e.put(key, d.g(this.f15700c.a(key, entry.getValue())));
                    a(str, str2, key);
                }
            }
            return;
        }
        Set<Map.Entry<String, Long>> setEntrySet2 = this.d.entrySet();
        synchronized (this.h) {
            Iterator<Map.Entry<String, Long>> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                a(str, str2, it.next().getKey());
            }
        }
    }

    public c a(FileAttachment fileAttachment, Object obj, com.netease.nimlib.net.a.b.c cVar) {
        return a("", fileAttachment, obj, cVar);
    }

    private boolean c(String str) {
        IChatRoomInteract iChatRoomInteract;
        if (TextUtils.isEmpty(str) || (iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class)) == null) {
            return false;
        }
        return iChatRoomInteract.independent(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.netease.nimlib.net.a.b.a.c a(java.lang.String r11, com.netease.nimlib.sdk.msg.attachment.FileAttachment r12, java.lang.Object r13, com.netease.nimlib.net.a.b.c r14) {
        /*
            r10 = this;
            java.lang.String r0 = r12.getPath()
            java.lang.String r0 = com.netease.nimlib.o.w.c(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L16
            java.util.Set<java.lang.String> r1 = com.netease.nimlib.net.a.b.a.l
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L2b
        L16:
            boolean r0 = r12 instanceof com.netease.nimlib.sdk.msg.attachment.AudioAttachment
            if (r0 == 0) goto L1d
            java.lang.String r0 = "audio/aac"
            goto L2d
        L1d:
            boolean r0 = r12 instanceof com.netease.nimlib.sdk.msg.attachment.ImageAttachment
            if (r0 == 0) goto L24
            java.lang.String r0 = "image/jpeg"
            goto L2d
        L24:
            boolean r0 = r12 instanceof com.netease.nimlib.sdk.msg.attachment.VideoAttachment
            if (r0 == 0) goto L2b
            java.lang.String r0 = "video/mp4"
            goto L2d
        L2b:
            java.lang.String r0 = ""
        L2d:
            r4 = r0
            java.lang.String r3 = r12.getPath()
            java.lang.String r5 = r12.getMd5()
            java.lang.String r7 = r12.getNosTokenSceneKey()
            boolean r8 = r12.isForceUpload()
            r1 = r10
            r2 = r11
            r6 = r13
            r9 = r14
            com.netease.nimlib.net.a.b.a$c r11 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.net.a.b.a.a(java.lang.String, com.netease.nimlib.sdk.msg.attachment.FileAttachment, java.lang.Object, com.netease.nimlib.net.a.b.c):com.netease.nimlib.net.a.b.a$c");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.netease.nimlib.net.a.b.a.c a(com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment r11, java.lang.Object r12, com.netease.nimlib.net.a.b.c<java.lang.Object> r13) {
        /*
            r10 = this;
            java.lang.String r0 = r11.getPath()
            java.lang.String r0 = com.netease.nimlib.o.w.c(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L16
            java.util.Set<java.lang.String> r1 = com.netease.nimlib.net.a.b.a.l
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L2b
        L16:
            boolean r0 = r11 instanceof com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAudioAttachment
            if (r0 == 0) goto L1d
            java.lang.String r0 = "audio/aac"
            goto L2d
        L1d:
            boolean r0 = r11 instanceof com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageImageAttachment
            if (r0 == 0) goto L24
            java.lang.String r0 = "image/jpeg"
            goto L2d
        L24:
            boolean r0 = r11 instanceof com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment
            if (r0 == 0) goto L2b
            java.lang.String r0 = "video/mp4"
            goto L2d
        L2b:
            java.lang.String r0 = ""
        L2d:
            r4 = r0
            java.lang.String r2 = ""
            java.lang.String r3 = r11.getPath()
            java.lang.String r5 = r11.getMd5()
            java.lang.String r7 = r11.getSceneName()
            r8 = 0
            r1 = r10
            r6 = r12
            r9 = r13
            com.netease.nimlib.net.a.b.a$c r11 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.net.a.b.a.a(com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment, java.lang.Object, com.netease.nimlib.net.a.b.c):com.netease.nimlib.net.a.b.a$c");
    }

    public c a(String str, String str2, Object obj, String str3, boolean z, com.netease.nimlib.net.a.b.c cVar) {
        return a(null, str, "", str2, obj, str3, z, cVar);
    }

    private void b(String str) {
        if (NIMUtil.isEmpty(this.e.get(str)) && this.i.size() != 0) {
            synchronized (this.i) {
                Iterator<c> it = this.i.iterator();
                while (it.hasNext()) {
                    c next = it.next();
                    if (str.equals(next.i)) {
                        if (next.g != null) {
                            next.g.a(next.f, TTAdConstant.INTERACTION_TYPE_CODE, null, null);
                        }
                        it.remove();
                    }
                }
            }
        }
    }

    public c a(String str, String str2, String str3, Object obj, String str4, boolean z, com.netease.nimlib.net.a.b.c cVar) {
        return a(str, str2, "", str3, obj, str4, z, cVar);
    }

    public c a(String str, String str2, String str3, String str4, Object obj, String str5, boolean z, com.netease.nimlib.net.a.b.c cVar) {
        if (!TextUtils.isEmpty(str5) && this.d.containsKey(str5)) {
            File file = new File(str2);
            if (!file.exists()) {
                String str6 = "the file " + str2 + " not exists";
                if (cVar != null) {
                    cVar.a(obj, 6, null, str6);
                }
                com.netease.nimlib.log.c.b.a.f("NosUploadManager", str6);
                return null;
            }
            String strB = TextUtils.isEmpty(str4) ? m.b(str2) : str4;
            o.a().a(strB);
            c cVar2 = new c(str, str2, str3, strB, obj, str5, cVar);
            a(cVar2);
            if (com.netease.nimlib.biz.b.b.a().b()) {
                cVar2.a(z);
                return cVar2;
            }
            long length = file.length();
            if (length >= this.k && !z) {
                synchronized (this.g) {
                    ArrayList<c> arrayList = this.g.get(strB);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.g.put(strB, arrayList);
                    }
                    arrayList.add(cVar2);
                }
                i.a().c(strB);
                final com.netease.nimlib.biz.d.d.b bVar = new com.netease.nimlib.biz.d.d.b(strB, length);
                a(str, new com.netease.nimlib.biz.g.c(bVar) { // from class: com.netease.nimlib.net.a.b.a.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        super.a(aVar);
                        a.this.a((j) aVar, aVar.r(), bVar.d());
                    }
                });
            } else {
                d(cVar2);
            }
            return cVar2;
        }
        String str7 = "the [" + str5 + "] sceneKey must not null and added to NosTokenSceneConfig before use it";
        if (cVar != null) {
            cVar.a(obj, 5, null, str7);
        }
        com.netease.nimlib.log.c.b.a.f("NosUploadManager", str7);
        return null;
    }

    public synchronized boolean a(c cVar) {
        return this.j.add(new WeakReference<>(cVar));
    }

    public void a(j jVar, int i, String str) {
        ArrayList<c> arrayListRemove;
        synchronized (this.g) {
            arrayListRemove = this.g.remove(str);
        }
        if (NIMUtil.isEmpty(arrayListRemove)) {
            return;
        }
        String strA = jVar.a();
        if (i != 200) {
            i.a().a(str, i);
        }
        if (TextUtils.isEmpty(strA)) {
            a(arrayListRemove);
        } else {
            a(arrayListRemove, strA);
        }
        if (i == 200) {
            this.k = jVar.b();
        }
    }

    public void a(String str, String str2) {
        b(str, str2);
    }

    private void a(HashMap<String, Long> map) {
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            a((String) null, entry.getKey(), entry.getValue().longValue());
        }
    }

    private void a(String str, String str2, long j) {
        synchronized (this.f) {
            AtomicBoolean atomicBoolean = this.f.get(str2);
            if (atomicBoolean == null) {
                atomicBoolean = new AtomicBoolean(false);
                this.f.put(str2, atomicBoolean);
            }
            if (atomicBoolean.compareAndSet(false, true)) {
                com.netease.nimlib.log.c.b.a.d("NosUploadManager", "request nos tokens");
                final com.netease.nimlib.biz.d.d.h hVar = new com.netease.nimlib.biz.d.d.h(30, str2, j);
                a(str, new com.netease.nimlib.biz.g.c(hVar) { // from class: com.netease.nimlib.net.a.b.a.3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        super.a(aVar);
                        ArrayList arrayList = new ArrayList();
                        String strD = hVar.d();
                        if (aVar.n()) {
                            k kVar = (k) aVar;
                            String strC = com.netease.nimlib.e.c(aVar.j().p());
                            for (com.netease.nimlib.push.packet.b.c cVar : kVar.a()) {
                                d dVar = new d();
                                dVar.c(cVar.c(3));
                                dVar.b(cVar.c(2));
                                dVar.d(cVar.c(1));
                                dVar.a(cVar.d(4));
                                dVar.a(cVar.e(7));
                                dVar.a(cVar.c(8));
                                dVar.e(cVar.c(9));
                                dVar.f(strC);
                                arrayList.add(dVar);
                            }
                        }
                        a.this.a(strD, arrayList);
                    }
                });
            }
        }
    }

    private void a(String str) {
        ArrayList<d> arrayList = this.e.get(str);
        this.f15700c.a(str, this.d.get(str), d.a(arrayList));
    }

    private void a(String str, String str2, String str3) {
        ArrayList<d> arrayList = this.e.get(str3);
        if (TextUtils.isEmpty(str)) {
            if (arrayList == null || arrayList.size() <= 10) {
                e(str2, str3);
                return;
            }
            return;
        }
        int i = 0;
        if (arrayList != null) {
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().f(), str)) {
                    i++;
                }
            }
        }
        if (i <= 10) {
            e(str2, str3);
        }
    }

    private void a(String str, com.netease.nimlib.biz.g.d dVar) {
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.biz.i.a().a(dVar);
            return;
        }
        IChatRoomInteract iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class);
        if (c(str)) {
            iChatRoomInteract.addSendTask(dVar, str);
        } else {
            com.netease.nimlib.biz.i.a().a(dVar);
        }
    }

    private void a(ArrayList<c> arrayList) {
        Iterator<c> it = arrayList.iterator();
        while (it.hasNext()) {
            d(it.next());
        }
    }

    private void a(ArrayList<c> arrayList, String str) {
        for (c cVar : arrayList) {
            if (cVar.g != null) {
                cVar.g.a(cVar.f, str);
            }
        }
    }
}
