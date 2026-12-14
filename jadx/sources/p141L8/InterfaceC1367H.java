package p141L8;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p105I8.AbstractC0989i;
import p449k9.C7919c;

/* JADX INFO: renamed from: L8.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1367H extends InterfaceC1409m {

    /* JADX INFO: renamed from: L8.H$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static Object m5167a(InterfaceC1367H interfaceC1367H, InterfaceC1413o visitor, Object obj) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            return visitor.mo5232j(interfaceC1367H, obj);
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC1409m m5168b(InterfaceC1367H interfaceC1367H) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Z */
    InterfaceC1380V mo2262Z(C7919c c7919c);

    /* JADX INFO: renamed from: c0 */
    boolean mo2264c0(InterfaceC1367H interfaceC1367H);

    /* JADX INFO: renamed from: o */
    AbstractC0989i mo2265o();

    /* JADX INFO: renamed from: p0 */
    List mo2266p0();

    /* JADX INFO: renamed from: r */
    Collection mo2267r(C7919c c7919c, Function1 function1);

    /* JADX INFO: renamed from: u0 */
    Object mo2269u0(C1366G c1366g);
}
