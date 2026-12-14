package p347c9;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: c9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4128h {

    /* JADX INFO: renamed from: e */
    public static final a f16859e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C4128h f16860f = new C4128h(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a */
    private final EnumC4134k f16861a;

    /* JADX INFO: renamed from: b */
    private final EnumC4130i f16862b;

    /* JADX INFO: renamed from: c */
    private final boolean f16863c;

    /* JADX INFO: renamed from: d */
    private final boolean f16864d;

    /* JADX INFO: renamed from: c9.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4128h m18646a() {
            return C4128h.f16860f;
        }

        private a() {
        }
    }

    public C4128h(EnumC4134k enumC4134k, EnumC4130i enumC4130i, boolean z10, boolean z11) {
        this.f16861a = enumC4134k;
        this.f16862b = enumC4130i;
        this.f16863c = z10;
        this.f16864d = z11;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C4128h m18640c(C4128h c4128h, EnumC4134k enumC4134k, EnumC4130i enumC4130i, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC4134k = c4128h.f16861a;
        }
        if ((i10 & 2) != 0) {
            enumC4130i = c4128h.f16862b;
        }
        if ((i10 & 4) != 0) {
            z10 = c4128h.f16863c;
        }
        if ((i10 & 8) != 0) {
            z11 = c4128h.f16864d;
        }
        return c4128h.m18641b(enumC4134k, enumC4130i, z10, z11);
    }

    /* JADX INFO: renamed from: b */
    public final C4128h m18641b(EnumC4134k enumC4134k, EnumC4130i enumC4130i, boolean z10, boolean z11) {
        return new C4128h(enumC4134k, enumC4130i, z10, z11);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18642d() {
        return this.f16863c;
    }

    /* JADX INFO: renamed from: e */
    public final EnumC4130i m18643e() {
        return this.f16862b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4128h)) {
            return false;
        }
        C4128h c4128h = (C4128h) obj;
        return this.f16861a == c4128h.f16861a && this.f16862b == c4128h.f16862b && this.f16863c == c4128h.f16863c && this.f16864d == c4128h.f16864d;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC4134k m18644f() {
        return this.f16861a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m18645g() {
        return this.f16864d;
    }

    public int hashCode() {
        EnumC4134k enumC4134k = this.f16861a;
        int iHashCode = (enumC4134k == null ? 0 : enumC4134k.hashCode()) * 31;
        EnumC4130i enumC4130i = this.f16862b;
        return ((((iHashCode + (enumC4130i != null ? enumC4130i.hashCode() : 0)) * 31) + Boolean.hashCode(this.f16863c)) * 31) + Boolean.hashCode(this.f16864d);
    }

    public String toString() {
        return "JavaTypeQualifiers(nullability=" + this.f16861a + ", mutability=" + this.f16862b + ", definitelyNotNull=" + this.f16863c + ", isNullabilityQualifierForWarning=" + this.f16864d + ')';
    }

    public /* synthetic */ C4128h(EnumC4134k enumC4134k, EnumC4130i enumC4130i, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC4134k, enumC4130i, z10, (i10 & 8) != 0 ? false : z11);
    }
}
