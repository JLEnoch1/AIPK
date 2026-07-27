package com.xiaomi.push;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.du;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class fa {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    int f503a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private du.a f504a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f505a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f506a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f507b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f19467b = gn.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f19466a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final byte[] f502a = new byte[0];

    public fa() {
        this.f506a = (short) 2;
        this.f507b = f502a;
        this.f505a = null;
        this.f504a = new du.a();
        this.f503a = 1;
    }

    fa(du.a aVar, short s, byte[] bArr) {
        this.f505a = null;
        this.f504a = aVar;
        this.f506a = s;
        this.f507b = bArr;
        this.f503a = 2;
    }

    @Deprecated
    public static fa a(gc gcVar, String str) {
        int i;
        fa faVar = new fa();
        try {
            i = Integer.parseInt(gcVar.k());
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        faVar.a(i);
        faVar.a(gcVar.j());
        faVar.c(gcVar.m());
        faVar.b(gcVar.n());
        faVar.a("XMLMSG", (String) null);
        try {
            faVar.a(gcVar.mo481a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                faVar.a((short) 3);
            } else {
                faVar.a((short) 2);
                faVar.a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Blob setPayload err： " + e2.getMessage());
        }
        return faVar;
    }

    static fa a(ByteBuffer byteBuffer) throws IOException {
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            short s = byteBufferSlice.getShort(0);
            short s2 = byteBufferSlice.getShort(2);
            int i = byteBufferSlice.getInt(4);
            du.a aVar = new du.a();
            aVar.a(byteBufferSlice.array(), byteBufferSlice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            byteBufferSlice.position(s2 + 8);
            byteBufferSlice.get(bArr, 0, i);
            return new fa(aVar, s, bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    public static synchronized String d() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(f19467b);
        long j = f19466a;
        f19466a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    public int a() {
        return this.f504a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m435a() {
        return this.f504a.m344c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    ByteBuffer mo436a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f506a);
        byteBuffer.putShort((short) this.f504a.a());
        byteBuffer.putInt(this.f507b.length);
        int iPosition = byteBuffer.position();
        this.f504a.m409a(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, this.f504a.a());
        byteBuffer.position(iPosition + this.f504a.a());
        byteBuffer.put(this.f507b);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short m437a() {
        return this.f506a;
    }

    public void a(int i) {
        this.f504a.a(i);
    }

    public void a(long j, String str, String str2) {
        if (j != 0) {
            this.f504a.a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f504a.a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f504a.b(str2);
    }

    public void a(String str) {
        this.f504a.e(str);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f504a.c(str);
        this.f504a.m339a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f504a.d(str2);
    }

    public void a(short s) {
        this.f506a = s;
    }

    public void a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            this.f504a.c(0);
            this.f507b = bArr;
        } else {
            this.f504a.c(1);
            this.f507b = com.xiaomi.push.service.be.a(com.xiaomi.push.service.be.a(str, e()), bArr);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m438a() {
        return this.f504a.j();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m439a() {
        return fb.a(this, this.f507b);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m440a(String str) {
        if (this.f504a.e() == 1) {
            return fb.a(this, com.xiaomi.push.service.be.a(com.xiaomi.push.service.be.a(str, e()), this.f507b));
        }
        if (this.f504a.e() == 0) {
            return fb.a(this, this.f507b);
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("unknow cipher = " + this.f504a.e());
        return fb.a(this, this.f507b);
    }

    public int b() {
        return this.f504a.f();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m441b() {
        return this.f504a.m346d();
    }

    public void b(String str) {
        this.f505a = str;
    }

    public int c() {
        return this.f504a.b() + 8 + this.f507b.length;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m442c() {
        return this.f504a.m350f();
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iIndexOf = str.indexOf("@");
        try {
            long j = Long.parseLong(str.substring(0, iIndexOf));
            int iIndexOf2 = str.indexOf(HXBridgeUtil.SPLIT_MARK, iIndexOf);
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            String strSubstring2 = str.substring(iIndexOf2 + 1);
            this.f504a.a(j);
            this.f504a.a(strSubstring);
            this.f504a.b(strSubstring2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Blob parse user err " + e.getMessage());
        }
    }

    public String e() {
        String strM348e = this.f504a.m348e();
        if ("ID_NOT_AVAILABLE".equals(strM348e)) {
            return null;
        }
        if (this.f504a.g()) {
            return strM348e;
        }
        String strD = d();
        this.f504a.e(strD);
        return strD;
    }

    public String f() {
        return this.f505a;
    }

    public String g() {
        if (!this.f504a.m343b()) {
            return null;
        }
        return Long.toString(this.f504a.m338a()) + "@" + this.f504a.m340a() + HXBridgeUtil.SPLIT_MARK + this.f504a.m342b();
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + e() + "; cmd=" + m435a() + "; type=" + ((int) m437a()) + "; from=" + g() + " ]";
    }
}
