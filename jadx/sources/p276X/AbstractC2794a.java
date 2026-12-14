package p276X;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p009A8.InterfaceC0041c;
import p190P9.AbstractC1958P;
import p190P9.AbstractC1972W0;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p252V.C2616b;

/* JADX INFO: renamed from: X.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2794a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: X.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f9976a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke(Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return CollectionsKt.m34527m();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0041c m10830a(String name, C2616b c2616b, Function1 produceMigrations, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new C2796c(name, c2616b, produceMigrations, scope);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC0041c m10831b(String str, C2616b c2616b, Function1 function1, InterfaceC1956O interfaceC1956O, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c2616b = null;
        }
        if ((i10 & 4) != 0) {
            function1 = a.f9976a;
        }
        if ((i10 & 8) != 0) {
            interfaceC1956O = AbstractC1958P.m7654a(C1995f0.m7739b().plus(AbstractC1972W0.m7680b(null, 1, null)));
        }
        return m10830a(str, c2616b, function1, interfaceC1956O);
    }
}
