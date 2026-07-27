package defpackage;

import android.net.Uri;
import androidx.annotation.NonNull;
import defpackage.pb2;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class v44<Data> implements pb2<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f26985b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pb2<ta1, Data> f26986a;

    public static class a implements qb2<Uri, InputStream> {
        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, InputStream> c(wc2 wc2Var) {
            return new v44(wc2Var.d(ta1.class, InputStream.class));
        }
    }

    public v44(pb2<ta1, Data> pb2Var) {
        this.f26986a = pb2Var;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<Data> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        return this.f26986a.b(new ta1(uri.toString()), i, i2, po2Var);
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return f26985b.contains(uri.getScheme());
    }
}
