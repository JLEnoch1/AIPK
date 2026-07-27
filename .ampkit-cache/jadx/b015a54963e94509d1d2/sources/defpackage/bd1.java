package defpackage;

import defpackage.zt1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface bd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final bd1 f2069a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bd1 f2070b = new zt1.a().a();

    class a implements bd1 {
        a() {
        }

        @Override // defpackage.bd1
        public Map<String, String> getHeaders() {
            return Collections.emptyMap();
        }
    }

    Map<String, String> getHeaders();
}
