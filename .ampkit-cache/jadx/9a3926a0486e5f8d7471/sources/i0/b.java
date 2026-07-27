package i0;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
abstract class b {

    public interface a {
        void a(Object obj, Rect rect);
    }

    /* JADX INFO: renamed from: i0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0175b {
        Object a(Object obj, int i6);

        int b(Object obj);
    }

    private static class c implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f11048a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f11049b = new Rect();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f11050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a f11051d;

        c(boolean z5, a aVar) {
            this.f11050c = z5;
            this.f11051d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Rect rect = this.f11048a;
            Rect rect2 = this.f11049b;
            this.f11051d.a(obj, rect);
            this.f11051d.a(obj2, rect2);
            int i6 = rect.top;
            int i7 = rect2.top;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
            int i8 = rect.left;
            int i9 = rect2.left;
            if (i8 < i9) {
                return this.f11050c ? 1 : -1;
            }
            if (i8 > i9) {
                return this.f11050c ? -1 : 1;
            }
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.right;
            int i13 = rect2.right;
            if (i12 < i13) {
                return this.f11050c ? 1 : -1;
            }
            if (i12 > i13) {
                return this.f11050c ? -1 : 1;
            }
            return 0;
        }
    }

    private static boolean a(int i6, Rect rect, Rect rect2, Rect rect3) {
        boolean zB = b(i6, rect, rect2);
        if (b(i6, rect, rect3) || !zB) {
            return false;
        }
        return !j(i6, rect, rect3) || i6 == 17 || i6 == 66 || k(i6, rect, rect2) < m(i6, rect, rect3);
    }

    private static boolean b(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(Object obj, InterfaceC0175b interfaceC0175b, a aVar, Object obj2, Rect rect, int i6) {
        int iWidth;
        int iB;
        int iHeight;
        Rect rect2 = new Rect(rect);
        if (i6 != 17) {
            if (i6 == 33) {
                iHeight = rect.height() + 1;
            } else if (i6 == 66) {
                iWidth = -(rect.width() + 1);
            } else {
                if (i6 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                iHeight = -(rect.height() + 1);
            }
            rect2.offset(0, iHeight);
            iB = interfaceC0175b.b(obj);
            Rect rect3 = new Rect();
            Object obj3 = null;
            for (int i7 = 0; i7 < iB; i7++) {
                Object objA = interfaceC0175b.a(obj, i7);
                if (objA != obj2) {
                    aVar.a(objA, rect3);
                    if (h(i6, rect, rect3, rect2)) {
                        rect2.set(rect3);
                        obj3 = objA;
                    }
                }
            }
            return obj3;
        }
        iWidth = rect.width() + 1;
        rect2.offset(iWidth, 0);
        iB = interfaceC0175b.b(obj);
        Rect rect32 = new Rect();
        Object obj32 = null;
        while (i7 < iB) {
        }
        return obj32;
    }

    public static Object d(Object obj, InterfaceC0175b interfaceC0175b, a aVar, Object obj2, int i6, boolean z5, boolean z6) {
        int iB = interfaceC0175b.b(obj);
        ArrayList arrayList = new ArrayList(iB);
        for (int i7 = 0; i7 < iB; i7++) {
            arrayList.add(interfaceC0175b.a(obj, i7));
        }
        Collections.sort(arrayList, new c(z5, aVar));
        if (i6 == 1) {
            return f(obj2, arrayList, z6);
        }
        if (i6 == 2) {
            return e(obj2, arrayList, z6);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    private static Object e(Object obj, ArrayList arrayList, boolean z5) {
        int size = arrayList.size();
        int iLastIndexOf = (obj == null ? -1 : arrayList.lastIndexOf(obj)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z5 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    private static Object f(Object obj, ArrayList arrayList, boolean z5) {
        int size = arrayList.size();
        int iIndexOf = (obj == null ? size : arrayList.indexOf(obj)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z5 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    private static int g(int i6, int i7) {
        return (i6 * 13 * i6) + (i7 * i7);
    }

    private static boolean h(int i6, Rect rect, Rect rect2, Rect rect3) {
        if (!i(rect, rect2, i6)) {
            return false;
        }
        if (i(rect, rect3, i6) && !a(i6, rect, rect2, rect3)) {
            return !a(i6, rect, rect3, rect2) && g(k(i6, rect, rect2), o(i6, rect, rect2)) < g(k(i6, rect, rect3), o(i6, rect, rect3));
        }
        return true;
    }

    private static boolean i(Rect rect, Rect rect2, int i6) {
        if (i6 == 17) {
            int i7 = rect.right;
            int i8 = rect2.right;
            return (i7 > i8 || rect.left >= i8) && rect.left > rect2.left;
        }
        if (i6 == 33) {
            int i9 = rect.bottom;
            int i10 = rect2.bottom;
            return (i9 > i10 || rect.top >= i10) && rect.top > rect2.top;
        }
        if (i6 == 66) {
            int i11 = rect.left;
            int i12 = rect2.left;
            return (i11 < i12 || rect.right <= i12) && rect.right < rect2.right;
        }
        if (i6 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i13 = rect.top;
        int i14 = rect2.top;
        return (i13 < i14 || rect.bottom <= i14) && rect.bottom < rect2.bottom;
    }

    private static boolean j(int i6, Rect rect, Rect rect2) {
        if (i6 == 17) {
            return rect.left >= rect2.right;
        }
        if (i6 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i6 == 66) {
            return rect.right <= rect2.left;
        }
        if (i6 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static int k(int i6, Rect rect, Rect rect2) {
        return Math.max(0, l(i6, rect, rect2));
    }

    private static int l(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 == 17) {
            i7 = rect.left;
            i8 = rect2.right;
        } else if (i6 == 33) {
            i7 = rect.top;
            i8 = rect2.bottom;
        } else if (i6 == 66) {
            i7 = rect2.left;
            i8 = rect.right;
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i7 = rect2.top;
            i8 = rect.bottom;
        }
        return i7 - i8;
    }

    private static int m(int i6, Rect rect, Rect rect2) {
        return Math.max(1, n(i6, rect, rect2));
    }

    private static int n(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 == 17) {
            i7 = rect.left;
            i8 = rect2.left;
        } else if (i6 == 33) {
            i7 = rect.top;
            i8 = rect2.top;
        } else if (i6 == 66) {
            i7 = rect2.right;
            i8 = rect.right;
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i7 = rect2.bottom;
            i8 = rect.bottom;
        }
        return i7 - i8;
    }

    private static int o(int i6, Rect rect, Rect rect2) {
        int iHeight;
        int i7;
        int iHeight2;
        if (i6 == 17) {
            iHeight = rect.top + (rect.height() / 2);
            i7 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
                iHeight = rect.top + (rect.height() / 2);
                i7 = rect2.top;
                iHeight2 = rect2.height();
            }
            iHeight = rect.left + (rect.width() / 2);
            i7 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - (i7 + (iHeight2 / 2)));
    }
}
