package p034C9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.E0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0344E0 {

    /* JADX INFO: renamed from: a */
    public static final b f1304a = new b(null);

    /* JADX INFO: renamed from: b */
    public static final AbstractC0344E0 f1305b = new a();

    /* JADX INFO: renamed from: C9.E0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0344E0 {
        a() {
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ InterfaceC0338B0 mo1276e(AbstractC0367S abstractC0367S) {
            return (InterfaceC0338B0) m1284i(abstractC0367S);
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: f */
        public boolean mo1277f() {
            return true;
        }

        /* JADX INFO: renamed from: i */
        public Void m1284i(AbstractC0367S key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    /* JADX INFO: renamed from: C9.E0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: C9.E0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC0344E0 {
        c() {
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: a */
        public boolean mo1273a() {
            return false;
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: b */
        public boolean mo1274b() {
            return false;
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: d */
        public InterfaceC1548h mo1275d(InterfaceC1548h annotations) {
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            return AbstractC0344E0.this.mo1275d(annotations);
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: e */
        public InterfaceC0338B0 mo1276e(AbstractC0367S key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return AbstractC0344E0.this.mo1276e(key);
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: f */
        public boolean mo1277f() {
            return AbstractC0344E0.this.mo1277f();
        }

        @Override // p034C9.AbstractC0344E0
        /* JADX INFO: renamed from: g */
        public AbstractC0367S mo1278g(AbstractC0367S topLevelType, EnumC0362N0 position) {
            Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
            Intrinsics.checkNotNullParameter(position, "position");
            return AbstractC0344E0.this.mo1278g(topLevelType, position);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo1273a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo1274b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final C0348G0 m1282c() {
        C0348G0 c0348g0M1303g = C0348G0.m1303g(this);
        Intrinsics.checkNotNullExpressionValue(c0348g0M1303g, "create(...)");
        return c0348g0M1303g;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1548h mo1275d(InterfaceC1548h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations;
    }

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC0338B0 mo1276e(AbstractC0367S abstractC0367S);

    /* JADX INFO: renamed from: f */
    public boolean mo1277f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC0367S mo1278g(AbstractC0367S topLevelType, EnumC0362N0 position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return topLevelType;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC0344E0 m1283h() {
        return new c();
    }
}
