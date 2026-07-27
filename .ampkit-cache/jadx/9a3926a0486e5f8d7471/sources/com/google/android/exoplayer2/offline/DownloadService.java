package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.w;
import java.util.HashMap;
import u1.b;
import v1.c;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final HashMap f4067j = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4075i;

    private static final class a {
        static /* synthetic */ u1.a a(a aVar) {
            aVar.getClass();
            return null;
        }

        public abstract void b(DownloadService downloadService);

        public abstract void c(DownloadService downloadService);
    }

    protected abstract u1.a a();

    protected abstract d b();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f4068b;
        if (str != null) {
            w.a(this, str, this.f4069c, this.f4070d, 2);
        }
        a aVar = (a) f4067j.get(getClass());
        if (aVar == null) {
            a();
            throw null;
        }
        a.a(aVar);
        aVar.b(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f4075i = true;
        ((a) com.google.android.exoplayer2.util.a.e((a) f4067j.get(getClass()))).c(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010b  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int onStartCommand(Intent intent, int i6, int i7) {
        String action;
        String stringExtra;
        String str;
        this.f4071e = i7;
        this.f4073g = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.f4072f |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        android.support.v4.media.a.a(com.google.android.exoplayer2.util.a.e(null));
        switch (action) {
            case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
                if (((b) ((Intent) com.google.android.exoplayer2.util.a.e(intent)).getParcelableExtra("download_request")) != null) {
                    intent.getIntExtra("stop_reason", 0);
                    throw null;
                }
                str = "Ignored ADD_DOWNLOAD: Missing download_request extra";
                break;
                break;
            case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                throw null;
            case "com.google.android.exoplayer.downloadService.action.RESTART":
            case "com.google.android.exoplayer.downloadService.action.INIT":
                if (s0.f4801a >= 26) {
                    boolean z5 = this.f4072f;
                }
                this.f4074h = false;
                throw null;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                throw null;
            case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
                if (((c) ((Intent) com.google.android.exoplayer2.util.a.e(intent)).getParcelableExtra("requirements")) != null) {
                    b();
                    throw null;
                }
                str = "Ignored SET_REQUIREMENTS: Missing requirements extra";
                break;
                break;
            case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                throw null;
            case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) com.google.android.exoplayer2.util.a.e(intent)).hasExtra("stop_reason")) {
                    str = "Ignored SET_STOP_REASON: Missing stop_reason extra";
                    break;
                } else {
                    intent.getIntExtra("stop_reason", 0);
                    throw null;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    throw null;
                }
                str = "Ignored REMOVE_DOWNLOAD: Missing content_id extra";
                break;
                break;
            default:
                if (action.length() == 0) {
                    str = new String("Ignored unrecognized action: ");
                    break;
                } else {
                    str = "Ignored unrecognized action: ".concat(action);
                    break;
                }
                break;
        }
        n.c("DownloadService", str);
        if (s0.f4801a >= 26) {
        }
        this.f4074h = false;
        throw null;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f4073g = true;
    }
}
