package p598w9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1385a;
import p449k9.C7922f;

/* JADX INFO: renamed from: w9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9307c extends AbstractC9305a implements InterfaceC9310f {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1385a f34927c;

    /* JADX INFO: renamed from: d */
    private final C7922f f34928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9307c(InterfaceC1385a declarationDescriptor, AbstractC0367S receiverType, C7922f c7922f, InterfaceC9311g interfaceC9311g) {
        super(receiverType, interfaceC9311g);
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.f34927c = declarationDescriptor;
        this.f34928d = c7922f;
    }

    @Override // p598w9.InterfaceC9310f
    /* JADX INFO: renamed from: a */
    public C7922f mo39847a() {
        return this.f34928d;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC1385a m39848c() {
        return this.f34927c;
    }

    public String toString() {
        return "Cxt { " + m39848c() + " }";
    }
}
