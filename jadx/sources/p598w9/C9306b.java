package p598w9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1393e;
import p449k9.C7922f;

/* JADX INFO: renamed from: w9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9306b extends AbstractC9305a implements InterfaceC9310f {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1393e f34925c;

    /* JADX INFO: renamed from: d */
    private final C7922f f34926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9306b(InterfaceC1393e classDescriptor, AbstractC0367S receiverType, C7922f c7922f, InterfaceC9311g interfaceC9311g) {
        super(receiverType, interfaceC9311g);
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.f34925c = classDescriptor;
        this.f34926d = c7922f;
    }

    @Override // p598w9.InterfaceC9310f
    /* JADX INFO: renamed from: a */
    public C7922f mo39847a() {
        return this.f34926d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f34925c + " }";
    }
}
