package p231T2;

import com.facebook.imagepipeline.producers.InterfaceC4410b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: T2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2358b implements InterfaceC2360d {

    /* JADX INFO: renamed from: b */
    public static final a f8130b = new a(null);

    /* JADX INFO: renamed from: a */
    private final List f8131a;

    /* JADX INFO: renamed from: T2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2358b(Set set) {
        if (set == null) {
            this.f8131a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.f8131a = arrayList;
        CollectionsKt.m34286h0(set, arrayList);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: a */
    public void mo9219a(InterfaceC4410b0 producerContext, String producerName, String producerEventName) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Intrinsics.checkNotNullParameter(producerEventName, "producerEventName");
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9219a(producerContext, producerName, producerEventName);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e10);
            }
        }
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: b */
    public void mo9220b(InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9220b(producerContext);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: c */
    public void mo9221c(InterfaceC4410b0 producerContext, String producerName, boolean z10) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9221c(producerContext, producerName, z10);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: d */
    public void mo9222d(InterfaceC4410b0 interfaceC4410b0, String str, Map map) {
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9222d(interfaceC4410b0, str, map);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: e */
    public void mo9223e(InterfaceC4410b0 producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9223e(producerContext, producerName);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e10);
            }
        }
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: f */
    public void mo9224f(InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9224f(producerContext);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: g */
    public boolean mo9225g(InterfaceC4410b0 producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        List list = this.f8131a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((InterfaceC2360d) it.next()).mo9225g(producerContext, producerName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: h */
    public void mo9226h(InterfaceC4410b0 producerContext, Throwable throwable) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9226h(producerContext, throwable);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e10);
            }
        }
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: i */
    public void mo9227i(InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9227i(producerContext);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: j */
    public void mo9228j(InterfaceC4410b0 interfaceC4410b0, String str, Map map) {
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9228j(interfaceC4410b0, str, map);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: k */
    public void mo9229k(InterfaceC4410b0 interfaceC4410b0, String str, Throwable th, Map map) {
        Iterator it = this.f8131a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2360d) it.next()).mo9229k(interfaceC4410b0, str, th, map);
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e10);
            }
        }
    }
}
