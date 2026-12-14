package p283X6;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: X6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2831c {

    /* JADX INFO: renamed from: X6.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Object m11077b(InterfaceC2831c interfaceC2831c, InterfaceC2832d interfaceC2832d, InterfaceC2833e interfaceC2833e, InterfaceC8486c interfaceC8486c, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerForActivityResult");
            }
            if ((i10 & 2) != 0) {
                interfaceC2833e = new InterfaceC2833e() { // from class: X6.b
                    @Override // p283X6.InterfaceC2833e
                    /* JADX INFO: renamed from: a */
                    public final void mo11075a(Serializable serializable, Object obj2) {
                        InterfaceC2831c.a.m11078c(serializable, obj2);
                    }
                };
            }
            return interfaceC2831c.mo11069c(interfaceC2832d, interfaceC2833e, interfaceC8486c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static void m11078c(Serializable serializable, Object obj) {
            Intrinsics.checkNotNullParameter(serializable, "<unused var>");
        }
    }

    /* JADX INFO: renamed from: c */
    Object mo11069c(InterfaceC2832d interfaceC2832d, InterfaceC2833e interfaceC2833e, InterfaceC8486c interfaceC8486c);
}
