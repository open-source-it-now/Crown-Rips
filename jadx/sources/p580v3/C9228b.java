package p580v3;

import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p605x3.C9327a;

/* JADX INFO: renamed from: v3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9228b {

    /* JADX INFO: renamed from: a */
    public static final C9228b f34728a = new C9228b();

    /* JADX INFO: renamed from: v3.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34729a;

        static {
            int[] iArr = new int[EnumC9227a.values().length];
            try {
                iArr[EnumC9227a.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9227a.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34729a = iArr;
        }
    }

    private C9228b() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m39638a(String name, EnumC9227a logLevel) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        if (C9327a.f34966f) {
            f34728a.m39640c(name, logLevel);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m39639b(String str, EnumC9227a enumC9227a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            enumC9227a = EnumC9227a.WARNING;
        }
        m39638a(str, enumC9227a);
    }

    /* JADX INFO: renamed from: c */
    private final void m39640c(String str, EnumC9227a enumC9227a) {
        if (C9327a.f34962b) {
            int i10 = a.f34729a[enumC9227a.ordinal()];
            if (i10 == 1) {
                throw new AssertionException(str + " is being executed when app is fully running on the NEW Architecture.");
            }
            if (i10 != 2) {
                throw new C8206k();
            }
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SOFT_ASSERTIONS, new ReactNoCrashSoftException(str + " is being executed when app is fully running on the NEW Architecture."));
        }
    }
}
