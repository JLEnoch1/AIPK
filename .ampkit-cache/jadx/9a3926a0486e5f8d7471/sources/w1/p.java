package w1;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f14369h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q2.o f14371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f14372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f14373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f14375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f14376g;

    public p(long j6, q2.o oVar, long j7) {
        this(j6, oVar, oVar.f13022a, Collections.emptyMap(), j7, 0L, 0L);
    }

    public static long a() {
        return f14369h.getAndIncrement();
    }

    public p(long j6, q2.o oVar, Uri uri, Map map, long j7, long j8, long j9) {
        this.f14370a = j6;
        this.f14371b = oVar;
        this.f14372c = uri;
        this.f14373d = map;
        this.f14374e = j7;
        this.f14375f = j8;
        this.f14376g = j9;
    }
}
