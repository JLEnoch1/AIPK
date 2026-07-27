package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface ts0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ts0 f26570a = new ts0() { // from class: rs0
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return ss0.b();
        }
    };

    ns0[] a(Uri uri, Map<String, List<String>> map);

    ns0[] b();
}
