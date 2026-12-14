package p058E9;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p034C9.C0410r0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: E9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0561i extends AbstractC0382d0 {

    /* JADX INFO: renamed from: b */
    private final InterfaceC0418v0 f1855b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC9262k f1856c;

    /* JADX INFO: renamed from: d */
    private final EnumC0563k f1857d;

    /* JADX INFO: renamed from: e */
    private final List f1858e;

    /* JADX INFO: renamed from: f */
    private final boolean f1859f;

    /* JADX INFO: renamed from: i */
    private final String[] f1860i;

    /* JADX INFO: renamed from: n */
    private final String f1861n;

    public /* synthetic */ C0561i(InterfaceC0418v0 interfaceC0418v0, InterfaceC9262k interfaceC9262k, EnumC0563k enumC0563k, List list, boolean z10, String[] strArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0418v0, interfaceC9262k, enumC0563k, (i10 & 8) != 0 ? CollectionsKt.m34527m() : list, (i10 & 16) != 0 ? false : z10, strArr);
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: J0 */
    public List mo1240J0() {
        return this.f1858e;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return C0410r0.f1427b.m1560k();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: L0 */
    public InterfaceC0418v0 mo1242L0() {
        return this.f1855b;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return this.f1859f;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1262P0(boolean z10) {
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = mo1242L0();
        InterfaceC9262k interfaceC9262kMo1249p = mo1249p();
        EnumC0563k enumC0563k = this.f1857d;
        List listMo1240J0 = mo1240J0();
        String[] strArr = this.f1860i;
        return new C0561i(interfaceC0418v0Mo1242L0, interfaceC9262kMo1249p, enumC0563k, listMo1240J0, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }

    /* JADX INFO: renamed from: U0 */
    public final String m2291U0() {
        return this.f1861n;
    }

    /* JADX INFO: renamed from: V0 */
    public final EnumC0563k m2292V0() {
        return this.f1857d;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C0561i mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX INFO: renamed from: X0 */
    public final C0561i m2294X0(List newArguments) {
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = mo1242L0();
        InterfaceC9262k interfaceC9262kMo1249p = mo1249p();
        EnumC0563k enumC0563k = this.f1857d;
        boolean zMo1243M0 = mo1243M0();
        String[] strArr = this.f1860i;
        return new C0561i(interfaceC0418v0Mo1242L0, interfaceC9262kMo1249p, enumC0563k, newArguments, zMo1243M0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        return this.f1856c;
    }

    public C0561i(InterfaceC0418v0 constructor, InterfaceC9262k memberScope, EnumC0563k kind, List arguments, boolean z10, String... formatParams) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f1855b = constructor;
        this.f1856c = memberScope;
        this.f1857d = kind;
        this.f1858e = arguments;
        this.f1859f = z10;
        this.f1860i = formatParams;
        C8014J c8014j = C8014J.f30729a;
        String strM2298b = kind.m2298b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM2298b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.f1861n = str;
    }
}
