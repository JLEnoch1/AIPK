package defpackage;

import defpackage.xz;
import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class vz<MO extends xz> extends j12<MO> {
    protected vz() {
    }

    @Override // defpackage.ap2
    public boolean c() {
        return false;
    }

    @Override // defpackage.j12
    public boolean k() {
        return true;
    }

    @Override // defpackage.j12
    public abstract void o(String str, Writer writer) throws TemplateModelException, IOException;

    @Override // defpackage.j12
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final MO e(MO mo, MO mo2) throws TemplateModelException {
        String str;
        String str2;
        String strE = mo.e();
        String strB = mo.b();
        String strE2 = mo2.e();
        String strB2 = mo2.b();
        if (strE == null || strE2 == null) {
            str = null;
        } else {
            str = strE + strE2;
        }
        if (strB == null || strB2 == null) {
            str2 = null;
        } else {
            str2 = strB + strB2;
        }
        if (str != null || str2 != null) {
            return (MO) v(str, str2);
        }
        if (strE != null) {
            return (MO) v(null, i(mo) + strB2);
        }
        return (MO) v(null, strB + i(mo2));
    }

    @Override // defpackage.j12
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final MO g(String str) throws TemplateModelException {
        return (MO) v(null, str);
    }

    @Override // defpackage.j12
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final MO h(String str) throws TemplateModelException {
        return (MO) v(str, null);
    }

    @Override // defpackage.j12
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final String i(MO mo) throws TemplateModelException {
        String strB = mo.b();
        if (strB != null) {
            return strB;
        }
        String strF = f(mo.e());
        mo.g(strF);
        return strF;
    }

    @Override // defpackage.j12
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final String j(MO mo) throws TemplateModelException {
        return mo.e();
    }

    @Override // defpackage.j12
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public boolean l(MO mo) throws TemplateModelException {
        String strE = mo.e();
        return strE != null ? strE.length() == 0 : mo.b().length() == 0;
    }

    protected abstract MO v(String str, String str2) throws TemplateModelException;

    @Override // defpackage.j12
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final void n(MO mo, Writer writer) throws TemplateModelException, IOException {
        String strB = mo.b();
        if (strB != null) {
            writer.write(strB);
        } else {
            o(mo.e(), writer);
        }
    }
}
