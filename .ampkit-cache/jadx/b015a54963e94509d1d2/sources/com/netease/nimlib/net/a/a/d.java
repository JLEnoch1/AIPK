package com.netease.nimlib.net.a.a;

import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f15681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f15682b = com.netease.nimlib.c.b.a.c().a("HttpDownload");

    public d(f fVar) {
        this.f15681a = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e eVar) {
        try {
            this.f15681a.onCancel(eVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("HttpDownload", "HttpDownloadBackgroundListener post onCancel error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(e eVar) {
        try {
            this.f15681a.onOK(eVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("HttpDownload", "HttpDownloadBackgroundListener post onOK error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(e eVar) {
        try {
            this.f15681a.onStart(eVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("HttpDownload", "HttpDownloadBackgroundListener post onStart error", th);
        }
    }

    @Override // com.netease.nimlib.net.a.a.f
    public void onCancel(final e eVar) {
        if (this.f15681a == null) {
            return;
        }
        this.f15682b.post(new Runnable() { // from class: m15
            @Override // java.lang.Runnable
            public final void run() {
                this.f24078a.a(eVar);
            }
        });
    }

    @Override // com.netease.nimlib.net.a.a.f
    public void onExpire(final e eVar, final String str) {
        if (this.f15681a == null) {
            return;
        }
        this.f15682b.post(new Runnable() { // from class: q15
            @Override // java.lang.Runnable
            public final void run() {
                this.f25435a.a(eVar, str);
            }
        });
    }

    @Override // com.netease.nimlib.net.a.a.f
    public void onFail(final e eVar, final String str) {
        if (this.f15681a == null) {
            return;
        }
        this.f15682b.post(new Runnable() { // from class: q05
            @Override // java.lang.Runnable
            public final void run() {
                this.f25402a.b(eVar, str);
            }
        });
    }

    @Override // com.netease.nimlib.net.a.a.f
    public void onGetLength(final e eVar, final long j) {
        if (this.f15681a == null) {
            return;
        }
        this.f15682b.post(new Runnable() { // from class: u15
            @Override // java.lang.Runnable
            public final void run() {
                this.f26669a.a(eVar, j);
            }
        });
    }

    @Override // com.netease.nimlib.net.a.a.f
    public void onOK(final e eVar) {
        if (this.f15681a == null) {
            return;
        }
        this.f15682b.post(new Runnable() { // from class: z05
            @Override // java.lang.Runnable
            public final void run() {
                this.f28587a.b(eVar);
            }
        });
    }

    @Override // com.netease.nimlib.net.a.a.f
    public void onProgress(final e eVar, final long j) {
        if (this.f15681a == null) {
            return;
        }
        this.f15682b.post(new Runnable() { // from class: i15
            @Override // java.lang.Runnable
            public final void run() {
                this.f22068a.b(eVar, j);
            }
        });
    }

    @Override // com.netease.nimlib.net.a.a.f
    public void onStart(final e eVar) {
        if (this.f15681a == null) {
            return;
        }
        this.f15682b.post(new Runnable() { // from class: c05
            @Override // java.lang.Runnable
            public final void run() {
                this.f2357a.c(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e eVar, long j) {
        try {
            this.f15681a.onGetLength(eVar, j);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("HttpDownload", "HttpDownloadBackgroundListener post onGetLength error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(e eVar, String str) {
        try {
            this.f15681a.onFail(eVar, str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("HttpDownload", "HttpDownloadBackgroundListener post onFail error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e eVar, String str) {
        try {
            this.f15681a.onExpire(eVar, str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("HttpDownload", "HttpDownloadBackgroundListener post onExpire error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(e eVar, long j) {
        try {
            this.f15681a.onProgress(eVar, j);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("HttpDownload", "HttpDownloadBackgroundListener post onProgress error", th);
        }
    }
}
