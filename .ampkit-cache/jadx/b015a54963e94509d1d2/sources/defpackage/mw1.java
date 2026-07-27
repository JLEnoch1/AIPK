package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.q70;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mw1<T> implements q70<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f24410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f24411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f24412c;

    public mw1(ContentResolver contentResolver, Uri uri) {
        this.f24411b = contentResolver;
        this.f24410a = uri;
    }

    @Override // defpackage.q70
    public void b() {
        T t = this.f24412c;
        if (t != null) {
            try {
                c(t);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(T t) throws IOException;

    @Override // defpackage.q70
    public void cancel() {
    }

    @Override // defpackage.q70
    public final void d(@NonNull Priority priority, @NonNull q70.a<? super T> aVar) {
        try {
            T tE = e(this.f24410a, this.f24411b);
            this.f24412c = tE;
            aVar.e(tE);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            aVar.c(e);
        }
    }

    protected abstract T e(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // defpackage.q70
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
