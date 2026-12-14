package p598w9;

import p034C9.AbstractC0367S;

/* JADX INFO: renamed from: w9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9305a implements InterfaceC9311g {

    /* JADX INFO: renamed from: a */
    protected final AbstractC0367S f34923a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC9311g f34924b;

    public AbstractC9305a(AbstractC0367S abstractC0367S, InterfaceC9311g interfaceC9311g) {
        if (abstractC0367S == null) {
            m39846b(0);
        }
        this.f34923a = abstractC0367S;
        this.f34924b = interfaceC9311g == null ? this : interfaceC9311g;
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ void m39846b(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i10 == 1) {
            objArr[1] = "getType";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 1 && i10 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p598w9.InterfaceC9311g
    public AbstractC0367S getType() {
        AbstractC0367S abstractC0367S = this.f34923a;
        if (abstractC0367S == null) {
            m39846b(1);
        }
        return abstractC0367S;
    }
}
