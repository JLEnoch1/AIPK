package org.apache.commons.cli;

/* JADX INFO: loaded from: classes5.dex */
public class MissingArgumentException extends ParseException {
    private Option option;

    public MissingArgumentException(String str) {
        super(str);
    }

    public Option getOption() {
        return this.option;
    }

    public MissingArgumentException(Option option) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Missing argument for option: ");
        stringBuffer.append(option.getKey());
        this(stringBuffer.toString());
        this.option = option;
    }
}
