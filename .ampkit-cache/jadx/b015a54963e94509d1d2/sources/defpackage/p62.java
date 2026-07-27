package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import defpackage.pb2;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class p62 implements pb2<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25132a;

    public static class a implements qb2<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25133a;

        public a(Context context) {
            this.f25133a = context;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, InputStream> c(wc2 wc2Var) {
            return new p62(this.f25133a);
        }
    }

    public p62(Context context) {
        this.f25132a = context.getApplicationContext();
    }

    private boolean e(po2 po2Var) {
        Long l = (Long) po2Var.c(VideoDecoder.d);
        return l != null && l.longValue() == -1;
    }

    @Override // defpackage.pb2
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<InputStream> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        if (n62.d(i, i2) && e(po2Var)) {
            return new pb2.a<>(new hl2(uri), bx3.f(this.f25132a, uri));
        }
        return null;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return n62.c(uri);
    }
}
