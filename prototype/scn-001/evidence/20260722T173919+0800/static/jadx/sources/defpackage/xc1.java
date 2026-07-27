package defpackage;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public final class xc1 {

    public static final class a implements vc1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageDigest f27721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27722b;

        a(String str) {
            this.f27722b = str;
            this.f27721a = MessageDigest.getInstance(str);
        }

        @Override // defpackage.vc1
        public byte[] a() {
            return this.f27721a.digest();
        }

        @Override // defpackage.vc1
        public void update(byte[] bArr, int i, int i2) {
            pn1.f(bArr, "input");
            this.f27721a.update(bArr, i, i2);
        }
    }

    public static final vc1 a(String str) {
        pn1.f(str, "algorithm");
        return new a(str);
    }
}
