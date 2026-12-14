package p576v;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p527r.C8846d;
import p564u.AbstractC9075b;
import p564u.C9078e;
import p564u.C9079f;

/* JADX INFO: renamed from: v.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9193o {

    /* JADX INFO: renamed from: g */
    static int f34491g;

    /* JADX INFO: renamed from: b */
    int f34493b;

    /* JADX INFO: renamed from: d */
    int f34495d;

    /* JADX INFO: renamed from: a */
    ArrayList f34492a = new ArrayList();

    /* JADX INFO: renamed from: c */
    boolean f34494c = false;

    /* JADX INFO: renamed from: e */
    ArrayList f34496e = null;

    /* JADX INFO: renamed from: f */
    private int f34497f = -1;

    /* JADX INFO: renamed from: v.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a {

        /* JADX INFO: renamed from: a */
        WeakReference f34498a;

        /* JADX INFO: renamed from: b */
        int f34499b;

        /* JADX INFO: renamed from: c */
        int f34500c;

        /* JADX INFO: renamed from: d */
        int f34501d;

        /* JADX INFO: renamed from: e */
        int f34502e;

        /* JADX INFO: renamed from: f */
        int f34503f;

        /* JADX INFO: renamed from: g */
        int f34504g;

        public a(C9078e c9078e, C8846d c8846d, int i10) {
            this.f34498a = new WeakReference(c9078e);
            this.f34499b = c8846d.m37835x(c9078e.f34024N);
            this.f34500c = c8846d.m37835x(c9078e.f34025O);
            this.f34501d = c8846d.m37835x(c9078e.f34026P);
            this.f34502e = c8846d.m37835x(c9078e.f34027Q);
            this.f34503f = c8846d.m37835x(c9078e.f34028R);
            this.f34504g = i10;
        }
    }

    public C9193o(int i10) {
        int i11 = f34491g;
        f34491g = i11 + 1;
        this.f34493b = i11;
        this.f34495d = i10;
    }

    /* JADX INFO: renamed from: e */
    private String m39470e() {
        int i10 = this.f34495d;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        return i10 == 2 ? "Both" : "Unknown";
    }

    /* JADX INFO: renamed from: j */
    private int m39471j(C8846d c8846d, ArrayList arrayList, int i10) {
        int iM37835x;
        int iM37835x2;
        C9079f c9079f = (C9079f) ((C9078e) arrayList.get(0)).m38893K();
        c8846d.m37817D();
        c9079f.mo38831g(c8846d, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((C9078e) arrayList.get(i11)).mo38831g(c8846d, false);
        }
        if (i10 == 0 && c9079f.f34106U0 > 0) {
            AbstractC9075b.m38845b(c9079f, c8846d, arrayList, 0);
        }
        if (i10 == 1 && c9079f.f34107V0 > 0) {
            AbstractC9075b.m38845b(c9079f, c8846d, arrayList, 1);
        }
        try {
            c8846d.m37836z();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f34496e = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f34496e.add(new a((C9078e) arrayList.get(i12), c8846d, i10));
        }
        if (i10 == 0) {
            iM37835x = c8846d.m37835x(c9079f.f34024N);
            iM37835x2 = c8846d.m37835x(c9079f.f34026P);
            c8846d.m37817D();
        } else {
            iM37835x = c8846d.m37835x(c9079f.f34025O);
            iM37835x2 = c8846d.m37835x(c9079f.f34027Q);
            c8846d.m37817D();
        }
        return iM37835x2 - iM37835x;
    }

    /* JADX INFO: renamed from: a */
    public boolean m39472a(C9078e c9078e) {
        if (this.f34492a.contains(c9078e)) {
            return false;
        }
        this.f34492a.add(c9078e);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m39473b(ArrayList arrayList) {
        int size = this.f34492a.size();
        if (this.f34497f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                C9193o c9193o = (C9193o) arrayList.get(i10);
                if (this.f34497f == c9193o.f34493b) {
                    m39477g(this.f34495d, c9193o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m39474c() {
        return this.f34493b;
    }

    /* JADX INFO: renamed from: d */
    public int m39475d() {
        return this.f34495d;
    }

    /* JADX INFO: renamed from: f */
    public int m39476f(C8846d c8846d, int i10) {
        if (this.f34492a.size() == 0) {
            return 0;
        }
        return m39471j(c8846d, this.f34492a, i10);
    }

    /* JADX INFO: renamed from: g */
    public void m39477g(int i10, C9193o c9193o) {
        for (C9078e c9078e : this.f34492a) {
            c9193o.m39472a(c9078e);
            if (i10 == 0) {
                c9078e.f34016G0 = c9193o.m39474c();
            } else {
                c9078e.f34018H0 = c9193o.m39474c();
            }
        }
        this.f34497f = c9193o.f34493b;
    }

    /* JADX INFO: renamed from: h */
    public void m39478h(boolean z10) {
        this.f34494c = z10;
    }

    /* JADX INFO: renamed from: i */
    public void m39479i(int i10) {
        this.f34495d = i10;
    }

    public String toString() {
        String str = m39470e() + " [" + this.f34493b + "] <";
        Iterator it = this.f34492a.iterator();
        while (it.hasNext()) {
            str = str + " " + ((C9078e) it.next()).m38964t();
        }
        return str + " >";
    }
}
