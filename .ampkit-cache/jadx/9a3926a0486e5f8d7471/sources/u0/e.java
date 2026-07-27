package u0;

import android.graphics.Color;
import android.graphics.Paint;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f13684c = t0.d.c().a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f13685d = new float[3];

    @Override // u0.c
    public void d() {
        int size = this.f13673b.size();
        float width = this.f13672a.f13680g.getWidth() / 2.0f;
        b bVar = this.f13672a;
        int i6 = bVar.f13674a;
        float f6 = bVar.f13675b;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            float f7 = (i8 / (i6 - 1)) * f6;
            float f8 = this.f13672a.f13676c;
            int iE = e(f7, f8);
            int i9 = 0;
            while (i9 < iE) {
                double d6 = iE;
                int i10 = i6;
                double d7 = ((((double) i9) * 6.283185307179586d) / d6) + ((3.141592653589793d / d6) * ((double) ((i8 + 1) % 2)));
                double d8 = f7;
                float fCos = ((float) (Math.cos(d7) * d8)) + width;
                float fSin = ((float) (d8 * Math.sin(d7))) + width;
                float[] fArr = this.f13685d;
                fArr[0] = (float) ((d7 * 180.0d) / 3.141592653589793d);
                fArr[1] = f7 / f6;
                fArr[2] = this.f13672a.f13679f;
                this.f13684c.setColor(Color.HSVToColor(fArr));
                this.f13684c.setAlpha(f());
                b bVar2 = this.f13672a;
                bVar2.f13680g.drawCircle(fCos, fSin, f8 - bVar2.f13677d, this.f13684c);
                List list = this.f13673b;
                if (i7 >= size) {
                    list.add(new s0.a(fCos, fSin, this.f13685d));
                } else {
                    ((s0.a) list.get(i7)).f(fCos, fSin, this.f13685d);
                }
                i7++;
                i9++;
                i6 = i10;
            }
        }
    }
}
