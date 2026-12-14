package io.sentry.android.core;

import android.util.Log;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;

/* JADX INFO: renamed from: io.sentry.android.core.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7243y implements ILogger {

    /* JADX INFO: renamed from: a */
    private final String f28485a;

    public C7243y() {
        this("Sentry");
    }

    /* JADX INFO: renamed from: e */
    private int m31487e(EnumC7422f3 enumC7422f3) {
        return 7;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo30528a(EnumC7422f3 enumC7422f3, Throwable th, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            mo30529b(enumC7422f3, str, th);
        } else {
            mo30529b(enumC7422f3, String.format(str, objArr), th);
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo30529b(EnumC7422f3 enumC7422f3, String str, Throwable th) {
        Log.wtf(this.f28485a, str, th);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo30530c(EnumC7422f3 enumC7422f3, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            Log.println(m31487e(enumC7422f3), this.f28485a, str);
        } else {
            Log.println(m31487e(enumC7422f3), this.f28485a, String.format(str, objArr));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo30531d(EnumC7422f3 enumC7422f3) {
        return true;
    }

    public C7243y(String str) {
        this.f28485a = str;
    }
}
