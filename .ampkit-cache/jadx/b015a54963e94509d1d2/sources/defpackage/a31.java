package defpackage;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class a31 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a31 f1162b = new a31();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f1163a = new CopyOnWriteArrayList();

    @ApiStatus.Internal
    public interface a {
    }

    private a31() {
    }

    public static a31 a() {
        return f1162b;
    }

    public void b(a aVar) {
        this.f1163a.add(aVar);
    }
}
