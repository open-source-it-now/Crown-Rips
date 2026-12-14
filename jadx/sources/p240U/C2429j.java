package p240U;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1956O;
import p252V.C2615a;
import p252V.C2616b;

/* JADX INFO: renamed from: U.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2429j {

    /* JADX INFO: renamed from: a */
    public static final C2429j f8332a = new C2429j();

    private C2429j() {
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2428i m9393a(InterfaceC2413E storage, C2616b c2616b, List migrations, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC2424e c2615a = c2616b;
        if (c2616b == null) {
            c2615a = new C2615a();
        }
        return new C2430k(storage, CollectionsKt.m34519e(AbstractC2427h.f8314a.m9388b(migrations)), c2615a, scope);
    }
}
