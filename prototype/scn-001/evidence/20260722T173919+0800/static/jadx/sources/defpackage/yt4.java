package defpackage;

import com.icinfo.bouncycastle.util.encoders.DecoderException;
import com.icinfo.bouncycastle.util.encoders.EncoderException;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class yt4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kp4 f28508a = new nx4();

    public static byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ((nx4) f28508a).a(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new DecoderException(ro4.a(e, ko4.a("exception decoding Hex string: ")), e);
        }
    }

    public static byte[] b(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public static byte[] c(byte[] bArr, int i, int i2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ((nx4) f28508a).b(bArr, i, i2, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new EncoderException(ro4.a(e, ko4.a("exception encoding Hex string: ")), e);
        }
    }
}
