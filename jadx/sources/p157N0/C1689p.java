package p157N0;

import android.support.v4.media.session.AbstractC3267b;
import androidx.work.AbstractC3953m;
import androidx.work.C3924c;
import androidx.work.C3926e;
import androidx.work.EnumC3922a;
import androidx.work.EnumC3957q;
import androidx.work.EnumC3963w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p476n.InterfaceC8317a;

/* JADX INFO: renamed from: N0.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1689p {

    /* JADX INFO: renamed from: s */
    private static final String f5517s = AbstractC3953m.m17986f("WorkSpec");

    /* JADX INFO: renamed from: t */
    public static final InterfaceC8317a f5518t = new a();

    /* JADX INFO: renamed from: a */
    public String f5519a;

    /* JADX INFO: renamed from: b */
    public EnumC3963w f5520b;

    /* JADX INFO: renamed from: c */
    public String f5521c;

    /* JADX INFO: renamed from: d */
    public String f5522d;

    /* JADX INFO: renamed from: e */
    public C3926e f5523e;

    /* JADX INFO: renamed from: f */
    public C3926e f5524f;

    /* JADX INFO: renamed from: g */
    public long f5525g;

    /* JADX INFO: renamed from: h */
    public long f5526h;

    /* JADX INFO: renamed from: i */
    public long f5527i;

    /* JADX INFO: renamed from: j */
    public C3924c f5528j;

    /* JADX INFO: renamed from: k */
    public int f5529k;

    /* JADX INFO: renamed from: l */
    public EnumC3922a f5530l;

    /* JADX INFO: renamed from: m */
    public long f5531m;

    /* JADX INFO: renamed from: n */
    public long f5532n;

    /* JADX INFO: renamed from: o */
    public long f5533o;

    /* JADX INFO: renamed from: p */
    public long f5534p;

    /* JADX INFO: renamed from: q */
    public boolean f5535q;

    /* JADX INFO: renamed from: r */
    public EnumC3957q f5536r;

    /* JADX INFO: renamed from: N0.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC8317a {
        a() {
        }

        @Override // p476n.InterfaceC8317a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List apply(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: N0.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f5537a;

        /* JADX INFO: renamed from: b */
        public EnumC3963w f5538b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f5538b != bVar.f5538b) {
                return false;
            }
            return this.f5537a.equals(bVar.f5537a);
        }

        public int hashCode() {
            return (this.f5537a.hashCode() * 31) + this.f5538b.hashCode();
        }
    }

    public C1689p(String str, String str2) {
        this.f5520b = EnumC3963w.ENQUEUED;
        C3926e c3926e = C3926e.f16076c;
        this.f5523e = c3926e;
        this.f5524f = c3926e;
        this.f5528j = C3924c.f16055i;
        this.f5530l = EnumC3922a.EXPONENTIAL;
        this.f5531m = 30000L;
        this.f5534p = -1L;
        this.f5536r = EnumC3957q.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f5519a = str;
        this.f5521c = str2;
    }

    /* JADX INFO: renamed from: a */
    public long m6508a() {
        if (m6510c()) {
            return this.f5532n + Math.min(18000000L, this.f5530l == EnumC3922a.LINEAR ? this.f5531m * ((long) this.f5529k) : (long) Math.scalb(this.f5531m, this.f5529k - 1));
        }
        if (!m6511d()) {
            long jCurrentTimeMillis = this.f5532n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f5525g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j10 = this.f5532n;
        long j11 = j10 == 0 ? jCurrentTimeMillis2 + this.f5525g : j10;
        long j12 = this.f5527i;
        long j13 = this.f5526h;
        if (j12 != j13) {
            return j11 + j13 + (j10 == 0 ? j12 * (-1) : 0L);
        }
        return j11 + (j10 != 0 ? j13 : 0L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m6509b() {
        return !C3924c.f16055i.equals(this.f5528j);
    }

    /* JADX INFO: renamed from: c */
    public boolean m6510c() {
        return this.f5520b == EnumC3963w.ENQUEUED && this.f5529k > 0;
    }

    /* JADX INFO: renamed from: d */
    public boolean m6511d() {
        return this.f5526h != 0;
    }

    /* JADX INFO: renamed from: e */
    public void m6512e(long j10, long j11) {
        if (j10 < 900000) {
            AbstractC3953m.m17984c().mo17991h(f5517s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j10 = 900000;
        }
        if (j11 < 300000) {
            AbstractC3953m.m17984c().mo17991h(f5517s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L), new Throwable[0]);
            j11 = 300000;
        }
        if (j11 > j10) {
            AbstractC3953m.m17984c().mo17991h(f5517s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j10)), new Throwable[0]);
            j11 = j10;
        }
        this.f5526h = j10;
        this.f5527i = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1689p.class == obj.getClass()) {
            C1689p c1689p = (C1689p) obj;
            if (this.f5525g != c1689p.f5525g || this.f5526h != c1689p.f5526h || this.f5527i != c1689p.f5527i || this.f5529k != c1689p.f5529k || this.f5531m != c1689p.f5531m || this.f5532n != c1689p.f5532n || this.f5533o != c1689p.f5533o || this.f5534p != c1689p.f5534p || this.f5535q != c1689p.f5535q || !this.f5519a.equals(c1689p.f5519a) || this.f5520b != c1689p.f5520b || !this.f5521c.equals(c1689p.f5521c)) {
                return false;
            }
            String str = this.f5522d;
            if (str == null ? c1689p.f5522d != null : !str.equals(c1689p.f5522d)) {
                return false;
            }
            if (this.f5523e.equals(c1689p.f5523e) && this.f5524f.equals(c1689p.f5524f) && this.f5528j.equals(c1689p.f5528j) && this.f5530l == c1689p.f5530l && this.f5536r == c1689p.f5536r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f5519a.hashCode() * 31) + this.f5520b.hashCode()) * 31) + this.f5521c.hashCode()) * 31;
        String str = this.f5522d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f5523e.hashCode()) * 31) + this.f5524f.hashCode()) * 31;
        long j10 = this.f5525g;
        int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f5526h;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f5527i;
        int iHashCode3 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f5528j.hashCode()) * 31) + this.f5529k) * 31) + this.f5530l.hashCode()) * 31;
        long j13 = this.f5531m;
        int i12 = (iHashCode3 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f5532n;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f5533o;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f5534p;
        return ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.f5535q ? 1 : 0)) * 31) + this.f5536r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f5519a + "}";
    }

    public C1689p(C1689p c1689p) {
        this.f5520b = EnumC3963w.ENQUEUED;
        C3926e c3926e = C3926e.f16076c;
        this.f5523e = c3926e;
        this.f5524f = c3926e;
        this.f5528j = C3924c.f16055i;
        this.f5530l = EnumC3922a.EXPONENTIAL;
        this.f5531m = 30000L;
        this.f5534p = -1L;
        this.f5536r = EnumC3957q.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f5519a = c1689p.f5519a;
        this.f5521c = c1689p.f5521c;
        this.f5520b = c1689p.f5520b;
        this.f5522d = c1689p.f5522d;
        this.f5523e = new C3926e(c1689p.f5523e);
        this.f5524f = new C3926e(c1689p.f5524f);
        this.f5525g = c1689p.f5525g;
        this.f5526h = c1689p.f5526h;
        this.f5527i = c1689p.f5527i;
        this.f5528j = new C3924c(c1689p.f5528j);
        this.f5529k = c1689p.f5529k;
        this.f5530l = c1689p.f5530l;
        this.f5531m = c1689p.f5531m;
        this.f5532n = c1689p.f5532n;
        this.f5533o = c1689p.f5533o;
        this.f5534p = c1689p.f5534p;
        this.f5535q = c1689p.f5535q;
        this.f5536r = c1689p.f5536r;
    }
}
