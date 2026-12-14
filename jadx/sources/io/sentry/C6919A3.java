package io.sentry;

import io.sentry.protocol.C7537B;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.A3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6919A3 {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f27488a;

    public C6919A3(C7725w3 c7725w3) {
        this.f27488a = c7725w3;
    }

    /* JADX INFO: renamed from: a */
    public List m30242a(StackTraceElement[] stackTraceElementArr, boolean z10) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z10 || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    C7537B c7537b = new C7537B();
                    c7537b.m32577z(m30243b(className));
                    c7537b.m32568D(className);
                    c7537b.m32576y(stackTraceElement.getMethodName());
                    c7537b.m32575x(stackTraceElement.getFileName());
                    if (stackTraceElement.getLineNumber() >= 0) {
                        c7537b.m32566B(Integer.valueOf(stackTraceElement.getLineNumber()));
                    }
                    c7537b.m32569E(Boolean.valueOf(stackTraceElement.isNativeMethod()));
                    arrayList.add(c7537b);
                    if (arrayList.size() >= 100) {
                        break;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public Boolean m30243b(String str) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        Iterator<String> it = this.f27488a.getInAppIncludes().iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return Boolean.TRUE;
            }
        }
        Iterator<String> it2 = this.f27488a.getInAppExcludes().iterator();
        while (it2.hasNext()) {
            if (str.startsWith(it2.next())) {
                return Boolean.FALSE;
            }
        }
        return null;
    }
}
