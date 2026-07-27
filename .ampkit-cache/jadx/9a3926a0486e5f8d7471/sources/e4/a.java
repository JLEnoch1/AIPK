package e4;

import android.graphics.Rect;
import android.view.Gravity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(d dVar, b bVar) {
        List listH = dVar.h();
        int size = listH.size();
        if (size <= 0) {
            return;
        }
        float fH = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            fH += h((e) listH.get(i6), bVar);
        }
        e eVar = (e) listH.get(size - 1);
        int iD = dVar.d() - ((eVar.f() + eVar.g()) + eVar.c());
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            e eVar2 = (e) listH.get(i8);
            float fH2 = h(eVar2, bVar);
            int iF = f(eVar2, bVar);
            int iRound = fH == 0.0f ? iD / size : Math.round((iD * fH2) / fH);
            int iF2 = eVar2.f() + eVar2.g();
            int i9 = eVar2.i() + eVar2.h();
            Rect rect = new Rect();
            rect.top = 0;
            rect.left = i7;
            rect.right = iF2 + iRound + i7;
            rect.bottom = dVar.g();
            Rect rect2 = new Rect();
            Gravity.apply(iF, iF2, i9, rect, rect2);
            i7 += iRound;
            eVar2.q(rect2.left + eVar2.c());
            eVar2.r(rect2.top);
            eVar2.s(rect2.width() - eVar2.g());
            eVar2.v(rect2.height() - eVar2.h());
        }
    }

    public static void b(List list, int i6, int i7, b bVar) {
        int size = list.size();
        if (size <= 0) {
            return;
        }
        d dVar = (d) list.get(size - 1);
        int iG = i7 - (dVar.g() + dVar.f());
        if (iG < 0) {
            iG = 0;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar2 = (d) list.get(i9);
            int iF = f(null, bVar);
            int iRound = Math.round((iG * 1) / size);
            int iD = dVar2.d();
            int iG2 = dVar2.g();
            Rect rect = new Rect();
            rect.top = i8;
            rect.left = 0;
            rect.right = i6;
            rect.bottom = iG2 + iRound + i8;
            Rect rect2 = new Rect();
            Gravity.apply(iF, iD, iG2, rect, rect2);
            i8 += iRound;
            dVar2.l(dVar2.e() + rect2.left);
            dVar2.m(dVar2.f() + rect2.top);
            dVar2.k(rect2.width());
            dVar2.n(rect2.height());
            a(dVar2, bVar);
        }
    }

    public static void c(List list) {
        int size = list.size();
        int iG = 0;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = (d) list.get(i6);
            dVar.m(iG);
            iG += dVar.g();
            List listH = dVar.h();
            int size2 = listH.size();
            int iF = 0;
            for (int i7 = 0; i7 < size2; i7++) {
                e eVar = (e) listH.get(i7);
                eVar.q(iF);
                iF += eVar.f() + eVar.g();
            }
        }
    }

    public static void d(List list, List list2, b bVar) {
        d dVar = new d(bVar);
        list2.add(dVar);
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = (e) list.get(i6);
            if (eVar.n() || (bVar.i() && !dVar.c(eVar))) {
                dVar = new d(bVar);
                if (bVar.f() == 1 && bVar.b() == 1) {
                    list2.add(0, dVar);
                } else {
                    list2.add(dVar);
                }
            }
            if (bVar.f() == 0 && bVar.b() == 1) {
                dVar.a(0, eVar);
            } else {
                dVar.b(eVar);
            }
        }
    }

    public static int e(int i6, int i7, int i8) {
        return i6 != Integer.MIN_VALUE ? i6 != 1073741824 ? i8 : i7 : Math.min(i8, i7);
    }

    private static int f(e eVar, b bVar) {
        int iA = bVar.a();
        int iG = g((eVar == null || !eVar.m()) ? iA : eVar.a(), bVar);
        int iG2 = g(iA, bVar);
        if ((iG & 7) == 0) {
            iG |= iG2 & 7;
        }
        if ((iG & 112) == 0) {
            iG |= iG2 & 112;
        }
        if ((iG & 7) == 0) {
            iG |= 3;
        }
        return (iG & 112) == 0 ? iG | 48 : iG;
    }

    public static int g(int i6, b bVar) {
        if (bVar.f() == 1 && (i6 & 8388608) == 0) {
            i6 = (((i6 & 112) >> 4) << 0) | (((i6 & 7) >> 0) << 4) | 0;
        }
        if (bVar.b() != 1 || (i6 & 8388608) == 0) {
            return i6;
        }
        return ((i6 & 3) == 3 ? 5 : 0) | 0 | ((i6 & 5) == 5 ? 3 : 0);
    }

    private static float h(e eVar, b bVar) {
        return eVar.y() ? eVar.k() : bVar.h();
    }
}
