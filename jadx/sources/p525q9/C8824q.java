package p525q9;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0346F0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1399h;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: q9.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8824q implements InterfaceC0418v0 {

    /* JADX INFO: renamed from: f */
    public static final a f32994f = new a(null);

    /* JADX INFO: renamed from: a */
    private final long f32995a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1367H f32996b;

    /* JADX INFO: renamed from: c */
    private final Set f32997c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0382d0 f32998d;

    /* JADX INFO: renamed from: e */
    private final Lazy f32999e;

    /* JADX INFO: renamed from: q9.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: q9.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private enum EnumC9637a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;


            /* JADX INFO: renamed from: d */
            private static final /* synthetic */ EnumEntries f33003d = AbstractC8800a.m37687a(m37731a());
        }

        /* JADX INFO: renamed from: q9.q$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f33004a;

            static {
                int[] iArr = new int[EnumC9637a.values().length];
                try {
                    iArr[EnumC9637a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC9637a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f33004a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final AbstractC0382d0 m37726a(Collection collection, EnumC9637a enumC9637a) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) it.next();
                next = C8824q.f32994f.m37727c((AbstractC0382d0) next, abstractC0382d0, enumC9637a);
            }
            return (AbstractC0382d0) next;
        }

        /* JADX INFO: renamed from: c */
        private final AbstractC0382d0 m37727c(AbstractC0382d0 abstractC0382d0, AbstractC0382d0 abstractC0382d1, EnumC9637a enumC9637a) {
            if (abstractC0382d0 != null && abstractC0382d1 != null) {
                InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0382d0.mo1242L0();
                InterfaceC0418v0 interfaceC0418v0Mo1242L1 = abstractC0382d1.mo1242L0();
                boolean z10 = interfaceC0418v0Mo1242L0 instanceof C8824q;
                if (z10 && (interfaceC0418v0Mo1242L1 instanceof C8824q)) {
                    return m37729e((C8824q) interfaceC0418v0Mo1242L0, (C8824q) interfaceC0418v0Mo1242L1, enumC9637a);
                }
                if (z10) {
                    return m37728d((C8824q) interfaceC0418v0Mo1242L0, abstractC0382d1);
                }
                if (interfaceC0418v0Mo1242L1 instanceof C8824q) {
                    return m37728d((C8824q) interfaceC0418v0Mo1242L1, abstractC0382d0);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        private final AbstractC0382d0 m37728d(C8824q c8824q, AbstractC0382d0 abstractC0382d0) {
            if (c8824q.m37725g().contains(abstractC0382d0)) {
                return abstractC0382d0;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        private final AbstractC0382d0 m37729e(C8824q c8824q, C8824q c8824q2, EnumC9637a enumC9637a) {
            Set setO0;
            int i10 = b.f33004a[enumC9637a.ordinal()];
            if (i10 == 1) {
                setO0 = CollectionsKt.m34293o0(c8824q.m37725g(), c8824q2.m37725g());
            } else {
                if (i10 != 2) {
                    throw new C8206k();
                }
                setO0 = CollectionsKt.m34274Z0(c8824q.m37725g(), c8824q2.m37725g());
            }
            return C0370V.m1407f(C0410r0.f1427b.m1560k(), new C8824q(c8824q.f32995a, c8824q.f32996b, setO0, null), false);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC0382d0 m37730b(Collection types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return m37726a(types, EnumC9637a.INTERSECTION_TYPE);
        }

        private a() {
        }
    }

    public /* synthetic */ C8824q(long j10, InterfaceC1367H interfaceC1367H, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, interfaceC1367H, set);
    }

    /* JADX INFO: renamed from: h */
    private final List m37720h() {
        return (List) this.f32999e.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m37721i() {
        Collection collectionM37740a = AbstractC8829v.m37740a(this.f32996b);
        if (collectionM37740a != null && collectionM37740a.isEmpty()) {
            return true;
        }
        Iterator it = collectionM37740a.iterator();
        while (it.hasNext()) {
            if (this.f32997c.contains((AbstractC0367S) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final List m37722j(C8824q c8824q) {
        AbstractC0382d0 abstractC0382d0Mo180s = c8824q.mo1398o().m3795y().mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        List listS = CollectionsKt.m34533s(AbstractC0346F0.m1292f(abstractC0382d0Mo180s, CollectionsKt.m34519e(new C0342D0(EnumC0362N0.IN_VARIANCE, c8824q.f32998d)), null, 2, null));
        if (!c8824q.m37721i()) {
            listS.add(c8824q.mo1398o().m3767M());
        }
        return listS;
    }

    /* JADX INFO: renamed from: k */
    private final String m37723k() {
        return '[' + CollectionsKt.m34297s0(this.f32997c, ",", null, null, 0, null, C8823p.f32993a, 30, null) + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final CharSequence m37724l(AbstractC0367S it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: a */
    public InterfaceC0418v0 mo1392a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final Set m37725g() {
        return this.f32997c;
    }

    @Override // p034C9.InterfaceC0418v0
    public List getParameters() {
        return CollectionsKt.m34527m();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo1398o() {
        return this.f32996b.mo2265o();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: p */
    public Collection mo1399p() {
        return m37720h();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: q */
    public InterfaceC1399h mo267q() {
        return null;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: r */
    public boolean mo268r() {
        return false;
    }

    public String toString() {
        return "IntegerLiteralType" + m37723k();
    }

    private C8824q(long j10, InterfaceC1367H interfaceC1367H, Set set) {
        this.f32998d = C0370V.m1407f(C0410r0.f1427b.m1560k(), this, false);
        this.f32999e = AbstractC8202g.m35228a(new C8822o(this));
        this.f32995a = j10;
        this.f32996b = interfaceC1367H;
        this.f32997c = set;
    }
}
