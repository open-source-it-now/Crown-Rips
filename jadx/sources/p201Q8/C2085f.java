package p201Q8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p213R8.AbstractC2182f;
import p359d9.InterfaceC6080x;
import p372e9.C6200a;
import p372e9.C6201b;
import p449k9.C7918b;

/* JADX INFO: renamed from: Q8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2085f implements InterfaceC6080x {

    /* JADX INFO: renamed from: c */
    public static final a f7213c = new a(null);

    /* JADX INFO: renamed from: a */
    private final Class f7214a;

    /* JADX INFO: renamed from: b */
    private final C6200a f7215b;

    /* JADX INFO: renamed from: Q8.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2085f m8085a(Class klass) {
            Intrinsics.checkNotNullParameter(klass, "klass");
            C6201b c6201b = new C6201b();
            C2082c.f7211a.m8073b(klass, c6201b);
            C6200a c6200aM26579n = c6201b.m26579n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (c6200aM26579n == null) {
                return null;
            }
            return new C2085f(klass, c6200aM26579n, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ C2085f(Class cls, C6200a c6200a, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, c6200a);
    }

    @Override // p359d9.InterfaceC6080x
    /* JADX INFO: renamed from: a */
    public String mo8079a() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f7214a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(StringsKt.m35008D(name, '.', '/', false, 4, null));
        sb2.append(".class");
        return sb2.toString();
    }

    @Override // p359d9.InterfaceC6080x
    /* JADX INFO: renamed from: b */
    public void mo8080b(InterfaceC6080x.c visitor, byte[] bArr) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        C2082c.f7211a.m8073b(this.f7214a, visitor);
    }

    @Override // p359d9.InterfaceC6080x
    /* JADX INFO: renamed from: c */
    public void mo8081c(InterfaceC6080x.d visitor, byte[] bArr) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        C2082c.f7211a.m8074i(this.f7214a, visitor);
    }

    @Override // p359d9.InterfaceC6080x
    /* JADX INFO: renamed from: d */
    public C6200a mo8082d() {
        return this.f7215b;
    }

    /* JADX INFO: renamed from: e */
    public final Class m8083e() {
        return this.f7214a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2085f) && Intrinsics.m34617b(this.f7214a, ((C2085f) obj).f7214a);
    }

    @Override // p359d9.InterfaceC6080x
    /* JADX INFO: renamed from: g */
    public C7918b mo8084g() {
        return AbstractC2182f.m8276e(this.f7214a);
    }

    public int hashCode() {
        return this.f7214a.hashCode();
    }

    public String toString() {
        return C2085f.class.getName() + ": " + this.f7214a;
    }

    private C2085f(Class cls, C6200a c6200a) {
        this.f7214a = cls;
        this.f7215b = c6200a;
    }
}
