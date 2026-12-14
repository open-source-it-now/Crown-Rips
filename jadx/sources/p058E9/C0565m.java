package p058E9;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1399h;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;
import p586v9.C9255d;

/* JADX INFO: renamed from: E9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0565m extends C0559g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0565m(EnumC0560h kind, String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
    }

    @Override // p058E9.C0559g, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        throw new IllegalStateException();
    }

    @Override // p058E9.C0559g, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        throw new IllegalStateException();
    }

    @Override // p058E9.C0559g, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(m2288j() + ", required name: " + name);
    }

    @Override // p058E9.C0559g, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        throw new IllegalStateException(m2288j());
    }

    @Override // p058E9.C0559g, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        throw new IllegalStateException();
    }

    @Override // p058E9.C0559g, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: h */
    public Set mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(m2288j() + ", required name: " + name);
    }

    @Override // p058E9.C0559g, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: i */
    public Set mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(m2288j() + ", required name: " + name);
    }

    @Override // p058E9.C0559g
    public String toString() {
        return "ThrowingScope{" + m2288j() + '}';
    }
}
