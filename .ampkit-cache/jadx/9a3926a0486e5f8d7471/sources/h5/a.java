package h5;

import d5.h;
import d5.k;
import e5.i;
import e5.p;
import e5.q;
import g5.a;
import h5.e;
import h5.f;
import i5.f0;
import i5.i0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f10981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final char[] f10982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b5.e f10983f;

    a(p pVar, char[] cArr, b5.e eVar, e.b bVar) {
        super(bVar);
        this.f10981d = pVar;
        this.f10982e = cArr;
        this.f10983f = eVar;
    }

    private void k(File file, k kVar, q qVar, h hVar, g5.a aVar, byte[] bArr) throws IOException {
        kVar.h(qVar);
        if (file.exists() && !file.isDirectory()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i6 = fileInputStream.read(bArr);
                    if (i6 == -1) {
                        break;
                    }
                    kVar.write(bArr, 0, i6);
                    aVar.l(i6);
                    j();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            fileInputStream.close();
        }
        q(kVar, hVar, file, false);
    }

    private boolean m(q qVar) {
        return q.a.INCLUDE_LINK_ONLY.equals(qVar.n()) || q.a.INCLUDE_LINK_AND_LINKED_FILE.equals(qVar.n());
    }

    private void n(File file, k kVar, q qVar, h hVar) throws IOException {
        q qVar2 = new q(qVar);
        qVar2.B(v(qVar.k(), file.getName()));
        qVar2.x(false);
        qVar2.w(f5.d.STORE);
        kVar.h(qVar2);
        kVar.write(f0.u(file).getBytes());
        q(kVar, hVar, file, true);
    }

    private q p(q qVar, File file, g5.a aVar) {
        q qVar2 = new q(qVar);
        qVar2.C(i0.c(file.lastModified()));
        if (file.isDirectory()) {
            qVar2.A(0L);
        } else {
            qVar2.A(file.length());
        }
        qVar2.D(false);
        qVar2.C(file.lastModified());
        if (!i0.d(qVar.k())) {
            qVar2.B(f0.l(file, qVar));
        }
        if (file.isDirectory()) {
            qVar2.w(f5.d.STORE);
            qVar2.y(f5.e.NONE);
            qVar2.x(false);
        } else {
            if (qVar2.o() && qVar2.f() == f5.e.ZIP_STANDARD) {
                aVar.g(a.c.CALCULATE_CRC);
                qVar2.z(i5.b.a(file, aVar));
                aVar.g(a.c.ADD_ENTRY);
            }
            if (file.length() == 0) {
                qVar2.w(f5.d.STORE);
            }
        }
        return qVar2;
    }

    private void q(k kVar, h hVar, File file, boolean z5) throws IOException {
        i iVarA = kVar.a();
        byte[] bArrG = f0.g(file);
        if (!z5) {
            bArrG[3] = i5.a.c(bArrG[3], 5);
        }
        iVarA.S(bArrG);
        w(iVarA, hVar);
    }

    private List u(List list, q qVar, g5.a aVar, e5.k kVar) throws a5.a {
        ArrayList arrayList = new ArrayList(list);
        if (!this.f10981d.g().exists()) {
            return arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (!i0.d(file.getName())) {
                arrayList.remove(file);
            }
            i iVarC = b5.d.c(this.f10981d, f0.l(file, qVar));
            if (iVarC != null) {
                if (qVar.q()) {
                    aVar.g(a.c.REMOVE_ENTRY);
                    t(iVarC, aVar, kVar);
                    j();
                    aVar.g(a.c.ADD_ENTRY);
                } else {
                    arrayList.remove(file);
                }
            }
        }
        return arrayList;
    }

    private String v(String str, String str2) {
        if (!str.contains("/")) {
            return str2;
        }
        return str.substring(0, str.lastIndexOf("/") + 1) + str2;
    }

    @Override // h5.e
    protected a.c g() {
        return a.c.ADD_ENTRY;
    }

    void l(List list, g5.a aVar, q qVar, e5.k kVar) throws IOException {
        f0.b(list, qVar.n());
        byte[] bArr = new byte[kVar.a()];
        List<File> listU = u(list, qVar, aVar, kVar);
        h hVar = new h(this.f10981d.g(), this.f10981d.d());
        try {
            k kVarS = s(hVar, kVar);
            try {
                for (File file : listU) {
                    j();
                    q qVarP = p(qVar, file, aVar);
                    aVar.h(file.getAbsolutePath());
                    if (f0.q(file) && m(qVarP)) {
                        n(file, kVarS, qVarP, hVar);
                        if (q.a.INCLUDE_LINK_ONLY.equals(qVarP.n())) {
                        }
                    }
                    k(file, kVarS, qVarP, hVar, aVar, bArr);
                }
                if (kVarS != null) {
                    kVarS.close();
                }
                hVar.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                hVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    long o(List list, q qVar) throws a5.a {
        Iterator it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            File file = (File) it.next();
            if (file.exists()) {
                length += (qVar.o() && qVar.f() == f5.e.ZIP_STANDARD) ? file.length() * 2 : file.length();
                i iVarC = b5.d.c(r(), f0.l(file, qVar));
                if (iVarC != null) {
                    length += r().g().length() - iVarC.d();
                }
            }
        }
        return length;
    }

    protected p r() {
        return this.f10981d;
    }

    k s(h hVar, e5.k kVar) throws IOException {
        if (this.f10981d.g().exists()) {
            hVar.h(b5.d.e(this.f10981d));
        }
        return new k(hVar, this.f10982e, kVar, this.f10981d);
    }

    void t(i iVar, g5.a aVar, e5.k kVar) throws a5.a {
        new f(this.f10981d, this.f10983f, new e.b(null, false, aVar)).e(new f.a(Collections.singletonList(iVar.j()), kVar));
    }

    void w(i iVar, h hVar) throws IOException {
        this.f10983f.k(iVar, r(), hVar);
    }

    void x(q qVar) throws a5.a {
        if (qVar == null) {
            throw new a5.a("cannot validate zip parameters");
        }
        if (qVar.d() != f5.d.STORE && qVar.d() != f5.d.DEFLATE) {
            throw new a5.a("unsupported compression type");
        }
        if (!qVar.o()) {
            qVar.y(f5.e.NONE);
        } else {
            if (qVar.f() == f5.e.NONE) {
                throw new a5.a("Encryption method has to be set, when encrypt files flag is set");
            }
            char[] cArr = this.f10982e;
            if (cArr == null || cArr.length <= 0) {
                throw new a5.a("input password is empty or null");
            }
        }
    }
}
