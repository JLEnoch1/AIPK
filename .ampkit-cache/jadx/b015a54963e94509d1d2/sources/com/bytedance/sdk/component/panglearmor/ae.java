package com.bytedance.sdk.component.panglearmor;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private String cw;
    private Context j;
    private boolean r;
    private tl up;
    private String xt;

    public static class j {
        private final String cw;
        private final Context j;
        private boolean r = false;
        private tl up = null;
        private final String xt;

        public j(Context context, String str, String str2) {
            this.j = context;
            this.cw = str2;
            this.xt = str;
        }

        public void j(tl tlVar) {
            this.up = tlVar;
        }

        public j j(boolean z) {
            this.r = z;
            return this;
        }

        public ae j() {
            ae aeVar = new ae();
            aeVar.j = this.j;
            aeVar.xt = this.xt;
            aeVar.cw = this.cw;
            aeVar.up = this.up;
            aeVar.r = this.r;
            return aeVar;
        }
    }

    public boolean cw() {
        return this.r;
    }

    public tl r() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public Context j() {
        return this.j;
    }
}
