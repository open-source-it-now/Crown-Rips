package p598w9;

import p034C9.AbstractC0367S;

/* JADX INFO: renamed from: w9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9313i extends AbstractC9305a {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9313i(AbstractC0367S abstractC0367S) {
        this(abstractC0367S, null);
        if (abstractC0367S == null) {
            m39852b(0);
        }
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ void m39852b(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 2) {
            objArr[0] = "type";
        } else {
            objArr[0] = "newType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (i10 != 2) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "replaceType";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public String toString() {
        return "{Transient} : " + getType();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C9313i(AbstractC0367S abstractC0367S, InterfaceC9311g interfaceC9311g) {
        super(abstractC0367S, interfaceC9311g);
        if (abstractC0367S == null) {
            m39852b(1);
        }
    }
}
