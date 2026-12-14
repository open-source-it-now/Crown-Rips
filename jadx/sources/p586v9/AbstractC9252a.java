package p586v9;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1399h;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;

/* JADX INFO: renamed from: v9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9252a implements InterfaceC9262k {
    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return mo39694i().mo256a(name, location);
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        return mo39694i().mo292b();
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return mo39694i().mo257c(name, location);
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        return mo39694i().mo293d();
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return mo39694i().mo153e(name, location);
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return mo39694i().mo154f(kindFilter, nameFilter);
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return mo39694i().mo294g();
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC9262k m39693h() {
        if (!(mo39694i() instanceof AbstractC9252a)) {
            return mo39694i();
        }
        InterfaceC9262k interfaceC9262kMo39694i = mo39694i();
        Intrinsics.m34620e(interfaceC9262kMo39694i, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((AbstractC9252a) interfaceC9262kMo39694i).m39693h();
    }

    /* JADX INFO: renamed from: i */
    protected abstract InterfaceC9262k mo39694i();
}
