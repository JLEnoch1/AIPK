package com.secret.AD;

import android.widget.RelativeLayout;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class g extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6044f;

    public g(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.f6044f = i6;
    }

    public static int f(g.a aVar, int i6) {
        int i7;
        int i8 = aVar.width;
        return (i8 <= 0 || (i7 = aVar.height) <= 0) ? i6 : (i6 * i7) / i8;
    }

    @Override // com.secret.AD.a
    public RelativeLayout.LayoutParams a() {
        int i6 = this.f6044f;
        return new RelativeLayout.LayoutParams(i6, f(this.f6021c, i6));
    }
}
