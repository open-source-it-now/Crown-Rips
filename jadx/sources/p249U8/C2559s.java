package p249U8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1393e;
import p297Y8.AbstractC3034d;
import p498o9.InterfaceC8499j;

/* JADX INFO: renamed from: U8.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2559s implements InterfaceC8499j {
    @Override // p498o9.InterfaceC8499j
    /* JADX INFO: renamed from: a */
    public InterfaceC8499j.a mo9964a() {
        return InterfaceC8499j.a.BOTH;
    }

    @Override // p498o9.InterfaceC8499j
    /* JADX INFO: renamed from: b */
    public InterfaceC8499j.b mo9965b(InterfaceC1385a superDescriptor, InterfaceC1385a subDescriptor, InterfaceC1393e interfaceC1393e) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof InterfaceC1384Z) || !(superDescriptor instanceof InterfaceC1384Z)) {
            return InterfaceC8499j.b.UNKNOWN;
        }
        InterfaceC1384Z interfaceC1384Z = (InterfaceC1384Z) subDescriptor;
        InterfaceC1384Z interfaceC1384Z2 = (InterfaceC1384Z) superDescriptor;
        if (!Intrinsics.m34617b(interfaceC1384Z.getName(), interfaceC1384Z2.getName())) {
            return InterfaceC8499j.b.UNKNOWN;
        }
        if (AbstractC3034d.m11725a(interfaceC1384Z) && AbstractC3034d.m11725a(interfaceC1384Z2)) {
            return InterfaceC8499j.b.OVERRIDABLE;
        }
        return (AbstractC3034d.m11725a(interfaceC1384Z) || AbstractC3034d.m11725a(interfaceC1384Z2)) ? InterfaceC8499j.b.INCOMPATIBLE : InterfaceC8499j.b.UNKNOWN;
    }
}
