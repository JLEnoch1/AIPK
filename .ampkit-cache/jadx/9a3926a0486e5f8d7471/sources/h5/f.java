package h5;

import d5.h;
import e5.i;
import e5.k;
import e5.p;
import g5.a;
import h5.e;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f10996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b5.e f10997e;

    public static class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f10998b;

        public a(List list, k kVar) {
            super(kVar);
            this.f10998b = list;
        }
    }

    public f(p pVar, b5.e eVar, e.b bVar) {
        super(bVar);
        this.f10996d = pVar;
        this.f10997e = eVar;
    }

    private List u(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (b5.d.c(this.f10996d, str) != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    private long v(long j6) {
        if (j6 != Long.MIN_VALUE) {
            return -j6;
        }
        throw new ArithmeticException("long overflow");
    }

    private boolean w(i iVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if ((str.endsWith("/") && iVar.j().startsWith(str)) || iVar.j().equals(str)) {
                return true;
            }
        }
        return false;
    }

    private void x(List list, i iVar, long j6) {
        r(list, this.f10996d, iVar, v(j6));
        e5.f fVarB = this.f10996d.b();
        fVarB.n(fVarB.g() - j6);
        fVarB.p(fVarB.h() - 1);
        if (fVarB.i() > 0) {
            fVarB.q(fVarB.i() - 1);
        }
        if (this.f10996d.i()) {
            this.f10996d.f().o(this.f10996d.f().e() - j6);
            this.f10996d.f().s(this.f10996d.f().h() - 1);
            this.f10996d.e().g(this.f10996d.e().d() - j6);
        }
    }

    @Override // h5.e
    protected a.c g() {
        return a.c.REMOVE_ENTRY;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h5.e
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public long d(a aVar) {
        return this.f10996d.g().length();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h5.e
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(a aVar, g5.a aVar2) throws a5.a {
        List list;
        if (this.f10996d.h()) {
            throw new a5.a("This is a split archive. Zip file format does not allow updating split/spanned files");
        }
        List listU = u(aVar.f10998b);
        if (listU.isEmpty()) {
            return;
        }
        File fileP = p(this.f10996d.g().getPath());
        try {
            h hVar = new h(fileP);
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f10996d.g(), f5.f.READ.getValue());
                try {
                    List<i> listL = l(this.f10996d.a().a());
                    long jM = 0;
                    for (i iVar : listL) {
                        long jO = o(listL, iVar, this.f10996d) - hVar.b();
                        if (w(iVar, listU)) {
                            x(listL, iVar, jO);
                            if (!this.f10996d.a().a().remove(iVar)) {
                                throw new a5.a("Could not remove entry from list of central directory headers");
                            }
                            jM += jO;
                            list = listL;
                        } else {
                            list = listL;
                            jM += super.m(randomAccessFile, hVar, jM, jO, aVar2, aVar.f10985a.a());
                        }
                        j();
                        listL = list;
                    }
                    this.f10997e.d(this.f10996d, hVar, aVar.f10985a.b());
                    randomAccessFile.close();
                    hVar.close();
                    k(true, this.f10996d.g(), fileP);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            k(false, this.f10996d.g(), fileP);
            throw th;
        }
    }
}
