package com.secret.AD;

import android.graphics.Point;
import android.util.ArrayMap;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Yclh4J3zF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static ArrayMap f6038f;

    static {
        ArrayMap arrayMap = new ArrayMap();
        f6038f = arrayMap;
        arrayMap.put(6, 0);
        f6038f.put(7, 0);
        f6038f.put(8, 0);
    }

    public e(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, false);
        ArrayList arrayListA = c.a(i6);
        if (arrayListA.size() == 0) {
            setVisibility(8);
            return;
        }
        int iIntValue = ((Integer) f6038f.get(Integer.valueOf(i6))).intValue();
        c((g.a) arrayListA.get(iIntValue));
        int i7 = iIntValue + 1;
        f6038f.put(Integer.valueOf(i6), Integer.valueOf(i7 != arrayListA.size() ? i7 : 0));
    }

    @Override // com.secret.AD.a
    public RelativeLayout.LayoutParams a() {
        int i6;
        Point pointO = this.f6020b.o();
        g.a aVar = this.f6021c;
        int i7 = aVar.width;
        if (i7 <= 0 || (i6 = aVar.height) <= 0) {
            return new RelativeLayout.LayoutParams(pointO.x, pointO.y);
        }
        float fMin = Math.min(pointO.x / i7, pointO.y / i6);
        g.a aVar2 = this.f6021c;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (aVar2.width * fMin), (int) (fMin * aVar2.height));
        layoutParams.addRule(13, -1);
        return layoutParams;
    }
}
