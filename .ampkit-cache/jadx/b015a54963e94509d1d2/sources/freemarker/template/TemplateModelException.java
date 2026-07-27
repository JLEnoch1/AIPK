package freemarker.template;

import freemarker.core.Environment;
import freemarker.core.j8;

/* JADX INFO: loaded from: classes5.dex */
public class TemplateModelException extends TemplateException {
    private final boolean replaceWithCause;

    public TemplateModelException() {
        this((String) null, (Exception) null);
    }

    public boolean getReplaceWithCause() {
        return this.replaceWithCause;
    }

    public TemplateModelException(String str) {
        this(str, (Exception) null);
    }

    public TemplateModelException(Exception exc) {
        this((String) null, exc);
    }

    public TemplateModelException(Throwable th) {
        this((String) null, th);
    }

    public TemplateModelException(String str, Exception exc) {
        this(str, (Throwable) exc);
    }

    public TemplateModelException(String str, Throwable th) {
        this(str, false, th);
    }

    public TemplateModelException(String str, boolean z, Throwable th) {
        super(str, th, (Environment) null);
        this.replaceWithCause = z;
    }

    protected TemplateModelException(Throwable th, Environment environment, String str, boolean z) {
        super(str, th, environment);
        this.replaceWithCause = false;
    }

    protected TemplateModelException(Throwable th, Environment environment, j8 j8Var, boolean z) {
        super(th, environment, null, j8Var);
        this.replaceWithCause = false;
    }
}
