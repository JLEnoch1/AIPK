package defpackage;

import android.annotation.TargetApi;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(24)
public final class ed2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f20456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20458c;
    private final int d;
    private final int e;
    private final String f;

    public ed2(File file, int i, int i2, int i3, int i4, String str) {
        pn1.f(file, "file");
        pn1.f(str, "mimeType");
        this.f20456a = file;
        this.f20457b = i;
        this.f20458c = i2;
        this.d = i3;
        this.e = i4;
        this.f = str;
    }

    public final int a() {
        return this.e;
    }

    public final File b() {
        return this.f20456a;
    }

    public final int c() {
        return this.d;
    }

    public final String d() {
        return this.f;
    }

    public final int e() {
        return this.f20458c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed2)) {
            return false;
        }
        ed2 ed2Var = (ed2) obj;
        return pn1.a(this.f20456a, ed2Var.f20456a) && this.f20457b == ed2Var.f20457b && this.f20458c == ed2Var.f20458c && this.d == ed2Var.d && this.e == ed2Var.e && pn1.a(this.f, ed2Var.f);
    }

    public final int f() {
        return this.f20457b;
    }

    public int hashCode() {
        return (((((((((this.f20456a.hashCode() * 31) + this.f20457b) * 31) + this.f20458c) * 31) + this.d) * 31) + this.e) * 31) + this.f.hashCode();
    }

    public String toString() {
        return "MuxerConfig(file=" + this.f20456a + ", recordingWidth=" + this.f20457b + ", recordingHeight=" + this.f20458c + ", frameRate=" + this.d + ", bitRate=" + this.e + ", mimeType=" + this.f + ')';
    }

    public /* synthetic */ ed2(File file, int i, int i2, int i3, int i4, String str, int i5, ce0 ce0Var) {
        this(file, i, i2, i3, i4, (i5 & 32) != 0 ? "video/avc" : str);
    }
}
