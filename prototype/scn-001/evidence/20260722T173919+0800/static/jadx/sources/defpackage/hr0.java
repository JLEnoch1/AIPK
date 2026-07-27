package defpackage;

import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class hr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hr0 f21976a = new hr0();

    private hr0() {
    }

    private final int a(byte[] bArr) {
        return new ExifInterface(new ByteArrayInputStream(bArr)).getRotationDegrees();
    }

    public final int b(File file) {
        pn1.f(file, "file");
        try {
            return new ExifInterface(file.getAbsolutePath()).getRotationDegrees();
        } catch (Exception unused) {
            return 0;
        }
    }

    public final int c(byte[] bArr) {
        pn1.f(bArr, "_bytes");
        try {
            return a(bArr);
        } catch (Exception unused) {
            return 0;
        }
    }
}
