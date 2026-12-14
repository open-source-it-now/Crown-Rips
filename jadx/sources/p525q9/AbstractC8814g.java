package p525q9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8814g {

    /* JADX INFO: renamed from: a */
    private final Object f32985a;

    public AbstractC8814g(Object obj) {
        this.f32985a = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC0367S mo37692a(InterfaceC1367H interfaceC1367H);

    /* JADX INFO: renamed from: b */
    public Object mo37702b() {
        return this.f32985a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object objMo37702b = mo37702b();
        AbstractC8814g abstractC8814g = obj instanceof AbstractC8814g ? (AbstractC8814g) obj : null;
        return Intrinsics.m34617b(objMo37702b, abstractC8814g != null ? abstractC8814g.mo37702b() : null);
    }

    public int hashCode() {
        Object objMo37702b = mo37702b();
        if (objMo37702b != null) {
            return objMo37702b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(mo37702b());
    }
}
