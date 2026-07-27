package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(29)
public final class x23<DataT> implements pb2<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f27623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pb2<File, DataT> f27624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pb2<Uri, DataT> f27625c;
    private final Class<DataT> d;

    private static abstract class a<DataT> implements qb2<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f27626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f27627b;

        a(Context context, Class<DataT> cls) {
            this.f27626a = context;
            this.f27627b = cls;
        }

        @Override // defpackage.qb2
        @NonNull
        public final pb2<Uri, DataT> c(@NonNull wc2 wc2Var) {
            return new x23(this.f27626a, wc2Var.d(File.class, this.f27627b), wc2Var.d(Uri.class, this.f27627b), this.f27627b);
        }
    }

    @RequiresApi(29)
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    @RequiresApi(29)
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    private static final class d<DataT> implements q70<DataT> {
        private static final String[] k = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f27628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final pb2<File, DataT> f27629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final pb2<Uri, DataT> f27630c;
        private final Uri d;
        private final int e;
        private final int f;
        private final po2 g;
        private final Class<DataT> h;
        private volatile boolean i;

        @Nullable
        private volatile q70<DataT> j;

        d(Context context, pb2<File, DataT> pb2Var, pb2<Uri, DataT> pb2Var2, Uri uri, int i, int i2, po2 po2Var, Class<DataT> cls) {
            this.f27628a = context.getApplicationContext();
            this.f27629b = pb2Var;
            this.f27630c = pb2Var2;
            this.d = uri;
            this.e = i;
            this.f = i2;
            this.g = po2Var;
            this.h = cls;
        }

        @Nullable
        private pb2.a<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f27629b.b(g(this.d), this.e, this.f, this.g);
            }
            return this.f27630c.b(f() ? MediaStore.setRequireOriginal(this.d) : this.d, this.e, this.f, this.g);
        }

        @Nullable
        private q70<DataT> e() throws FileNotFoundException {
            pb2.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.f25207c;
            }
            return null;
        }

        private boolean f() {
            return this.f27628a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @NonNull
        private File g(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f27628a.getContentResolver().query(uri, k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // defpackage.q70
        @NonNull
        public Class<DataT> a() {
            return this.h;
        }

        @Override // defpackage.q70
        public void b() {
            q70<DataT> q70Var = this.j;
            if (q70Var != null) {
                q70Var.b();
            }
        }

        @Override // defpackage.q70
        public void cancel() {
            this.i = true;
            q70<DataT> q70Var = this.j;
            if (q70Var != null) {
                q70Var.cancel();
            }
        }

        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super DataT> aVar) {
            try {
                q70<DataT> q70VarE = e();
                if (q70VarE == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.j = q70VarE;
                if (this.i) {
                    cancel();
                } else {
                    q70VarE.d(priority, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.c(e);
            }
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    x23(Context context, pb2<File, DataT> pb2Var, pb2<Uri, DataT> pb2Var2, Class<DataT> cls) {
        this.f27623a = context.getApplicationContext();
        this.f27624b = pb2Var;
        this.f27625c = pb2Var2;
        this.d = cls;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<DataT> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(uri), new d(this.f27623a, this.f27624b, this.f27625c, uri, i, i2, po2Var, this.d));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && n62.b(uri);
    }
}
