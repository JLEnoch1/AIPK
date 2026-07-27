package defpackage;

import com.netease.nimlib.c.a;
import com.netease.nimlib.net.a.b.c;
import com.netease.nimlib.v2.e.b;
import com.netease.nimlib.v2.e.d;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bs4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f2240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f2241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2242c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ c i;

    public /* synthetic */ bs4(b bVar, d dVar, String str, String str2, String str3, String str4, Object obj, boolean z, c cVar) {
        this.f2240a = bVar;
        this.f2241b = dVar;
        this.f2242c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = obj;
        this.h = z;
        this.i = cVar;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f2240a.a(this.f2241b, this.f2242c, this.d, this.e, this.f, this.g, this.h, this.i, (Boolean) obj);
    }
}
