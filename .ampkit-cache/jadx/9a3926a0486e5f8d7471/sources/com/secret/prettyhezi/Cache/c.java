package com.secret.prettyhezi.Cache;

import com.secret.prettyhezi.Server.d0;
import com.secret.prettyhezi.Server.e0;
import com.secret.prettyhezi.Server.l;
import com.secret.prettyhezi.Server.m;
import com.secret.prettyhezi.Yclh4J3zF;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static c f6124g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f6125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f6126b = {2, 4, 5};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6127c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList[][] f6128d = (ArrayList[][]) Array.newInstance((Class<?>) ArrayList.class, 8, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile g f6129e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f6130f = false;

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            c cVar = c.this;
            cVar.f6129e = cVar.n();
            while (c.this.f6129e != null) {
                c cVar2 = c.this;
                if (cVar2.f6130f) {
                    return;
                }
                cVar2.f6129e.stop = false;
                c.this.f6129e.DoDownload();
                if (c.this.f6129e.status == 2) {
                    c cVar3 = c.this;
                    cVar3.g(cVar3.f6129e);
                } else {
                    c cVar4 = c.this;
                    cVar4.i(cVar4.f6129e.navMode, false);
                }
                c cVar5 = c.this;
                cVar5.f6129e = cVar5.n();
                if (c.this.f6129e != null && c.this.f6129e.IsRetry() && !c.this.f6130f) {
                    try {
                        Thread.sleep(5000L);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public c() {
        f6124g = this;
        this.f6125a = "VideoDownload";
        this.f6125a = g4.h.j().getFilesDir().getAbsolutePath() + File.separator + this.f6125a;
        File file = new File(this.f6125a);
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    private g k(e eVar) {
        g gVar = new g();
        gVar.navMode = eVar.navMode == 3 ? 4 : 5;
        gVar.id = eVar.id;
        l lVar = new l();
        gVar.co = lVar;
        lVar.f7320w = eVar.width;
        lVar.f7318h = eVar.height;
        lVar.f7319p = eVar.img;
        e0 e0Var = new e0();
        gVar.f6142me = e0Var;
        e0Var.f7320w = eVar.videoWidth();
        gVar.f6142me.f7318h = eVar.videoHeight();
        e0 e0Var2 = gVar.f6142me;
        String str = eVar.playUrl;
        e0Var2.f7319p = str;
        e0Var2.f7302d = eVar.m3u8Url;
        gVar.dur = eVar.duration;
        gVar.status = eVar.states;
        gVar.fileSize = eVar.fileSize;
        gVar.downloadPos = eVar.downloadPos;
        gVar.tsFiles = eVar.tsFiles;
        gVar.totalFiles = eVar.totalFiles;
        if (str.endsWith(".mp4")) {
            gVar.mp4File = eVar.m3u8File;
        } else {
            gVar.m3u8File = eVar.m3u8File;
            gVar.m3u8Folder = eVar.folder;
        }
        gVar.stop = false;
        return gVar;
    }

    private g l(h hVar) {
        m mVar = hVar.video;
        g gVar = new g();
        gVar.navMode = 2;
        gVar.id = mVar.id;
        l lVar = new l();
        gVar.co = lVar;
        lVar.f7320w = mVar.thumbWidth();
        gVar.co.f7318h = mVar.thumbHeight();
        gVar.co.f7319p = mVar.img;
        e0 e0Var = new e0();
        gVar.f6142me = e0Var;
        e0Var.f7320w = mVar.videoWidth();
        gVar.f6142me.f7318h = mVar.videoHeight();
        e0 e0Var2 = gVar.f6142me;
        e0Var2.f7319p = mVar.vod;
        e0Var2.f7302d = mVar.download;
        gVar.dur = mVar.duration;
        gVar.status = hVar.states;
        gVar.fileSize = hVar.fileSize;
        gVar.downloadPos = hVar.downloadPos;
        gVar.mp4File = hVar.downloadFile;
        gVar.stop = false;
        return gVar;
    }

    public static c p() {
        return f6124g;
    }

    private ArrayList r(String str) {
        try {
            return new ArrayList(Arrays.asList((g[]) com.secret.prettyhezi.f.b(g4.c.g(this.f6125a + File.separator + str), g[].class)));
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    private void s(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        try {
            g4.c.k(this.f6125a + File.separator + str, com.secret.prettyhezi.f.e(arrayList.toArray()));
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    public void a(int i6, d0 d0Var, String str) {
        g gVar = new g(i6, d0Var);
        synchronized (this.f6127c) {
            ArrayList arrayListQ = q(i6, true);
            gVar.status = 2;
            gVar.fileSize = f4.b.e(str, gVar.mp4File);
            arrayListQ.add(0, gVar);
            s(o(i6, true), arrayListQ);
        }
    }

    public void b(int i6, d0 d0Var) {
        g gVar = new g(i6, d0Var);
        synchronized (this.f6127c) {
            ArrayList arrayListQ = q(i6, false);
            arrayListQ.add(0, gVar);
            s(o(i6, false), arrayListQ);
        }
        t();
    }

    public boolean c(Yclh4J3zF yclh4J3zF) {
        boolean z5;
        synchronized (this.f6127c) {
            int size = 0;
            for (int i6 : this.f6126b) {
                size += q(i6, false).size();
            }
            z5 = size < 10;
        }
        if (!z5) {
            yclh4J3zF.q("最多允许同时下载10个视频，请等待其它的先下载完");
        }
        return z5;
    }

    public ArrayList d(int i6, boolean z5) {
        ArrayList arrayList;
        synchronized (this.f6127c) {
            arrayList = (ArrayList) q(i6, z5).clone();
        }
        return arrayList;
    }

    public g e(int i6, boolean z5, long j6) {
        synchronized (this.f6127c) {
            ArrayList arrayListQ = q(i6, z5);
            for (int i7 = 0; i7 < arrayListQ.size(); i7++) {
                g gVar = (g) arrayListQ.get(i7);
                if (gVar.id == j6) {
                    return gVar;
                }
            }
            return null;
        }
    }

    public String f() {
        return this.f6125a;
    }

    public void g(g gVar) {
        synchronized (this.f6127c) {
            int i6 = gVar.navMode;
            ArrayList arrayListQ = q(i6, false);
            ArrayList arrayListQ2 = q(i6, true);
            arrayListQ.remove(gVar);
            arrayListQ2.add(0, gVar);
            s(o(i6, false), arrayListQ);
            s(o(i6, true), arrayListQ2);
        }
    }

    public void h(g gVar, boolean z5) {
        synchronized (this.f6127c) {
            int i6 = gVar.navMode;
            ArrayList arrayListQ = q(i6, z5);
            arrayListQ.remove(gVar);
            s(o(i6, z5), arrayListQ);
        }
        gVar.OnDelete();
    }

    public void i(int i6, boolean z5) {
        synchronized (this.f6127c) {
            s(o(i6, z5), q(i6, z5));
        }
    }

    public void j() {
        d dVar = new d();
        if (dVar.f6138f.size() > 0) {
            ArrayList arrayListQ = q(2, false);
            for (int i6 = 0; i6 < dVar.f6138f.size(); i6++) {
                arrayListQ.add(l((h) dVar.f6138f.get(i6)));
            }
            s(o(2, false), arrayListQ);
        }
        if (dVar.f6139g.size() > 0) {
            ArrayList arrayListQ2 = q(2, true);
            for (int i7 = 0; i7 < dVar.f6139g.size(); i7++) {
                arrayListQ2.add(l((h) dVar.f6139g.get(i7)));
            }
            s(o(2, true), arrayListQ2);
        }
        if (dVar.f6140h.size() > 0) {
            ArrayList arrayListQ3 = q(4, false);
            ArrayList arrayListQ4 = q(5, false);
            for (int i8 = 0; i8 < dVar.f6140h.size(); i8++) {
                g gVarK = k((e) dVar.f6140h.get(i8));
                if (gVarK.navMode == 4) {
                    arrayListQ3.add(gVarK);
                } else {
                    arrayListQ4.add(gVarK);
                }
            }
            s(o(4, false), arrayListQ3);
            s(o(5, false), arrayListQ4);
        }
        if (dVar.f6141i.size() > 0) {
            ArrayList arrayListQ5 = q(4, true);
            ArrayList arrayListQ6 = q(5, true);
            for (int i9 = 0; i9 < dVar.f6141i.size(); i9++) {
                g gVarK2 = k((e) dVar.f6141i.get(i9));
                if (gVarK2.navMode == 4) {
                    arrayListQ5.add(gVarK2);
                } else {
                    arrayListQ6.add(gVarK2);
                }
            }
            s(o(4, true), arrayListQ5);
            s(o(5, true), arrayListQ6);
        }
    }

    g m(int i6, int i7) {
        for (g gVar : q(i6, false)) {
            if (gVar.status == i7) {
                return gVar;
            }
        }
        return null;
    }

    g n() {
        synchronized (this.f6127c) {
            int[] iArr = {1, 0, 3, 4};
            for (int i6 = 0; i6 < 4; i6++) {
                int i7 = iArr[i6];
                for (int i8 : this.f6126b) {
                    g gVarM = m(i8, i7);
                    if (gVarM != null) {
                        return gVarM;
                    }
                }
            }
            return null;
        }
    }

    String o(int i6, boolean z5) {
        String str = i6 == 2 ? "videos" : i6 == 4 ? "films" : i6 == 5 ? "longVideos" : "unknown";
        if (!z5) {
            return str;
        }
        return str + "_completed";
    }

    ArrayList q(int i6, boolean z5) {
        ArrayList arrayList = this.f6128d[i6][z5 ? 1 : 0];
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayListR = r(o(i6, z5));
        this.f6128d[i6][z5 ? 1 : 0] = arrayListR;
        return arrayListR;
    }

    public void t() {
        this.f6130f = false;
        if (this.f6129e == null) {
            new a().start();
        }
    }

    public void u() {
        if (this.f6129e != null) {
            this.f6129e.stop = true;
        }
        this.f6130f = true;
    }
}
