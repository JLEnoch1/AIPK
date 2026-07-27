package defpackage;

import android.os.SystemClock;
import com.google.android.exoplayer2.i2;
import com.google.android.exoplayer2.upstream.c;
import com.google.common.collect.ImmutableList;
import defpackage.h12;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jz3 {
    public static i2 a(h12.a aVar, ez3[] ez3VarArr) {
        List[] listArr = new List[ez3VarArr.length];
        for (int i = 0; i < ez3VarArr.length; i++) {
            ez3 ez3Var = ez3VarArr[i];
            listArr[i] = ez3Var != null ? ImmutableList.of(ez3Var) : ImmutableList.of();
        }
        return b(aVar, listArr);
    }

    public static i2 b(h12.a aVar, List<? extends ez3>[] listArr) {
        boolean z;
        ImmutableList.a aVar2 = new ImmutableList.a();
        for (int i = 0; i < aVar.d(); i++) {
            zy3 zy3VarF = aVar.f(i);
            List<? extends ez3> list = listArr[i];
            for (int i2 = 0; i2 < zy3VarF.f28813a; i2++) {
                xy3 xy3VarB = zy3VarF.b(i2);
                boolean z2 = aVar.a(i, i2, false) != 0;
                int i3 = xy3VarB.f27904a;
                int[] iArr = new int[i3];
                boolean[] zArr = new boolean[i3];
                for (int i4 = 0; i4 < xy3VarB.f27904a; i4++) {
                    iArr[i4] = aVar.g(i, i2, i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            z = false;
                            break;
                        }
                        ez3 ez3Var = list.get(i5);
                        if (ez3Var.d().equals(xy3VarB) && ez3Var.c(i4) != -1) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                    zArr[i4] = z;
                }
                aVar2.a(new i2.a(xy3VarB, z2, iArr, zArr));
            }
        }
        zy3 zy3VarH = aVar.h();
        for (int i6 = 0; i6 < zy3VarH.f28813a; i6++) {
            xy3 xy3VarB2 = zy3VarH.b(i6);
            int[] iArr2 = new int[xy3VarB2.f27904a];
            Arrays.fill(iArr2, 0);
            aVar2.a(new i2.a(xy3VarB2, false, iArr2, new boolean[xy3VarB2.f27904a]));
        }
        return new i2(aVar2.l());
    }

    public static c.a c(bs0 bs0Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = bs0Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (bs0Var.i(i2, jElapsedRealtime)) {
                i++;
            }
        }
        return new c.a(1, 0, length, i);
    }
}
