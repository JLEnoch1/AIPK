package b5;

import e5.h;
import e5.i;
import e5.j;
import e5.l;
import e5.m;
import e5.p;
import i5.f0;
import i5.h0;
import i5.i0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f3168a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3169b = new byte[8];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f3170c = new byte[4];

    private m a(p pVar, int i6, long j6) {
        m mVar = new m();
        mVar.b(c.ZIP64_END_CENTRAL_DIRECTORY_RECORD);
        mVar.q(44L);
        if (pVar.a() != null && pVar.a().a() != null && pVar.a().a().size() > 0) {
            i iVar = (i) pVar.a().a().get(0);
            mVar.t(iVar.Q());
            mVar.u(iVar.o());
        }
        mVar.m(pVar.b().d());
        mVar.n(pVar.b().e());
        long size = pVar.a().a().size();
        mVar.s(pVar.h() ? c(pVar.a().a(), pVar.b().d()) : size);
        mVar.r(size);
        mVar.p(i6);
        mVar.o(j6);
        return mVar;
    }

    private int b(i iVar, boolean z5) {
        int iE = z5 ? 32 : 0;
        if (iVar.c() != null) {
            iE += 11;
        }
        if (iVar.h() != null) {
            for (h hVar : iVar.h()) {
                if (hVar.d() != c.AES_EXTRA_DATA_RECORD.getValue() && hVar.d() != c.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                    iE += hVar.e() + 4;
                }
            }
        }
        return iE;
    }

    private long c(List list, int i6) throws a5.a {
        if (list == null) {
            throw new a5.a("file headers are null, cannot calculate number of entries on this disk");
        }
        Iterator it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (((i) it.next()).M() == i6) {
                i7++;
            }
        }
        return i7;
    }

    private int e(OutputStream outputStream) {
        return outputStream instanceof d5.h ? ((d5.h) outputStream).a() : ((d5.d) outputStream).a();
    }

    private long f(p pVar) {
        return (!pVar.i() || pVar.f() == null || pVar.f().e() == -1) ? pVar.b().g() : pVar.f().e();
    }

    private boolean g(OutputStream outputStream) {
        if (outputStream instanceof d5.h) {
            return ((d5.h) outputStream).g();
        }
        if (outputStream instanceof d5.d) {
            return ((d5.d) outputStream).g();
        }
        return false;
    }

    private boolean h(i iVar) {
        return iVar.d() >= 4294967295L || iVar.n() >= 4294967295L || iVar.P() >= 4294967295L || iVar.M() >= 65535;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i(p pVar, OutputStream outputStream) {
        int iA;
        if (outputStream instanceof d5.g) {
            d5.g gVar = (d5.g) outputStream;
            pVar.b().n(gVar.b());
            iA = gVar.a();
        } else {
            iA = 0;
        }
        if (pVar.i()) {
            if (pVar.f() == null) {
                pVar.o(new m());
            }
            if (pVar.e() == null) {
                pVar.n(new l());
            }
            pVar.f().o(pVar.b().g());
            pVar.e().f(iA);
            pVar.e().h(iA + 1);
        }
        pVar.b().k(iA);
        pVar.b().l(iA);
    }

    private void j(d5.h hVar, i iVar) throws IOException {
        long jN = iVar.n();
        h0 h0Var = this.f3168a;
        byte[] bArr = this.f3169b;
        if (jN < 4294967295L) {
            h0Var.m(bArr, 0, iVar.d());
            hVar.write(this.f3169b, 0, 4);
            this.f3168a.m(this.f3169b, 0, iVar.n());
            hVar.write(this.f3169b, 0, 4);
            return;
        }
        h0Var.m(bArr, 0, 4294967295L);
        hVar.write(this.f3169b, 0, 4);
        hVar.write(this.f3169b, 0, 4);
        int iK = iVar.k() + 4 + 2 + 2;
        if (hVar.i(iK) == iK) {
            this.f3168a.l(hVar, iVar.n());
            this.f3168a.l(hVar, iVar.d());
        } else {
            throw new a5.a("Unable to skip " + iK + " bytes to update LFH");
        }
    }

    private void l(p pVar, ByteArrayOutputStream byteArrayOutputStream, h0 h0Var, Charset charset) throws a5.a {
        if (pVar.a() == null || pVar.a().a() == null || pVar.a().a().size() <= 0) {
            return;
        }
        Iterator it = pVar.a().a().iterator();
        while (it.hasNext()) {
            o(pVar, (i) it.next(), byteArrayOutputStream, h0Var, charset);
        }
    }

    private void m(p pVar, int i6, long j6, ByteArrayOutputStream byteArrayOutputStream, h0 h0Var, Charset charset) throws IOException {
        byte[] bArr = new byte[8];
        h0Var.j(byteArrayOutputStream, (int) c.END_OF_CENTRAL_DIRECTORY.getValue());
        h0Var.n(byteArrayOutputStream, pVar.b().d());
        h0Var.n(byteArrayOutputStream, pVar.b().e());
        long size = pVar.a().a().size();
        long jC = pVar.h() ? c(pVar.a().a(), pVar.b().d()) : size;
        if (jC > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            jC = 65535;
        }
        h0Var.n(byteArrayOutputStream, (int) jC);
        if (size > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            size = 65535;
        }
        h0Var.n(byteArrayOutputStream, (int) size);
        h0Var.j(byteArrayOutputStream, i6);
        if (j6 > 4294967295L) {
            h0Var.m(bArr, 0, 4294967295L);
        } else {
            h0Var.m(bArr, 0, j6);
        }
        byteArrayOutputStream.write(bArr, 0, 4);
        String strC = pVar.b().c();
        if (!i0.d(strC)) {
            h0Var.n(byteArrayOutputStream, 0);
            return;
        }
        byte[] bArrB = d.b(strC, charset);
        h0Var.n(byteArrayOutputStream, bArrB.length);
        byteArrayOutputStream.write(bArrB);
    }

    private void o(p pVar, i iVar, ByteArrayOutputStream byteArrayOutputStream, h0 h0Var, Charset charset) throws a5.a {
        byte[] bArr;
        if (iVar == null) {
            throw new a5.a("input parameters is null, cannot write local file header");
        }
        try {
            byte[] bArr2 = {0, 0};
            boolean zH = h(iVar);
            h0Var.j(byteArrayOutputStream, (int) iVar.a().getValue());
            h0Var.n(byteArrayOutputStream, iVar.Q());
            h0Var.n(byteArrayOutputStream, iVar.o());
            byteArrayOutputStream.write(iVar.l());
            h0Var.n(byteArrayOutputStream, iVar.e().getCode());
            h0Var.m(this.f3169b, 0, iVar.m());
            byteArrayOutputStream.write(this.f3169b, 0, 4);
            h0Var.m(this.f3169b, 0, iVar.f());
            byteArrayOutputStream.write(this.f3169b, 0, 4);
            if (zH) {
                h0Var.m(this.f3169b, 0, 4294967295L);
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                pVar.p(true);
                bArr = bArr2;
            } else {
                bArr = bArr2;
                h0Var.m(this.f3169b, 0, iVar.d());
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                h0Var.m(this.f3169b, 0, iVar.n());
                byteArrayOutputStream.write(this.f3169b, 0, 4);
            }
            byte[] bArrB = new byte[0];
            if (i0.d(iVar.j())) {
                bArrB = d.b(iVar.j(), charset);
            }
            h0Var.n(byteArrayOutputStream, bArrB.length);
            byte[] bArr3 = new byte[4];
            if (zH) {
                h0Var.m(this.f3169b, 0, 4294967295L);
                System.arraycopy(this.f3169b, 0, bArr3, 0, 4);
            } else {
                h0Var.m(this.f3169b, 0, iVar.P());
                System.arraycopy(this.f3169b, 0, bArr3, 0, 4);
            }
            h0Var.n(byteArrayOutputStream, b(iVar, zH));
            String strO = iVar.O();
            byte[] bArrB2 = new byte[0];
            if (i0.d(strO)) {
                bArrB2 = d.b(strO, charset);
            }
            h0Var.n(byteArrayOutputStream, bArrB2.length);
            if (zH) {
                h0Var.k(this.f3170c, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                byteArrayOutputStream.write(this.f3170c, 0, 2);
            } else {
                h0Var.n(byteArrayOutputStream, iVar.M());
            }
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(iVar.N());
            byteArrayOutputStream.write(bArr3);
            if (bArrB.length > 0) {
                byteArrayOutputStream.write(bArrB);
            }
            if (zH) {
                pVar.p(true);
                h0Var.n(byteArrayOutputStream, (int) c.ZIP64_EXTRA_FIELD_SIGNATURE.getValue());
                h0Var.n(byteArrayOutputStream, 28);
                h0Var.l(byteArrayOutputStream, iVar.n());
                h0Var.l(byteArrayOutputStream, iVar.d());
                h0Var.l(byteArrayOutputStream, iVar.P());
                h0Var.j(byteArrayOutputStream, iVar.M());
            }
            if (iVar.c() != null) {
                e5.a aVarC = iVar.c();
                h0Var.n(byteArrayOutputStream, (int) aVarC.a().getValue());
                h0Var.n(byteArrayOutputStream, aVarC.f());
                h0Var.n(byteArrayOutputStream, aVarC.d().getVersionNumber());
                byteArrayOutputStream.write(aVarC.g().getBytes());
                byteArrayOutputStream.write(new byte[]{(byte) aVarC.c().getRawCode()});
                h0Var.n(byteArrayOutputStream, aVarC.e().getCode());
            }
            q(iVar, byteArrayOutputStream);
            if (bArrB2.length > 0) {
                byteArrayOutputStream.write(bArrB2);
            }
        } catch (Exception e6) {
            throw new a5.a(e6);
        }
    }

    private void q(i iVar, OutputStream outputStream) throws IOException {
        if (iVar.h() == null || iVar.h().size() == 0) {
            return;
        }
        for (h hVar : iVar.h()) {
            if (hVar.d() != c.AES_EXTRA_DATA_RECORD.getValue() && hVar.d() != c.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                this.f3168a.n(outputStream, (int) hVar.d());
                this.f3168a.n(outputStream, hVar.e());
                if (hVar.e() > 0 && hVar.c() != null) {
                    outputStream.write(hVar.c());
                }
            }
        }
    }

    private void r(l lVar, ByteArrayOutputStream byteArrayOutputStream, h0 h0Var) throws IOException {
        h0Var.j(byteArrayOutputStream, (int) c.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR.getValue());
        h0Var.j(byteArrayOutputStream, lVar.c());
        h0Var.l(byteArrayOutputStream, lVar.d());
        h0Var.j(byteArrayOutputStream, lVar.e());
    }

    private void s(m mVar, ByteArrayOutputStream byteArrayOutputStream, h0 h0Var) throws IOException {
        h0Var.j(byteArrayOutputStream, (int) mVar.a().getValue());
        h0Var.l(byteArrayOutputStream, mVar.g());
        h0Var.n(byteArrayOutputStream, mVar.j());
        h0Var.n(byteArrayOutputStream, mVar.k());
        h0Var.j(byteArrayOutputStream, mVar.c());
        h0Var.j(byteArrayOutputStream, mVar.d());
        h0Var.l(byteArrayOutputStream, mVar.i());
        h0Var.l(byteArrayOutputStream, mVar.h());
        h0Var.l(byteArrayOutputStream, mVar.f());
        h0Var.l(byteArrayOutputStream, mVar.e());
    }

    private void t(p pVar, OutputStream outputStream, byte[] bArr, Charset charset) throws IOException {
        if (bArr == null) {
            throw new a5.a("invalid buff to write as zip headers");
        }
        if ((outputStream instanceof d5.d) && ((d5.d) outputStream).c(bArr.length)) {
            d(pVar, outputStream, charset);
        } else {
            outputStream.write(bArr);
        }
    }

    public void d(p pVar, OutputStream outputStream, Charset charset) throws IOException {
        if (pVar == null || outputStream == null) {
            throw new a5.a("input parameters is null, cannot finalize zip file");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            i(pVar, outputStream);
            long jF = f(pVar);
            l(pVar, byteArrayOutputStream, this.f3168a, charset);
            int size = byteArrayOutputStream.size();
            if (pVar.i() || jF >= 4294967295L || pVar.a().a().size() >= 65535) {
                if (pVar.f() == null) {
                    pVar.o(new m());
                }
                if (pVar.e() == null) {
                    pVar.n(new l());
                }
                pVar.e().g(((long) size) + jF);
                if (g(outputStream)) {
                    int iE = e(outputStream);
                    pVar.e().f(iE);
                    pVar.e().h(iE + 1);
                } else {
                    pVar.e().f(0);
                    pVar.e().h(1);
                }
                m mVarA = a(pVar, size, jF);
                pVar.o(mVarA);
                s(mVarA, byteArrayOutputStream, this.f3168a);
                r(pVar.e(), byteArrayOutputStream, this.f3168a);
            }
            m(pVar, size, jF, byteArrayOutputStream, this.f3168a, charset);
            t(pVar, outputStream, byteArrayOutputStream.toByteArray(), charset);
            byteArrayOutputStream.close();
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void k(i iVar, p pVar, d5.h hVar) throws IOException {
        d5.h hVar2;
        boolean z5;
        String str;
        StringBuilder sb;
        String str2;
        if (iVar == null || pVar == null) {
            throw new a5.a("invalid input parameters, cannot update local file header");
        }
        if (iVar.M() != hVar.a()) {
            String parent = pVar.g().getParent();
            String strN = f0.n(pVar.g().getName());
            if (parent != null) {
                str = parent + System.getProperty("file.separator");
            } else {
                str = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            z5 = true;
            if (iVar.M() < 9) {
                sb = new StringBuilder();
                sb.append(str);
                sb.append(strN);
                str2 = ".z0";
            } else {
                sb = new StringBuilder();
                sb.append(str);
                sb.append(strN);
                str2 = ".z";
            }
            sb.append(str2);
            sb.append(iVar.M() + 1);
            hVar2 = new d5.h(new File(sb.toString()));
        } else {
            hVar2 = hVar;
            z5 = false;
        }
        long jB = hVar2.b();
        hVar2.h(iVar.P() + 14);
        this.f3168a.m(this.f3169b, 0, iVar.f());
        hVar2.write(this.f3169b, 0, 4);
        j(hVar2, iVar);
        if (z5) {
            hVar2.close();
        } else {
            hVar.h(jB);
        }
    }

    public void n(j jVar, OutputStream outputStream) throws IOException {
        if (jVar == null || outputStream == null) {
            throw new a5.a("input parameters is null, cannot write extended local header");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.f3168a.j(byteArrayOutputStream, (int) c.EXTRA_DATA_RECORD.getValue());
            this.f3168a.m(this.f3169b, 0, jVar.f());
            byteArrayOutputStream.write(this.f3169b, 0, 4);
            if (jVar.L()) {
                this.f3168a.l(byteArrayOutputStream, jVar.d());
                this.f3168a.l(byteArrayOutputStream, jVar.n());
            } else {
                this.f3168a.m(this.f3169b, 0, jVar.d());
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                this.f3168a.m(this.f3169b, 0, jVar.n());
                byteArrayOutputStream.write(this.f3169b, 0, 4);
            }
            outputStream.write(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void p(p pVar, j jVar, OutputStream outputStream, Charset charset) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.f3168a.j(byteArrayOutputStream, (int) jVar.a().getValue());
            this.f3168a.n(byteArrayOutputStream, jVar.o());
            byteArrayOutputStream.write(jVar.l());
            this.f3168a.n(byteArrayOutputStream, jVar.e().getCode());
            this.f3168a.m(this.f3169b, 0, jVar.m());
            byteArrayOutputStream.write(this.f3169b, 0, 4);
            this.f3168a.m(this.f3169b, 0, jVar.f());
            byteArrayOutputStream.write(this.f3169b, 0, 4);
            boolean z5 = jVar.d() >= 4294967295L || jVar.n() >= 4294967295L;
            if (z5) {
                this.f3168a.m(this.f3169b, 0, 4294967295L);
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                pVar.p(true);
                jVar.M(true);
            } else {
                this.f3168a.m(this.f3169b, 0, jVar.d());
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                this.f3168a.m(this.f3169b, 0, jVar.n());
                byteArrayOutputStream.write(this.f3169b, 0, 4);
                jVar.M(false);
            }
            byte[] bArrB = new byte[0];
            if (i0.d(jVar.j())) {
                bArrB = d.b(jVar.j(), charset);
            }
            this.f3168a.n(byteArrayOutputStream, bArrB.length);
            int i6 = z5 ? 20 : 0;
            if (jVar.c() != null) {
                i6 += 11;
            }
            this.f3168a.n(byteArrayOutputStream, i6);
            if (bArrB.length > 0) {
                byteArrayOutputStream.write(bArrB);
            }
            if (z5) {
                this.f3168a.n(byteArrayOutputStream, (int) c.ZIP64_EXTRA_FIELD_SIGNATURE.getValue());
                this.f3168a.n(byteArrayOutputStream, 16);
                this.f3168a.l(byteArrayOutputStream, jVar.n());
                this.f3168a.l(byteArrayOutputStream, jVar.d());
            }
            if (jVar.c() != null) {
                e5.a aVarC = jVar.c();
                this.f3168a.n(byteArrayOutputStream, (int) aVarC.a().getValue());
                this.f3168a.n(byteArrayOutputStream, aVarC.f());
                this.f3168a.n(byteArrayOutputStream, aVarC.d().getVersionNumber());
                byteArrayOutputStream.write(aVarC.g().getBytes());
                byteArrayOutputStream.write(new byte[]{(byte) aVarC.c().getRawCode()});
                this.f3168a.n(byteArrayOutputStream, aVarC.e().getCode());
            }
            outputStream.write(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
