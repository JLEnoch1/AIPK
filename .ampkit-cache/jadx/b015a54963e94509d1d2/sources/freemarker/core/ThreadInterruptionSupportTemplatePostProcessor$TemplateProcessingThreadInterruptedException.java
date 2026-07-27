package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
class ThreadInterruptionSupportTemplatePostProcessor$TemplateProcessingThreadInterruptedException extends FlowControlException {
    ThreadInterruptionSupportTemplatePostProcessor$TemplateProcessingThreadInterruptedException() {
        super("Template processing thread \"interrupted\" flag was set.");
    }
}
