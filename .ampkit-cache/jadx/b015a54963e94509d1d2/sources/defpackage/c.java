package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final byte[] a(String str) {
        pn1.f(str, "$this$asUtf8ToByteArray");
        byte[] bytes = str.getBytes(hw.f22010b);
        pn1.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String b(byte[] bArr) {
        pn1.f(bArr, "$this$toUtf8String");
        return new String(bArr, hw.f22010b);
    }
}
