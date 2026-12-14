package p231T2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p110J1.AbstractC1026a;
import p279X2.C2807b;

/* JADX INFO: renamed from: T2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2359c implements InterfaceC2361e {

    /* JADX INFO: renamed from: a */
    private final List f8132a;

    public C2359c(Set set) {
        this.f8132a = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC2361e interfaceC2361e = (InterfaceC2361e) it.next();
            if (interfaceC2361e != null) {
                this.f8132a.add(interfaceC2361e);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m9230l(String str, Throwable th) {
        AbstractC1026a.m3960k("ForwardingRequestListener", str, th);
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: a */
    public void mo9231a(C2807b c2807b, String str, boolean z10) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9231a(c2807b, str, z10);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onRequestSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: b */
    public void mo9212b(String str, String str2) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9212b(str, str2);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onProducerStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: c */
    public void mo9213c(String str, String str2, Map map) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9213c(str, str2, map);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onProducerFinishWithCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: d */
    public void mo9214d(String str, String str2, boolean z10) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9214d(str, str2, z10);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: e */
    public void mo9232e(C2807b c2807b, Object obj, String str, boolean z10) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9232e(c2807b, obj, str, z10);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onRequestStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: f */
    public boolean mo9215f(String str) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((InterfaceC2361e) this.f8132a.get(i10)).mo9215f(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: g */
    public void mo9233g(C2807b c2807b, String str, Throwable th, boolean z10) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9233g(c2807b, str, th, z10);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onRequestFailure", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: h */
    public void mo9216h(String str, String str2, String str3) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9216h(str, str2, str3);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onIntermediateChunkStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: i */
    public void mo9217i(String str, String str2, Map map) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9217i(str, str2, map);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: j */
    public void mo9218j(String str, String str2, Throwable th, Map map) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9218j(str, str2, th, map);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onProducerFinishWithFailure", e10);
            }
        }
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: k */
    public void mo9234k(String str) {
        int size = this.f8132a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((InterfaceC2361e) this.f8132a.get(i10)).mo9234k(str);
            } catch (Exception e10) {
                m9230l("InternalListener exception in onRequestCancellation", e10);
            }
        }
    }

    public C2359c(InterfaceC2361e... interfaceC2361eArr) {
        this.f8132a = new ArrayList(interfaceC2361eArr.length);
        for (InterfaceC2361e interfaceC2361e : interfaceC2361eArr) {
            if (interfaceC2361e != null) {
                this.f8132a.add(interfaceC2361e);
            }
        }
    }
}
