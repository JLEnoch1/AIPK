package com.secret.prettyhezi.Upload;

import android.view.View;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class a extends com.secret.prettyhezi.View.j {
    boolean S;
    com.secret.prettyhezi.Server.h T;

    /* JADX INFO: renamed from: com.secret.prettyhezi.Upload.a$a, reason: collision with other inner class name */
    class C0112a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.View.h f7575d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7576e;

        C0112a(com.secret.prettyhezi.View.h hVar, Yclh4J3zF yclh4J3zF) {
            this.f7575d = hVar;
            this.f7576e = yclh4J3zF;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // g4.e
        protected void a(View view) {
            a aVar = a.this;
            com.secret.prettyhezi.Server.h hVar = this.f7575d.f8066m;
            aVar.T = hVar;
            int i6 = aVar.Q;
            this.f7576e.Q0((i6 == 1 || i6 == 6) ? YcSWX.class : i6 == 7 ? null : TKZPIOvQ.class, hVar.id, i6, aVar.S ? 1 : 0);
        }
    }

    public a(Yclh4J3zF yclh4J3zF, int i6, boolean z5) {
        super(yclh4J3zF, i6);
        this.T = null;
        this.f8150w = false;
        this.S = z5;
        StringBuilder sb = new StringBuilder();
        sb.append(z5 ? "appeal" : "report");
        sb.append("/new/json?t=");
        sb.append(i6);
        sb.append("&page=999");
        g(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.j, com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: U */
    public com.secret.prettyhezi.View.h l(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.Server.h hVar, int i6) {
        com.secret.prettyhezi.View.h hVarL = super.l(yclh4J3zF, hVar, i6);
        hVarL.getTopRelativeLayout().setOnClickListener(new C0112a(hVarL, yclh4J3zF));
        return hVarL;
    }

    public void V() {
        com.secret.prettyhezi.Server.h hVar = this.T;
        if (hVar != null) {
            z(hVar, (com.secret.prettyhezi.View.h) hVar.view);
            this.T = null;
            if (this.f8133f.isEmpty()) {
                o(1);
            }
        }
    }

    @Override // com.secret.prettyhezi.View.j, com.secret.prettyhezi.View.t
    protected void setupItem(com.secret.prettyhezi.Server.n nVar) {
        super.setupItem(nVar);
        ((com.secret.prettyhezi.Server.h) nVar).cl = null;
    }
}
