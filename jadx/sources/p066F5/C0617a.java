package p066F5;

import java.lang.reflect.Type;
import p030C5.AbstractC0312a;
import p030C5.AbstractC0313b;

/* JADX INFO: renamed from: F5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0617a<T> {

    /* JADX INFO: renamed from: a */
    final Class f2113a;

    /* JADX INFO: renamed from: b */
    final Type f2114b;

    /* JADX INFO: renamed from: c */
    final int f2115c;

    C0617a(Type type) {
        Type typeM1171b = AbstractC0313b.m1171b((Type) AbstractC0312a.m1169b(type));
        this.f2114b = typeM1171b;
        this.f2113a = AbstractC0313b.m1180k(typeM1171b);
        this.f2115c = typeM1171b.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public static C0617a m2534a(Class cls) {
        return new C0617a(cls);
    }

    /* JADX INFO: renamed from: b */
    public static C0617a m2535b(Type type) {
        return new C0617a(type);
    }

    /* JADX INFO: renamed from: c */
    public final Class m2536c() {
        return this.f2113a;
    }

    /* JADX INFO: renamed from: d */
    public final Type m2537d() {
        return this.f2114b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0617a) && AbstractC0313b.m1175f(this.f2114b, ((C0617a) obj).f2114b);
    }

    public final int hashCode() {
        return this.f2115c;
    }

    public final String toString() {
        return AbstractC0313b.m1190u(this.f2114b);
    }
}
