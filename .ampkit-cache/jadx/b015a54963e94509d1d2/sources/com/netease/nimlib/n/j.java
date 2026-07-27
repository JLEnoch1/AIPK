package com.netease.nimlib.n;

import com.netease.nimlib.push.net.d;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15626a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15627b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15628c = 0;
    private boolean d = false;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final j f15629a = new j();
    }

    public static j a() {
        return a.f15629a;
    }

    public void b(d.b bVar) {
        if (bVar != d.b.MAIN) {
            return;
        }
        boolean zA = com.netease.nimlib.n.f.a.a();
        this.d = zA;
        this.f15628c = com.netease.nimlib.n.f.a.a(zA);
        com.netease.nimlib.log.b.G("startTrackLink time = " + this.f15628c);
    }

    public void a(d.b bVar) {
        if (bVar != d.b.MAIN) {
            return;
        }
        boolean zA = com.netease.nimlib.n.f.a.a();
        this.f15627b = zA;
        this.f15626a = com.netease.nimlib.n.f.a.a(zA);
        com.netease.nimlib.log.b.G("startTrackLBS time = " + this.f15626a);
    }

    public com.netease.nimlib.n.c.i a(int i, String str, String str2, d.b bVar) {
        String str3;
        if (bVar != d.b.MAIN || this.f15626a == 0) {
            return null;
        }
        try {
            com.netease.nimlib.n.c.i iVarG = com.netease.nimlib.n.c.i.g();
            iVarG.a(this.f15626a);
            iVarG.b(com.netease.nimlib.n.f.a.a(this.f15627b));
            iVarG.a(i);
            boolean z = i == 200;
            iVarG.a(z);
            if (z) {
                str3 = "lbs success";
            } else {
                str3 = "lbs error, body: " + str2;
            }
            iVarG.d(str3);
            iVarG.b("HTTP");
            iVarG.c(str);
            com.netease.nimlib.ipc.e.a(iVarG);
            return iVarG;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushEventSender", "stopTrackLBSExtension Exception", th);
            return null;
        }
    }

    public com.netease.nimlib.n.c.i a(String str, com.netease.nimlib.push.net.lbs.b bVar, d.b bVar2) {
        if (bVar2 != d.b.MAIN || this.f15628c == 0) {
            return null;
        }
        try {
            com.netease.nimlib.n.c.i iVarG = com.netease.nimlib.n.c.i.g();
            iVarG.a(false);
            iVarG.a(this.f15628c);
            iVarG.b(com.netease.nimlib.n.f.a.a(this.d));
            iVarG.b("TCP");
            iVarG.c(bVar != null ? bVar.toString() : null);
            iVarG.d(str);
            com.netease.nimlib.ipc.e.a(iVarG);
            return iVarG;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushEventSender", "sendLinkException Exception", th);
            return null;
        }
    }

    public com.netease.nimlib.n.c.i a(com.netease.nimlib.push.net.lbs.b bVar, d.b bVar2) {
        if (bVar2 != d.b.MAIN || this.f15628c == 0) {
            return null;
        }
        try {
            com.netease.nimlib.n.c.i iVarG = com.netease.nimlib.n.c.i.g();
            iVarG.a(true);
            iVarG.a(this.f15628c);
            iVarG.b(com.netease.nimlib.n.f.a.a(this.d));
            iVarG.d("link success");
            iVarG.b("TCP");
            iVarG.c(bVar != null ? bVar.toString() : null);
            com.netease.nimlib.ipc.e.a(iVarG);
            return iVarG;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushEventSender", "sendLinkSuccess Exception", th);
            return null;
        }
    }
}
