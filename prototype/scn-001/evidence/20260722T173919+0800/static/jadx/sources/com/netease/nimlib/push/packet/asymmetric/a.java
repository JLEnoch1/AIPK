package com.netease.nimlib.push.packet.asymmetric;

import android.content.Context;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.security.PublicKey;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f16137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PublicKey f16139c;

    public a(Context context) {
        this.f16137a = context;
        a();
    }

    protected static boolean a(String str, String str2, long j) {
        if (str == null || str2 == null) {
            return false;
        }
        CRC32 crc32 = new CRC32();
        byte[] bytes = (str + str2).getBytes();
        crc32.update(bytes, 0, bytes.length);
        return j == crc32.getValue();
    }

    protected abstract void a();

    public abstract void a(int i, String str, String str2, long j);

    public abstract byte[] a(PublicKey publicKey, byte[] bArr, int i, int i2);

    protected String b() {
        return com.netease.nimlib.a.f14196b + HXBridgeUtil.SPLIT_MARK + c() + d();
    }

    protected abstract String c();

    protected String d() {
        return com.netease.nimlib.d.e.c() ? "bbgsvirgin4" : "bbgsvirgin";
    }

    protected abstract String e();

    protected void f() {
        if (!com.netease.nimlib.d.e.c() || new File(b()).exists()) {
            return;
        }
        String str = com.netease.nimlib.c.i().negoKeyEncaKeyParta;
        String str2 = com.netease.nimlib.c.i().negoKeyEncaKeyPartb;
        byte[] bytes = (str + str2).getBytes();
        CRC32 crc32 = new CRC32();
        crc32.update(bytes, 0, bytes.length);
        int i = com.netease.nimlib.c.i().negoKeyEncaKeyVersion;
        a(i >= 0 ? i : 0, str, str2, crc32.getValue());
    }

    protected void g() {
        new File(b()).delete();
    }
}
