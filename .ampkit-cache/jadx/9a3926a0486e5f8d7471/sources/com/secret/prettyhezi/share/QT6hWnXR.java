package com.secret.prettyhezi.share;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.A4OkeE;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.View.t;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class QT6hWnXR extends A4OkeE {

    public class a extends t {
        public a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF, i.class);
            this.E = true;
            this.f8150w = false;
            g("user/invite/show/json?page=999");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.secret.prettyhezi.View.t
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public j l(Yclh4J3zF yclh4J3zF, i iVar, int i6) {
            return new j(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.View.t
        protected int a() {
            return 1;
        }
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public RelativeLayout T0() {
        return N(this.f6105r, t0(R.string.InviteRecord));
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public View V0() {
        return new a(this);
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public void W0(int i6) {
        if (this.f6106s.getChildCount() > 0) {
            View childAt = this.f6106s.getChildAt(0);
            if (childAt instanceof t) {
                ((t) childAt).D(i6);
            }
        }
    }

    @Override // com.secret.prettyhezi.A4OkeE, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
