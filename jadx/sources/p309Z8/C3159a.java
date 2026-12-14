package p309Z8;

import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0347G;
import p034C9.AbstractC0382d0;
import p034C9.EnumC0352I0;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: Z8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3159a extends AbstractC0347G {

    /* JADX INFO: renamed from: d */
    private final EnumC0352I0 f11265d;

    /* JADX INFO: renamed from: e */
    private final EnumC3161c f11266e;

    /* JADX INFO: renamed from: f */
    private final boolean f11267f;

    /* JADX INFO: renamed from: g */
    private final boolean f11268g;

    /* JADX INFO: renamed from: h */
    private final Set f11269h;

    /* JADX INFO: renamed from: i */
    private final AbstractC0382d0 f11270i;

    public /* synthetic */ C3159a(EnumC0352I0 enumC0352I0, EnumC3161c enumC3161c, boolean z10, boolean z11, Set set, AbstractC0382d0 abstractC0382d0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0352I0, (i10 & 2) != 0 ? EnumC3161c.INFLEXIBLE : enumC3161c, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, (i10 & 32) != 0 ? null : abstractC0382d0);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ C3159a m12297f(C3159a c3159a, EnumC0352I0 enumC0352I0, EnumC3161c enumC3161c, boolean z10, boolean z11, Set set, AbstractC0382d0 abstractC0382d0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC0352I0 = c3159a.f11265d;
        }
        if ((i10 & 2) != 0) {
            enumC3161c = c3159a.f11266e;
        }
        if ((i10 & 4) != 0) {
            z10 = c3159a.f11267f;
        }
        if ((i10 & 8) != 0) {
            z11 = c3159a.f11268g;
        }
        if ((i10 & 16) != 0) {
            set = c3159a.f11269h;
        }
        if ((i10 & 32) != 0) {
            abstractC0382d0 = c3159a.f11270i;
        }
        Set set2 = set;
        AbstractC0382d0 abstractC0382d1 = abstractC0382d0;
        return c3159a.m12298e(enumC0352I0, enumC3161c, z10, z11, set2, abstractC0382d1);
    }

    @Override // p034C9.AbstractC0347G
    /* JADX INFO: renamed from: a */
    public AbstractC0382d0 mo1293a() {
        return this.f11270i;
    }

    @Override // p034C9.AbstractC0347G
    /* JADX INFO: renamed from: b */
    public EnumC0352I0 mo1294b() {
        return this.f11265d;
    }

    @Override // p034C9.AbstractC0347G
    /* JADX INFO: renamed from: c */
    public Set mo1295c() {
        return this.f11269h;
    }

    /* JADX INFO: renamed from: e */
    public final C3159a m12298e(EnumC0352I0 howThisTypeIsUsed, EnumC3161c flexibility, boolean z10, boolean z11, Set set, AbstractC0382d0 abstractC0382d0) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return new C3159a(howThisTypeIsUsed, flexibility, z10, z11, set, abstractC0382d0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3159a)) {
            return false;
        }
        C3159a c3159a = (C3159a) obj;
        return Intrinsics.m34617b(c3159a.mo1293a(), mo1293a()) && c3159a.mo1294b() == mo1294b() && c3159a.f11266e == this.f11266e && c3159a.f11267f == this.f11267f && c3159a.f11268g == this.f11268g;
    }

    /* JADX INFO: renamed from: g */
    public final EnumC3161c m12299g() {
        return this.f11266e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12300h() {
        return this.f11268g;
    }

    @Override // p034C9.AbstractC0347G
    public int hashCode() {
        AbstractC0382d0 abstractC0382d0Mo1293a = mo1293a();
        int iHashCode = abstractC0382d0Mo1293a != null ? abstractC0382d0Mo1293a.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + mo1294b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f11266e.hashCode();
        int i10 = iHashCode3 + (iHashCode3 * 31) + (this.f11267f ? 1 : 0);
        return i10 + (i10 * 31) + (this.f11268g ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12301i() {
        return this.f11267f;
    }

    /* JADX INFO: renamed from: j */
    public final C3159a m12302j(boolean z10) {
        return m12297f(this, null, null, z10, false, null, null, 59, null);
    }

    /* JADX INFO: renamed from: k */
    public C3159a m12303k(AbstractC0382d0 abstractC0382d0) {
        return m12297f(this, null, null, false, false, null, abstractC0382d0, 31, null);
    }

    /* JADX INFO: renamed from: l */
    public final C3159a m12304l(EnumC3161c flexibility) {
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return m12297f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // p034C9.AbstractC0347G
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3159a mo1296d(InterfaceC1410m0 typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return m12297f(this, null, null, false, false, mo1295c() != null ? AbstractC7953V.m34373n(mo1295c(), typeParameter) : AbstractC7953V.m34363d(typeParameter), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f11265d + ", flexibility=" + this.f11266e + ", isRaw=" + this.f11267f + ", isForAnnotationParameter=" + this.f11268g + ", visitedTypeParameters=" + this.f11269h + ", defaultType=" + this.f11270i + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3159a(EnumC0352I0 howThisTypeIsUsed, EnumC3161c flexibility, boolean z10, boolean z11, Set set, AbstractC0382d0 abstractC0382d0) {
        super(howThisTypeIsUsed, set, abstractC0382d0);
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        this.f11265d = howThisTypeIsUsed;
        this.f11266e = flexibility;
        this.f11267f = z10;
        this.f11268g = z11;
        this.f11269h = set;
        this.f11270i = abstractC0382d0;
    }
}
