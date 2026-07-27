package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ev0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f20606b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Class<?>, Object> f20608b = null;

        b(String str) {
            this.f20607a = str;
        }

        @NonNull
        public ev0 a() {
            return new ev0(this.f20607a, this.f20608b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f20608b)));
        }

        @NonNull
        public <T extends Annotation> b b(@NonNull T t) {
            if (this.f20608b == null) {
                this.f20608b = new HashMap();
            }
            this.f20608b.put(t.annotationType(), t);
            return this;
        }
    }

    @NonNull
    public static b a(@NonNull String str) {
        return new b(str);
    }

    @NonNull
    public static ev0 d(@NonNull String str) {
        return new ev0(str, Collections.emptyMap());
    }

    @NonNull
    public String b() {
        return this.f20605a;
    }

    @Nullable
    public <T extends Annotation> T c(@NonNull Class<T> cls) {
        return (T) this.f20606b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev0)) {
            return false;
        }
        ev0 ev0Var = (ev0) obj;
        return this.f20605a.equals(ev0Var.f20605a) && this.f20606b.equals(ev0Var.f20606b);
    }

    public int hashCode() {
        return (this.f20605a.hashCode() * 31) + this.f20606b.hashCode();
    }

    @NonNull
    public String toString() {
        return "FieldDescriptor{name=" + this.f20605a + ", properties=" + this.f20606b.values() + "}";
    }

    private ev0(String str, Map<Class<?>, Object> map) {
        this.f20605a = str;
        this.f20606b = map;
    }
}
