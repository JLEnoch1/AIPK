package com.xiaomi.push;

import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.du;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes5.dex */
public class fd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19471a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fh f514a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private OutputStream f515a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19472b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    ByteBuffer f516a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ByteBuffer f519b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f517a = new Adler32();

    fd(OutputStream outputStream, fh fhVar) {
        this.f515a = new BufferedOutputStream(outputStream);
        this.f514a = fhVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.f19471a = timeZone.getRawOffset() / 3600000;
        this.f19472b = timeZone.useDaylightTime() ? 1 : 0;
    }

    public int a(fa faVar) {
        int iC = faVar.c();
        if (iC > 32768) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Blob size=" + iC + " should be less than 32768 Drop blob chid=" + faVar.a() + " id=" + faVar.e());
            return 0;
        }
        this.f516a.clear();
        int i = iC + 8 + 4;
        if (i > this.f516a.capacity() || this.f516a.capacity() > 4096) {
            this.f516a = ByteBuffer.allocate(i);
        }
        this.f516a.putShort((short) -15618);
        this.f516a.putShort((short) 5);
        this.f516a.putInt(iC);
        int iPosition = this.f516a.position();
        this.f516a = faVar.mo436a(this.f516a);
        if (!"CONN".equals(faVar.m435a())) {
            if (this.f518a == null) {
                this.f518a = this.f514a.m450a();
            }
            com.xiaomi.push.service.be.a(this.f518a, this.f516a.array(), true, iPosition, iC);
        }
        this.f517a.reset();
        this.f517a.update(this.f516a.array(), 0, this.f516a.position());
        this.f519b.putInt(0, (int) this.f517a.getValue());
        this.f515a.write(this.f516a.array(), 0, this.f516a.position());
        this.f515a.write(this.f519b.array(), 0, 4);
        this.f515a.flush();
        int iPosition2 = this.f516a.position() + 4;
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Wrote {cmd=" + faVar.m435a() + ";chid=" + faVar.a() + ";len=" + iPosition2 + "}");
        return iPosition2;
    }

    public void a() {
        du.e eVar = new du.e();
        eVar.a(106);
        String str = Build.MODEL;
        eVar.a(str);
        eVar.b(t.m775a());
        eVar.c(com.xiaomi.push.service.bi.m750a());
        eVar.b(43);
        eVar.d(this.f514a.m459b());
        eVar.e(this.f514a.mo457a());
        eVar.f(Locale.getDefault().toString());
        int i = Build.VERSION.SDK_INT;
        eVar.c(i);
        byte[] bArrMo465a = this.f514a.m456a().mo465a();
        if (bArrMo465a != null) {
            eVar.a(du.b.a(bArrMo465a));
        }
        fa faVar = new fa();
        faVar.a(0);
        faVar.a("CONN", (String) null);
        faVar.a(0L, "xiaomi.com", null);
        faVar.a(eVar.m410a(), (String) null);
        a(faVar);
        com.xiaomi.channel.commonutils.logger.b.m148a("[slim] open conn: andver=" + i + " sdk=43 hash=" + com.xiaomi.push.service.bi.m750a() + " tz=" + this.f19471a + Constants.COLON_SEPARATOR + this.f19472b + " Model=" + str + " os=" + Build.VERSION.INCREMENTAL);
    }

    public void b() throws IOException {
        fa faVar = new fa();
        faVar.a("CLOSE", (String) null);
        a(faVar);
        this.f515a.close();
    }
}
