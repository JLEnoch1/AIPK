package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public final class l62 implements pb2<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23827a;

    public static final class a implements qb2<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f23828a;

        public a(Context context) {
            this.f23828a = context;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, File> c(wc2 wc2Var) {
            return new l62(this.f23828a);
        }
    }

    private static class b implements q70<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f23829c = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f23830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f23831b;

        b(Context context, Uri uri) {
            this.f23830a = context;
            this.f23831b = uri;
        }

        @Override // defpackage.q70
        @NonNull
        public Class<File> a() {
            return File.class;
        }

        @Override // defpackage.q70
        public void b() {
        }

        @Override // defpackage.q70
        public void cancel() {
        }

        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super File> aVar) {
            Cursor cursorQuery = this.f23830a.getContentResolver().query(this.f23831b, f23829c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    cursorQuery.close();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.e(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f23831b));
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public l62(Context context) {
        this.f23827a = context;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<File> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(uri), new b(this.f23827a, uri));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return n62.b(uri);
    }
}
