package p121K0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p109J0.InterfaceC1022a;
import p133L0.AbstractC1285d;
import p157N0.C1689p;

/* JADX INFO: renamed from: K0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1173c implements InterfaceC1022a {

    /* JADX INFO: renamed from: a */
    private final List f3809a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private Object f3810b;

    /* JADX INFO: renamed from: c */
    private AbstractC1285d f3811c;

    /* JADX INFO: renamed from: d */
    private a f3812d;

    /* JADX INFO: renamed from: K0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3934a(List list);

        /* JADX INFO: renamed from: b */
        void mo3935b(List list);
    }

    AbstractC1173c(AbstractC1285d abstractC1285d) {
        this.f3811c = abstractC1285d;
    }

    /* JADX INFO: renamed from: h */
    private void m4397h(a aVar, Object obj) {
        if (this.f3809a.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || mo4394c(obj)) {
            aVar.mo3935b(this.f3809a);
        } else {
            aVar.mo3934a(this.f3809a);
        }
    }

    @Override // p109J0.InterfaceC1022a
    /* JADX INFO: renamed from: a */
    public void mo3929a(Object obj) {
        this.f3810b = obj;
        m4397h(this.f3812d, obj);
    }

    /* JADX INFO: renamed from: b */
    abstract boolean mo4393b(C1689p c1689p);

    /* JADX INFO: renamed from: c */
    abstract boolean mo4394c(Object obj);

    /* JADX INFO: renamed from: d */
    public boolean m4398d(String str) {
        Object obj = this.f3810b;
        return obj != null && mo4394c(obj) && this.f3809a.contains(str);
    }

    /* JADX INFO: renamed from: e */
    public void m4399e(Iterable iterable) {
        this.f3809a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C1689p c1689p = (C1689p) it.next();
            if (mo4393b(c1689p)) {
                this.f3809a.add(c1689p.f5519a);
            }
        }
        if (this.f3809a.isEmpty()) {
            this.f3811c.m4832c(this);
        } else {
            this.f3811c.m4831a(this);
        }
        m4397h(this.f3812d, this.f3810b);
    }

    /* JADX INFO: renamed from: f */
    public void m4400f() {
        if (this.f3809a.isEmpty()) {
            return;
        }
        this.f3809a.clear();
        this.f3811c.m4832c(this);
    }

    /* JADX INFO: renamed from: g */
    public void m4401g(a aVar) {
        if (this.f3812d != aVar) {
            this.f3812d = aVar;
            m4397h(aVar, this.f3810b);
        }
    }
}
