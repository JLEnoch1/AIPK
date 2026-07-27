package com.bykv.vk.openvk.component.video.j.xt;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class vl {
    private static final Set<String> j = new HashSet();
    private static final Set<String> xt = new HashSet();
    private final int ae;
    private final ArrayList<j> cw;
    private int m;
    private final int r;
    private int up = -1;

    public class j {
        final String j;
        int xt;

        j(String str) {
            this.j = str;
        }

        void j() {
            vl.j.add(this.j);
        }

        public String toString() {
            return this.j;
        }

        void xt() {
            vl.xt.add(this.j);
        }
    }

    vl(List<String> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("urls can't be empty");
        }
        int size = list.size();
        this.r = size;
        this.cw = new ArrayList<>(size);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (String str : list) {
            j jVar = new j(str);
            if (j.contains(str)) {
                arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList2.add(jVar);
            } else if (xt.contains(str)) {
                arrayList = arrayList == null ? new ArrayList() : arrayList;
                arrayList.add(jVar);
            } else {
                this.cw.add(jVar);
            }
        }
        if (arrayList != null) {
            this.cw.addAll(arrayList);
        }
        if (arrayList2 != null) {
            this.cw.addAll(arrayList2);
        }
        Integer num = up.g;
        this.ae = (num == null || num.intValue() <= 0) ? this.r >= 2 ? 1 : 2 : num.intValue();
    }

    boolean j() {
        return this.m < this.ae;
    }

    j xt() {
        if (!j()) {
            throw new NoSuchElementException();
        }
        int i = this.up + 1;
        if (i >= this.r - 1) {
            this.up = -1;
            this.m++;
        } else {
            this.up = i;
        }
        j jVar = this.cw.get(i);
        jVar.xt = (this.m * this.r) + this.up;
        return jVar;
    }

    vl(String str) {
        ArrayList<j> arrayList = new ArrayList<>(1);
        this.cw = arrayList;
        arrayList.add(new j(str));
        this.r = 1;
        this.ae = 1;
    }
}
