package p225S8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1393e;
import p237T8.InterfaceC2378b;
import p237T8.InterfaceC2379c;
import p449k9.C7922f;

/* JADX INFO: renamed from: S8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2320a {
    /* JADX INFO: renamed from: a */
    public static final void m9100a(InterfaceC2379c interfaceC2379c, InterfaceC2378b from, InterfaceC1393e scopeOwner, C7922f name) {
        Intrinsics.checkNotNullParameter(interfaceC2379c, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        if (interfaceC2379c == InterfaceC2379c.a.f8159a) {
            return;
        }
        from.mo9309a();
    }

    /* JADX INFO: renamed from: b */
    public static final void m9101b(InterfaceC2379c interfaceC2379c, InterfaceC2378b from, InterfaceC1373N scopeOwner, C7922f name) {
        Intrinsics.checkNotNullParameter(interfaceC2379c, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        String strM34147a = scopeOwner.mo5180d().m34147a();
        String strM34183b = name.m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        m9102c(interfaceC2379c, from, strM34147a, strM34183b);
    }

    /* JADX INFO: renamed from: c */
    public static final void m9102c(InterfaceC2379c interfaceC2379c, InterfaceC2378b from, String packageFqName, String name) {
        Intrinsics.checkNotNullParameter(interfaceC2379c, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        if (interfaceC2379c == InterfaceC2379c.a.f8159a) {
            return;
        }
        from.mo9309a();
    }
}
