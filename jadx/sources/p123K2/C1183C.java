package p123K2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p014B1.InterfaceC0123d;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p146M1.AbstractC1460a;
import p207R2.C2141k;

/* JADX INFO: renamed from: K2.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1183C {

    /* JADX INFO: renamed from: b */
    private static final Class f3821b = C1183C.class;

    /* JADX INFO: renamed from: a */
    private Map f3822a = new HashMap();

    private C1183C() {
    }

    /* JADX INFO: renamed from: d */
    public static C1183C m4426d() {
        return new C1183C();
    }

    /* JADX INFO: renamed from: e */
    private synchronized void m4427e() {
        AbstractC1026a.m3971v(f3821b, "Count = %d", Integer.valueOf(this.f3822a.size()));
    }

    /* JADX INFO: renamed from: a */
    public void m4428a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f3822a.values());
            this.f3822a.clear();
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C2141k c2141k = (C2141k) arrayList.get(i10);
            if (c2141k != null) {
                c2141k.close();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m4429b(InterfaceC0123d interfaceC0123d) {
        AbstractC0924k.m3502g(interfaceC0123d);
        if (!this.f3822a.containsKey(interfaceC0123d)) {
            return false;
        }
        C2141k c2141k = (C2141k) this.f3822a.get(interfaceC0123d);
        synchronized (c2141k) {
            if (C2141k.m8191q1(c2141k)) {
                return true;
            }
            this.f3822a.remove(interfaceC0123d);
            AbstractC1026a.m3942D(f3821b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(c2141k)), interfaceC0123d.mo516c(), Integer.valueOf(System.identityHashCode(interfaceC0123d)));
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized C2141k m4430c(InterfaceC0123d interfaceC0123d) {
        AbstractC0924k.m3502g(interfaceC0123d);
        C2141k c2141kM8188g = (C2141k) this.f3822a.get(interfaceC0123d);
        if (c2141kM8188g != null) {
            synchronized (c2141kM8188g) {
                if (!C2141k.m8191q1(c2141kM8188g)) {
                    this.f3822a.remove(interfaceC0123d);
                    AbstractC1026a.m3942D(f3821b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(c2141kM8188g)), interfaceC0123d.mo516c(), Integer.valueOf(System.identityHashCode(interfaceC0123d)));
                    return null;
                }
                c2141kM8188g = C2141k.m8188g(c2141kM8188g);
            }
        }
        return c2141kM8188g;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m4431f(InterfaceC0123d interfaceC0123d, C2141k c2141k) {
        AbstractC0924k.m3502g(interfaceC0123d);
        AbstractC0924k.m3497b(Boolean.valueOf(C2141k.m8191q1(c2141k)));
        C2141k.m8189h((C2141k) this.f3822a.put(interfaceC0123d, C2141k.m8188g(c2141k)));
        m4427e();
    }

    /* JADX INFO: renamed from: g */
    public boolean m4432g(InterfaceC0123d interfaceC0123d) {
        C2141k c2141k;
        AbstractC0924k.m3502g(interfaceC0123d);
        synchronized (this) {
            c2141k = (C2141k) this.f3822a.remove(interfaceC0123d);
        }
        if (c2141k == null) {
            return false;
        }
        try {
            return c2141k.m8212m1();
        } finally {
            c2141k.close();
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized boolean m4433h(InterfaceC0123d interfaceC0123d, C2141k c2141k) {
        AbstractC0924k.m3502g(interfaceC0123d);
        AbstractC0924k.m3502g(c2141k);
        AbstractC0924k.m3497b(Boolean.valueOf(C2141k.m8191q1(c2141k)));
        C2141k c2141k2 = (C2141k) this.f3822a.get(interfaceC0123d);
        if (c2141k2 == null) {
            return false;
        }
        AbstractC1460a abstractC1460aM8211j = c2141k2.m8211j();
        AbstractC1460a abstractC1460aM8211j2 = c2141k.m8211j();
        if (abstractC1460aM8211j != null && abstractC1460aM8211j2 != null) {
            try {
                if (abstractC1460aM8211j.m5392B() == abstractC1460aM8211j2.m5392B()) {
                    this.f3822a.remove(interfaceC0123d);
                    AbstractC1460a.m5390v(abstractC1460aM8211j2);
                    AbstractC1460a.m5390v(abstractC1460aM8211j);
                    C2141k.m8189h(c2141k2);
                    m4427e();
                    return true;
                }
            } catch (Throwable th) {
                AbstractC1460a.m5390v(abstractC1460aM8211j2);
                AbstractC1460a.m5390v(abstractC1460aM8211j);
                C2141k.m8189h(c2141k2);
                throw th;
            }
        }
        AbstractC1460a.m5390v(abstractC1460aM8211j2);
        AbstractC1460a.m5390v(abstractC1460aM8211j);
        C2141k.m8189h(c2141k2);
        return false;
    }
}
