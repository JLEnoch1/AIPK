package defpackage;

import com.netease.nimlib.c.a;
import com.netease.nimlib.push.net.lbs.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aw4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1928a;

    public /* synthetic */ aw4(c cVar) {
        this.f1928a = cVar;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f1928a.a((Boolean) obj);
    }
}
