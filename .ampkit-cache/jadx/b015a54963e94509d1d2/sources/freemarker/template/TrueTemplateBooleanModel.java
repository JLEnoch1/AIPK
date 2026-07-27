package freemarker.template;

/* JADX INFO: loaded from: classes5.dex */
final class TrueTemplateBooleanModel implements SerializableTemplateBooleanModel {
    TrueTemplateBooleanModel() {
    }

    private Object readResolve() {
        return j.l0;
    }

    @Override // freemarker.template.SerializableTemplateBooleanModel, freemarker.template.j
    public boolean getAsBoolean() {
        return true;
    }
}
