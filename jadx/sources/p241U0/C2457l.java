package p241U0;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p314a1.C3188j;

/* JADX INFO: renamed from: U0.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2457l implements InterfaceC2458m, InterfaceC2455j {

    /* JADX INFO: renamed from: d */
    private final String f8622d;

    /* JADX INFO: renamed from: f */
    private final C3188j f8624f;

    /* JADX INFO: renamed from: a */
    private final Path f8619a = new Path();

    /* JADX INFO: renamed from: b */
    private final Path f8620b = new Path();

    /* JADX INFO: renamed from: c */
    private final Path f8621c = new Path();

    /* JADX INFO: renamed from: e */
    private final List f8623e = new ArrayList();

    /* JADX INFO: renamed from: U0.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f8625a;

        static {
            int[] iArr = new int[C3188j.a.values().length];
            f8625a = iArr;
            try {
                iArr[C3188j.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8625a[C3188j.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8625a[C3188j.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8625a[C3188j.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8625a[C3188j.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C2457l(C3188j c3188j) {
        this.f8622d = c3188j.m12391c();
        this.f8624f = c3188j;
    }

    /* JADX INFO: renamed from: a */
    private void m9500a() {
        for (int i10 = 0; i10 < this.f8623e.size(); i10++) {
            this.f8621c.addPath(((InterfaceC2458m) this.f8623e.get(i10)).mo9489t());
        }
    }

    /* JADX INFO: renamed from: e */
    private void m9501e(Path.Op op) {
        this.f8620b.reset();
        this.f8619a.reset();
        for (int size = this.f8623e.size() - 1; size >= 1; size--) {
            InterfaceC2458m interfaceC2458m = (InterfaceC2458m) this.f8623e.get(size);
            if (interfaceC2458m instanceof C2449d) {
                C2449d c2449d = (C2449d) interfaceC2458m;
                List listM9487l = c2449d.m9487l();
                for (int size2 = listM9487l.size() - 1; size2 >= 0; size2--) {
                    Path pathMo9489t = ((InterfaceC2458m) listM9487l.get(size2)).mo9489t();
                    pathMo9489t.transform(c2449d.m9488m());
                    this.f8620b.addPath(pathMo9489t);
                }
            } else {
                this.f8620b.addPath(interfaceC2458m.mo9489t());
            }
        }
        InterfaceC2458m interfaceC2458m2 = (InterfaceC2458m) this.f8623e.get(0);
        if (interfaceC2458m2 instanceof C2449d) {
            C2449d c2449d2 = (C2449d) interfaceC2458m2;
            List listM9487l2 = c2449d2.m9487l();
            for (int i10 = 0; i10 < listM9487l2.size(); i10++) {
                Path pathMo9489t2 = ((InterfaceC2458m) listM9487l2.get(i10)).mo9489t();
                pathMo9489t2.transform(c2449d2.m9488m());
                this.f8619a.addPath(pathMo9489t2);
            }
        } else {
            this.f8619a.set(interfaceC2458m2.mo9489t());
        }
        this.f8621c.op(this.f8619a, this.f8620b, op);
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        for (int i10 = 0; i10 < this.f8623e.size(); i10++) {
            ((InterfaceC2458m) this.f8623e.get(i10)).mo9474c(list, list2);
        }
    }

    @Override // p241U0.InterfaceC2455j
    /* JADX INFO: renamed from: g */
    public void mo9499g(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) listIterator.previous();
            if (interfaceC2448c instanceof InterfaceC2458m) {
                this.f8623e.add((InterfaceC2458m) interfaceC2448c);
                listIterator.remove();
            }
        }
    }

    @Override // p241U0.InterfaceC2458m
    /* JADX INFO: renamed from: t */
    public Path mo9489t() {
        this.f8621c.reset();
        if (this.f8624f.m12392d()) {
            return this.f8621c;
        }
        int i10 = a.f8625a[this.f8624f.m12390b().ordinal()];
        if (i10 == 1) {
            m9500a();
        } else if (i10 == 2) {
            m9501e(Path.Op.UNION);
        } else if (i10 == 3) {
            m9501e(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            m9501e(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            m9501e(Path.Op.XOR);
        }
        return this.f8621c;
    }
}
