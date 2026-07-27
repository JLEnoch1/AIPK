package v;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f14052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float[] f14053b;

        a(int i6, int i7) {
            this.f14052a = new int[]{i6, i7};
            this.f14053b = new float[]{0.0f, 1.0f};
        }

        a(int i6, int i7, int i8) {
            this.f14052a = new int[]{i6, i7, i8};
            this.f14053b = new float[]{0.0f, 0.5f, 1.0f};
        }

        a(List list, List list2) {
            int size = list.size();
            this.f14052a = new int[size];
            this.f14053b = new float[size];
            for (int i6 = 0; i6 < size; i6++) {
                this.f14052a[i6] = ((Integer) list.get(i6)).intValue();
                this.f14053b[i6] = ((Float) list2.get(i6)).floatValue();
            }
        }
    }

    private static a a(a aVar, int i6, int i7, boolean z5, int i8) {
        return aVar != null ? aVar : z5 ? new a(i6, i8, i7) : new a(i6, i7);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayK = h.k(resources, theme, attributeSet, s.c.f13343x);
        float f6 = h.f(typedArrayK, xmlPullParser, "startX", s.c.G, 0.0f);
        float f7 = h.f(typedArrayK, xmlPullParser, "startY", s.c.H, 0.0f);
        float f8 = h.f(typedArrayK, xmlPullParser, "endX", s.c.I, 0.0f);
        float f9 = h.f(typedArrayK, xmlPullParser, "endY", s.c.J, 0.0f);
        float f10 = h.f(typedArrayK, xmlPullParser, "centerX", s.c.B, 0.0f);
        float f11 = h.f(typedArrayK, xmlPullParser, "centerY", s.c.C, 0.0f);
        int iG = h.g(typedArrayK, xmlPullParser, "type", s.c.A, 0);
        int iB = h.b(typedArrayK, xmlPullParser, "startColor", s.c.f13344y, 0);
        boolean zJ = h.j(xmlPullParser, "centerColor");
        int iB2 = h.b(typedArrayK, xmlPullParser, "centerColor", s.c.F, 0);
        int iB3 = h.b(typedArrayK, xmlPullParser, "endColor", s.c.f13345z, 0);
        int iG2 = h.g(typedArrayK, xmlPullParser, "tileMode", s.c.E, 0);
        float f12 = h.f(typedArrayK, xmlPullParser, "gradientRadius", s.c.D, 0.0f);
        typedArrayK.recycle();
        a aVarA = a(c(resources, xmlPullParser, attributeSet, theme), iB, iB3, zJ, iB2);
        if (iG != 1) {
            return iG != 2 ? new LinearGradient(f6, f7, f8, f9, aVarA.f14052a, aVarA.f14053b, d(iG2)) : new SweepGradient(f10, f11, aVarA.f14052a, aVarA.f14053b);
        }
        if (f12 > 0.0f) {
            return new RadialGradient(f10, f11, f12, aVarA.f14052a, aVarA.f14053b, d(iG2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
    
        if (r4.size() <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        return new v.d.a(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayK = h.k(resources, theme, attributeSet, s.c.K);
                int i6 = s.c.L;
                boolean zHasValue = typedArrayK.hasValue(i6);
                int i7 = s.c.M;
                boolean zHasValue2 = typedArrayK.hasValue(i7);
                if (!zHasValue || !zHasValue2) {
                    break;
                }
                int color = typedArrayK.getColor(i6, 0);
                float f6 = typedArrayK.getFloat(i7, 0.0f);
                typedArrayK.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f6));
            }
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    }

    private static Shader.TileMode d(int i6) {
        return i6 != 1 ? i6 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
