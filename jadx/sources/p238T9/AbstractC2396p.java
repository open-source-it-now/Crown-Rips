package p238T9;

import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.Intrinsics;
import p226S9.InterfaceC2323c;
import p497o8.InterfaceC8486c;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: T9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2396p {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC9350n f8216a;

    /* JADX INFO: renamed from: T9.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        public static final a f8217a = new a();

        a() {
            super(3, InterfaceC2323c.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC2323c interfaceC2323c, Object obj, InterfaceC8486c interfaceC8486c) {
            return interfaceC2323c.mo9105b(obj, interfaceC8486c);
        }
    }

    static {
        a aVar = a.f8217a;
        Intrinsics.m34620e(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f8216a = (InterfaceC9350n) C8015K.m34641f(aVar, 3);
    }
}
