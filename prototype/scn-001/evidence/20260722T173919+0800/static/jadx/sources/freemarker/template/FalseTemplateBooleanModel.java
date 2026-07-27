package freemarker.template;

/* JADX INFO: loaded from: classes5.dex */
final class FalseTemplateBooleanModel implements SerializableTemplateBooleanModel {
    FalseTemplateBooleanModel() {
    }

    private Object readResolve() {
        return j.j0;
    }

    @Override // freemarker.template.SerializableTemplateBooleanModel, freemarker.template.j
    public boolean getAsBoolean() {
        return false;
    }
}
