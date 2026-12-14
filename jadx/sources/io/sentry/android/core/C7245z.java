package io.sentry.android.core;

import android.util.Log;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;

/* JADX INFO: renamed from: io.sentry.android.core.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7245z implements ILogger {

    /* JADX INFO: renamed from: a */
    private final String f28486a;

    /* JADX INFO: renamed from: io.sentry.android.core.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f28487a;

        static {
            int[] iArr = new int[EnumC7422f3.values().length];
            f28487a = iArr;
            try {
                iArr[EnumC7422f3.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28487a[EnumC7422f3.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28487a[EnumC7422f3.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28487a[EnumC7422f3.FATAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28487a[EnumC7422f3.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C7245z() {
        this("Sentry");
    }

    /* JADX INFO: renamed from: e */
    private int m31488e(EnumC7422f3 enumC7422f3) {
        int i10 = a.f28487a[enumC7422f3.ordinal()];
        if (i10 == 1) {
            return 4;
        }
        if (i10 != 2) {
            return i10 != 4 ? 3 : 7;
        }
        return 5;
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
        int i10 = a.f28487a[enumC7422f3.ordinal()];
        if (i10 == 1) {
            Log.i(this.f28486a, str, th);
            return;
        }
        if (i10 == 2) {
            Log.w(this.f28486a, str, th);
            return;
        }
        if (i10 == 3) {
            Log.e(this.f28486a, str, th);
        } else if (i10 != 4) {
            Log.d(this.f28486a, str, th);
        } else {
            Log.wtf(this.f28486a, str, th);
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo30530c(EnumC7422f3 enumC7422f3, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            Log.println(m31488e(enumC7422f3), this.f28486a, str);
        } else {
            Log.println(m31488e(enumC7422f3), this.f28486a, String.format(str, objArr));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo30531d(EnumC7422f3 enumC7422f3) {
        return true;
    }

    public C7245z(String str) {
        this.f28486a = str;
    }
}
