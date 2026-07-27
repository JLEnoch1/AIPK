package freemarker.ext.beans;

import defpackage.mb2;
import defpackage.nb2;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class e extends mb2 {
    private final Map d = new ConcurrentHashMap();
    private final Set e = new HashSet();
    private final f f;

    e(f fVar) {
        this.f = fVar;
    }

    @Override // defpackage.mb2
    protected freemarker.template.l b(Object obj) {
        Class<?> cls = obj.getClass();
        nb2 nb2VarS = (nb2) this.d.get(cls);
        if (nb2VarS == null) {
            synchronized (this.d) {
                nb2VarS = (nb2) this.d.get(cls);
                if (nb2VarS == null) {
                    String name = cls.getName();
                    if (!this.e.add(name)) {
                        this.d.clear();
                        this.e.clear();
                        this.e.add(name);
                    }
                    nb2VarS = this.f.s(cls);
                    this.d.put(cls, nb2VarS);
                }
            }
        }
        return nb2VarS.a(obj, this.f);
    }

    @Override // defpackage.mb2
    protected boolean d(Object obj) {
        return obj.getClass() != Boolean.class;
    }
}
