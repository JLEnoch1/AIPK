package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class hv0 implements xl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f22003a;

    private hv0(File file) {
        this.f22003a = (File) kz2.g(file);
    }

    public static hv0 b(File file) {
        if (file != null) {
            return new hv0(file);
        }
        return null;
    }

    @Override // defpackage.xl
    public InputStream a() throws IOException {
        return new FileInputStream(this.f22003a);
    }

    public File c() {
        return this.f22003a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hv0)) {
            return false;
        }
        return this.f22003a.equals(((hv0) obj).f22003a);
    }

    public int hashCode() {
        return this.f22003a.hashCode();
    }

    @Override // defpackage.xl
    public long size() {
        return this.f22003a.length();
    }
}
