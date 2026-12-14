package p177O8;

import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p598w9.C9309e;
import p598w9.InterfaceC9311g;

/* JADX INFO: renamed from: O8.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1880t extends AbstractC1863c {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1393e f6749c;

    /* JADX INFO: renamed from: d */
    private final C9309e f6750d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1880t(InterfaceC1393e interfaceC1393e) {
        super(InterfaceC1548h.f5150g.m5836b());
        if (interfaceC1393e == null) {
            m7332x(0);
        }
        this.f6749c = interfaceC1393e;
        this.f6750d = new C9309e(interfaceC1393e, null);
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7332x(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        InterfaceC1393e interfaceC1393e = this.f6749c;
        if (interfaceC1393e == null) {
            m7332x(2);
        }
        return interfaceC1393e;
    }

    @Override // p141L8.InterfaceC1390c0
    public InterfaceC9311g getValue() {
        C9309e c9309e = this.f6750d;
        if (c9309e == null) {
            m7332x(1);
        }
        return c9309e;
    }

    @Override // p177O8.AbstractC1873m
    public String toString() {
        return "class " + this.f6749c.getName() + "::this";
    }
}
