package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import defpackage.pb2;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class m62 implements pb2<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24109a;

    public static class a implements qb2<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f24110a;

        public a(Context context) {
            this.f24110a = context;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, InputStream> c(wc2 wc2Var) {
            return new m62(this.f24110a);
        }
    }

    public m62(Context context) {
        this.f24109a = context.getApplicationContext();
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<InputStream> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        if (n62.d(i, i2)) {
            return new pb2.a<>(new hl2(uri), bx3.e(this.f24109a, uri));
        }
        return null;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return n62.a(uri);
    }
}
