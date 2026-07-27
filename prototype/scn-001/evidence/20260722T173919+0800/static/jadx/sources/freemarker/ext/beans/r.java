package freemarker.ext.beans;

import defpackage.nb2;
import defpackage.pt3;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class r extends d implements pt3 {
    static final nb2 h = new a();
    private final int g;

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new r((Date) obj, (f) hVar);
        }
    }

    public r(Date date, f fVar) {
        super(date, fVar);
        if (date instanceof java.sql.Date) {
            this.g = 2;
            return;
        }
        if (date instanceof Time) {
            this.g = 1;
        } else if (date instanceof Timestamp) {
            this.g = 3;
        } else {
            this.g = fVar.o();
        }
    }

    @Override // defpackage.pt3
    public int i() {
        return this.g;
    }

    @Override // defpackage.pt3
    public Date k() {
        return (Date) this.f21211a;
    }
}
