package p445k5;

import android.app.PendingIntent;
import java.util.Map;

/* JADX INFO: renamed from: k5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7873a {

    /* JADX INFO: renamed from: a */
    private final String f30405a;

    /* JADX INFO: renamed from: b */
    private final int f30406b;

    /* JADX INFO: renamed from: c */
    private final int f30407c;

    /* JADX INFO: renamed from: d */
    private final int f30408d;

    /* JADX INFO: renamed from: e */
    private final Integer f30409e;

    /* JADX INFO: renamed from: f */
    private final int f30410f;

    /* JADX INFO: renamed from: g */
    private final long f30411g;

    /* JADX INFO: renamed from: h */
    private final long f30412h;

    /* JADX INFO: renamed from: i */
    private final long f30413i;

    /* JADX INFO: renamed from: j */
    private final long f30414j;

    /* JADX INFO: renamed from: k */
    private final PendingIntent f30415k;

    /* JADX INFO: renamed from: l */
    private final PendingIntent f30416l;

    /* JADX INFO: renamed from: m */
    private final PendingIntent f30417m;

    /* JADX INFO: renamed from: n */
    private final PendingIntent f30418n;

    /* JADX INFO: renamed from: o */
    private final Map f30419o;

    /* JADX INFO: renamed from: p */
    private boolean f30420p = false;

    private C7873a(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.f30405a = str;
        this.f30406b = i10;
        this.f30407c = i11;
        this.f30408d = i12;
        this.f30409e = num;
        this.f30410f = i13;
        this.f30411g = j10;
        this.f30412h = j11;
        this.f30413i = j12;
        this.f30414j = j13;
        this.f30415k = pendingIntent;
        this.f30416l = pendingIntent2;
        this.f30417m = pendingIntent3;
        this.f30418n = pendingIntent4;
        this.f30419o = map;
    }

    /* JADX INFO: renamed from: f */
    public static C7873a m34066f(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new C7873a(str, i10, i11, i12, num, i13, j10, j11, j12, j13, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* JADX INFO: renamed from: i */
    private final boolean m34067i(AbstractC7876d abstractC7876d) {
        return abstractC7876d.mo34064a() && this.f30413i <= this.f30414j;
    }

    /* JADX INFO: renamed from: a */
    public int m34068a() {
        return this.f30406b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m34069b(int i10) {
        return m34072e(AbstractC7876d.m34078c(i10)) != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m34070c(AbstractC7876d abstractC7876d) {
        return m34072e(abstractC7876d) != null;
    }

    /* JADX INFO: renamed from: d */
    public int m34071d() {
        return this.f30407c;
    }

    /* JADX INFO: renamed from: e */
    final PendingIntent m34072e(AbstractC7876d abstractC7876d) {
        if (abstractC7876d.mo34065b() == 0) {
            PendingIntent pendingIntent = this.f30416l;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (m34067i(abstractC7876d)) {
                return this.f30418n;
            }
            return null;
        }
        if (abstractC7876d.mo34065b() == 1) {
            PendingIntent pendingIntent2 = this.f30415k;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (m34067i(abstractC7876d)) {
                return this.f30417m;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    final void m34073g() {
        this.f30420p = true;
    }

    /* JADX INFO: renamed from: h */
    final boolean m34074h() {
        return this.f30420p;
    }
}
