package p034C9;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0825d;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0839r;
import p154M9.C1569k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: C9.u0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0416u0 {

    /* JADX INFO: renamed from: a */
    private final boolean f1435a;

    /* JADX INFO: renamed from: b */
    private final boolean f1436b;

    /* JADX INFO: renamed from: c */
    private final boolean f1437c;

    /* JADX INFO: renamed from: d */
    private final boolean f1438d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0839r f1439e;

    /* JADX INFO: renamed from: f */
    private final AbstractC0407q f1440f;

    /* JADX INFO: renamed from: g */
    private final AbstractC0409r f1441g;

    /* JADX INFO: renamed from: h */
    private int f1442h;

    /* JADX INFO: renamed from: i */
    private boolean f1443i;

    /* JADX INFO: renamed from: j */
    private ArrayDeque f1444j;

    /* JADX INFO: renamed from: k */
    private Set f1445k;

    /* JADX INFO: renamed from: C9.u0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {

        /* JADX INFO: renamed from: C9.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9515a implements a {

            /* JADX INFO: renamed from: a */
            private boolean f1446a;

            @Override // p034C9.C0416u0.a
            /* JADX INFO: renamed from: a */
            public void mo1589a(Function0 block) {
                Intrinsics.checkNotNullParameter(block, "block");
                if (this.f1446a) {
                    return;
                }
                this.f1446a = ((Boolean) block.invoke()).booleanValue();
            }

            /* JADX INFO: renamed from: b */
            public final boolean m1590b() {
                return this.f1446a;
            }
        }

        /* JADX INFO: renamed from: a */
        void mo1589a(Function0 function0);
    }

    /* JADX INFO: renamed from: C9.u0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f1451e = AbstractC8800a.m37687a(m1591a());
    }

    /* JADX INFO: renamed from: C9.u0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c {

        /* JADX INFO: renamed from: C9.u0$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static abstract class a extends c {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: C9.u0$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f1452a = new b();

            private b() {
                super(null);
            }

            @Override // p034C9.C0416u0.c
            /* JADX INFO: renamed from: a */
            public InterfaceC0831j mo1592a(C0416u0 state, InterfaceC0830i type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.m1580j().mo1921H(type);
            }
        }

        /* JADX INFO: renamed from: C9.u0$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9516c extends c {

            /* JADX INFO: renamed from: a */
            public static final C9516c f1453a = new C9516c();

            private C9516c() {
                super(null);
            }

            @Override // p034C9.C0416u0.c
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ InterfaceC0831j mo1592a(C0416u0 c0416u0, InterfaceC0830i interfaceC0830i) {
                return (InterfaceC0831j) m1593b(c0416u0, interfaceC0830i);
            }

            /* JADX INFO: renamed from: b */
            public Void m1593b(C0416u0 state, InterfaceC0830i type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: renamed from: C9.u0$c$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class d extends c {

            /* JADX INFO: renamed from: a */
            public static final d f1454a = new d();

            private d() {
                super(null);
            }

            @Override // p034C9.C0416u0.c
            /* JADX INFO: renamed from: a */
            public InterfaceC0831j mo1592a(C0416u0 state, InterfaceC0830i type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.m1580j().mo1953j(type);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC0831j mo1592a(C0416u0 c0416u0, InterfaceC0830i interfaceC0830i);

        private c() {
        }
    }

    public C0416u0(boolean z10, boolean z11, boolean z12, boolean z13, InterfaceC0839r typeSystemContext, AbstractC0407q kotlinTypePreparator, AbstractC0409r kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f1435a = z10;
        this.f1436b = z11;
        this.f1437c = z12;
        this.f1438d = z13;
        this.f1439e = typeSystemContext;
        this.f1440f = kotlinTypePreparator;
        this.f1441g = kotlinTypeRefiner;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Boolean m1573d(C0416u0 c0416u0, InterfaceC0830i interfaceC0830i, InterfaceC0830i interfaceC0830i2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c0416u0.m1574c(interfaceC0830i, interfaceC0830i2, z10);
    }

    /* JADX INFO: renamed from: c */
    public Boolean m1574c(InterfaceC0830i subType, InterfaceC0830i superType, boolean z10) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m1575e() {
        ArrayDeque arrayDeque = this.f1444j;
        Intrinsics.m34619d(arrayDeque);
        arrayDeque.clear();
        Set set = this.f1445k;
        Intrinsics.m34619d(set);
        set.clear();
        this.f1443i = false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo1576f(InterfaceC0830i subType, InterfaceC0830i superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return true;
    }

    /* JADX INFO: renamed from: g */
    public b m1577g(InterfaceC0831j subType, InterfaceC0825d superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    /* JADX INFO: renamed from: h */
    public final ArrayDeque m1578h() {
        return this.f1444j;
    }

    /* JADX INFO: renamed from: i */
    public final Set m1579i() {
        return this.f1445k;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC0839r m1580j() {
        return this.f1439e;
    }

    /* JADX INFO: renamed from: k */
    public final void m1581k() {
        this.f1443i = true;
        if (this.f1444j == null) {
            this.f1444j = new ArrayDeque(4);
        }
        if (this.f1445k == null) {
            this.f1445k = C1569k.f5256c.m5894a();
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1582l(InterfaceC0830i type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f1438d && this.f1439e.mo1951i(type);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1583m() {
        return this.f1437c;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1584n() {
        return this.f1435a;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1585o() {
        return this.f1436b;
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC0830i m1586p(InterfaceC0830i type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f1440f.mo1546a(type);
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC0830i m1587q(InterfaceC0830i type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f1441g.mo1549a(type);
    }

    /* JADX INFO: renamed from: r */
    public boolean m1588r(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        a.C9515a c9515a = new a.C9515a();
        block.invoke(c9515a);
        return c9515a.m1590b();
    }
}
