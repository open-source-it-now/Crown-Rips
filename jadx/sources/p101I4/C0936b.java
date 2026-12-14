package p101I4;

import java.util.Map;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: I4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0936b extends AbstractC0940f {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1310a f2946a;

    /* JADX INFO: renamed from: b */
    private final Map f2947b;

    C0936b(InterfaceC1310a interfaceC1310a, Map map) {
        if (interfaceC1310a == null) {
            throw new NullPointerException("Null clock");
        }
        this.f2946a = interfaceC1310a;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f2947b = map;
    }

    @Override // p101I4.AbstractC0940f
    /* JADX INFO: renamed from: e */
    InterfaceC1310a mo3537e() {
        return this.f2946a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0940f) {
            AbstractC0940f abstractC0940f = (AbstractC0940f) obj;
            if (this.f2946a.equals(abstractC0940f.mo3537e()) && this.f2947b.equals(abstractC0940f.mo3538h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p101I4.AbstractC0940f
    /* JADX INFO: renamed from: h */
    Map mo3538h() {
        return this.f2947b;
    }

    public int hashCode() {
        return this.f2947b.hashCode() ^ ((this.f2946a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f2946a + ", values=" + this.f2947b + "}";
    }
}
