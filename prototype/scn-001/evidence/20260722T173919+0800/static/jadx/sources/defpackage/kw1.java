package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class kw1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Map<String, p41>> f23740a = new HashMap();

    public Map<String, List<ya2>> a() {
        HashMap map = new HashMap();
        synchronized (this.f23740a) {
            for (Map.Entry<String, Map<String, p41>> entry : this.f23740a.entrySet()) {
                String key = entry.getKey();
                Objects.requireNonNull(key);
                ArrayList arrayList = new ArrayList();
                for (p41 p41Var : entry.getValue().values()) {
                    arrayList.add(new ya2(p41Var.h(), p41Var.g(), p41Var.i(), p41Var.f(), p41Var.b()));
                }
                map.put(key, arrayList);
            }
        }
        return map;
    }
}
