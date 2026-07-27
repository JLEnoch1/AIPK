package u1;

import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import q2.f0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0.a f13693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13694b;

    public d(f0.a aVar, List list) {
        this.f13693a = aVar;
        this.f13694b = list;
    }

    @Override // q2.f0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c a(Uri uri, InputStream inputStream) {
        c cVar = (c) this.f13693a.a(uri, inputStream);
        List list = this.f13694b;
        return (list == null || list.isEmpty()) ? cVar : (c) cVar.a(this.f13694b);
    }
}
