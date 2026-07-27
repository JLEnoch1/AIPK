package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f1257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1258b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1259c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray f1260d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray f1261e = new SparseArray();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f1263b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f1265d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f1264c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), g.f1448q4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == g.f1454r4) {
                    this.f1262a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1262a);
                } else if (index == g.f1460s4) {
                    this.f1264c = typedArrayObtainStyledAttributes.getResourceId(index, this.f1264c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1264c);
                    context.getResources().getResourceName(this.f1264c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f1265d = dVar;
                        dVar.f(context, this.f1264c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f1263b.add(bVar);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f1266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f1267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f1268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f1269d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f1271f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f1266a = Float.NaN;
            this.f1267b = Float.NaN;
            this.f1268c = Float.NaN;
            this.f1269d = Float.NaN;
            this.f1270e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), g.M4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == g.N4) {
                    this.f1270e = typedArrayObtainStyledAttributes.getResourceId(index, this.f1270e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1270e);
                    context.getResources().getResourceName(this.f1270e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f1271f = dVar;
                        dVar.f(context, this.f1270e);
                    }
                } else if (index == g.O4) {
                    this.f1269d = typedArrayObtainStyledAttributes.getDimension(index, this.f1269d);
                } else if (index == g.P4) {
                    this.f1267b = typedArrayObtainStyledAttributes.getDimension(index, this.f1267b);
                } else if (index == g.Q4) {
                    this.f1268c = typedArrayObtainStyledAttributes.getDimension(index, this.f1268c);
                } else if (index == g.R4) {
                    this.f1266a = typedArrayObtainStyledAttributes.getDimension(index, this.f1266a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i6) {
        this.f1257a = constraintLayout;
        a(context, i6);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(Context context, int i6) {
        byte b6;
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            b6 = name.equals("ConstraintSet") ? (byte) 4 : (byte) -1;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b6 = 2;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b6 = 1;
                                break;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b6 = 0;
                                break;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b6 = 3;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b6 != 0 && b6 != 1) {
                        if (b6 == 2) {
                            aVar = new a(context, xml);
                            this.f1260d.put(aVar.f1262a, aVar);
                        } else if (b6 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (b6 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i6 = 0; i6 < attributeCount; i6++) {
            if ("id".equals(xmlPullParser.getAttributeName(i6))) {
                String attributeValue = xmlPullParser.getAttributeValue(i6);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.m(context, xmlPullParser);
                this.f1261e.put(identifier, dVar);
                return;
            }
        }
    }

    public void c(e eVar) {
    }
}
