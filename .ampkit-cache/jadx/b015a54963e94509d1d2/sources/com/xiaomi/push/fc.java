package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.push.du;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes5.dex */
class fc {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fh f508a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private InputStream f509a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f512a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f513a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ByteBuffer f510a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f19470b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f511a = new Adler32();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ff f19469a = new ff();

    fc(InputStream inputStream, fh fhVar) {
        this.f509a = new BufferedInputStream(inputStream);
        this.f508a = fhVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ByteBuffer a() throws IOException {
        ByteBuffer byteBufferAllocate;
        int i;
        this.f510a.clear();
        a(this.f510a, 8);
        short s = this.f510a.getShort(0);
        short s2 = this.f510a.getShort(2);
        if (s != -15618 || s2 != 5) {
            throw new IOException("Malformed Input");
        }
        int i2 = this.f510a.getInt(4);
        int iPosition = this.f510a.position();
        if (i2 > 32768) {
            throw new IOException("Blob size too large");
        }
        if (i2 + 4 <= this.f510a.remaining()) {
            if (this.f510a.capacity() > 4096 && i2 < 2048) {
                byteBufferAllocate = ByteBuffer.allocate(2048);
                byteBufferAllocate.put(this.f510a.array(), 0, this.f510a.arrayOffset() + this.f510a.position());
            }
            a(this.f510a, i2);
            this.f19470b.clear();
            a(this.f19470b, 4);
            this.f19470b.position(0);
            i = this.f19470b.getInt();
            this.f511a.reset();
            this.f511a.update(this.f510a.array(), 0, this.f510a.position());
            if (i != ((int) this.f511a.getValue())) {
                byte[] bArr = this.f513a;
                if (bArr != null) {
                    com.xiaomi.push.service.be.a(bArr, this.f510a.array(), true, iPosition, i2);
                }
                return this.f510a;
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("CRC = " + ((int) this.f511a.getValue()) + " and " + i);
            throw new IOException("Corrupted Blob bad CRC");
        }
        byteBufferAllocate = ByteBuffer.allocate(i2 + 2048);
        byteBufferAllocate.put(this.f510a.array(), 0, this.f510a.arrayOffset() + this.f510a.position());
        this.f510a = byteBufferAllocate;
        a(this.f510a, i2);
        this.f19470b.clear();
        a(this.f19470b, 4);
        this.f19470b.position(0);
        i = this.f19470b.getInt();
        this.f511a.reset();
        this.f511a.update(this.f510a.array(), 0, this.f510a.position());
        if (i != ((int) this.f511a.getValue())) {
        }
    }

    private void a(ByteBuffer byteBuffer, int i) throws IOException {
        int iPosition = byteBuffer.position();
        do {
            int i2 = this.f509a.read(byteBuffer.array(), iPosition, i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i -= i2;
            iPosition += i2;
        } while (i > 0);
        byteBuffer.position(iPosition);
    }

    private void c() throws IOException {
        String string;
        StringBuilder sb;
        boolean z = false;
        this.f512a = false;
        fa faVarM443a = m443a();
        if ("CONN".equals(faVarM443a.m435a())) {
            du.f fVarA = du.f.a(faVarM443a.m439a());
            if (fVarA.m384a()) {
                this.f508a.a(fVarA.m383a());
                z = true;
            }
            if (fVarA.c()) {
                du.b bVarM382a = fVarA.m382a();
                fa faVar = new fa();
                faVar.a("SYNC", "CONF");
                faVar.a(bVarM382a.m410a(), (String) null);
                this.f508a.a(faVar);
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("[Slim] CONN: host = " + fVarA.m385b());
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.m148a("[Slim] Invalid CONN");
            throw new IOException("Invalid Connection");
        }
        this.f513a = this.f508a.m450a();
        while (!this.f512a) {
            fa faVarM443a2 = m443a();
            this.f508a.c();
            short sM437a = faVarM443a2.m437a();
            if (sM437a != 1) {
                if (sM437a != 2) {
                    if (sM437a != 3) {
                        string = "[Slim] unknow blob type " + ((int) faVarM443a2.m437a());
                    } else {
                        try {
                            this.f508a.b(this.f19469a.a(faVarM443a2.m439a(), this.f508a));
                        } catch (Exception e) {
                            e = e;
                            sb = new StringBuilder();
                            sb.append("[Slim] Parse packet from Blob chid=");
                            sb.append(faVarM443a2.a());
                            sb.append("; Id=");
                            sb.append(faVarM443a2.e());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            string = sb.toString();
                            com.xiaomi.channel.commonutils.logger.b.m148a(string);
                        }
                    }
                } else if ("SECMSG".equals(faVarM443a2.m435a()) && ((faVarM443a2.a() == 2 || faVarM443a2.a() == 3) && TextUtils.isEmpty(faVarM443a2.m441b()))) {
                    try {
                        this.f508a.b(this.f19469a.a(faVarM443a2.m440a(com.xiaomi.push.service.av.a().a(Integer.valueOf(faVarM443a2.a()).toString(), faVarM443a2.g()).h), this.f508a));
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder();
                        sb.append("[Slim] Parse packet from Blob chid=");
                        sb.append(faVarM443a2.a());
                        sb.append("; Id=");
                        sb.append(faVarM443a2.e());
                        sb.append(" failure:");
                        sb.append(e.getMessage());
                        string = sb.toString();
                        com.xiaomi.channel.commonutils.logger.b.m148a(string);
                    }
                }
                com.xiaomi.channel.commonutils.logger.b.m148a(string);
            }
            this.f508a.a(faVarM443a2);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    fa m443a() throws IOException {
        int iPosition;
        ByteBuffer byteBufferA;
        try {
            byteBufferA = a();
            iPosition = byteBufferA.position();
        } catch (IOException e) {
            e = e;
            iPosition = 0;
        }
        try {
            byteBufferA.flip();
            byteBufferA.position(8);
            fa fgVar = iPosition == 8 ? new fg() : fa.a(byteBufferA.slice());
            com.xiaomi.channel.commonutils.logger.b.c("[Slim] Read {cmd=" + fgVar.m435a() + ";chid=" + fgVar.a() + ";len=" + iPosition + "}");
            return fgVar;
        } catch (IOException e2) {
            e = e2;
            if (iPosition == 0) {
                iPosition = this.f510a.position();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[Slim] read Blob [");
            byte[] bArrArray = this.f510a.array();
            if (iPosition > 128) {
                iPosition = 128;
            }
            sb.append(af.a(bArrArray, 0, iPosition));
            sb.append("] Err:");
            sb.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
            throw e;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m444a() throws IOException {
        try {
            c();
        } catch (IOException e) {
            if (!this.f512a) {
                throw e;
            }
        }
    }

    void b() {
        this.f512a = true;
    }
}
