package p598w9;

import p034C9.AbstractC0367S;
import p141L8.InterfaceC1385a;

/* JADX INFO: renamed from: w9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9308d extends AbstractC9305a implements InterfaceC9311g {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1385a f34929c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9308d(InterfaceC1385a interfaceC1385a, AbstractC0367S abstractC0367S, InterfaceC9311g interfaceC9311g) {
        super(abstractC0367S, interfaceC9311g);
        if (interfaceC1385a == null) {
            m39849b(0);
        }
        if (abstractC0367S == null) {
            m39849b(1);
        }
        this.f34929c = interfaceC1385a;
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ void m39849b(int i10) {
        String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 2 ? 3 : 2];
        if (i10 == 1) {
            objArr[0] = "receiverType";
        } else if (i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else if (i10 != 3) {
            objArr[0] = "callableDescriptor";
        } else {
            objArr[0] = "newType";
        }
        if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else {
            objArr[1] = "getDeclarationDescriptor";
        }
        if (i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "replaceType";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 == 2) {
            throw new IllegalStateException(str2);
        }
    }

    public String toString() {
        return getType() + ": Ext {" + this.f34929c + "}";
    }
}
