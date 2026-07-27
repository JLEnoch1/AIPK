package freemarker.template;

import defpackage.bu3;
import defpackage.jt3;
import defpackage.nu3;
import defpackage.ou3;
import freemarker.template.k;
import freemarker.template.utility.Constants;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class e implements j, nu3, ou3, k, bu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f21321a = new e();

    private e() {
    }

    static l b() {
        return f21321a;
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) {
        return null;
    }

    @Override // defpackage.ou3
    public l get(int i) throws TemplateModelException {
        throw new TemplateModelException("Can't get item from an empty sequence.");
    }

    @Override // defpackage.ut3
    public l get(String str) {
        return null;
    }

    @Override // freemarker.template.j
    public boolean getAsBoolean() {
        return false;
    }

    @Override // defpackage.nu3
    public String getAsString() {
        return "";
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return true;
    }

    @Override // freemarker.template.k
    public k.b keyValuePairIterator() throws TemplateModelException {
        return Constants.k;
    }

    @Override // defpackage.vt3
    public jt3 keys() {
        return Constants.h;
    }

    @Override // defpackage.ou3
    public int size() {
        return 0;
    }

    @Override // defpackage.vt3
    public jt3 values() {
        return Constants.h;
    }
}
