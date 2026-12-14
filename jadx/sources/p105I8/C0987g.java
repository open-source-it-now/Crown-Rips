package p105I8;

import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p022B9.C0197f;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: I8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0987g extends AbstractC0989i {

    /* JADX INFO: renamed from: h */
    public static final a f3053h = new a(null);

    /* JADX INFO: renamed from: i */
    private static final Lazy f3054i = AbstractC8202g.m35228a(C0986f.f3052a);

    /* JADX INFO: renamed from: I8.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0987g m3691a() {
            return (C0987g) C0987g.f3054i.getValue();
        }

        private a() {
        }
    }

    public C0987g(boolean z10) {
        super(new C0197f("DefaultBuiltIns"));
        if (z10) {
            m3778f(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static final C0987g m3688G0() {
        return new C0987g(false, 1, null);
    }

    public /* synthetic */ C0987g(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }
}
