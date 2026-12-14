package p034C9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1406k0;
import p498o9.AbstractC8498i;

/* JADX INFO: renamed from: C9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0415u extends AbstractC0377b {

    /* JADX INFO: renamed from: d */
    private final InterfaceC1393e f1432d;

    /* JADX INFO: renamed from: e */
    private final List f1433e;

    /* JADX INFO: renamed from: f */
    private final Collection f1434f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0415u(InterfaceC1393e interfaceC1393e, List list, Collection collection, InterfaceC0205n interfaceC0205n) {
        super(interfaceC0205n);
        if (interfaceC1393e == null) {
            m1570H(0);
        }
        if (list == null) {
            m1570H(1);
        }
        if (collection == null) {
            m1570H(2);
        }
        if (interfaceC0205n == null) {
            m1570H(3);
        }
        this.f1432d = interfaceC1393e;
        this.f1433e = Collections.unmodifiableList(new ArrayList(list));
        this.f1434f = Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: renamed from: H */
    private static /* synthetic */ void m1570H(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p034C9.AbstractC0417v, p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: I */
    public InterfaceC1393e mo267q() {
        InterfaceC1393e interfaceC1393e = this.f1432d;
        if (interfaceC1393e == null) {
            m1570H(5);
        }
        return interfaceC1393e;
    }

    @Override // p034C9.InterfaceC0418v0
    public List getParameters() {
        List list = this.f1433e;
        if (list == null) {
            m1570H(4);
        }
        return list;
    }

    @Override // p034C9.AbstractC0405p
    /* JADX INFO: renamed from: n */
    protected Collection mo266n() {
        Collection collection = this.f1434f;
        if (collection == null) {
            m1570H(6);
        }
        return collection;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: r */
    public boolean mo268r() {
        return true;
    }

    public String toString() {
        return AbstractC8498i.m36739m(this.f1432d).m34160a();
    }

    @Override // p034C9.AbstractC0405p
    /* JADX INFO: renamed from: v */
    protected InterfaceC1406k0 mo269v() {
        InterfaceC1406k0.a aVar = InterfaceC1406k0.a.f4614a;
        if (aVar == null) {
            m1570H(7);
        }
        return aVar;
    }
}
