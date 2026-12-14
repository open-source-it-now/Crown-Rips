package p359d9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: d9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6075s {

    /* JADX INFO: renamed from: a */
    public static final b f23005a = new b(null);

    /* JADX INFO: renamed from: b */
    private static final d f23006b = new d(EnumC9062e.BOOLEAN);

    /* JADX INFO: renamed from: c */
    private static final d f23007c = new d(EnumC9062e.CHAR);

    /* JADX INFO: renamed from: d */
    private static final d f23008d = new d(EnumC9062e.BYTE);

    /* JADX INFO: renamed from: e */
    private static final d f23009e = new d(EnumC9062e.SHORT);

    /* JADX INFO: renamed from: f */
    private static final d f23010f = new d(EnumC9062e.INT);

    /* JADX INFO: renamed from: g */
    private static final d f23011g = new d(EnumC9062e.FLOAT);

    /* JADX INFO: renamed from: h */
    private static final d f23012h = new d(EnumC9062e.LONG);

    /* JADX INFO: renamed from: i */
    private static final d f23013i = new d(EnumC9062e.DOUBLE);

    /* JADX INFO: renamed from: d9.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC6075s {

        /* JADX INFO: renamed from: j */
        private final AbstractC6075s f23014j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC6075s elementType) {
            super(null);
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            this.f23014j = elementType;
        }

        /* JADX INFO: renamed from: i */
        public final AbstractC6075s m25778i() {
            return this.f23014j;
        }
    }

    /* JADX INFO: renamed from: d9.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final d m25779a() {
            return AbstractC6075s.f23006b;
        }

        /* JADX INFO: renamed from: b */
        public final d m25780b() {
            return AbstractC6075s.f23008d;
        }

        /* JADX INFO: renamed from: c */
        public final d m25781c() {
            return AbstractC6075s.f23007c;
        }

        /* JADX INFO: renamed from: d */
        public final d m25782d() {
            return AbstractC6075s.f23013i;
        }

        /* JADX INFO: renamed from: e */
        public final d m25783e() {
            return AbstractC6075s.f23011g;
        }

        /* JADX INFO: renamed from: f */
        public final d m25784f() {
            return AbstractC6075s.f23010f;
        }

        /* JADX INFO: renamed from: g */
        public final d m25785g() {
            return AbstractC6075s.f23012h;
        }

        /* JADX INFO: renamed from: h */
        public final d m25786h() {
            return AbstractC6075s.f23009e;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: d9.s$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC6075s {

        /* JADX INFO: renamed from: j */
        private final String f23015j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String internalName) {
            super(null);
            Intrinsics.checkNotNullParameter(internalName, "internalName");
            this.f23015j = internalName;
        }

        /* JADX INFO: renamed from: i */
        public final String m25787i() {
            return this.f23015j;
        }
    }

    /* JADX INFO: renamed from: d9.s$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC6075s {

        /* JADX INFO: renamed from: j */
        private final EnumC9062e f23016j;

        public d(EnumC9062e enumC9062e) {
            super(null);
            this.f23016j = enumC9062e;
        }

        /* JADX INFO: renamed from: i */
        public final EnumC9062e m25788i() {
            return this.f23016j;
        }
    }

    public /* synthetic */ AbstractC6075s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public String toString() {
        return C6077u.f23017a.mo25789a(this);
    }

    private AbstractC6075s() {
    }
}
