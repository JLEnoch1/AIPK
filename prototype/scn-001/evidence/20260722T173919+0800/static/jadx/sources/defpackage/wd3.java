package defpackage;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.common.base.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class wd3 {
    private static final h d = h.d(':');
    private static final h e = h.d('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f27386a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27387b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27388c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f27390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27391c;

        public a(int i, long j, int i2) {
            this.f27389a = i;
            this.f27390b = j;
            this.f27391c = i2;
        }
    }

    private void a(os0 os0Var, my2 my2Var) throws IOException {
        cq2 cq2Var = new cq2(8);
        os0Var.readFully(cq2Var.e(), 0, 8);
        this.f27388c = cq2Var.s() + 8;
        if (cq2Var.o() != 1397048916) {
            my2Var.f24436a = 0L;
        } else {
            my2Var.f24436a = os0Var.getPosition() - ((long) (this.f27388c - 12));
            this.f27387b = 2;
        }
    }

    private static int b(String str) throws ParserException {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.createForMalformedContainer("Invalid SEF name", null);
        }
    }

    private void d(os0 os0Var, my2 my2Var) throws IOException {
        long length = os0Var.getLength();
        int i = (this.f27388c - 12) - 8;
        cq2 cq2Var = new cq2(i);
        os0Var.readFully(cq2Var.e(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            cq2Var.T(2);
            short sU = cq2Var.u();
            if (sU == 2192 || sU == 2816 || sU == 2817 || sU == 2819 || sU == 2820) {
                this.f27386a.add(new a(sU, (length - ((long) this.f27388c)) - ((long) cq2Var.s()), cq2Var.s()));
            } else {
                cq2Var.T(8);
            }
        }
        if (this.f27386a.isEmpty()) {
            my2Var.f24436a = 0L;
        } else {
            this.f27387b = 3;
            my2Var.f24436a = this.f27386a.get(0).f27390b;
        }
    }

    private void e(os0 os0Var, List<Metadata.Entry> list) throws IOException {
        long position = os0Var.getPosition();
        int length = (int) ((os0Var.getLength() - os0Var.getPosition()) - ((long) this.f27388c));
        cq2 cq2Var = new cq2(length);
        os0Var.readFully(cq2Var.e(), 0, length);
        for (int i = 0; i < this.f27386a.size(); i++) {
            a aVar = this.f27386a.get(i);
            cq2Var.S((int) (aVar.f27390b - position));
            cq2Var.T(4);
            int iS = cq2Var.s();
            int iB = b(cq2Var.C(iS));
            int i2 = aVar.f27391c - (iS + 8);
            if (iB == 2192) {
                list.add(f(cq2Var, i2));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static SlowMotionData f(cq2 cq2Var, int i) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> listF = e.f(cq2Var.C(i));
        for (int i2 = 0; i2 < listF.size(); i2++) {
            List<String> listF2 = d.f(listF.get(i2));
            if (listF2.size() != 3) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong(listF2.get(0)), Long.parseLong(listF2.get(1)), 1 << (Integer.parseInt(listF2.get(2)) - 1)));
            } catch (NumberFormatException e2) {
                throw ParserException.createForMalformedContainer(null, e2);
            }
        }
        return new SlowMotionData(arrayList);
    }

    public int c(os0 os0Var, my2 my2Var, List<Metadata.Entry> list) throws IOException {
        int i = this.f27387b;
        long j = 0;
        if (i == 0) {
            long length = os0Var.getLength();
            if (length != -1 && length >= 8) {
                j = length - 8;
            }
            my2Var.f24436a = j;
            this.f27387b = 1;
        } else if (i == 1) {
            a(os0Var, my2Var);
        } else if (i == 2) {
            d(os0Var, my2Var);
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            e(os0Var, list);
            my2Var.f24436a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f27386a.clear();
        this.f27387b = 0;
    }
}
