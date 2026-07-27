package com.secret.prettyhezi;

import com.secret.prettyhezi.View.f0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class w extends com.secret.prettyhezi.View.t {
    boolean Q;
    int R;

    public w(Yclh4J3zF yclh4J3zF, ArrayList arrayList, int i6, boolean z5) {
        String str;
        super(yclh4J3zF, com.secret.prettyhezi.Server.n.class);
        this.Q = z5;
        this.R = i6;
        if (i6 != 4) {
            str = i6 == 5 ? "兑换年精华权限和永久精华权限的用户可以下载精华区视频" : "兑换年热门权限和永久热门权限的用户可以下载影视内容";
            setItems((com.secret.prettyhezi.Cache.g[]) arrayList.toArray(new com.secret.prettyhezi.Cache.g[arrayList.size()]));
        }
        f(str);
        setItems((com.secret.prettyhezi.Cache.g[]) arrayList.toArray(new com.secret.prettyhezi.Cache.g[arrayList.size()]));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public f0 l(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.Cache.g gVar, int i6) {
        return new f0(yclh4J3zF, i6);
    }

    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void z(com.secret.prettyhezi.Cache.g gVar, f0 f0Var) {
        super.z(gVar, f0Var);
        MainApplication.f6868r.l().h(gVar, this.Q);
    }
}
