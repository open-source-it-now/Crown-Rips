package p034C9;

import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p153M8.AbstractC1550j;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0411s extends AbstractC0406p0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1548h f1429a;

    public C0411s(InterfaceC1548h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.f1429a = annotations;
    }

    @Override // p034C9.AbstractC0406p0
    /* JADX INFO: renamed from: b */
    public InterfaceC8064d mo1544b() {
        return C8010F.m34599b(C0411s.class);
    }

    @Override // p034C9.AbstractC0406p0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0411s mo1543a(C0411s c0411s) {
        return c0411s == null ? this : new C0411s(AbstractC1550j.m5840a(this.f1429a, c0411s.f1429a));
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC1548h m1562e() {
        return this.f1429a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0411s) {
            return Intrinsics.m34617b(((C0411s) obj).f1429a, this.f1429a);
        }
        return false;
    }

    @Override // p034C9.AbstractC0406p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0411s mo1545c(C0411s c0411s) {
        if (Intrinsics.m34617b(c0411s, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f1429a.hashCode();
    }
}
