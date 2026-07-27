package defpackage;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zq1 {
    public int a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public qq1 c() {
        if (k()) {
            return (qq1) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public br1 e() {
        if (m()) {
            return (br1) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public lr1 f() {
        if (n()) {
            return (lr1) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public long i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean k() {
        return this instanceof qq1;
    }

    public boolean l() {
        return this instanceof ar1;
    }

    public boolean m() {
        return this instanceof br1;
    }

    public boolean n() {
        return this instanceof lr1;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.setLenient(true);
            dq3.b(this, jsonWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
