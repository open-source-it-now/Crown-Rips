package p479n2;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p146M1.AbstractC1460a;
import p442k2.InterfaceC7835a;
import p456l2.InterfaceC8158b;

/* JADX INFO: renamed from: n2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8321a {
    /* JADX INFO: renamed from: a */
    void mo35829a(int i10, int i11, Function0 function0);

    /* JADX INFO: renamed from: b */
    AbstractC1460a mo35830b(int i10, int i11, int i12);

    /* JADX INFO: renamed from: c */
    void mo35831c();

    /* JADX INFO: renamed from: d */
    void mo35832d(InterfaceC8322b interfaceC8322b, InterfaceC8158b interfaceC8158b, InterfaceC7835a interfaceC7835a, int i10, Function0 function0);

    void onStop();

    /* JADX INFO: renamed from: n2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: b */
        public static AbstractC1460a m35834b(InterfaceC8321a interfaceC8321a, int i10, int i11, int i12) {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public static void m35837e(InterfaceC8321a interfaceC8321a, InterfaceC8322b bitmapFramePreparer, InterfaceC8158b bitmapFrameCache, InterfaceC7835a animationBackend, int i10, Function0 function0) {
            Intrinsics.checkNotNullParameter(bitmapFramePreparer, "bitmapFramePreparer");
            Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
            Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m35838f(InterfaceC8321a interfaceC8321a, InterfaceC8322b interfaceC8322b, InterfaceC8158b interfaceC8158b, InterfaceC7835a interfaceC7835a, int i10, Function0 function0, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareFrames");
            }
            if ((i11 & 16) != 0) {
                function0 = null;
            }
            interfaceC8321a.mo35832d(interfaceC8322b, interfaceC8158b, interfaceC7835a, i10, function0);
        }

        /* JADX INFO: renamed from: a */
        public static void m35833a(InterfaceC8321a interfaceC8321a) {
        }

        /* JADX INFO: renamed from: c */
        public static void m35835c(InterfaceC8321a interfaceC8321a) {
        }

        /* JADX INFO: renamed from: d */
        public static void m35836d(InterfaceC8321a interfaceC8321a, int i10, int i11, Function0 function0) {
        }
    }
}
