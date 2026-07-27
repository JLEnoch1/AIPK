package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import defpackage.jc3;
import defpackage.mf;
import defpackage.p54;
import defpackage.rk2;
import defpackage.sk0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DownloadService extends Service {
    private static final HashMap<Class<? extends DownloadService>, a> k = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final b f9651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f9652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @StringRes
    private final int f9653c;

    @StringRes
    private final int d;
    private a e;
    private int f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private DownloadService f9654a;

        static /* synthetic */ sk0 a(a aVar) {
            aVar.getClass();
            return null;
        }

        public void b(DownloadService downloadService) {
            mf.g(this.f9654a == null);
            this.f9654a = downloadService;
            throw null;
        }

        public void c(DownloadService downloadService) {
            mf.g(this.f9654a == downloadService);
            this.f9654a = null;
        }
    }

    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f9655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9657c;
        final /* synthetic */ DownloadService d;

        private void update() {
            a.a((a) mf.e(this.d.e));
            throw null;
        }

        public void a() {
            if (this.f9657c) {
                return;
            }
            update();
        }

        public void b() {
            this.f9656b = false;
            this.f9655a.removeCallbacksAndMessages(null);
        }
    }

    private static void startService(Context context, Intent intent, boolean z) {
        if (z) {
            p54.Z0(context, intent);
        } else {
            context.startService(intent);
        }
    }

    protected abstract sk0 b();

    @Nullable
    protected abstract jc3 c();

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f9652b;
        if (str != null) {
            rk2.a(this, str, this.f9653c, this.d, 2);
        }
        a aVar = k.get(getClass());
        if (aVar != null) {
            this.e = aVar;
            aVar.b(this);
            return;
        }
        boolean z = this.f9651a != null;
        boolean z2 = p54.f25124a < 31;
        if (z && z2) {
            c();
        }
        b();
        throw null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.j = true;
        ((a) mf.e(this.e)).c(this);
        b bVar = this.f9651a;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int onStartCommand(@androidx.annotation.Nullable android.content.Intent r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.DownloadService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.h = true;
    }
}
