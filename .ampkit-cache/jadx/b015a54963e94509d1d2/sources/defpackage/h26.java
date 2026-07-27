package defpackage;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class h26 implements oo0 {
    private static final fl2 d = new fl2() { // from class: f26
        @Override // defpackage.fl2
        public final void a(Object obj, Object obj2) {
            int i = h26.e;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };
    public static final /* synthetic */ int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f21729a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f21730b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fl2 f21731c = d;

    @Override // defpackage.oo0
    @NonNull
    public final /* bridge */ /* synthetic */ oo0 a(@NonNull Class cls, @NonNull fl2 fl2Var) {
        this.f21729a.put(cls, fl2Var);
        this.f21730b.remove(cls);
        return this;
    }

    public final j26 b() {
        return new j26(new HashMap(this.f21729a), new HashMap(this.f21730b), this.f21731c);
    }
}
