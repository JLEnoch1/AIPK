package freemarker.ext.beans;

/* JADX INFO: loaded from: classes5.dex */
public class i extends d implements freemarker.template.j {
    private final boolean g;

    public i(Boolean bool, f fVar) {
        super(bool, fVar, false);
        this.g = bool.booleanValue();
    }

    @Override // freemarker.template.j
    public boolean getAsBoolean() {
        return this.g;
    }
}
