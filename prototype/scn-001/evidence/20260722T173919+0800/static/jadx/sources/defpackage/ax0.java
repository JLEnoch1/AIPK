package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.upstream.d;
import defpackage.yw0;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ax0<T extends yw0<T>> implements d.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a<? extends T> f1930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final List<StreamKey> f1931b;

    public ax0(d.a<? extends T> aVar, @Nullable List<StreamKey> list) {
        this.f1930a = aVar;
        this.f1931b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.d.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(Uri uri, InputStream inputStream) throws IOException {
        T tA = this.f1930a.a(uri, inputStream);
        List<StreamKey> list = this.f1931b;
        return (list == null || list.isEmpty()) ? tA : (T) tA.a(this.f1931b);
    }
}
