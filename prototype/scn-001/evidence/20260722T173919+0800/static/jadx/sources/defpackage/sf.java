package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import defpackage.pb2;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class sf<Data> implements pb2<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f26172c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f26173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<Data> f26174b;

    public interface a<Data> {
        q70<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements qb2<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f26175a;

        public b(AssetManager assetManager) {
            this.f26175a = assetManager;
        }

        @Override // sf.a
        public q70<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new lv0(assetManager, str);
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, AssetFileDescriptor> c(wc2 wc2Var) {
            return new sf(this.f26175a, this);
        }
    }

    public static class c implements qb2<Uri, InputStream>, a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f26176a;

        public c(AssetManager assetManager) {
            this.f26176a = assetManager;
        }

        @Override // sf.a
        public q70<InputStream> a(AssetManager assetManager, String str) {
            return new qp3(assetManager, str);
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, InputStream> c(wc2 wc2Var) {
            return new sf(this.f26176a, this);
        }
    }

    public sf(AssetManager assetManager, a<Data> aVar) {
        this.f26173a = assetManager;
        this.f26174b = aVar;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<Data> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(uri), this.f26174b.a(this.f26173a, uri.toString().substring(f26172c)));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
