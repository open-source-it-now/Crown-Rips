package p105I8;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p449k9.C7918b;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: I8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0985e {
    /* JADX INFO: renamed from: a */
    public static final boolean m3687a(C0984d c0984d, InterfaceC1393e classDescriptor) {
        Intrinsics.checkNotNullParameter(c0984d, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!AbstractC8498i.m36750x(classDescriptor)) {
            return false;
        }
        Set setM3686b = c0984d.m3686b();
        C7918b c7918bM38596n = AbstractC9005e.m38596n(classDescriptor);
        return CollectionsKt.m34271Y(setM3686b, c7918bM38596n != null ? c7918bM38596n.m34138e() : null);
    }
}
