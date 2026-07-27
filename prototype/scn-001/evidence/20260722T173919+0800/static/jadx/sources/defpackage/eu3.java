package defpackage;

import freemarker.template.l;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class eu3 implements ou3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f20600a;

    public eu3(List list) {
        this.f20600a = list;
    }

    @Override // defpackage.ou3
    public l get(int i) {
        return (l) this.f20600a.get(i);
    }

    @Override // defpackage.ou3
    public int size() {
        return this.f20600a.size();
    }
}
