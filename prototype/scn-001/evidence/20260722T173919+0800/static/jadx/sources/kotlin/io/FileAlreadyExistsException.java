package kotlin.io;

import defpackage.ce0;
import defpackage.pn1;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class FileAlreadyExistsException extends FileSystemException {
    public /* synthetic */ FileAlreadyExistsException(File file, File file2, String str, int i, ce0 ce0Var) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileAlreadyExistsException(File file, File file2, String str) {
        super(file, file2, str);
        pn1.f(file, "file");
    }
}
