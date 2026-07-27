package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LayoutInflater f494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected LayoutInflater f495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j.a f496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected k f499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f500k;

    public a(Context context, int i6, int i7) {
        this.f491b = context;
        this.f494e = LayoutInflater.from(context);
        this.f497h = i6;
        this.f498i = i7;
    }

    protected void a(View view, int i6) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f499j).addView(view, i6);
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z5) {
        j.a aVar = this.f496g;
        if (aVar != null) {
            aVar.b(eVar, z5);
        }
    }

    public abstract void c(g gVar, k.a aVar);

    @Override // androidx.appcompat.view.menu.j
    public void d(Context context, e eVar) {
        this.f492c = context;
        this.f495f = LayoutInflater.from(context);
        this.f493d = eVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.j
    public boolean e(m mVar) {
        j.a aVar = this.f496g;
        e eVar = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            eVar = this.f493d;
        }
        return aVar.c(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z5) {
        ViewGroup viewGroup = (ViewGroup) this.f499j;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f493d;
        int i6 = 0;
        if (eVar != null) {
            eVar.r();
            ArrayList arrayListE = this.f493d.E();
            int size = arrayListE.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                g gVar = (g) arrayListE.get(i8);
                if (q(i7, gVar)) {
                    View childAt = viewGroup.getChildAt(i7);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View viewN = n(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        a(viewN, i7);
                    }
                    i7++;
                }
            }
            i6 = i7;
        }
        while (i6 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i6)) {
                i6++;
            }
        }
    }

    public k.a g(ViewGroup viewGroup) {
        return (k.a) this.f494e.inflate(this.f498i, viewGroup, false);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void k(j.a aVar) {
        this.f496g = aVar;
    }

    protected boolean l(ViewGroup viewGroup, int i6) {
        viewGroup.removeViewAt(i6);
        return true;
    }

    public j.a m() {
        return this.f496g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(g gVar, View view, ViewGroup viewGroup) {
        k.a aVarG = view instanceof k.a ? (k.a) view : g(viewGroup);
        c(gVar, aVarG);
        return (View) aVarG;
    }

    public k o(ViewGroup viewGroup) {
        if (this.f499j == null) {
            k kVar = (k) this.f494e.inflate(this.f497h, viewGroup, false);
            this.f499j = kVar;
            kVar.b(this.f493d);
            f(true);
        }
        return this.f499j;
    }

    public void p(int i6) {
        this.f500k = i6;
    }

    public abstract boolean q(int i6, g gVar);
}
