package p226S9;

import kotlin.coroutines.CoroutineContext;
import p214R9.EnumC2203a;
import p238T9.AbstractC2393m;
import p250U9.C2571E;

/* JADX INFO: renamed from: S9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2343w {

    /* JADX INFO: renamed from: a */
    private static final C2571E f8055a = new C2571E("NONE");

    /* JADX INFO: renamed from: b */
    private static final C2571E f8056b = new C2571E("PENDING");

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2334n m9192a(Object obj) {
        if (obj == null) {
            obj = AbstractC2393m.f8208a;
        }
        return new C2342v(obj);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC2322b m9195d(InterfaceC2341u interfaceC2341u, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || enumC2203a != EnumC2203a.DROP_OLDEST) ? AbstractC2339s.m9181e(interfaceC2341u, coroutineContext, i10, enumC2203a) : interfaceC2341u;
    }
}
