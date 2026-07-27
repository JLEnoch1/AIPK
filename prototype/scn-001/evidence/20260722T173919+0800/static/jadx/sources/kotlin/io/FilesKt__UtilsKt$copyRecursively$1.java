package kotlin.io;

import defpackage.pn1;
import defpackage.s31;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class FilesKt__UtilsKt$copyRecursively$1 extends Lambda implements s31 {
    public static final FilesKt__UtilsKt$copyRecursively$1 INSTANCE = new FilesKt__UtilsKt$copyRecursively$1();

    FilesKt__UtilsKt$copyRecursively$1() {
        super(2);
    }

    @Override // defpackage.s31
    public final Void invoke(File file, IOException iOException) throws IOException {
        pn1.f(file, "<anonymous parameter 0>");
        pn1.f(iOException, "exception");
        throw iOException;
    }
}
