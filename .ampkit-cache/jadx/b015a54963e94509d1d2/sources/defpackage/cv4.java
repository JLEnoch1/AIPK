package defpackage;

import com.netease.nimlib.c.a;
import com.netease.nimlib.push.net.lbs.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cv4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f19950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19951b;

    public /* synthetic */ cv4(c cVar, boolean z) {
        this.f19950a = cVar;
        this.f19951b = z;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f19950a.a(this.f19951b, (Boolean) obj);
    }
}
