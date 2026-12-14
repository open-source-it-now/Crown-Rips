package p214R9;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p190P9.AbstractC1944I;
import p190P9.EnumC1960Q;
import p190P9.InterfaceC1956O;

/* JADX INFO: renamed from: R9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2220r {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC2223u m8533a(InterfaceC1956O interfaceC1956O, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a, EnumC1960Q enumC1960Q, Function1 function1, Function2 function2) {
        C2221s c2221s = new C2221s(AbstractC1944I.m7627j(interfaceC1956O, coroutineContext), AbstractC2212j.m8504b(i10, enumC2203a, null, 4, null));
        if (function1 != null) {
            c2221s.invokeOnCompletion(function1);
        }
        c2221s.m7698L0(enumC1960Q, c2221s, function2);
        return c2221s;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2223u m8534b(InterfaceC1956O interfaceC1956O, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a, EnumC1960Q enumC1960Q, Function1 function1, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = C7991e.f30709a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            enumC2203a = EnumC2203a.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            enumC1960Q = EnumC1960Q.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            function1 = null;
        }
        Function1 function3 = function1;
        return m8533a(interfaceC1956O, coroutineContext, i10, enumC2203a, enumC1960Q, function3, function2);
    }
}
