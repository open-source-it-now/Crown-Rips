package p409h8;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: h8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6744b {

    /* JADX INFO: renamed from: a */
    private static final boolean f26730a;

    static {
        Object objM35233b;
        try {
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        if (C8208m.m35238g(objM35233b)) {
            objM35233b = Boolean.TRUE;
        }
        Object objM35233b2 = C8208m.m35233b(objM35233b);
        Boolean bool = Boolean.FALSE;
        if (C8208m.m35237f(objM35233b2)) {
            objM35233b2 = bool;
        }
        f26730a = ((Boolean) objM35233b2).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC6743a m29588a(Function1 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        return f26730a ? new C6746d(compute) : new C6747e(compute);
    }
}
