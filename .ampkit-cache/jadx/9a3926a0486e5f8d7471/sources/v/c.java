package v;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    public interface a {
    }

    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0218c[] f14041a;

        public b(C0218c[] c0218cArr) {
            this.f14041a = c0218cArr;
        }

        public C0218c[] a() {
            return this.f14041a;
        }
    }

    /* JADX INFO: renamed from: v.c$c, reason: collision with other inner class name */
    public static final class C0218c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f14045d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f14046e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f14047f;

        public C0218c(String str, int i6, boolean z5, String str2, int i7, int i8) {
            this.f14042a = str;
            this.f14043b = i6;
            this.f14044c = z5;
            this.f14045d = str2;
            this.f14046e = i7;
            this.f14047f = i8;
        }

        public String a() {
            return this.f14042a;
        }

        public int b() {
            return this.f14047f;
        }

        public int c() {
            return this.f14046e;
        }

        public String d() {
            return this.f14045d;
        }

        public int e() {
            return this.f14043b;
        }

        public boolean f() {
            return this.f14044c;
        }
    }

    public static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b0.d f14048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f14050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f14051d;

        public d(b0.d dVar, int i6, int i7, String str) {
            this.f14048a = dVar;
            this.f14050c = i6;
            this.f14049b = i7;
            this.f14051d = str;
        }

        public int a() {
            return this.f14050c;
        }

        public b0.d b() {
            return this.f14048a;
        }

        public String c() {
            return this.f14051d;
        }

        public int d() {
            return this.f14049b;
        }
    }

    private static int a(TypedArray typedArray, int i6) {
        return typedArray.getType(i6);
    }

    public static a b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i6) {
        if (i6 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i7 = 0; i7 < typedArrayObtainTypedArray.length(); i7++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i7, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i6)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static a d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static a e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), s.c.f13324e);
        String string = typedArrayObtainAttributes.getString(s.c.f13325f);
        String string2 = typedArrayObtainAttributes.getString(s.c.f13329j);
        String string3 = typedArrayObtainAttributes.getString(s.c.f13330k);
        int resourceId = typedArrayObtainAttributes.getResourceId(s.c.f13326g, 0);
        int integer = typedArrayObtainAttributes.getInteger(s.c.f13327h, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(s.c.f13328i, 500);
        String string4 = typedArrayObtainAttributes.getString(s.c.f13331l);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new d(new b0.d(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new b((C0218c[]) arrayList.toArray(new C0218c[arrayList.size()]));
    }

    private static C0218c f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), s.c.f13332m);
        int i6 = s.c.f13341v;
        if (!typedArrayObtainAttributes.hasValue(i6)) {
            i6 = s.c.f13334o;
        }
        int i7 = typedArrayObtainAttributes.getInt(i6, 400);
        int i8 = s.c.f13339t;
        if (!typedArrayObtainAttributes.hasValue(i8)) {
            i8 = s.c.f13335p;
        }
        boolean z5 = 1 == typedArrayObtainAttributes.getInt(i8, 0);
        int i9 = s.c.f13342w;
        if (!typedArrayObtainAttributes.hasValue(i9)) {
            i9 = s.c.f13336q;
        }
        int i10 = s.c.f13340u;
        if (!typedArrayObtainAttributes.hasValue(i10)) {
            i10 = s.c.f13337r;
        }
        String string = typedArrayObtainAttributes.getString(i10);
        int i11 = typedArrayObtainAttributes.getInt(i9, 0);
        int i12 = s.c.f13338s;
        if (!typedArrayObtainAttributes.hasValue(i12)) {
            i12 = s.c.f13333n;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i12, 0);
        String string2 = typedArrayObtainAttributes.getString(i12);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new C0218c(string2, i7, z5, string, i11, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i6++;
            } else if (next == 3) {
                i6--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
