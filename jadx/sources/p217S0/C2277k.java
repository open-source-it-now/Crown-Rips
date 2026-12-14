package p217S0;

import android.graphics.Rect;
import androidx.collection.C3495i;
import androidx.collection.C3504r;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p289Y0.C2907h;
import p328b1.C3974e;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6412j;
import p378f1.AbstractC6418p;

/* JADX INFO: renamed from: S0.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2277k {

    /* JADX INFO: renamed from: c */
    private Map f7801c;

    /* JADX INFO: renamed from: d */
    private Map f7802d;

    /* JADX INFO: renamed from: e */
    private float f7803e;

    /* JADX INFO: renamed from: f */
    private Map f7804f;

    /* JADX INFO: renamed from: g */
    private List f7805g;

    /* JADX INFO: renamed from: h */
    private C3504r f7806h;

    /* JADX INFO: renamed from: i */
    private C3495i f7807i;

    /* JADX INFO: renamed from: j */
    private List f7808j;

    /* JADX INFO: renamed from: k */
    private Rect f7809k;

    /* JADX INFO: renamed from: l */
    private float f7810l;

    /* JADX INFO: renamed from: m */
    private float f7811m;

    /* JADX INFO: renamed from: n */
    private float f7812n;

    /* JADX INFO: renamed from: o */
    private boolean f7813o;

    /* JADX INFO: renamed from: q */
    private int f7815q;

    /* JADX INFO: renamed from: r */
    private int f7816r;

    /* JADX INFO: renamed from: a */
    private final C2261X f7799a = new C2261X();

    /* JADX INFO: renamed from: b */
    private final HashSet f7800b = new HashSet();

    /* JADX INFO: renamed from: p */
    private int f7814p = 0;

    /* JADX INFO: renamed from: a */
    public void m8890a(String str) {
        AbstractC6407e.m27306c(str);
        this.f7800b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public Rect m8891b() {
        return this.f7809k;
    }

    /* JADX INFO: renamed from: c */
    public C3504r m8892c() {
        return this.f7806h;
    }

    /* JADX INFO: renamed from: d */
    public float m8893d() {
        return (long) ((m8894e() / this.f7812n) * 1000.0f);
    }

    /* JADX INFO: renamed from: e */
    public float m8894e() {
        return this.f7811m - this.f7810l;
    }

    /* JADX INFO: renamed from: f */
    public float m8895f() {
        return this.f7811m;
    }

    /* JADX INFO: renamed from: g */
    public Map m8896g() {
        return this.f7804f;
    }

    /* JADX INFO: renamed from: h */
    public float m8897h(float f10) {
        return AbstractC6412j.m27344i(this.f7810l, this.f7811m, f10);
    }

    /* JADX INFO: renamed from: i */
    public float m8898i() {
        return this.f7812n;
    }

    /* JADX INFO: renamed from: j */
    public Map m8899j() {
        float fM27375e = AbstractC6418p.m27375e();
        if (fM27375e != this.f7803e) {
            for (Map.Entry entry : this.f7802d.entrySet()) {
                this.f7802d.put((String) entry.getKey(), ((C2253O) entry.getValue()).m8805a(this.f7803e / fM27375e));
            }
        }
        this.f7803e = fM27375e;
        return this.f7802d;
    }

    /* JADX INFO: renamed from: k */
    public List m8900k() {
        return this.f7808j;
    }

    /* JADX INFO: renamed from: l */
    public C2907h m8901l(String str) {
        int size = this.f7805g.size();
        for (int i10 = 0; i10 < size; i10++) {
            C2907h c2907h = (C2907h) this.f7805g.get(i10);
            if (c2907h.m11373a(str)) {
                return c2907h;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public int m8902m() {
        return this.f7814p;
    }

    /* JADX INFO: renamed from: n */
    public C2261X m8903n() {
        return this.f7799a;
    }

    /* JADX INFO: renamed from: o */
    public List m8904o(String str) {
        return (List) this.f7801c.get(str);
    }

    /* JADX INFO: renamed from: p */
    public float m8905p() {
        return this.f7810l;
    }

    /* JADX INFO: renamed from: q */
    public boolean m8906q() {
        return this.f7813o;
    }

    /* JADX INFO: renamed from: r */
    public void m8907r(int i10) {
        this.f7814p += i10;
    }

    /* JADX INFO: renamed from: s */
    public void m8908s(Rect rect, float f10, float f11, float f12, List list, C3495i c3495i, Map map, Map map2, float f13, C3504r c3504r, Map map3, List list2, int i10, int i11) {
        this.f7809k = rect;
        this.f7810l = f10;
        this.f7811m = f11;
        this.f7812n = f12;
        this.f7808j = list;
        this.f7807i = c3495i;
        this.f7801c = map;
        this.f7802d = map2;
        this.f7803e = f13;
        this.f7806h = c3504r;
        this.f7804f = map3;
        this.f7805g = list2;
        this.f7815q = i10;
        this.f7816r = i11;
    }

    /* JADX INFO: renamed from: t */
    public C3974e m8909t(long j10) {
        return (C3974e) this.f7807i.m14154d(j10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f7808j.iterator();
        while (it.hasNext()) {
            sb2.append(((C3974e) it.next()).m18151z("\t"));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m8910u(boolean z10) {
        this.f7813o = z10;
    }

    /* JADX INFO: renamed from: v */
    public void m8911v(boolean z10) {
        this.f7799a.m8832b(z10);
    }
}
