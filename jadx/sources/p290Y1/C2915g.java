package p290Y1;

import android.content.Context;
import java.util.Set;
import p074G1.C0779i;
import p098I1.InterfaceC0927n;
import p147M2.C1510t;
import p147M2.C1515y;
import p329b2.AbstractC3979a;

/* JADX INFO: renamed from: Y1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2915g implements InterfaceC0927n {

    /* JADX INFO: renamed from: a */
    private final Context f10458a;

    /* JADX INFO: renamed from: b */
    private final C1510t f10459b;

    /* JADX INFO: renamed from: c */
    private final C2916h f10460c;

    /* JADX INFO: renamed from: d */
    private final Set f10461d;

    /* JADX INFO: renamed from: e */
    private final Set f10462e;

    public C2915g(Context context, C2910b c2910b) {
        this(context, C1515y.m5738l(), c2910b);
    }

    @Override // p098I1.InterfaceC0927n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2914f get() {
        return new C2914f(this.f10458a, this.f10460c, this.f10459b, this.f10461d, this.f10462e).m11430K(null);
    }

    public C2915g(Context context, C1515y c1515y, C2910b c2910b) {
        this(context, c1515y, null, null, c2910b);
    }

    public C2915g(Context context, C1515y c1515y, Set set, Set set2, C2910b c2910b) {
        this.f10458a = context;
        C1510t c1510tM5749j = c1515y.m5749j();
        this.f10459b = c1510tM5749j;
        if (c2910b != null && c2910b.m11382d() != null) {
            this.f10460c = c2910b.m11382d();
        } else {
            this.f10460c = new C2916h();
        }
        this.f10460c.m11434a(context.getResources(), AbstractC3979a.m18177b(), c1515y.m5743b(context), c1515y.m5752q(), C0779i.m3103A(), c1510tM5749j.m5587o(), c2910b != null ? c2910b.m11379a() : null, c2910b != null ? c2910b.m11380b() : null);
        this.f10461d = set;
        this.f10462e = set2;
        if (c2910b != null) {
            c2910b.m11381c();
        }
    }
}
