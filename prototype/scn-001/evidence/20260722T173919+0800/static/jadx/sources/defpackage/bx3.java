package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.q70;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class bx3 implements q70<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f2300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ix3 f2301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f2302c;

    static class a implements gx3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f2303b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f2304a;

        a(ContentResolver contentResolver) {
            this.f2304a = contentResolver;
        }

        @Override // defpackage.gx3
        public Cursor query(Uri uri) {
            return this.f2304a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f2303b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    static class b implements gx3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f2305b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f2306a;

        b(ContentResolver contentResolver) {
            this.f2306a = contentResolver;
        }

        @Override // defpackage.gx3
        public Cursor query(Uri uri) {
            return this.f2306a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f2305b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @VisibleForTesting
    bx3(Uri uri, ix3 ix3Var) {
        this.f2300a = uri;
        this.f2301b = ix3Var;
    }

    private static bx3 c(Context context, Uri uri, gx3 gx3Var) {
        return new bx3(uri, new ix3(com.bumptech.glide.a.d(context).j().g(), gx3Var, com.bumptech.glide.a.d(context).f(), context.getContentResolver()));
    }

    public static bx3 e(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static bx3 f(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream g() throws Throwable {
        InputStream inputStreamD = this.f2301b.d(this.f2300a);
        int iA = inputStreamD != null ? this.f2301b.a(this.f2300a) : -1;
        return iA != -1 ? new lr0(inputStreamD, iA) : inputStreamD;
    }

    @Override // defpackage.q70
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // defpackage.q70
    public void b() {
        InputStream inputStream = this.f2302c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.q70
    public void cancel() {
    }

    @Override // defpackage.q70
    public void d(@NonNull Priority priority, @NonNull q70.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamG = g();
            this.f2302c = inputStreamG;
            aVar.e(inputStreamG);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.c(e);
        }
    }

    @Override // defpackage.q70
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
