package defpackage;

import com.netease.nimlib.c.a;
import com.netease.nimlib.push.net.lbs.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mw4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f24414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f24415b;

    public /* synthetic */ mw4(c cVar, a aVar) {
        this.f24414a = cVar;
        this.f24415b = aVar;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f24414a.a(this.f24415b, (Boolean) obj);
    }
}
