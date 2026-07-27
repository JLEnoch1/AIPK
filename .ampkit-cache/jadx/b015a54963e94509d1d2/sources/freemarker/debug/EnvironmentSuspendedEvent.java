package freemarker.debug;

import defpackage.o90;
import java.util.EventObject;

/* JADX INFO: loaded from: classes5.dex */
public class EnvironmentSuspendedEvent extends EventObject {
    private static final long serialVersionUID = 1;
    private final o90 env;
    private final int line;
    private final String name;

    public EnvironmentSuspendedEvent(Object obj, String str, int i, o90 o90Var) {
        super(obj);
        this.name = str;
        this.line = i;
        this.env = o90Var;
    }

    public o90 getEnvironment() {
        return this.env;
    }

    public int getLine() {
        return this.line;
    }

    public String getName() {
        return this.name;
    }
}
