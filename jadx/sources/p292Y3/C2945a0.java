package p292Y3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: Y3.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2945a0 {

    /* JADX INFO: renamed from: b */
    private static final a f10523b = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f10524a;

    /* JADX INFO: renamed from: Y3.a0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2945a0(int i10) {
        this.f10524a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m11449b(C2945a0 c2945a0, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        c2945a0.m11450a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11450a(String method, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (str == null) {
            AbstractC1026a.m3946H("BridgelessReact", "ReactHost{%d}.%s", Integer.valueOf(this.f10524a), method);
        } else {
            AbstractC1026a.m3946H("BridgelessReact", "ReactHost{%d}.%s: %s", Integer.valueOf(this.f10524a), method, str);
        }
    }
}
