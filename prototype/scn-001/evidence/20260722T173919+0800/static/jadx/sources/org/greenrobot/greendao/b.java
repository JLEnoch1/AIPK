package org.greenrobot.greendao;

import defpackage.a70;
import defpackage.m80;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    protected final Map<Class<? extends a<?, ?>>, a70> daoConfigMap = new HashMap();
    protected final m80 db;
    protected final int schemaVersion;

    public b(m80 m80Var, int i) {
        this.db = m80Var;
        this.schemaVersion = i;
    }

    public m80 getDatabase() {
        return this.db;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public abstract c newSession();

    public abstract c newSession(IdentityScopeType identityScopeType);

    protected void registerDaoClass(Class<? extends a<?, ?>> cls) {
        this.daoConfigMap.put(cls, new a70(this.db, cls));
    }
}
