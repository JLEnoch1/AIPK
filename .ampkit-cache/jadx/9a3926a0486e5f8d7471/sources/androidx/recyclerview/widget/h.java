package androidx.recyclerview.widget;

import androidx.recyclerview.widget.a;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f2502a;

    interface a {
        void a(a.b bVar);

        a.b b(int i6, int i7, int i8, Object obj);
    }

    h(a aVar) {
        this.f2502a = aVar;
    }

    private int a(List list) {
        boolean z5 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((a.b) list.get(size)).f2379a != 8) {
                z5 = true;
            } else if (z5) {
                return size;
            }
        }
        return -1;
    }

    private void c(List list, int i6, a.b bVar, int i7, a.b bVar2) {
        int i8 = bVar.f2382d;
        int i9 = bVar2.f2380b;
        int i10 = i8 < i9 ? -1 : 0;
        int i11 = bVar.f2380b;
        if (i11 < i9) {
            i10++;
        }
        if (i9 <= i11) {
            bVar.f2380b = i11 + bVar2.f2382d;
        }
        int i12 = bVar2.f2380b;
        if (i12 <= i8) {
            bVar.f2382d = i8 + bVar2.f2382d;
        }
        bVar2.f2380b = i12 + i10;
        list.set(i6, bVar2);
        list.set(i7, bVar);
    }

    private void d(List list, int i6, int i7) {
        a.b bVar = (a.b) list.get(i6);
        a.b bVar2 = (a.b) list.get(i7);
        int i8 = bVar2.f2379a;
        if (i8 == 1) {
            c(list, i6, bVar, i7, bVar2);
        } else if (i8 == 2) {
            e(list, i6, bVar, i7, bVar2);
        } else {
            if (i8 != 4) {
                return;
            }
            f(list, i6, bVar, i7, bVar2);
        }
    }

    void b(List list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c9 A[PHI: r0
      0x00c9: PHI (r0v12 int) = (r0v6 int), (r0v16 int) binds: [B:59:0x00c7, B:46:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void e(List list, int i6, a.b bVar, int i7, a.b bVar2) {
        boolean z5;
        int i8;
        int i9 = bVar.f2380b;
        int i10 = bVar.f2382d;
        boolean z6 = false;
        int i11 = bVar2.f2380b;
        if (i9 < i10) {
            if (i11 == i9 && bVar2.f2382d == i10 - i9) {
                z5 = false;
                z6 = true;
            } else {
                z5 = false;
            }
        } else if (i11 == i10 + 1 && bVar2.f2382d == i9 - i10) {
            z5 = true;
            z6 = true;
        } else {
            z5 = true;
        }
        int i12 = bVar2.f2380b;
        if (i10 < i12) {
            bVar2.f2380b = i12 - 1;
        } else {
            int i13 = bVar2.f2382d;
            if (i10 < i12 + i13) {
                bVar2.f2382d = i13 - 1;
                bVar.f2379a = 2;
                bVar.f2382d = 1;
                if (bVar2.f2382d == 0) {
                    list.remove(i7);
                    this.f2502a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i14 = bVar.f2380b;
        int i15 = bVar2.f2380b;
        a.b bVarB = null;
        if (i14 <= i15) {
            bVar2.f2380b = i15 + 1;
        } else {
            int i16 = bVar2.f2382d;
            if (i14 < i15 + i16) {
                bVarB = this.f2502a.b(2, i14 + 1, (i15 + i16) - i14, null);
                bVar2.f2382d = bVar.f2380b - bVar2.f2380b;
            }
        }
        if (z6) {
            list.set(i6, bVar2);
            list.remove(i7);
            this.f2502a.a(bVar);
            return;
        }
        if (z5) {
            if (bVarB != null) {
                int i17 = bVar.f2380b;
                if (i17 > bVarB.f2380b) {
                    bVar.f2380b = i17 - bVarB.f2382d;
                }
                int i18 = bVar.f2382d;
                if (i18 > bVarB.f2380b) {
                    bVar.f2382d = i18 - bVarB.f2382d;
                }
            }
            int i19 = bVar.f2380b;
            if (i19 > bVar2.f2380b) {
                bVar.f2380b = i19 - bVar2.f2382d;
            }
            i8 = bVar.f2382d;
            if (i8 > bVar2.f2380b) {
                bVar.f2382d = i8 - bVar2.f2382d;
            }
        } else {
            if (bVarB != null) {
                int i20 = bVar.f2380b;
                if (i20 >= bVarB.f2380b) {
                    bVar.f2380b = i20 - bVarB.f2382d;
                }
                int i21 = bVar.f2382d;
                if (i21 >= bVarB.f2380b) {
                    bVar.f2382d = i21 - bVarB.f2382d;
                }
            }
            int i22 = bVar.f2380b;
            if (i22 >= bVar2.f2380b) {
                bVar.f2380b = i22 - bVar2.f2382d;
            }
            i8 = bVar.f2382d;
            if (i8 >= bVar2.f2380b) {
            }
        }
        list.set(i6, bVar2);
        if (bVar.f2380b != bVar.f2382d) {
            list.set(i7, bVar);
        } else {
            list.remove(i7);
        }
        if (bVarB != null) {
            list.add(i6, bVarB);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(List list, int i6, a.b bVar, int i7, a.b bVar2) {
        a.b bVarB;
        int i8;
        int i9;
        int i10 = bVar.f2382d;
        int i11 = bVar2.f2380b;
        a.b bVarB2 = null;
        if (i10 >= i11) {
            int i12 = bVar2.f2382d;
            if (i10 < i11 + i12) {
                bVar2.f2382d = i12 - 1;
                bVarB = this.f2502a.b(4, bVar.f2380b, 1, bVar2.f2381c);
            }
            i8 = bVar.f2380b;
            i9 = bVar2.f2380b;
            if (i8 > i9) {
                bVar2.f2380b = i9 + 1;
            } else {
                int i13 = bVar2.f2382d;
                if (i8 < i9 + i13) {
                    int i14 = (i9 + i13) - i8;
                    bVarB2 = this.f2502a.b(4, i8 + 1, i14, bVar2.f2381c);
                    bVar2.f2382d -= i14;
                }
            }
            list.set(i7, bVar);
            if (bVar2.f2382d <= 0) {
                list.set(i6, bVar2);
            } else {
                list.remove(i6);
                this.f2502a.a(bVar2);
            }
            if (bVarB != null) {
                list.add(i6, bVarB);
            }
            if (bVarB2 == null) {
                list.add(i6, bVarB2);
                return;
            }
            return;
        }
        bVar2.f2380b = i11 - 1;
        bVarB = null;
        i8 = bVar.f2380b;
        i9 = bVar2.f2380b;
        if (i8 > i9) {
        }
        list.set(i7, bVar);
        if (bVar2.f2382d <= 0) {
        }
        if (bVarB != null) {
        }
        if (bVarB2 == null) {
        }
    }
}
