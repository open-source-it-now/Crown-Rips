package p058E9;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1399h;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;
import p586v9.C9255d;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: E9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0559g implements InterfaceC9262k {

    /* JADX INFO: renamed from: b */
    private final EnumC0560h f1840b;

    /* JADX INFO: renamed from: c */
    private final String f1841c;

    public C0559g(EnumC0560h kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f1840b = kind;
        String strM2290b = kind.m2290b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM2290b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.f1841c = str;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        return AbstractC7953V.m34364e();
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        return AbstractC7953V.m34364e();
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        String str = String.format(EnumC0554b.ERROR_CLASS.m2233b(), Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        C7922f c7922fM34182k = C7922f.m34182k(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34182k, "special(...)");
        return new C0553a(c7922fM34182k);
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return CollectionsKt.m34527m();
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return AbstractC7953V.m34364e();
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return AbstractC7953V.m34363d(new C0555c(C0564l.f1952a.m2310h()));
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return C0564l.f1952a.m2312j();
    }

    /* JADX INFO: renamed from: j */
    protected final String m2288j() {
        return this.f1841c;
    }

    public String toString() {
        return "ErrorScope{" + this.f1841c + '}';
    }
}
