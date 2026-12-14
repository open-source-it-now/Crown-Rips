package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p058E9.C0564l;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p498o9.AbstractC8498i;

/* JADX INFO: renamed from: C9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0417v implements InterfaceC0418v0 {

    /* JADX INFO: renamed from: a */
    private int f1455a;

    /* JADX INFO: renamed from: d */
    private final boolean m1594d(InterfaceC1399h interfaceC1399h) {
        return (C0564l.m2303m(interfaceC1399h) || AbstractC8498i.m36718E(interfaceC1399h)) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    protected final boolean m1595c(InterfaceC1399h first, InterfaceC1399h second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (!Intrinsics.m34617b(first.getName(), second.getName())) {
            return false;
        }
        InterfaceC1409m interfaceC1409mMo230b = first.mo230b();
        for (InterfaceC1409m interfaceC1409mMo230b2 = second.mo230b(); interfaceC1409mMo230b != null && interfaceC1409mMo230b2 != null; interfaceC1409mMo230b2 = interfaceC1409mMo230b2.mo230b()) {
            if (interfaceC1409mMo230b instanceof InterfaceC1367H) {
                return interfaceC1409mMo230b2 instanceof InterfaceC1367H;
            }
            if (interfaceC1409mMo230b2 instanceof InterfaceC1367H) {
                return false;
            }
            if (interfaceC1409mMo230b instanceof InterfaceC1373N) {
                return (interfaceC1409mMo230b2 instanceof InterfaceC1373N) && Intrinsics.m34617b(((InterfaceC1373N) interfaceC1409mMo230b).mo5180d(), ((InterfaceC1373N) interfaceC1409mMo230b2).mo5180d());
            }
            if ((interfaceC1409mMo230b2 instanceof InterfaceC1373N) || !Intrinsics.m34617b(interfaceC1409mMo230b.getName(), interfaceC1409mMo230b2.getName())) {
                return false;
            }
            interfaceC1409mMo230b = interfaceC1409mMo230b.mo230b();
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    protected abstract boolean mo1432e(InterfaceC1399h interfaceC1399h);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC0418v0) || obj.hashCode() != hashCode()) {
            return false;
        }
        InterfaceC0418v0 interfaceC0418v0 = (InterfaceC0418v0) obj;
        if (interfaceC0418v0.getParameters().size() != getParameters().size()) {
            return false;
        }
        InterfaceC1399h interfaceC1399hMo267q = mo267q();
        InterfaceC1399h interfaceC1399hMo267q2 = interfaceC0418v0.mo267q();
        if (interfaceC1399hMo267q2 != null && m1594d(interfaceC1399hMo267q) && m1594d(interfaceC1399hMo267q2)) {
            return mo1432e(interfaceC1399hMo267q2);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f1455a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC1399h interfaceC1399hMo267q = mo267q();
        int iHashCode = m1594d(interfaceC1399hMo267q) ? AbstractC8498i.m36739m(interfaceC1399hMo267q).hashCode() : System.identityHashCode(this);
        this.f1455a = iHashCode;
        return iHashCode;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: q */
    public abstract InterfaceC1399h mo267q();
}
