package defpackage;

import androidx.annotation.NonNull;
import defpackage.pb2;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class s44 implements pb2<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pb2<ta1, InputStream> f26088a;

    public static class a implements qb2<URL, InputStream> {
        @Override // defpackage.qb2
        @NonNull
        public pb2<URL, InputStream> c(wc2 wc2Var) {
            return new s44(wc2Var.d(ta1.class, InputStream.class));
        }
    }

    public s44(pb2<ta1, InputStream> pb2Var) {
        this.f26088a = pb2Var;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<InputStream> b(@NonNull URL url, int i, int i2, @NonNull po2 po2Var) {
        return this.f26088a.b(new ta1(url), i, i2, po2Var);
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull URL url) {
        return true;
    }
}
