package defpackage;

import android.media.metrics.LogSessionId;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public final class qx2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final qx2 f25742b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final a f25743a;

    @RequiresApi(31)
    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f25744b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LogSessionId f25745a;

        public a(LogSessionId logSessionId) {
            this.f25745a = logSessionId;
        }
    }

    static {
        f25742b = p54.f25124a < 31 ? new qx2() : new qx2(a.f25744b);
    }

    public qx2() {
        this((a) null);
        mf.g(p54.f25124a < 31);
    }

    @RequiresApi(31)
    public LogSessionId a() {
        return ((a) mf.e(this.f25743a)).f25745a;
    }

    @RequiresApi(31)
    public qx2(LogSessionId logSessionId) {
        this(new a(logSessionId));
    }

    private qx2(@Nullable a aVar) {
        this.f25743a = aVar;
    }
}
