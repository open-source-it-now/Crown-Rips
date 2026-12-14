package p255V2;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import p134L1.C1290b;
import p144M.C1454e;
import p144M.InterfaceC1453d;
import p243U2.C2495y;
import p243U2.InterfaceC2474d;

/* JADX INFO: renamed from: V2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2641d {

    /* JADX INFO: renamed from: a */
    public static final C2641d f9358a = new C2641d();

    private C2641d() {
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2640c m10223a(C2495y poolFactory, boolean z10, boolean z11, C2642e platformDecoderOptions) {
        Intrinsics.checkNotNullParameter(poolFactory, "poolFactory");
        Intrinsics.checkNotNullParameter(platformDecoderOptions, "platformDecoderOptions");
        InterfaceC2474d interfaceC2474dM9617b = poolFactory.m9617b();
        Intrinsics.checkNotNullExpressionValue(interfaceC2474dM9617b, "getBitmapPool(...)");
        return new C2639b(interfaceC2474dM9617b, m10224b(poolFactory, z11), platformDecoderOptions);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1453d m10224b(C2495y poolFactory, boolean z10) {
        Intrinsics.checkNotNullParameter(poolFactory, "poolFactory");
        if (z10) {
            C1290b INSTANCE = C1290b.f4275a;
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            return INSTANCE;
        }
        int iM9620e = poolFactory.m9620e();
        C1454e c1454e = new C1454e(iM9620e);
        for (int i10 = 0; i10 < iM9620e; i10++) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(C1290b.m4845e());
            Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
            c1454e.mo4846a(byteBufferAllocate);
        }
        return c1454e;
    }
}
