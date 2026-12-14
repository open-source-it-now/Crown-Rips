package p576v;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: v.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9184f implements InterfaceC9182d {

    /* JADX INFO: renamed from: d */
    AbstractC9194p f34456d;

    /* JADX INFO: renamed from: f */
    int f34458f;

    /* JADX INFO: renamed from: g */
    public int f34459g;

    /* JADX INFO: renamed from: a */
    public InterfaceC9182d f34453a = null;

    /* JADX INFO: renamed from: b */
    public boolean f34454b = false;

    /* JADX INFO: renamed from: c */
    public boolean f34455c = false;

    /* JADX INFO: renamed from: e */
    a f34457e = a.UNKNOWN;

    /* JADX INFO: renamed from: h */
    int f34460h = 1;

    /* JADX INFO: renamed from: i */
    C9185g f34461i = null;

    /* JADX INFO: renamed from: j */
    public boolean f34462j = false;

    /* JADX INFO: renamed from: k */
    List f34463k = new ArrayList();

    /* JADX INFO: renamed from: l */
    List f34464l = new ArrayList();

    /* JADX INFO: renamed from: v.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C9184f(AbstractC9194p abstractC9194p) {
        this.f34456d = abstractC9194p;
    }

    @Override // p576v.InterfaceC9182d
    /* JADX INFO: renamed from: a */
    public void mo39425a(InterfaceC9182d interfaceC9182d) {
        Iterator it = this.f34464l.iterator();
        while (it.hasNext()) {
            if (!((C9184f) it.next()).f34462j) {
                return;
            }
        }
        this.f34455c = true;
        InterfaceC9182d interfaceC9182d2 = this.f34453a;
        if (interfaceC9182d2 != null) {
            interfaceC9182d2.mo39425a(this);
        }
        if (this.f34454b) {
            this.f34456d.mo39425a(this);
            return;
        }
        C9184f c9184f = null;
        int i10 = 0;
        for (C9184f c9184f2 : this.f34464l) {
            if (!(c9184f2 instanceof C9185g)) {
                i10++;
                c9184f = c9184f2;
            }
        }
        if (c9184f != null && i10 == 1 && c9184f.f34462j) {
            C9185g c9185g = this.f34461i;
            if (c9185g != null) {
                if (!c9185g.f34462j) {
                    return;
                } else {
                    this.f34458f = this.f34460h * c9185g.f34459g;
                }
            }
            mo39447d(c9184f.f34459g + this.f34458f);
        }
        InterfaceC9182d interfaceC9182d3 = this.f34453a;
        if (interfaceC9182d3 != null) {
            interfaceC9182d3.mo39425a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39445b(InterfaceC9182d interfaceC9182d) {
        this.f34463k.add(interfaceC9182d);
        if (this.f34462j) {
            interfaceC9182d.mo39425a(interfaceC9182d);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m39446c() {
        this.f34464l.clear();
        this.f34463k.clear();
        this.f34462j = false;
        this.f34459g = 0;
        this.f34455c = false;
        this.f34454b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo39447d(int i10) {
        if (this.f34462j) {
            return;
        }
        this.f34462j = true;
        this.f34459g = i10;
        for (InterfaceC9182d interfaceC9182d : this.f34463k) {
            interfaceC9182d.mo39425a(interfaceC9182d);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34456d.f34507b.m38964t());
        sb2.append(":");
        sb2.append(this.f34457e);
        sb2.append("(");
        sb2.append(this.f34462j ? Integer.valueOf(this.f34459g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f34464l.size());
        sb2.append(":d=");
        sb2.append(this.f34463k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
