package defpackage;

import androidx.annotation.Nullable;
import defpackage.qj;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class xi extends qj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<pp0> f27762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f27763b;

    static final class b extends qj.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<pp0> f27764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f27765b;

        b() {
        }

        @Override // qj.a
        public qj a() {
            String str = "";
            if (this.f27764a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new xi(this.f27764a, this.f27765b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // qj.a
        public qj.a b(Iterable<pp0> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f27764a = iterable;
            return this;
        }

        @Override // qj.a
        public qj.a c(@Nullable byte[] bArr) {
            this.f27765b = bArr;
            return this;
        }
    }

    @Override // defpackage.qj
    public Iterable<pp0> b() {
        return this.f27762a;
    }

    @Override // defpackage.qj
    @Nullable
    public byte[] c() {
        return this.f27763b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qj)) {
            return false;
        }
        qj qjVar = (qj) obj;
        if (this.f27762a.equals(qjVar.b())) {
            if (Arrays.equals(this.f27763b, qjVar instanceof xi ? ((xi) qjVar).f27763b : qjVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f27762a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f27763b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f27762a + ", extras=" + Arrays.toString(this.f27763b) + "}";
    }

    private xi(Iterable<pp0> iterable, @Nullable byte[] bArr) {
        this.f27762a = iterable;
        this.f27763b = bArr;
    }
}
