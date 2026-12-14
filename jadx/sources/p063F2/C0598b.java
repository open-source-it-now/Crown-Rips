package p063F2;

import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import p074G1.InterfaceExecutorServiceC0777g;
import p111J2.AbstractC1032d;
import p123K2.InterfaceC1198n;
import p147M2.InterfaceC1506p;

/* JADX INFO: renamed from: F2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0598b {

    /* JADX INFO: renamed from: a */
    public static final C0598b f2023a = new C0598b();

    /* JADX INFO: renamed from: b */
    private static boolean f2024b;

    /* JADX INFO: renamed from: c */
    private static InterfaceC0597a f2025c;

    private C0598b() {
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0597a m2375a(AbstractC1032d abstractC1032d, InterfaceC1506p interfaceC1506p, InterfaceC1198n interfaceC1198n, boolean z10, boolean z11, int i10, int i11, ExecutorService executorService) {
        if (!f2024b) {
            try {
                Class cls = Boolean.TYPE;
                Class cls2 = Integer.TYPE;
                Object objNewInstance = AnimatedFactoryV2Impl.class.getConstructor(AbstractC1032d.class, InterfaceC1506p.class, InterfaceC1198n.class, cls, cls, cls2, cls2, InterfaceExecutorServiceC0777g.class).newInstance(abstractC1032d, interfaceC1506p, interfaceC1198n, Boolean.valueOf(z10), Boolean.valueOf(z11), Integer.valueOf(i10), Integer.valueOf(i11), executorService);
                Intrinsics.m34620e(objNewInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory");
                f2025c = (InterfaceC0597a) objNewInstance;
            } catch (Throwable unused) {
            }
            if (f2025c != null) {
                f2024b = true;
            }
        }
        return f2025c;
    }
}
