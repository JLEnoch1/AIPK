package defpackage;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class fe1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f20782a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private Map<String, String> f20783b;

    public synchronized void a(Map<String, String> map) {
        this.f20783b = null;
        this.f20782a.clear();
        this.f20782a.putAll(map);
    }

    public synchronized Map<String, String> b() {
        if (this.f20783b == null) {
            this.f20783b = Collections.unmodifiableMap(new HashMap(this.f20782a));
        }
        return this.f20783b;
    }
}
