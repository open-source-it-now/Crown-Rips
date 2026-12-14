package p034C9;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p022B9.InterfaceC0205n;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p154M9.C1568j;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: C9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0377b extends AbstractC0405p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0377b(InterfaceC0205n interfaceC0205n) {
        super(interfaceC0205n);
        if (interfaceC0205n == null) {
            m1431H(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: H */
    private static /* synthetic */ void m1431H(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: I */
    public abstract InterfaceC1393e mo267q();

    @Override // p034C9.AbstractC0417v
    /* JADX INFO: renamed from: e */
    protected boolean mo1432e(InterfaceC1399h interfaceC1399h) {
        if (interfaceC1399h == null) {
            m1431H(2);
        }
        return (interfaceC1399h instanceof InterfaceC1393e) && m1595c(mo267q(), interfaceC1399h);
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo1398o() {
        AbstractC0989i abstractC0989iM38595m = AbstractC9005e.m38595m(mo267q());
        if (abstractC0989iM38595m == null) {
            m1431H(1);
        }
        return abstractC0989iM38595m;
    }

    @Override // p034C9.AbstractC0405p
    /* JADX INFO: renamed from: s */
    protected AbstractC0367S mo1433s() {
        if (AbstractC0989i.m3750v0(mo267q())) {
            return null;
        }
        return mo1398o().m3781i();
    }

    @Override // p034C9.AbstractC0405p
    /* JADX INFO: renamed from: t */
    protected Collection mo1434t(boolean z10) {
        InterfaceC1409m interfaceC1409mMo230b = mo267q().mo230b();
        if (!(interfaceC1409mMo230b instanceof InterfaceC1393e)) {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                m1431H(3);
            }
            return list;
        }
        C1568j c1568j = new C1568j();
        InterfaceC1393e interfaceC1393e = (InterfaceC1393e) interfaceC1409mMo230b;
        c1568j.add(interfaceC1393e.mo180s());
        InterfaceC1393e interfaceC1393eMo229R = interfaceC1393e.mo229R();
        if (z10 && interfaceC1393eMo229R != null) {
            c1568j.add(interfaceC1393eMo229R.mo180s());
        }
        return c1568j;
    }
}
