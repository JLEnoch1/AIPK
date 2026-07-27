package org.apache.commons.cli;

import anetwork.channel.util.RequestConstant;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.rz;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.ListIterator;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements rz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected CommandLine f24963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Options f24964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f24965c;

    @Override // defpackage.rz
    public CommandLine a(Options options, String[] strArr, boolean z) throws ParseException {
        return f(options, strArr, null, z);
    }

    protected void b() throws MissingOptionException {
        if (!e().isEmpty()) {
            throw new MissingOptionException(e());
        }
    }

    protected abstract String[] c(Options options, String[] strArr, boolean z);

    protected Options d() {
        return this.f24964b;
    }

    protected List e() {
        return this.f24965c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.apache.commons.cli.CommandLine f(org.apache.commons.cli.Options r6, java.lang.String[] r7, java.util.Properties r8, boolean r9) throws org.apache.commons.cli.ParseException {
        /*
            r5 = this;
            java.util.List r0 = r6.helpOptions()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.next()
            org.apache.commons.cli.Option r1 = (org.apache.commons.cli.Option) r1
            r1.clearValues()
            goto L8
        L18:
            r5.j(r6)
            org.apache.commons.cli.CommandLine r6 = new org.apache.commons.cli.CommandLine
            r6.<init>()
            r5.f24963a = r6
            r6 = 0
            if (r7 != 0) goto L27
            java.lang.String[] r7 = new java.lang.String[r6]
        L27:
            org.apache.commons.cli.Options r0 = r5.d()
            java.lang.String[] r7 = r5.c(r0, r7, r9)
            java.util.List r7 = java.util.Arrays.asList(r7)
            java.util.ListIterator r7 = r7.listIterator()
        L37:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "--"
            boolean r2 = r1.equals(r0)
            r3 = 1
            if (r2 == 0) goto L4e
        L4c:
            r6 = 1
            goto L83
        L4e:
            java.lang.String r2 = "-"
            boolean r4 = r2.equals(r0)
            if (r4 == 0) goto L5f
            if (r9 == 0) goto L59
            goto L4c
        L59:
            org.apache.commons.cli.CommandLine r2 = r5.f24963a
            r2.addArg(r0)
            goto L83
        L5f:
            boolean r2 = r0.startsWith(r2)
            if (r2 == 0) goto L7b
            if (r9 == 0) goto L77
            org.apache.commons.cli.Options r2 = r5.d()
            boolean r2 = r2.hasOption(r0)
            if (r2 != 0) goto L77
            org.apache.commons.cli.CommandLine r6 = r5.f24963a
            r6.addArg(r0)
            goto L4c
        L77:
            r5.h(r0, r7)
            goto L83
        L7b:
            org.apache.commons.cli.CommandLine r2 = r5.f24963a
            r2.addArg(r0)
            if (r9 == 0) goto L83
            goto L4c
        L83:
            if (r6 == 0) goto L37
        L85:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = r1.equals(r0)
            if (r2 != 0) goto L85
            org.apache.commons.cli.CommandLine r2 = r5.f24963a
            r2.addArg(r0)
            goto L85
        L9d:
            r5.i(r8)
            r5.b()
            org.apache.commons.cli.CommandLine r6 = r5.f24963a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.cli.e.f(org.apache.commons.cli.Options, java.lang.String[], java.util.Properties, boolean):org.apache.commons.cli.CommandLine");
    }

    public void g(Option option, ListIterator listIterator) throws ParseException {
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            String str = (String) listIterator.next();
            if (d().hasOption(str) && str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                listIterator.previous();
                break;
            } else {
                try {
                    option.addValueForProcessing(f.a(str));
                } catch (RuntimeException unused) {
                    listIterator.previous();
                }
            }
        }
        if (option.getValues() == null && !option.hasOptionalArg()) {
            throw new MissingArgumentException(option);
        }
    }

    protected void h(String str, ListIterator listIterator) throws ParseException {
        if (!d().hasOption(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unrecognized option: ");
            stringBuffer.append(str);
            throw new UnrecognizedOptionException(stringBuffer.toString(), str);
        }
        Option option = (Option) d().getOption(str).clone();
        if (option.isRequired()) {
            e().remove(option.getKey());
        }
        if (d().getOptionGroup(option) != null) {
            OptionGroup optionGroup = d().getOptionGroup(option);
            if (optionGroup.isRequired()) {
                e().remove(optionGroup);
            }
            optionGroup.setSelected(option);
        }
        if (option.hasArg()) {
            g(option, listIterator);
        }
        this.f24963a.addOption(option);
    }

    protected void i(Properties properties) {
        if (properties == null) {
            return;
        }
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String string = enumerationPropertyNames.nextElement().toString();
            if (!this.f24963a.hasOption(string)) {
                Option option = d().getOption(string);
                String property = properties.getProperty(string);
                if (option.hasArg()) {
                    if (option.getValues() == null || option.getValues().length == 0) {
                        try {
                            option.addValueForProcessing(property);
                        } catch (RuntimeException unused) {
                        }
                    }
                } else if (!"yes".equalsIgnoreCase(property) && !RequestConstant.TRUE.equalsIgnoreCase(property) && !"1".equalsIgnoreCase(property)) {
                    return;
                }
                this.f24963a.addOption(option);
            }
        }
    }

    protected void j(Options options) {
        this.f24964b = options;
        this.f24965c = new ArrayList(options.getRequiredOptions());
    }
}
