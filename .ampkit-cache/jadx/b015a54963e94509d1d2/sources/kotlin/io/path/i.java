package kotlin.io.path;

import defpackage.pn1;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes5.dex */
class i extends h {
    public static final Path o(Path path, Path path2) {
        pn1.f(path, "<this>");
        pn1.f(path2, "base");
        try {
            return e.f23472a.a(path, path2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage() + "\nthis path: " + path + "\nbase path: " + path2, e);
        }
    }
}
