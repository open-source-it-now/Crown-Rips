package p093H8;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8006B;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1400h0;
import p249U8.AbstractC2528I;
import p249U8.C2527H;
import p359d9.InterfaceC6080x;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: H8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0885a {

    /* JADX INFO: renamed from: a */
    public static final C0885a f2843a = new C0885a();

    /* JADX INFO: renamed from: b */
    private static final Set f2844b;

    /* JADX INFO: renamed from: c */
    private static final C7918b f2845c;

    static {
        List listP = CollectionsKt.m34530p(AbstractC2528I.f8992a, AbstractC2528I.f9003l, AbstractC2528I.f9004m, AbstractC2528I.f8995d, AbstractC2528I.f8997f, AbstractC2528I.f9000i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C7918b.a aVar = C7918b.f30495d;
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(aVar.m34146c((C7919c) it.next()));
        }
        f2844b = linkedHashSet;
        C7918b.a aVar2 = C7918b.f30495d;
        C7919c REPEATABLE_ANNOTATION = AbstractC2528I.f9001j;
        Intrinsics.checkNotNullExpressionValue(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f2845c = aVar2.m34146c(REPEATABLE_ANNOTATION);
    }

    private C0885a() {
    }

    /* JADX INFO: renamed from: a */
    public final C7918b m3393a() {
        return f2845c;
    }

    /* JADX INFO: renamed from: b */
    public final Set m3394b() {
        return f2844b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3395c(InterfaceC6080x klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        C8006B c8006b = new C8006B();
        klass.mo8080b(new a(c8006b), null);
        return c8006b.f30722a;
    }

    /* JADX INFO: renamed from: H8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC6080x.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C8006B f2846a;

        a(C8006B c8006b) {
            this.f2846a = c8006b;
        }

        @Override // p359d9.InterfaceC6080x.c
        /* JADX INFO: renamed from: b */
        public InterfaceC6080x.a mo3397b(C7918b classId, InterfaceC1400h0 source) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(source, "source");
            if (!Intrinsics.m34617b(classId, C2527H.f8987a.m9824a())) {
                return null;
            }
            this.f2846a.f30722a = true;
            return null;
        }

        @Override // p359d9.InterfaceC6080x.c
        /* JADX INFO: renamed from: a */
        public void mo3396a() {
        }
    }
}
