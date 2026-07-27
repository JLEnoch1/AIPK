package v;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Shader f14038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f14039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14040c;

    private b(Shader shader, ColorStateList colorStateList, int i6) {
        this.f14038a = shader;
        this.f14039b = colorStateList;
        this.f14040c = i6;
    }

    private static b a(Resources resources, int i6, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i6);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (name.equals("gradient")) {
            return d(d.b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return c(a.b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    static b b(int i6) {
        return new b(null, null, i6);
    }

    static b c(ColorStateList colorStateList) {
        return new b(null, colorStateList, colorStateList.getDefaultColor());
    }

    static b d(Shader shader) {
        return new b(shader, null, 0);
    }

    public static b g(Resources resources, int i6, Resources.Theme theme) {
        try {
            return a(resources, i6, theme);
        } catch (Exception e6) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e6);
            return null;
        }
    }

    public int e() {
        return this.f14040c;
    }

    public Shader f() {
        return this.f14038a;
    }

    public boolean h() {
        return this.f14038a != null;
    }

    public boolean i() {
        ColorStateList colorStateList;
        return this.f14038a == null && (colorStateList = this.f14039b) != null && colorStateList.isStateful();
    }

    public boolean j(int[] iArr) {
        if (i()) {
            ColorStateList colorStateList = this.f14039b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f14040c) {
                this.f14040c = colorForState;
                return true;
            }
        }
        return false;
    }

    public void k(int i6) {
        this.f14040c = i6;
    }

    public boolean l() {
        return h() || this.f14040c != 0;
    }
}
