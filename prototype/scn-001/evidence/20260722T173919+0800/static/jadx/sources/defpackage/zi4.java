package defpackage;

import freemarker.core.k8;

/* JADX INFO: loaded from: classes5.dex */
public class zi4 extends aj4 {
    public zi4(Object obj) {
        super(obj);
    }

    @Override // defpackage.aj4
    protected String a(Object obj) {
        String string = obj.toString();
        return k8.i(string) + " " + string;
    }
}
