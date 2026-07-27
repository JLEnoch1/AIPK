package androidx.core.util;

import android.annotation.SuppressLint;
import androidx.annotation.RequiresApi;
import defpackage.cl1;
import defpackage.e31;
import defpackage.hw;
import defpackage.k34;
import defpackage.pn1;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class AtomicFileKt {
    @RequiresApi(17)
    public static final byte[] readBytes(android.util.AtomicFile atomicFile) throws IOException {
        pn1.f(atomicFile, "<this>");
        byte[] fully = atomicFile.readFully();
        pn1.e(fully, "readFully()");
        return fully;
    }

    @RequiresApi(17)
    public static final String readText(android.util.AtomicFile atomicFile, Charset charset) throws IOException {
        pn1.f(atomicFile, "<this>");
        pn1.f(charset, "charset");
        byte[] fully = atomicFile.readFully();
        pn1.e(fully, "readFully()");
        return new String(fully, charset);
    }

    public static /* synthetic */ String readText$default(android.util.AtomicFile atomicFile, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = hw.f22010b;
        }
        return readText(atomicFile, charset);
    }

    @RequiresApi(17)
    public static final void tryWrite(android.util.AtomicFile atomicFile, e31<? super FileOutputStream, k34> e31Var) throws IOException {
        pn1.f(atomicFile, "<this>");
        pn1.f(e31Var, "block");
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            pn1.e(fileOutputStreamStartWrite, "stream");
            e31Var.invoke(fileOutputStreamStartWrite);
            cl1.b(1);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
            cl1.a(1);
        } catch (Throwable th) {
            cl1.b(1);
            atomicFile.failWrite(fileOutputStreamStartWrite);
            cl1.a(1);
            throw th;
        }
    }

    @RequiresApi(17)
    public static final void writeBytes(android.util.AtomicFile atomicFile, byte[] bArr) throws IOException {
        pn1.f(atomicFile, "<this>");
        pn1.f(bArr, "array");
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            pn1.e(fileOutputStreamStartWrite, "stream");
            fileOutputStreamStartWrite.write(bArr);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    @RequiresApi(17)
    public static final void writeText(android.util.AtomicFile atomicFile, String str, Charset charset) throws IOException {
        pn1.f(atomicFile, "<this>");
        pn1.f(str, "text");
        pn1.f(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        pn1.e(bytes, "this as java.lang.String).getBytes(charset)");
        writeBytes(atomicFile, bytes);
    }

    public static /* synthetic */ void writeText$default(android.util.AtomicFile atomicFile, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = hw.f22010b;
        }
        writeText(atomicFile, str, charset);
    }
}
