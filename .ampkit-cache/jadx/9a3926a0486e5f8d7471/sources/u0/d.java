package u0;

import android.graphics.Color;
import android.graphics.Paint;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f13681c = t0.d.c().a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f13682d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f13683e = 1.2f;

    @Override // u0.c
    public void d() {
        int size = this.f13673b.size();
        float f6 = 2.0f;
        float width = this.f13672a.f13680g.getWidth() / 2.0f;
        b bVar = this.f13672a;
        int i6 = bVar.f13674a;
        float f7 = bVar.f13677d;
        float f8 = bVar.f13675b;
        float f9 = bVar.f13676c;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            float f10 = i7;
            float f11 = i6;
            float f12 = (f10 / (i6 - 1)) * f8;
            float fMax = Math.max(1.5f + f7, (i7 == 0 ? 0.0f : ((f10 - (f11 / f6)) / f11) * this.f13683e * f9) + f9);
            int iMin = Math.min(e(f12, fMax), i6 * 2);
            int i9 = 0;
            while (i9 < iMin) {
                float f13 = f9;
                int i10 = i7;
                double d6 = iMin;
                int i11 = iMin;
                int i12 = i9;
                double d7 = ((((double) i9) * 6.283185307179586d) / d6) + ((3.141592653589793d / d6) * ((double) ((i10 + 1) % 2)));
                double d8 = f12;
                float fCos = ((float) (Math.cos(d7) * d8)) + width;
                float fSin = ((float) (d8 * Math.sin(d7))) + width;
                float[] fArr = this.f13682d;
                fArr[0] = (float) ((d7 * 180.0d) / 3.141592653589793d);
                fArr[1] = f12 / f8;
                fArr[2] = this.f13672a.f13679f;
                this.f13681c.setColor(Color.HSVToColor(fArr));
                this.f13681c.setAlpha(f());
                this.f13672a.f13680g.drawCircle(fCos, fSin, fMax - f7, this.f13681c);
                List list = this.f13673b;
                if (i8 >= size) {
                    list.add(new s0.a(fCos, fSin, this.f13682d));
                } else {
                    ((s0.a) list.get(i8)).f(fCos, fSin, this.f13682d);
                }
                i8++;
                i9 = i12 + 1;
                i7 = i10;
                f9 = f13;
                iMin = i11;
            }
            i7++;
            f9 = f9;
            f6 = 2.0f;
        }
    }
}
