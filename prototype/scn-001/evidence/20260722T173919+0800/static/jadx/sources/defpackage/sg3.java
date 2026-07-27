package defpackage;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class sg3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile sg3 f26189c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<String> f26190a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<bh3> f26191b = new CopyOnWriteArraySet();

    private sg3() {
    }

    public static sg3 c() {
        if (f26189c == null) {
            synchronized (sg3.class) {
                if (f26189c == null) {
                    f26189c = new sg3();
                }
            }
        }
        return f26189c;
    }

    public void a(String str) {
        tl2.c(str, "integration is required.");
        this.f26190a.add(str);
    }

    public void b(String str, String str2) {
        tl2.c(str, "name is required.");
        tl2.c(str2, "version is required.");
        this.f26191b.add(new bh3(str, str2));
    }

    public Set<String> d() {
        return this.f26190a;
    }

    public Set<bh3> e() {
        return this.f26191b;
    }
}
