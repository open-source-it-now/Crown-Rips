package p190P9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: P9.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1930B {

    /* JADX INFO: renamed from: a */
    public final Object f6884a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2011m f6885b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9350n f6886c;

    /* JADX INFO: renamed from: d */
    public final Object f6887d;

    /* JADX INFO: renamed from: e */
    public final Throwable f6888e;

    public C1930B(Object obj, InterfaceC2011m interfaceC2011m, InterfaceC9350n interfaceC9350n, Object obj2, Throwable th) {
        this.f6884a = obj;
        this.f6885b = interfaceC2011m;
        this.f6886c = interfaceC9350n;
        this.f6887d = obj2;
        this.f6888e = th;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C1930B m7483b(C1930B c1930b, Object obj, InterfaceC2011m interfaceC2011m, InterfaceC9350n interfaceC9350n, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = c1930b.f6884a;
        }
        if ((i10 & 2) != 0) {
            interfaceC2011m = c1930b.f6885b;
        }
        if ((i10 & 4) != 0) {
            interfaceC9350n = c1930b.f6886c;
        }
        if ((i10 & 8) != 0) {
            obj2 = c1930b.f6887d;
        }
        if ((i10 & 16) != 0) {
            th = c1930b.f6888e;
        }
        Throwable th2 = th;
        InterfaceC9350n interfaceC9350n2 = interfaceC9350n;
        return c1930b.m7484a(obj, interfaceC2011m, interfaceC9350n2, obj2, th2);
    }

    /* JADX INFO: renamed from: a */
    public final C1930B m7484a(Object obj, InterfaceC2011m interfaceC2011m, InterfaceC9350n interfaceC9350n, Object obj2, Throwable th) {
        return new C1930B(obj, interfaceC2011m, interfaceC9350n, obj2, th);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7485c() {
        return this.f6888e != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m7486d(C2017p c2017p, Throwable th) {
        InterfaceC2011m interfaceC2011m = this.f6885b;
        if (interfaceC2011m != null) {
            c2017p.m7826o(interfaceC2011m, th);
        }
        InterfaceC9350n interfaceC9350n = this.f6886c;
        if (interfaceC9350n != null) {
            c2017p.m7827p(interfaceC9350n, th, this.f6884a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1930B)) {
            return false;
        }
        C1930B c1930b = (C1930B) obj;
        return Intrinsics.m34617b(this.f6884a, c1930b.f6884a) && Intrinsics.m34617b(this.f6885b, c1930b.f6885b) && Intrinsics.m34617b(this.f6886c, c1930b.f6886c) && Intrinsics.m34617b(this.f6887d, c1930b.f6887d) && Intrinsics.m34617b(this.f6888e, c1930b.f6888e);
    }

    public int hashCode() {
        Object obj = this.f6884a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC2011m interfaceC2011m = this.f6885b;
        int iHashCode2 = (iHashCode + (interfaceC2011m == null ? 0 : interfaceC2011m.hashCode())) * 31;
        InterfaceC9350n interfaceC9350n = this.f6886c;
        int iHashCode3 = (iHashCode2 + (interfaceC9350n == null ? 0 : interfaceC9350n.hashCode())) * 31;
        Object obj2 = this.f6887d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f6888e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f6884a + ", cancelHandler=" + this.f6885b + ", onCancellation=" + this.f6886c + ", idempotentResume=" + this.f6887d + ", cancelCause=" + this.f6888e + ')';
    }

    public /* synthetic */ C1930B(Object obj, InterfaceC2011m interfaceC2011m, InterfaceC9350n interfaceC9350n, Object obj2, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC2011m, (i10 & 4) != 0 ? null : interfaceC9350n, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
