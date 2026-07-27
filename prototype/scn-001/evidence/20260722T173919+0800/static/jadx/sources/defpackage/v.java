package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public abstract class v implements tf1 {
    @Override // defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        return accept(file.getParentFile(), file.getName());
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.tf1, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return accept(new File(file, str));
    }
}
