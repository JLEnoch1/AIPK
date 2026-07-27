package freemarker.core;

import defpackage.dj4;
import defpackage.fj4;
import defpackage.ou3;
import freemarker.core.f5;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
final class p6 extends f5 {
    final ArrayList<f5> g;

    p6(ArrayList<f5> arrayList) {
        this.g = arrayList;
        arrayList.trimToSize();
    }

    private void d0(int i) {
        ArrayList<f5> arrayList = this.g;
        if (arrayList == null || i >= arrayList.size()) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        SimpleSequence simpleSequence = new SimpleSequence(this.g.size());
        for (f5 f5Var : this.g) {
            freemarker.template.l lVarK = f5Var.K(environment);
            if (environment == null || !environment.z0()) {
                f5Var.G(lVarK, environment);
            }
            simpleSequence.add(lVarK);
        }
        return simpleSequence;
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        ArrayList arrayList = (ArrayList) this.g.clone();
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            listIterator.set(((f5) listIterator.next()).H(str, f5Var, aVar));
        }
        return new p6(arrayList);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        if (this.f != null) {
            return true;
        }
        for (int i = 0; i < this.g.size(); i++) {
            if (!this.g.get(i).Y()) {
                return false;
            }
        }
        return true;
    }

    ou3 e0(Environment environment) throws TemplateException {
        ou3 ou3Var = (ou3) K(environment);
        SimpleSequence simpleSequence = new SimpleSequence(ou3Var.size());
        for (int i = 0; i < this.g.size(); i++) {
            f5 f5Var = this.g.get(i);
            if (f5Var instanceof t7) {
                t7 t7Var = (t7) f5Var;
                String asString = t7Var.getAsString();
                try {
                    simpleSequence.add(environment.l3(asString, null));
                } catch (IOException e) {
                    throw new _MiscTemplateException(t7Var, "Couldn't import library ", new fj4(asString), ": ", new dj4(e));
                }
            } else {
                simpleSequence.add(ou3Var.get(i));
            }
        }
        return simpleSequence;
    }

    List f0(Environment environment) throws TemplateException {
        int size = this.g.size();
        if (size == 0) {
            return Collections.EMPTY_LIST;
        }
        if (size == 1) {
            return Collections.singletonList(this.g.get(0).K(environment));
        }
        ArrayList arrayList = new ArrayList(this.g.size());
        ListIterator<f5> listIterator = this.g.listIterator();
        while (listIterator.hasNext()) {
            arrayList.add(listIterator.next().K(environment));
        }
        return arrayList;
    }

    List g0(Environment environment) throws TemplateException {
        int size = this.g.size();
        if (size == 0) {
            return Collections.EMPTY_LIST;
        }
        if (size == 1) {
            return Collections.singletonList(this.g.get(0).L(environment));
        }
        ArrayList arrayList = new ArrayList(this.g.size());
        ListIterator<f5> listIterator = this.g.listIterator();
        while (listIterator.hasNext()) {
            arrayList.add(listIterator.next().L(environment));
        }
        return arrayList;
    }

    @Override // freemarker.core.z7
    public String n() {
        StringBuilder sb = new StringBuilder("[");
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.g.get(i).n());
            if (i != size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "[...]";
    }

    @Override // freemarker.core.z7
    int s() {
        ArrayList<f5> arrayList = this.g;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        d0(i);
        return h7.f;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        d0(i);
        return this.g.get(i);
    }
}
