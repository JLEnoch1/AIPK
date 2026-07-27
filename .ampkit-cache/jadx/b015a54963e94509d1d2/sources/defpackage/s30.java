package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class s30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f26076a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f26077b = new ArrayList();

    @CanIgnoreReturnValue
    private s30 a(String str, Object obj) {
        this.f26076a.put((String) mf.e(str), mf.e(obj));
        this.f26077b.remove(str);
        return this;
    }

    public static s30 g(s30 s30Var, long j) {
        return s30Var.e("exo_len", j);
    }

    public static s30 h(s30 s30Var, @Nullable Uri uri) {
        return uri == null ? s30Var.d("exo_redir") : s30Var.f("exo_redir", uri.toString());
    }

    public Map<String, Object> b() {
        HashMap map = new HashMap(this.f26076a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public List<String> c() {
        return Collections.unmodifiableList(new ArrayList(this.f26077b));
    }

    @CanIgnoreReturnValue
    public s30 d(String str) {
        this.f26077b.add(str);
        this.f26076a.remove(str);
        return this;
    }

    @CanIgnoreReturnValue
    public s30 e(String str, long j) {
        return a(str, Long.valueOf(j));
    }

    @CanIgnoreReturnValue
    public s30 f(String str, String str2) {
        return a(str, str2);
    }
}
