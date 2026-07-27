package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import defpackage.pb2;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class l44<Data> implements pb2<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f23809b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<Data> f23810a;

    public static final class a implements qb2<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f23811a;

        public a(ContentResolver contentResolver) {
            this.f23811a = contentResolver;
        }

        @Override // l44.c
        public q70<AssetFileDescriptor> a(Uri uri) {
            return new pf(this.f23811a, uri);
        }

        @Override // defpackage.qb2
        public pb2<Uri, AssetFileDescriptor> c(wc2 wc2Var) {
            return new l44(this);
        }
    }

    public static class b implements qb2<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f23812a;

        public b(ContentResolver contentResolver) {
            this.f23812a = contentResolver;
        }

        @Override // l44.c
        public q70<ParcelFileDescriptor> a(Uri uri) {
            return new mv0(this.f23812a, uri);
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, ParcelFileDescriptor> c(wc2 wc2Var) {
            return new l44(this);
        }
    }

    public interface c<Data> {
        q70<Data> a(Uri uri);
    }

    public static class d implements qb2<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f23813a;

        public d(ContentResolver contentResolver) {
            this.f23813a = contentResolver;
        }

        @Override // l44.c
        public q70<InputStream> a(Uri uri) {
            return new xp3(this.f23813a, uri);
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, InputStream> c(wc2 wc2Var) {
            return new l44(this);
        }
    }

    public l44(c<Data> cVar) {
        this.f23810a = cVar;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<Data> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(uri), this.f23810a.a(uri));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return f23809b.contains(uri.getScheme());
    }
}
