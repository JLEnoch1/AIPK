package defpackage;

import com.netease.nimlib.c.a;
import com.netease.nimlib.push.net.lbs.b;
import com.netease.nimlib.push.net.lbs.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ow4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f25064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f25065b;

    public /* synthetic */ ow4(c cVar, b bVar) {
        this.f25064a = cVar;
        this.f25065b = bVar;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f25064a.a(this.f25065b, (Boolean) obj);
    }
}
