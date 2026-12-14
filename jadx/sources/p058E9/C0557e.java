package p058E9;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p105I8.AbstractC0989i;
import p105I8.C0987g;
import p141L8.C1366G;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1380V;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: E9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0557e implements InterfaceC1367H {

    /* JADX INFO: renamed from: a */
    public static final C0557e f1833a = new C0557e();

    /* JADX INFO: renamed from: b */
    private static final C7922f f1834b;

    /* JADX INFO: renamed from: c */
    private static final List f1835c;

    /* JADX INFO: renamed from: d */
    private static final List f1836d;

    /* JADX INFO: renamed from: e */
    private static final Set f1837e;

    /* JADX INFO: renamed from: f */
    private static final Lazy f1838f;

    static {
        C7922f c7922fM34182k = C7922f.m34182k(EnumC0554b.ERROR_MODULE.m2233b());
        Intrinsics.checkNotNullExpressionValue(c7922fM34182k, "special(...)");
        f1834b = c7922fM34182k;
        f1835c = CollectionsKt.m34527m();
        f1836d = CollectionsKt.m34527m();
        f1837e = AbstractC7953V.m34364e();
        f1838f = AbstractC8202g.m35228a(C0556d.f1832a);
    }

    private C0557e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final C0987g m2260H() {
        return C0987g.f3053h.m3691a();
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: Z */
    public InterfaceC1380V mo2262Z(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        return null;
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: c0 */
    public boolean mo2264c0(InterfaceC1367H targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        return false;
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        return InterfaceC1548h.f5150g.m5836b();
    }

    @Override // p141L8.InterfaceC1369J
    public C7922f getName() {
        return m2270y0();
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo2265o() {
        return (AbstractC0989i) f1838f.getValue();
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: p0 */
    public List mo2266p0() {
        return f1836d;
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: r */
    public Collection mo2267r(C7919c fqName, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return CollectionsKt.m34527m();
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return null;
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: u0 */
    public Object mo2269u0(C1366G capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public C7922f m2270y0() {
        return f1834b;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: a */
    public InterfaceC1409m mo2263a() {
        return this;
    }
}
