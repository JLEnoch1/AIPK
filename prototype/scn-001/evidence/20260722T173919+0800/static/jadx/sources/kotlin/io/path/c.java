package kotlin.io.path;

import defpackage.ce0;
import defpackage.pn1;
import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Exception> f23468c;
    private Path d;

    public c(int i) {
        this.f23466a = i;
        this.f23468c = new ArrayList();
    }

    public final void a(Exception exc) {
        pn1.f(exc, "exception");
        this.f23467b++;
        if (this.f23468c.size() < this.f23466a) {
            if (this.d != null) {
                Throwable thInitCause = new FileSystemException(String.valueOf(this.d)).initCause(exc);
                pn1.d(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exc = (FileSystemException) thInitCause;
            }
            this.f23468c.add(exc);
        }
    }

    public final void b(Path path) {
        pn1.f(path, "name");
        Path path2 = this.d;
        this.d = path2 != null ? path2.resolve(path) : null;
    }

    public final void c(Path path) {
        pn1.f(path, "name");
        Path path2 = this.d;
        if (!pn1.a(path, path2 != null ? path2.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Path path3 = this.d;
        this.d = path3 != null ? path3.getParent() : null;
    }

    public final List<Exception> d() {
        return this.f23468c;
    }

    public final int e() {
        return this.f23467b;
    }

    public final void f(Path path) {
        this.d = path;
    }

    public /* synthetic */ c(int i, int i2, ce0 ce0Var) {
        this((i2 & 1) != 0 ? 64 : i);
    }
}
