package p118J9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1434z;

/* JADX INFO: renamed from: J9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1111f {

    /* JADX INFO: renamed from: J9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m4224a(InterfaceC1111f interfaceC1111f, InterfaceC1434z functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            if (interfaceC1111f.mo4211b(functionDescriptor)) {
                return null;
            }
            return interfaceC1111f.getDescription();
        }
    }

    /* JADX INFO: renamed from: a */
    String mo4210a(InterfaceC1434z interfaceC1434z);

    /* JADX INFO: renamed from: b */
    boolean mo4211b(InterfaceC1434z interfaceC1434z);

    String getDescription();
}
