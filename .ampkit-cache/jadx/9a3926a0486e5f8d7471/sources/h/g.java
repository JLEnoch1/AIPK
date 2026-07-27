package h;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.c2;
import androidx.appcompat.widget.f1;
import e0.n;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import okhttp3.internal.http2.Settings;
import okio.internal._BufferKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class[] f10754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class[] f10755f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f10756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f10757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f10758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f10759d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class[] f10760c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f10761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f10762b;

        public a(Object obj, String str) {
            this.f10761a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f10762b = cls.getMethod(str, f10760c);
            } catch (Exception e6) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e6);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f10762b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f10762b.invoke(this.f10761a, menuItem)).booleanValue();
                }
                this.f10762b.invoke(this.f10761a, menuItem);
                return true;
            } catch (Exception e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    private class b {
        e0.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f10763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10766d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10767e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10768f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f10769g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f10770h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f10771i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f10772j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f10773k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f10774l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f10775m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f10776n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f10777o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f10778p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f10779q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f10780r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f10781s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f10782t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f10783u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f10784v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f10785w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f10786x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f10787y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f10788z;

        public b(Menu menu) {
            this.f10763a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f10758c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e6) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e6);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z5 = false;
            menuItem.setChecked(this.f10781s).setVisible(this.f10782t).setEnabled(this.f10783u).setCheckable(this.f10780r >= 1).setTitleCondensed(this.f10774l).setIcon(this.f10775m);
            int i6 = this.f10784v;
            if (i6 >= 0) {
                menuItem.setShowAsAction(i6);
            }
            if (this.f10788z != null) {
                if (g.this.f10758c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f10788z));
            }
            if (this.f10780r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof i.c) {
                    ((i.c) menuItem).h(true);
                }
            }
            String str = this.f10786x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f10754e, g.this.f10756a));
                z5 = true;
            }
            int i7 = this.f10785w;
            if (i7 > 0) {
                if (z5) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i7);
                }
            }
            e0.b bVar = this.A;
            if (bVar != null) {
                n.a(menuItem, bVar);
            }
            n.c(menuItem, this.B);
            n.g(menuItem, this.C);
            n.b(menuItem, this.f10776n, this.f10777o);
            n.f(menuItem, this.f10778p, this.f10779q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                n.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                n.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f10770h = true;
            i(this.f10763a.add(this.f10764b, this.f10771i, this.f10772j, this.f10773k));
        }

        public SubMenu b() {
            this.f10770h = true;
            SubMenu subMenuAddSubMenu = this.f10763a.addSubMenu(this.f10764b, this.f10771i, this.f10772j, this.f10773k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f10770h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f10758c.obtainStyledAttributes(attributeSet, b.j.f2927r1);
            this.f10764b = typedArrayObtainStyledAttributes.getResourceId(b.j.f2937t1, 0);
            this.f10765c = typedArrayObtainStyledAttributes.getInt(b.j.f2947v1, 0);
            this.f10766d = typedArrayObtainStyledAttributes.getInt(b.j.f2952w1, 0);
            this.f10767e = typedArrayObtainStyledAttributes.getInt(b.j.f2957x1, 0);
            this.f10768f = typedArrayObtainStyledAttributes.getBoolean(b.j.f2942u1, true);
            this.f10769g = typedArrayObtainStyledAttributes.getBoolean(b.j.f2932s1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void g(AttributeSet attributeSet) {
            c2 c2VarU = c2.u(g.this.f10758c, attributeSet, b.j.f2962y1);
            this.f10771i = c2VarU.n(b.j.B1, 0);
            this.f10772j = (c2VarU.k(b.j.E1, this.f10765c) & (-65536)) | (c2VarU.k(b.j.F1, this.f10766d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            this.f10773k = c2VarU.p(b.j.G1);
            this.f10774l = c2VarU.p(b.j.H1);
            this.f10775m = c2VarU.n(b.j.f2967z1, 0);
            this.f10776n = c(c2VarU.o(b.j.I1));
            this.f10777o = c2VarU.k(b.j.P1, _BufferKt.SEGMENTING_THRESHOLD);
            this.f10778p = c(c2VarU.o(b.j.J1));
            this.f10779q = c2VarU.k(b.j.T1, _BufferKt.SEGMENTING_THRESHOLD);
            int i6 = b.j.K1;
            this.f10780r = c2VarU.s(i6) ? c2VarU.a(i6, false) : this.f10767e;
            this.f10781s = c2VarU.a(b.j.C1, false);
            this.f10782t = c2VarU.a(b.j.D1, this.f10768f);
            this.f10783u = c2VarU.a(b.j.A1, this.f10769g);
            this.f10784v = c2VarU.k(b.j.U1, -1);
            this.f10788z = c2VarU.o(b.j.L1);
            this.f10785w = c2VarU.n(b.j.M1, 0);
            this.f10786x = c2VarU.o(b.j.O1);
            String strO = c2VarU.o(b.j.N1);
            this.f10787y = strO;
            boolean z5 = strO != null;
            if (z5 && this.f10785w == 0 && this.f10786x == null) {
                this.A = (e0.b) e(strO, g.f10755f, g.this.f10757b);
            } else {
                if (z5) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = c2VarU.p(b.j.Q1);
            this.C = c2VarU.p(b.j.V1);
            int i7 = b.j.S1;
            if (c2VarU.s(i7)) {
                this.E = f1.d(c2VarU.k(i7, -1), this.E);
            } else {
                this.E = null;
            }
            int i8 = b.j.R1;
            if (c2VarU.s(i8)) {
                this.D = c2VarU.c(i8);
            } else {
                this.D = null;
            }
            c2VarU.w();
            this.f10770h = false;
        }

        public void h() {
            this.f10764b = 0;
            this.f10765c = 0;
            this.f10766d = 0;
            this.f10767e = 0;
            this.f10768f = true;
            this.f10769g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f10754e = clsArr;
        f10755f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f10758c = context;
        Object[] objArr = {context};
        this.f10756a = objArr;
        this.f10757b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z5 = false;
        boolean z6 = false;
        while (!z5) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z6 && name2.equals(str)) {
                        str = null;
                        z6 = false;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            e0.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z5 = true;
                    }
                }
            } else if (!z6) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z6 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f10759d == null) {
            this.f10759d = a(this.f10758c);
        }
        return this.f10759d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i6, Menu menu) {
        if (!(menu instanceof y.a)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f10758c.getResources().getLayout(i6);
                    c(layout, Xml.asAttributeSet(layout), menu);
                } catch (XmlPullParserException e6) {
                    throw new InflateException("Error inflating menu XML", e6);
                }
            } catch (IOException e7) {
                throw new InflateException("Error inflating menu XML", e7);
            }
        } finally {
            if (layout != null) {
                layout.close();
            }
        }
    }
}
