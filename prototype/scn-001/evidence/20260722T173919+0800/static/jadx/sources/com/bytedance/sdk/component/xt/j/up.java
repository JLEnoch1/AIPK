package com.bytedance.sdk.component.xt.j;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class up extends az {
    List<String> j;
    List<String> xt;

    up(List<String> list, List<String> list2) {
        this.j = list;
        this.xt = list2;
    }

    public static final class j {
        private final List<String> j = new ArrayList();
        private final List<String> xt = new ArrayList();

        public j j(String str, String str2) {
            this.j.add(str);
            this.xt.add(str2);
            return this;
        }

        public up j() {
            return new up(this.j, this.xt);
        }
    }
}
