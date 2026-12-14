package p111J2;

import kotlin.jvm.internal.Intrinsics;
import p147M2.C1491a;
import p243U2.C2495y;
import p243U2.InterfaceC2474d;
import p255V2.InterfaceC2640c;

/* JADX INFO: renamed from: J2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1033e {

    /* JADX INFO: renamed from: a */
    public static final C1033e f3401a = new C1033e();

    private C1033e() {
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC1032d m4001a(C2495y poolFactory, InterfaceC2640c platformDecoder, C1491a closeableReferenceFactory) {
        Intrinsics.checkNotNullParameter(poolFactory, "poolFactory");
        Intrinsics.checkNotNullParameter(platformDecoder, "platformDecoder");
        Intrinsics.checkNotNullParameter(closeableReferenceFactory, "closeableReferenceFactory");
        InterfaceC2474d interfaceC2474dM9617b = poolFactory.m9617b();
        Intrinsics.checkNotNullExpressionValue(interfaceC2474dM9617b, "getBitmapPool(...)");
        return new C1029a(interfaceC2474dM9617b, closeableReferenceFactory);
    }
}
