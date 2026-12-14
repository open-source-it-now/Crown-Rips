package p598w9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p141L8.InterfaceC1393e;

/* JADX INFO: renamed from: w9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9309e implements InterfaceC9311g, InterfaceC9312h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1393e f34930a;

    /* JADX INFO: renamed from: b */
    private final C9309e f34931b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1393e f34932c;

    public C9309e(InterfaceC1393e classDescriptor, C9309e c9309e) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        this.f34930a = classDescriptor;
        this.f34931b = c9309e == null ? this : c9309e;
        this.f34932c = classDescriptor;
    }

    @Override // p598w9.InterfaceC9311g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 getType() {
        AbstractC0382d0 abstractC0382d0Mo180s = this.f34930a.mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        return abstractC0382d0Mo180s;
    }

    public boolean equals(Object obj) {
        InterfaceC1393e interfaceC1393e = this.f34930a;
        C9309e c9309e = obj instanceof C9309e ? (C9309e) obj : null;
        return Intrinsics.m34617b(interfaceC1393e, c9309e != null ? c9309e.f34930a : null);
    }

    public int hashCode() {
        return this.f34930a.hashCode();
    }

    @Override // p598w9.InterfaceC9312h
    /* JADX INFO: renamed from: q */
    public final InterfaceC1393e mo39851q() {
        return this.f34930a;
    }

    public String toString() {
        return "Class{" + getType() + '}';
    }
}
