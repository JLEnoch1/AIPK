package defpackage;

import com.netease.nimlib.c.a;
import com.netease.nimlib.push.net.lbs.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gw4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f21671a;

    public /* synthetic */ gw4(c cVar) {
        this.f21671a = cVar;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f21671a.b((Boolean) obj);
    }
}
