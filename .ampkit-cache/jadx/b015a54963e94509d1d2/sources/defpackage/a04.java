package defpackage;

import freemarker.template.TemplateModelException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface a04 {
    int a() throws TemplateModelException, IOException;

    void onError(Throwable th) throws Throwable;

    int onStart() throws TemplateModelException, IOException;
}
