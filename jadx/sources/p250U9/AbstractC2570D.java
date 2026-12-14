package p250U9;

import kotlin.coroutines.jvm.internal.AbstractC7992a;
import p312a.C3173a;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: U9.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2570D {

    /* JADX INFO: renamed from: a */
    private static final StackTraceElement f9143a = new C3173a().m12345a();

    /* JADX INFO: renamed from: b */
    private static final String f9144b;

    /* JADX INFO: renamed from: c */
    private static final String f9145c;

    static {
        Object objM35233b;
        Object objM35233b2;
        try {
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC7992a.class.getCanonicalName());
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        if (C8208m.m35235d(objM35233b) != null) {
            objM35233b = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f9144b = (String) objM35233b;
        try {
            objM35233b2 = C8208m.m35233b(AbstractC2570D.class.getCanonicalName());
        } catch (Throwable th2) {
            C8208m.a aVar3 = C8208m.f31136b;
            objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
        }
        if (C8208m.m35235d(objM35233b2) != null) {
            objM35233b2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f9145c = (String) objM35233b2;
    }

    /* JADX INFO: renamed from: a */
    public static final Throwable m10001a(Throwable th) {
        return th;
    }
}
