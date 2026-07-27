package com.bytedance.adsdk.lottie.j.j;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.bytedance.adsdk.lottie.model.xt.g;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(19)
public class vl implements jy, oq {
    private final com.bytedance.adsdk.lottie.model.xt.g m;
    private final String r;
    private final Path j = new Path();
    private final Path xt = new Path();
    private final Path cw = new Path();
    private final List<jy> up = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.j.j.vl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[g.j.values().length];
            j = iArr;
            try {
                iArr[g.j.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[g.j.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[g.j.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[g.j.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                j[g.j.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public vl(com.bytedance.adsdk.lottie.model.xt.g gVar) {
        this.r = gVar.j();
        this.m = gVar;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.oq
    public void j(ListIterator<cw> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            cw cwVarPrevious = listIterator.previous();
            if (cwVarPrevious instanceof jy) {
                this.up.add((jy) cwVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.j.jy
    public Path r() {
        this.cw.reset();
        if (this.m.cw()) {
            return this.cw;
        }
        int i = AnonymousClass1.j[this.m.xt().ordinal()];
        if (i == 1) {
            j();
        } else if (i == 2) {
            j(Path.Op.UNION);
        } else if (i == 3) {
            j(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            j(Path.Op.INTERSECT);
        } else if (i == 5) {
            j(Path.Op.XOR);
        }
        return this.cw;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
        for (int i = 0; i < this.up.size(); i++) {
            this.up.get(i).j(list, list2);
        }
    }

    private void j() {
        for (int i = 0; i < this.up.size(); i++) {
            this.cw.addPath(this.up.get(i).r());
        }
    }

    @TargetApi(19)
    private void j(Path.Op op) {
        this.xt.reset();
        this.j.reset();
        for (int size = this.up.size() - 1; size > 0; size--) {
            jy jyVar = this.up.get(size);
            if (jyVar instanceof r) {
                r rVar = (r) jyVar;
                List<jy> listXt = rVar.xt();
                for (int size2 = listXt.size() - 1; size2 >= 0; size2--) {
                    Path pathR = listXt.get(size2).r();
                    pathR.transform(rVar.cw());
                    this.xt.addPath(pathR);
                }
            } else {
                this.xt.addPath(jyVar.r());
            }
        }
        jy jyVar2 = this.up.get(0);
        if (jyVar2 instanceof r) {
            r rVar2 = (r) jyVar2;
            List<jy> listXt2 = rVar2.xt();
            for (int i = 0; i < listXt2.size(); i++) {
                Path pathR2 = listXt2.get(i).r();
                pathR2.transform(rVar2.cw());
                this.j.addPath(pathR2);
            }
        } else {
            this.j.set(jyVar2.r());
        }
        this.cw.op(this.j, this.xt, op);
    }
}
