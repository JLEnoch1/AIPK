package h3;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10856b;

    public b(float f6, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f10855a;
            f6 += ((b) cVar).f10856b;
        }
        this.f10855a = cVar;
        this.f10856b = f6;
    }

    @Override // h3.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f10855a.a(rectF) + this.f10856b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10855a.equals(bVar.f10855a) && this.f10856b == bVar.f10856b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10855a, Float.valueOf(this.f10856b)});
    }
}
