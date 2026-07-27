package freemarker.ext.beans;

import defpackage.nb2;
import defpackage.nu3;

/* JADX INFO: loaded from: classes5.dex */
public class u0 extends d implements nu3 {
    static final nb2 g = new a();

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new u0(obj, (f) hVar);
        }
    }

    public u0(Object obj, f fVar) {
        super(obj, fVar);
    }

    @Override // defpackage.nu3
    public String getAsString() {
        return this.f21211a.toString();
    }
}
