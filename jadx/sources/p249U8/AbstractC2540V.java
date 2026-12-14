package p249U8;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1425u;
import p141L8.AbstractC1432x0;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1543c;
import p273W8.C2771e;
import p285X8.C2869g;
import p285X8.C2873k;
import p336b9.InterfaceC4011C;
import p449k9.C7919c;

/* JADX INFO: renamed from: U8.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2540V {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1543c m9896a(C2873k c10, InterfaceC4011C wildcardType) {
        Object next;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(wildcardType, "wildcardType");
        if (wildcardType.mo8248C() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator it = new C2869g(c10, wildcardType, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            InterfaceC1543c interfaceC1543c = (InterfaceC1543c) next;
            for (C7919c c7919c : AbstractC2521B.m9797f()) {
                if (Intrinsics.m34617b(interfaceC1543c.mo5825d(), c7919c)) {
                    return (InterfaceC1543c) next;
                }
            }
        }
        next = null;
        return (InterfaceC1543c) next;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m9897b(InterfaceC1387b memberDescriptor) {
        Intrinsics.checkNotNullParameter(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof InterfaceC1434z) && Intrinsics.m34617b(memberDescriptor.mo2235G(C2771e.f9841N), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9898c(C2523D javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.m9807c().invoke(AbstractC2521B.m9796e()) == EnumC2534O.STRICT;
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC1425u m9899d(AbstractC1432x0 abstractC1432x0) {
        Intrinsics.checkNotNullParameter(abstractC1432x0, "<this>");
        AbstractC1425u abstractC1425uM9985g = AbstractC2565y.m9985g(abstractC1432x0);
        Intrinsics.checkNotNullExpressionValue(abstractC1425uM9985g, "toDescriptorVisibility(...)");
        return abstractC1425uM9985g;
    }
}
