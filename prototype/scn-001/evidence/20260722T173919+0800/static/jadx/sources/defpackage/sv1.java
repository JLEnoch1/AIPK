package defpackage;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.a;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class sv1 {
    private static final AtomicLong h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f26320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f26321c;
    public final Map<String, List<String>> d;
    public final long e;
    public final long f;
    public final long g;

    public sv1(long j, a aVar, long j2) {
        this(j, aVar, aVar.f10131a, Collections.emptyMap(), j2, 0L, 0L);
    }

    public static long a() {
        return h.getAndIncrement();
    }

    public sv1(long j, a aVar, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.f26319a = j;
        this.f26320b = aVar;
        this.f26321c = uri;
        this.d = map;
        this.e = j2;
        this.f = j3;
        this.g = j4;
    }
}
