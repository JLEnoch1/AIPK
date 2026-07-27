package freemarker.template;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m {

    @Deprecated
    private static h defaultObjectWrapper = b.E;
    private h objectWrapper;

    @Deprecated
    protected m() {
        this(defaultObjectWrapper);
    }

    @Deprecated
    public static h getDefaultObjectWrapper() {
        return defaultObjectWrapper;
    }

    @Deprecated
    public static void setDefaultObjectWrapper(h hVar) {
        defaultObjectWrapper = hVar;
    }

    public h getObjectWrapper() {
        return this.objectWrapper;
    }

    public void setObjectWrapper(h hVar) {
        this.objectWrapper = hVar;
    }

    protected final l wrap(Object obj) throws TemplateModelException {
        return this.objectWrapper.b(obj);
    }

    protected m(h hVar) {
        hVar = hVar == null ? defaultObjectWrapper : hVar;
        this.objectWrapper = hVar;
        if (hVar == null) {
            b bVar = new b();
            defaultObjectWrapper = bVar;
            this.objectWrapper = bVar;
        }
    }
}
