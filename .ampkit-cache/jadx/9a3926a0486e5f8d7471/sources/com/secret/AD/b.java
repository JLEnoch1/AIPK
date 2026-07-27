package com.secret.AD;

import android.widget.LinearLayout;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b extends u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static int f6027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static ArrayList f6028p;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    g f6029m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    f f6030n;

    public b(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, i6);
        this.f6029m = null;
        this.f6030n = null;
        this.f8162f = false;
        this.f8166j = false;
        f fVar = new f(yclh4J3zF);
        this.f6030n = fVar;
        addView(fVar, new LinearLayout.LayoutParams(this.f8160d, -1));
        g gVar = new g(yclh4J3zF, i6);
        this.f6029m = gVar;
        addView(gVar, new LinearLayout.LayoutParams(this.f8160d, -1));
    }

    public static g.a p() {
        if (f6028p == null) {
            f6028p = c.a(2);
            f6027o = 0;
        }
        if (f6028p.size() == 0) {
            return null;
        }
        g.a aVar = (g.a) f6028p.get(f6027o);
        int i6 = f6027o + 1;
        f6027o = i6;
        if (i6 == f6028p.size()) {
            f6027o = 0;
        }
        return aVar;
    }

    public static void q() {
        if (f6028p == null) {
            f6028p = c.a(2);
            f6027o = 0;
        }
        ArrayList arrayList = f6028p;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(f6028p.size());
        arrayList2.addAll(f6028p);
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            int iRandom = (int) (Math.random() * ((double) size));
            if (iRandom != 0) {
                arrayList2.add(0, (g.a) arrayList2.remove(iRandom));
            }
        }
        f6028p = arrayList2;
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        if (com.secret.prettyhezi.Game.c.a() && Math.random() > 0.8500000238418579d) {
            this.f8158b = this.f8160d;
            this.f6029m.setVisibility(8);
            this.f6030n.setVisibility(0);
            this.f6030n.a();
            return;
        }
        this.f6029m.setVisibility(0);
        this.f6030n.setVisibility(8);
        com.secret.prettyhezi.Server.a aVar = (com.secret.prettyhezi.Server.a) nVar;
        this.f8158b = g.f(aVar.ad, this.f8160d);
        this.f6029m.c(aVar.ad);
    }
}
