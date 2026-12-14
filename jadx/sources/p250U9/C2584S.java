package p250U9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1974X0;

/* JADX INFO: renamed from: U9.S */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2584S {

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f9158a;

    /* JADX INFO: renamed from: b */
    private final Object[] f9159b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1974X0[] f9160c;

    /* JADX INFO: renamed from: d */
    private int f9161d;

    public C2584S(CoroutineContext coroutineContext, int i10) {
        this.f9158a = coroutineContext;
        this.f9159b = new Object[i10];
        this.f9160c = new InterfaceC1974X0[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m10042a(InterfaceC1974X0 interfaceC1974X0, Object obj) {
        Object[] objArr = this.f9159b;
        int i10 = this.f9161d;
        objArr[i10] = obj;
        InterfaceC1974X0[] interfaceC1974X0Arr = this.f9160c;
        this.f9161d = i10 + 1;
        Intrinsics.m34620e(interfaceC1974X0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        interfaceC1974X0Arr[i10] = interfaceC1974X0;
    }

    /* JADX INFO: renamed from: b */
    public final void m10043b(CoroutineContext coroutineContext) {
        int length = this.f9160c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            InterfaceC1974X0 interfaceC1974X0 = this.f9160c[length];
            Intrinsics.m34619d(interfaceC1974X0);
            interfaceC1974X0.mo7682o(coroutineContext, this.f9159b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
