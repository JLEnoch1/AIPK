package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.pb2;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class hq3<Data> implements pb2<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pb2<Uri, Data> f21973a;

    public static final class a implements qb2<String, AssetFileDescriptor> {
        @Override // defpackage.qb2
        public pb2<String, AssetFileDescriptor> c(@NonNull wc2 wc2Var) {
            return new hq3(wc2Var.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements qb2<String, ParcelFileDescriptor> {
        @Override // defpackage.qb2
        @NonNull
        public pb2<String, ParcelFileDescriptor> c(@NonNull wc2 wc2Var) {
            return new hq3(wc2Var.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements qb2<String, InputStream> {
        @Override // defpackage.qb2
        @NonNull
        public pb2<String, InputStream> c(@NonNull wc2 wc2Var) {
            return new hq3(wc2Var.d(Uri.class, InputStream.class));
        }
    }

    public hq3(pb2<Uri, Data> pb2Var) {
        this.f21973a = pb2Var;
    }

    @Nullable
    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<Data> b(@NonNull String str, int i, int i2, @NonNull po2 po2Var) {
        Uri uriE = e(str);
        if (uriE == null || !this.f21973a.a(uriE)) {
            return null;
        }
        return this.f21973a.b(uriE, i, i2, po2Var);
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull String str) {
        return true;
    }
}
