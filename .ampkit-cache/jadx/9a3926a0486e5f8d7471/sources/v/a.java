package v;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return d(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    public static ColorStateList c(Resources resources, int i6, Resources.Theme theme) {
        try {
            return a(resources, resources.getXml(i6), theme);
        } catch (Exception e6) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e6);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[PHI: r11
      0x004f: PHI (r11v4 int) = (r11v1 int), (r11v2 int) binds: [B:16:0x004d, B:19:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int attributeCount;
        int i6;
        int i7 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrA = new int[20];
        int i8 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i7 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayF = f(resources, theme, attributeSet, s.c.f13320a);
                int color = typedArrayF.getColor(s.c.f13321b, -65281);
                int i9 = s.c.f13322c;
                float f6 = 1.0f;
                if (typedArrayF.hasValue(i9)) {
                    f6 = typedArrayF.getFloat(i9, 1.0f);
                    typedArrayF.recycle();
                    attributeCount = attributeSet.getAttributeCount();
                    int[] iArr2 = new int[attributeCount];
                    int i10 = 0;
                    for (i6 = 0; i6 < attributeCount; i6++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i6);
                        if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != s.a.f13293a) {
                            int i11 = i10 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i6, false)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr2[i10] = attributeNameResource;
                            i10 = i11;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i10);
                    iArrA = e.a(iArrA, i8, e(color, f6));
                    iArr = (int[][]) e.b(iArr, i8, iArrTrimStateSet);
                    i8++;
                } else {
                    i9 = s.c.f13323d;
                    if (typedArrayF.hasValue(i9)) {
                    }
                    typedArrayF.recycle();
                    attributeCount = attributeSet.getAttributeCount();
                    int[] iArr22 = new int[attributeCount];
                    int i102 = 0;
                    while (i6 < attributeCount) {
                    }
                    int[] iArrTrimStateSet2 = StateSet.trimStateSet(iArr22, i102);
                    iArrA = e.a(iArrA, i8, e(color, f6));
                    iArr = (int[][]) e.b(iArr, i8, iArrTrimStateSet2);
                    i8++;
                }
            }
            i7 = 1;
        }
        int[] iArr3 = new int[i8];
        int[][] iArr4 = new int[i8][];
        System.arraycopy(iArrA, 0, iArr3, 0, i8);
        System.arraycopy(iArr, 0, iArr4, 0, i8);
        return new ColorStateList(iArr4, iArr3);
    }

    private static int e(int i6, float f6) {
        return (i6 & 16777215) | (Math.round(Color.alpha(i6) * f6) << 24);
    }

    private static TypedArray f(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
