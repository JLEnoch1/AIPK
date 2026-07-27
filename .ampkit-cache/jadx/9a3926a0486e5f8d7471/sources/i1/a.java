package i1;

import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11076a;

    /* JADX INFO: renamed from: i1.a$a, reason: collision with other inner class name */
    static final class C0177a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f11078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f11079d;

        public C0177a(int i6, long j6) {
            super(i6);
            this.f11077b = j6;
            this.f11078c = new ArrayList();
            this.f11079d = new ArrayList();
        }

        public void d(C0177a c0177a) {
            this.f11079d.add(c0177a);
        }

        public void e(b bVar) {
            this.f11078c.add(bVar);
        }

        public C0177a f(int i6) {
            int size = this.f11079d.size();
            for (int i7 = 0; i7 < size; i7++) {
                C0177a c0177a = (C0177a) this.f11079d.get(i7);
                if (c0177a.f11076a == i6) {
                    return c0177a;
                }
            }
            return null;
        }

        public b g(int i6) {
            int size = this.f11078c.size();
            for (int i7 = 0; i7 < size; i7++) {
                b bVar = (b) this.f11078c.get(i7);
                if (bVar.f11076a == i6) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // i1.a
        public String toString() {
            String strA = a.a(this.f11076a);
            String string = Arrays.toString(this.f11078c.toArray());
            String string2 = Arrays.toString(this.f11079d.toArray());
            StringBuilder sb = new StringBuilder(String.valueOf(strA).length() + 22 + String.valueOf(string).length() + String.valueOf(string2).length());
            sb.append(strA);
            sb.append(" leaves: ");
            sb.append(string);
            sb.append(" containers: ");
            sb.append(string2);
            return sb.toString();
        }
    }

    static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y f11080b;

        public b(int i6, y yVar) {
            super(i6);
            this.f11080b = yVar;
        }
    }

    public a(int i6) {
        this.f11076a = i6;
    }

    public static String a(int i6) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i6 >> 24) & 255));
        sb.append((char) ((i6 >> 16) & 255));
        sb.append((char) ((i6 >> 8) & 255));
        sb.append((char) (i6 & 255));
        return sb.toString();
    }

    public static int b(int i6) {
        return i6 & 16777215;
    }

    public static int c(int i6) {
        return (i6 >> 24) & 255;
    }

    public String toString() {
        return a(this.f11076a);
    }
}
