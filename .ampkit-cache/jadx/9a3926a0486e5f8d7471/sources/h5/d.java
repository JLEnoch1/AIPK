package h5;

import e5.k;
import e5.p;
import e5.q;
import g5.a;
import h5.e;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d extends h5.a {

    public static class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f10986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q f10987c;

        public a(List list, q qVar, k kVar) {
            super(kVar);
            this.f10986b = list;
            this.f10987c = qVar;
        }
    }

    public d(p pVar, char[] cArr, b5.e eVar, e.b bVar) {
        super(pVar, cArr, eVar, bVar);
    }

    @Override // h5.a, h5.e
    protected a.c g() {
        return super.g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h5.e
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public long d(a aVar) {
        return o(aVar.f10986b, aVar.f10987c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h5.e
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void f(a aVar, g5.a aVar2) throws IOException {
        x(aVar.f10987c);
        l(aVar.f10986b, aVar2, aVar.f10987c, aVar.f10985a);
    }
}
