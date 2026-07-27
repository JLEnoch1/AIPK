package kotlin.io.path;

import defpackage.pn1;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class f {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(d dVar) {
        for (d dVarC = dVar.c(); dVarC != null; dVarC = dVarC.c()) {
            if (dVarC.b() == null || dVar.b() == null) {
                try {
                    if (Files.isSameFile(dVarC.d(), dVar.d())) {
                        return true;
                    }
                } catch (IOException | SecurityException unused) {
                    continue;
                }
            } else if (pn1.a(dVarC.b(), dVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Path path, LinkOption[] linkOptionArr) {
        try {
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length);
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length));
            pn1.e(attributes, "readAttributes(this, A::class.java, *options)");
            return attributes.fileKey();
        } catch (Throwable unused) {
            return null;
        }
    }
}
