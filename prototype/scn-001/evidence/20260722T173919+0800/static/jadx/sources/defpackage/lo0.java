package defpackage;

import io.sentry.metrics.a;
import java.nio.charset.Charset;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class lo0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f23969b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Long, Map<String, xa2>> f23970a;

    public lo0(Map<Long, Map<String, xa2>> map) {
        this.f23970a = map;
    }

    public byte[] a() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Long, Map<String, xa2>> entry : this.f23970a.entrySet()) {
            a.a(entry.getKey().longValue(), entry.getValue().values(), sb);
        }
        return sb.toString().getBytes(f23969b);
    }
}
