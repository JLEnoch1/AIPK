package kotlin.io.path;

import defpackage.pn1;
import defpackage.t31;
import java.nio.file.Path;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3 extends Lambda implements t31 {
    public static final PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3 INSTANCE = new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3();

    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3() {
        super(3);
    }

    @Override // defpackage.t31
    public final Void invoke(Path path, Path path2, Exception exc) throws Exception {
        pn1.f(path, "<anonymous parameter 0>");
        pn1.f(path2, "<anonymous parameter 1>");
        pn1.f(exc, "exception");
        throw exc;
    }
}
