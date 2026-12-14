package p564u;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p527r.C8845c;
import p527r.C8851i;
import p576v.AbstractC9187i;
import p576v.C9193o;

/* JADX INFO: renamed from: u.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9077d {

    /* JADX INFO: renamed from: b */
    private int f33983b;

    /* JADX INFO: renamed from: c */
    private boolean f33984c;

    /* JADX INFO: renamed from: d */
    public final C9078e f33985d;

    /* JADX INFO: renamed from: e */
    public final b f33986e;

    /* JADX INFO: renamed from: f */
    public C9077d f33987f;

    /* JADX INFO: renamed from: i */
    C8851i f33990i;

    /* JADX INFO: renamed from: a */
    private HashSet f33982a = null;

    /* JADX INFO: renamed from: g */
    public int f33988g = 0;

    /* JADX INFO: renamed from: h */
    int f33989h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: u.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33991a;

        static {
            int[] iArr = new int[b.values().length];
            f33991a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33991a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33991a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33991a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33991a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33991a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33991a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33991a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33991a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: u.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C9077d(C9078e c9078e, b bVar) {
        this.f33985d = c9078e;
        this.f33986e = bVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m38849a(C9077d c9077d, int i10) {
        return m38850b(c9077d, i10, Integer.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m38850b(C9077d c9077d, int i10, int i11, boolean z10) {
        if (c9077d == null) {
            m38865q();
            return true;
        }
        if (!z10 && !m38864p(c9077d)) {
            return false;
        }
        this.f33987f = c9077d;
        if (c9077d.f33982a == null) {
            c9077d.f33982a = new HashSet();
        }
        HashSet hashSet = this.f33987f.f33982a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f33988g = i10;
        this.f33989h = i11;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m38851c(int i10, ArrayList arrayList, C9193o c9193o) {
        HashSet hashSet = this.f33982a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC9187i.m39457a(((C9077d) it.next()).f33985d, i10, arrayList, c9193o);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public HashSet m38852d() {
        return this.f33982a;
    }

    /* JADX INFO: renamed from: e */
    public int m38853e() {
        if (this.f33984c) {
            return this.f33983b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m38854f() {
        C9077d c9077d;
        if (this.f33985d.m38909S() == 8) {
            return 0;
        }
        return (this.f33989h == Integer.MIN_VALUE || (c9077d = this.f33987f) == null || c9077d.f33985d.m38909S() != 8) ? this.f33988g : this.f33989h;
    }

    /* JADX INFO: renamed from: g */
    public final C9077d m38855g() {
        switch (a.f33991a[this.f33986e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f33985d.f34026P;
            case 3:
                return this.f33985d.f34024N;
            case 4:
                return this.f33985d.f34027Q;
            case 5:
                return this.f33985d.f34025O;
            default:
                throw new AssertionError(this.f33986e.name());
        }
    }

    /* JADX INFO: renamed from: h */
    public C9078e m38856h() {
        return this.f33985d;
    }

    /* JADX INFO: renamed from: i */
    public C8851i m38857i() {
        return this.f33990i;
    }

    /* JADX INFO: renamed from: j */
    public C9077d m38858j() {
        return this.f33987f;
    }

    /* JADX INFO: renamed from: k */
    public b m38859k() {
        return this.f33986e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m38860l() {
        HashSet hashSet = this.f33982a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C9077d) it.next()).m38855g().m38863o()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m38861m() {
        HashSet hashSet = this.f33982a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m38862n() {
        return this.f33984c;
    }

    /* JADX INFO: renamed from: o */
    public boolean m38863o() {
        return this.f33987f != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m38864p(C9077d c9077d) {
        if (c9077d == null) {
            return false;
        }
        b bVarM38859k = c9077d.m38859k();
        b bVar = this.f33986e;
        if (bVarM38859k == bVar) {
            return bVar != b.BASELINE || (c9077d.m38856h().m38917W() && m38856h().m38917W());
        }
        switch (a.f33991a[bVar.ordinal()]) {
            case 1:
                return (bVarM38859k == b.BASELINE || bVarM38859k == b.CENTER_X || bVarM38859k == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = bVarM38859k == b.LEFT || bVarM38859k == b.RIGHT;
                if (c9077d.m38856h() instanceof C9081h) {
                    return z10 || bVarM38859k == b.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = bVarM38859k == b.TOP || bVarM38859k == b.BOTTOM;
                if (c9077d.m38856h() instanceof C9081h) {
                    return z11 || bVarM38859k == b.CENTER_Y;
                }
                return z11;
            case 6:
                return (bVarM38859k == b.LEFT || bVarM38859k == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f33986e.name());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m38865q() {
        HashSet hashSet;
        C9077d c9077d = this.f33987f;
        if (c9077d != null && (hashSet = c9077d.f33982a) != null) {
            hashSet.remove(this);
            if (this.f33987f.f33982a.size() == 0) {
                this.f33987f.f33982a = null;
            }
        }
        this.f33982a = null;
        this.f33987f = null;
        this.f33988g = 0;
        this.f33989h = Integer.MIN_VALUE;
        this.f33984c = false;
        this.f33983b = 0;
    }

    /* JADX INFO: renamed from: r */
    public void m38866r() {
        this.f33984c = false;
        this.f33983b = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m38867s(C8845c c8845c) {
        C8851i c8851i = this.f33990i;
        if (c8851i == null) {
            this.f33990i = new C8851i(C8851i.a.UNRESTRICTED, null);
        } else {
            c8851i.m37853e();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m38868t(int i10) {
        this.f33983b = i10;
        this.f33984c = true;
    }

    public String toString() {
        return this.f33985d.m38964t() + ":" + this.f33986e.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m38869u(int i10) {
        if (m38863o()) {
            this.f33989h = i10;
        }
    }
}
