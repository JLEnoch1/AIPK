package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import defpackage.k04;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class fj extends k04 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f20845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f20846c;

    static final class b extends k04.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f20848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Priority f20849c;

        b() {
        }

        @Override // k04.a
        public k04 a() {
            String str = "";
            if (this.f20847a == null) {
                str = " backendName";
            }
            if (this.f20849c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new fj(this.f20847a, this.f20848b, this.f20849c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // k04.a
        public k04.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f20847a = str;
            return this;
        }

        @Override // k04.a
        public k04.a c(@Nullable byte[] bArr) {
            this.f20848b = bArr;
            return this;
        }

        @Override // k04.a
        public k04.a d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f20849c = priority;
            return this;
        }
    }

    @Override // defpackage.k04
    public String b() {
        return this.f20844a;
    }

    @Override // defpackage.k04
    @Nullable
    public byte[] c() {
        return this.f20845b;
    }

    @Override // defpackage.k04
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Priority d() {
        return this.f20846c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k04)) {
            return false;
        }
        k04 k04Var = (k04) obj;
        if (this.f20844a.equals(k04Var.b())) {
            if (Arrays.equals(this.f20845b, k04Var instanceof fj ? ((fj) k04Var).f20845b : k04Var.c()) && this.f20846c.equals(k04Var.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f20844a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f20845b)) * 1000003) ^ this.f20846c.hashCode();
    }

    private fj(String str, @Nullable byte[] bArr, Priority priority) {
        this.f20844a = str;
        this.f20845b = bArr;
        this.f20846c = priority;
    }
}
