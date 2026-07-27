package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
class BreakOrContinueException extends FlowControlException {
    static final BreakOrContinueException BREAK_INSTANCE = new BreakOrContinueException();
    static final BreakOrContinueException CONTINUE_INSTANCE = new BreakOrContinueException();

    private BreakOrContinueException() {
    }
}
