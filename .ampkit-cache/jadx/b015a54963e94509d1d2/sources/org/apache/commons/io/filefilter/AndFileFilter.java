package org.apache.commons.io.filefilter;

import com.xiaomi.mipush.sdk.Constants;
import defpackage.tf1;
import defpackage.v;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AndFileFilter extends v implements Serializable {
    private static final long serialVersionUID = 7215974688563965257L;
    private final List<tf1> fileFilters;

    public AndFileFilter() {
        this.fileFilters = new ArrayList();
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        if (this.fileFilters.isEmpty()) {
            return false;
        }
        Iterator<tf1> it = this.fileFilters.iterator();
        while (it.hasNext()) {
            if (!it.next().accept(file)) {
                return false;
            }
        }
        return true;
    }

    public void addFileFilter(tf1 tf1Var) {
        this.fileFilters.add(tf1Var);
    }

    public List<tf1> getFileFilters() {
        return Collections.unmodifiableList(this.fileFilters);
    }

    public boolean removeFileFilter(tf1 tf1Var) {
        return this.fileFilters.remove(tf1Var);
    }

    public void setFileFilters(List<tf1> list) {
        this.fileFilters.clear();
        this.fileFilters.addAll(list);
    }

    @Override // defpackage.v
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        if (this.fileFilters != null) {
            for (int i = 0; i < this.fileFilters.size(); i++) {
                if (i > 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                tf1 tf1Var = this.fileFilters.get(i);
                sb.append(tf1Var == null ? "null" : tf1Var.toString());
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public AndFileFilter(List<tf1> list) {
        if (list == null) {
            this.fileFilters = new ArrayList();
        } else {
            this.fileFilters = new ArrayList(list);
        }
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        if (this.fileFilters.isEmpty()) {
            return false;
        }
        Iterator<tf1> it = this.fileFilters.iterator();
        while (it.hasNext()) {
            if (!it.next().accept(file, str)) {
                return false;
            }
        }
        return true;
    }

    public AndFileFilter(tf1 tf1Var, tf1 tf1Var2) {
        if (tf1Var != null && tf1Var2 != null) {
            this.fileFilters = new ArrayList(2);
            addFileFilter(tf1Var);
            addFileFilter(tf1Var2);
            return;
        }
        throw new IllegalArgumentException("The filters must not be null");
    }
}
