package defpackage;

import defpackage.mi0;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class wi0 implements mi0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f27424b;

    public interface a {
        File a();
    }

    public wi0(a aVar, long j) {
        this.f27423a = j;
        this.f27424b = aVar;
    }

    @Override // mi0.a
    public mi0 build() {
        File fileA = this.f27424b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return xi0.c(fileA, this.f27423a);
        }
        return null;
    }
}
