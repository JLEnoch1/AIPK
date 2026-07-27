package freemarker.ext.beans;

import defpackage.lu3;
import defpackage.nb2;

/* JADX INFO: loaded from: classes5.dex */
public class e0 extends d implements lu3 {
    static final nb2 g = new a();

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new e0((Number) obj, (f) hVar);
        }
    }

    public e0(Number number, f fVar) {
        super(number, fVar);
    }

    @Override // defpackage.lu3
    public Number getAsNumber() {
        return (Number) this.f21211a;
    }
}
