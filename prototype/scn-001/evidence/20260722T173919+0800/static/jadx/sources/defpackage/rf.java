package defpackage;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.q70;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rf<T> implements q70<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f25903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f25904c;

    public rf(AssetManager assetManager, String str) {
        this.f25903b = assetManager;
        this.f25902a = str;
    }

    @Override // defpackage.q70
    public void b() {
        T t = this.f25904c;
        if (t == null) {
            return;
        }
        try {
            c(t);
        } catch (IOException unused) {
        }
    }

    protected abstract void c(T t) throws IOException;

    @Override // defpackage.q70
    public void cancel() {
    }

    @Override // defpackage.q70
    public void d(@NonNull Priority priority, @NonNull q70.a<? super T> aVar) {
        try {
            T tE = e(this.f25903b, this.f25902a);
            this.f25904c = tE;
            aVar.e(tE);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.c(e);
        }
    }

    protected abstract T e(AssetManager assetManager, String str) throws IOException;

    @Override // defpackage.q70
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
