package p034C9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0341D extends AbstractC0344E0 {

    /* JADX INFO: renamed from: e */
    public static final a f1299e = new a(null);

    /* JADX INFO: renamed from: c */
    private final AbstractC0344E0 f1300c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0344E0 f1301d;

    /* JADX INFO: renamed from: C9.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC0344E0 m1279a(AbstractC0344E0 first, AbstractC0344E0 second) {
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(second, "second");
            if (first.mo1277f()) {
                return second;
            }
            return second.mo1277f() ? first : new C0341D(first, second, null);
        }

        private a() {
        }
    }

    public /* synthetic */ C0341D(AbstractC0344E0 abstractC0344E0, AbstractC0344E0 abstractC0344E1, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0344E0, abstractC0344E1);
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC0344E0 m1272i(AbstractC0344E0 abstractC0344E0, AbstractC0344E0 abstractC0344E1) {
        return f1299e.m1279a(abstractC0344E0, abstractC0344E1);
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: a */
    public boolean mo1273a() {
        return this.f1300c.mo1273a() || this.f1301d.mo1273a();
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: b */
    public boolean mo1274b() {
        return this.f1300c.mo1274b() || this.f1301d.mo1274b();
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: d */
    public InterfaceC1548h mo1275d(InterfaceC1548h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f1301d.mo1275d(this.f1300c.mo1275d(annotations));
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: e */
    public InterfaceC0338B0 mo1276e(AbstractC0367S key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC0338B0 interfaceC0338B0Mo1276e = this.f1300c.mo1276e(key);
        return interfaceC0338B0Mo1276e == null ? this.f1301d.mo1276e(key) : interfaceC0338B0Mo1276e;
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: f */
    public boolean mo1277f() {
        return false;
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: g */
    public AbstractC0367S mo1278g(AbstractC0367S topLevelType, EnumC0362N0 position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f1301d.mo1278g(this.f1300c.mo1278g(topLevelType, position), position);
    }

    private C0341D(AbstractC0344E0 abstractC0344E0, AbstractC0344E0 abstractC0344E1) {
        this.f1300c = abstractC0344E0;
        this.f1301d = abstractC0344E1;
    }
}
