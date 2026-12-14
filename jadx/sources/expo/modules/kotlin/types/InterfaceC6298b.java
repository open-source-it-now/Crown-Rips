package expo.modules.kotlin.types;

import expo.modules.kotlin.jni.ExpectedType;
import p259V6.C2676d;

/* JADX INFO: renamed from: expo.modules.kotlin.types.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6298b {

    /* JADX INFO: renamed from: expo.modules.kotlin.types.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m26964a(InterfaceC6298b interfaceC6298b, Object obj, C2676d c2676d, boolean z10, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convert");
            }
            if ((i10 & 2) != 0) {
                c2676d = null;
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return interfaceC6298b.mo26960a(obj, c2676d, z10);
        }

        /* JADX INFO: renamed from: b */
        public static boolean m26965b(InterfaceC6298b interfaceC6298b) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo26960a(Object obj, C2676d c2676d, boolean z10);

    /* JADX INFO: renamed from: b */
    boolean mo26961b();

    /* JADX INFO: renamed from: c */
    ExpectedType mo26963c();
}
