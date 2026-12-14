package io.sentry;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: io.sentry.b4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7351b4 implements ILogger {
    /* JADX INFO: renamed from: e */
    private String m31899e(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo30528a(EnumC7422f3 enumC7422f3, Throwable th, String str, Object... objArr) {
        if (th == null) {
            mo30530c(enumC7422f3, str, objArr);
        } else {
            System.out.println(String.format("%s: %s \n %s\n%s", enumC7422f3, String.format(str, objArr), th.toString(), m31899e(th)));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo30529b(EnumC7422f3 enumC7422f3, String str, Throwable th) {
        if (th == null) {
            mo30530c(enumC7422f3, str, new Object[0]);
        } else {
            System.out.println(String.format("%s: %s\n%s", enumC7422f3, String.format(str, th.toString()), m31899e(th)));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo30530c(EnumC7422f3 enumC7422f3, String str, Object... objArr) {
        System.out.println(String.format("%s: %s", enumC7422f3, String.format(str, objArr)));
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo30531d(EnumC7422f3 enumC7422f3) {
        return true;
    }
}
