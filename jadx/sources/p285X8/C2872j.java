package p285X8;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0192a;
import p141L8.InterfaceC1379U;
import p154M9.AbstractC1559a;
import p249U8.AbstractC2560t;
import p297Y8.C3006D;
import p336b9.InterfaceC4033u;
import p449k9.C7919c;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: X8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2872j implements InterfaceC1379U {

    /* JADX INFO: renamed from: a */
    private final C2873k f10294a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0192a f10295b;

    public C2872j(C2866d components) {
        Intrinsics.checkNotNullParameter(components, "components");
        C2873k c2873k = new C2873k(components, InterfaceC2878p.a.f10307a, AbstractC8202g.m35230c(null));
        this.f10294a = c2873k;
        this.f10295b = c2873k.m11230e().mo765b();
    }

    /* JADX INFO: renamed from: e */
    private final C3006D m11223e(C7919c c7919c) {
        InterfaceC4033u interfaceC4033uM9969a = AbstractC2560t.m9969a(this.f10294a.m11226a().m11194d(), c7919c, false, 2, null);
        if (interfaceC4033uM9969a == null) {
            return null;
        }
        return (C3006D) this.f10295b.mo757a(c7919c, new C2871i(this, interfaceC4033uM9969a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C3006D m11224f(C2872j c2872j, InterfaceC4033u interfaceC4033u) {
        return new C3006D(c2872j.f10294a, interfaceC4033u);
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: a */
    public boolean mo5187a(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return AbstractC2560t.m9969a(this.f10294a.m11226a().m11194d(), fqName, false, 2, null) == null;
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: b */
    public List mo5181b(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return CollectionsKt.m34531q(m11223e(fqName));
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: c */
    public void mo5188c(C7919c fqName, Collection packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        AbstractC1559a.m5851a(packageFragments, m11223e(fqName));
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public List mo5182r(C7919c fqName, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        C3006D c3006dM11223e = m11223e(fqName);
        List listM11625O0 = c3006dM11223e != null ? c3006dM11223e.m11625O0() : null;
        return listM11625O0 == null ? CollectionsKt.m34527m() : listM11625O0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f10294a.m11226a().m11203m();
    }
}
