package y4;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Mac f14750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14752c;

    public a(String str) {
        this.f14752c = str;
        try {
            Mac mac = Mac.getInstance(str);
            this.f14750a = mac;
            this.f14751b = mac.getMacLength();
        } catch (NoSuchAlgorithmException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // y4.d
    public byte[] a(byte[] bArr) {
        return this.f14750a.doFinal(bArr);
    }

    @Override // y4.d
    public int b() {
        return this.f14751b;
    }

    @Override // y4.d
    public void c(byte[] bArr) {
        try {
            this.f14750a.init(new SecretKeySpec(bArr, this.f14752c));
        } catch (InvalidKeyException e6) {
            throw new RuntimeException(e6);
        }
    }

    public byte[] d() {
        return this.f14750a.doFinal();
    }

    public void e(byte[] bArr, int i6, int i7) {
        try {
            this.f14750a.update(bArr, i6, i7);
        } catch (IllegalStateException e6) {
            throw new RuntimeException(e6);
        }
    }
}
