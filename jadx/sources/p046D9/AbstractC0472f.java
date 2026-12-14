package p046D9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0358L0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0407q;
import p034C9.C0366Q;
import p034C9.C0370V;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p082G9.EnumC0823b;
import p082G9.InterfaceC0830i;
import p094H9.AbstractC0889d;
import p462l8.C8206k;
import p513p9.C8643c;

/* JADX INFO: renamed from: D9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0472f extends AbstractC0407q {

    /* JADX INFO: renamed from: D9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0472f {

        /* JADX INFO: renamed from: a */
        public static final a f1559a = new a();

        private a() {
        }
    }

    /* JADX INFO: renamed from: D9.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function1 {
        b(Object obj) {
            super(1, obj, AbstractC0472f.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC0360M0 invoke(InterfaceC0830i p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((AbstractC0472f) this.receiver).mo1546a(p10);
        }
    }

    /* JADX INFO: renamed from: c */
    private final AbstractC0382d0 m1865c(AbstractC0382d0 abstractC0382d0) {
        AbstractC0367S type;
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0382d0.mo1242L0();
        C0366Q c0366qM1400s = null;
        abstractC0360M0Mo1379O0 = null;
        AbstractC0360M0 abstractC0360M0Mo1379O0 = null;
        if (!(interfaceC0418v0Mo1242L0 instanceof C8643c)) {
            if (!(interfaceC0418v0Mo1242L0 instanceof C0366Q) || !abstractC0382d0.mo1243M0()) {
                return abstractC0382d0;
            }
            C0366Q c0366q = (C0366Q) interfaceC0418v0Mo1242L0;
            Collection collectionMo1399p = c0366q.mo1399p();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo1399p, 10));
            Iterator it = collectionMo1399p.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                arrayList.add(AbstractC0889d.m3399B((AbstractC0367S) it.next()));
                z10 = true;
            }
            if (z10) {
                AbstractC0367S abstractC0367SM1395i = c0366q.m1395i();
                c0366qM1400s = new C0366Q(arrayList).m1400s(abstractC0367SM1395i != null ? AbstractC0889d.m3399B(abstractC0367SM1395i) : null);
            }
            if (c0366qM1400s != null) {
                c0366q = c0366qM1400s;
            }
            return c0366q.m1394g();
        }
        C8643c c8643c = (C8643c) interfaceC0418v0Mo1242L0;
        InterfaceC0338B0 interfaceC0338B0Mo1893b = c8643c.mo1893b();
        if (interfaceC0338B0Mo1893b.mo1267b() != EnumC0362N0.IN_VARIANCE) {
            interfaceC0338B0Mo1893b = null;
        }
        if (interfaceC0338B0Mo1893b != null && (type = interfaceC0338B0Mo1893b.getType()) != null) {
            abstractC0360M0Mo1379O0 = type.mo1379O0();
        }
        AbstractC0360M0 abstractC0360M0 = abstractC0360M0Mo1379O0;
        if (c8643c.m37201d() == null) {
            InterfaceC0338B0 interfaceC0338B0Mo1893b2 = c8643c.mo1893b();
            Collection collectionMo1399p2 = c8643c.mo1399p();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(collectionMo1399p2, 10));
            Iterator it2 = collectionMo1399p2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((AbstractC0367S) it2.next()).mo1379O0());
            }
            c8643c.m37203f(new C0480n(interfaceC0338B0Mo1893b2, arrayList2, null, 4, null));
        }
        EnumC0823b enumC0823b = EnumC0823b.FOR_SUBTYPING;
        C0480n c0480nM37201d = c8643c.m37201d();
        Intrinsics.m34619d(c0480nM37201d);
        return new C0475i(enumC0823b, c0480nM37201d, abstractC0360M0, abstractC0382d0.mo1241K0(), abstractC0382d0.mo1243M0(), false, 32, null);
    }

    @Override // p034C9.AbstractC0407q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC0360M0 mo1546a(InterfaceC0830i type) {
        AbstractC0360M0 abstractC0360M0M1406e;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof AbstractC0367S)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AbstractC0360M0 abstractC0360M0Mo1379O0 = ((AbstractC0367S) type).mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0382d0) {
            abstractC0360M0M1406e = m1865c((AbstractC0382d0) abstractC0360M0Mo1379O0);
        } else {
            if (!(abstractC0360M0Mo1379O0 instanceof AbstractC0351I)) {
                throw new C8206k();
            }
            AbstractC0351I abstractC0351I = (AbstractC0351I) abstractC0360M0Mo1379O0;
            AbstractC0382d0 abstractC0382d0M1865c = m1865c(abstractC0351I.m1332T0());
            AbstractC0382d0 abstractC0382d0M1865c2 = m1865c(abstractC0351I.m1333U0());
            abstractC0360M0M1406e = (abstractC0382d0M1865c == abstractC0351I.m1332T0() && abstractC0382d0M1865c2 == abstractC0351I.m1333U0()) ? abstractC0360M0Mo1379O0 : C0370V.m1406e(abstractC0382d0M1865c, abstractC0382d0M1865c2);
        }
        return AbstractC0358L0.m1375c(abstractC0360M0M1406e, abstractC0360M0Mo1379O0, new b(this));
    }
}
