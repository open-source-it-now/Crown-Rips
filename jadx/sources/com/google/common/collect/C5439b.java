package com.google.common.collect;

import java.io.Serializable;
import p546s5.AbstractC8981j;
import p546s5.AbstractC8985n;
import p546s5.InterfaceC8976e;

/* JADX INFO: renamed from: com.google.common.collect.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5439b extends AbstractC5458u implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    final InterfaceC8976e f21635a;

    /* JADX INFO: renamed from: b */
    final AbstractC5458u f21636b;

    C5439b(InterfaceC8976e interfaceC8976e, AbstractC5458u abstractC5458u) {
        this.f21635a = (InterfaceC8976e) AbstractC8985n.m38504j(interfaceC8976e);
        this.f21636b = (AbstractC5458u) AbstractC8985n.m38504j(abstractC5458u);
    }

    @Override // com.google.common.collect.AbstractC5458u, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f21636b.compare(this.f21635a.apply(obj), this.f21635a.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5439b) {
            C5439b c5439b = (C5439b) obj;
            if (this.f21635a.equals(c5439b.f21635a) && this.f21636b.equals(c5439b.f21636b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC8981j.m38486b(this.f21635a, this.f21636b);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f21636b);
        String strValueOf2 = String.valueOf(this.f21635a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(".onResultOf(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
