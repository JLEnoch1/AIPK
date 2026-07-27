package defpackage;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class j91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f22974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22976c;

    public j91(File file, int i, long j) {
        pn1.f(file, "video");
        this.f22974a = file;
        this.f22975b = i;
        this.f22976c = j;
    }

    public final File a() {
        return this.f22974a;
    }

    public final int b() {
        return this.f22975b;
    }

    public final long c() {
        return this.f22976c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j91)) {
            return false;
        }
        j91 j91Var = (j91) obj;
        return pn1.a(this.f22974a, j91Var.f22974a) && this.f22975b == j91Var.f22975b && this.f22976c == j91Var.f22976c;
    }

    public int hashCode() {
        return (((this.f22974a.hashCode() * 31) + this.f22975b) * 31) + lr4.a(this.f22976c);
    }

    public String toString() {
        return "GeneratedVideo(video=" + this.f22974a + ", frameCount=" + this.f22975b + ", duration=" + this.f22976c + ')';
    }
}
