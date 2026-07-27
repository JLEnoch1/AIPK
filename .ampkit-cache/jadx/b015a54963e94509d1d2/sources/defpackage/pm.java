package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class pm {
    static om a(List<ds0> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).d() == null) {
            size--;
        }
        om omVar = new om(size * 12);
        int i = 0;
        int iB = list.get(0).d().b();
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & iB) != 0) {
                omVar.l(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            ds0 ds0Var = list.get(i3);
            int iB2 = ds0Var.c().b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & iB2) != 0) {
                    omVar.l(i);
                }
                i++;
            }
            if (ds0Var.d() != null) {
                int iB3 = ds0Var.d().b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & iB3) != 0) {
                        omVar.l(i);
                    }
                    i++;
                }
            }
        }
        return omVar;
    }
}
