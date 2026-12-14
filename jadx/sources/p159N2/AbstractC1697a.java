package p159N2;

import com.facebook.imagepipeline.producers.AbstractC4411c;
import com.facebook.imagepipeline.producers.C4424i0;
import com.facebook.imagepipeline.producers.InterfaceC4408a0;
import com.facebook.imagepipeline.producers.InterfaceC4410b0;
import com.facebook.imagepipeline.producers.InterfaceC4433n;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p098I1.AbstractC0924k;
import p218S1.AbstractC2293a;
import p231T2.InterfaceC2360d;
import p291Y2.C2918b;

/* JADX INFO: renamed from: N2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1697a extends AbstractC2293a {

    /* JADX INFO: renamed from: h */
    private final C4424i0 f5579h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC2360d f5580i;

    /* JADX INFO: renamed from: N2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC4411c {
        a() {
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: f */
        protected void mo6565f() {
            AbstractC1697a.this.m6556C();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: g */
        protected void mo6566g(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            AbstractC1697a.this.m6557D(throwable);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: h */
        protected void mo6567h(Object obj, int i10) {
            AbstractC1697a abstractC1697a = AbstractC1697a.this;
            abstractC1697a.mo6564E(obj, i10, abstractC1697a.m6563B());
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: i */
        protected void mo6568i(float f10) {
            AbstractC1697a.this.m8971r(f10);
        }
    }

    protected AbstractC1697a(InterfaceC4408a0 producer, C4424i0 settableProducerContext, InterfaceC2360d requestListener) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        Intrinsics.checkNotNullParameter(settableProducerContext, "settableProducerContext");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        this.f5579h = settableProducerContext;
        this.f5580i = requestListener;
        if (!C2918b.m11442d()) {
            m8968n(settableProducerContext.getExtras());
            if (C2918b.m11442d()) {
                C2918b.m11439a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.mo9220b(settableProducerContext);
                    Unit unit = Unit.f30640a;
                    C2918b.m11440b();
                } catch (Throwable th) {
                    C2918b.m11440b();
                    throw th;
                }
            } else {
                requestListener.mo9220b(settableProducerContext);
            }
            if (!C2918b.m11442d()) {
                producer.mo19467a(m6561z(), settableProducerContext);
                return;
            }
            C2918b.m11439a("AbstractProducerToDataSourceAdapter()->produceResult");
            try {
                producer.mo19467a(m6561z(), settableProducerContext);
                Unit unit2 = Unit.f30640a;
                return;
            } finally {
                C2918b.m11440b();
            }
        }
        C2918b.m11439a("AbstractProducerToDataSourceAdapter()");
        try {
            m8968n(settableProducerContext.getExtras());
            if (C2918b.m11442d()) {
                C2918b.m11439a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.mo9220b(settableProducerContext);
                    Unit unit3 = Unit.f30640a;
                    C2918b.m11440b();
                } catch (Throwable th2) {
                    C2918b.m11440b();
                    throw th2;
                }
            } else {
                requestListener.mo9220b(settableProducerContext);
            }
            if (C2918b.m11442d()) {
                C2918b.m11439a("AbstractProducerToDataSourceAdapter()->produceResult");
                try {
                    producer.mo19467a(m6561z(), settableProducerContext);
                    Unit unit4 = Unit.f30640a;
                    C2918b.m11440b();
                } finally {
                    C2918b.m11440b();
                }
            } else {
                producer.mo19467a(m6561z(), settableProducerContext);
            }
            Unit unit5 = Unit.f30640a;
        } catch (Throwable th3) {
            C2918b.m11440b();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final synchronized void m6556C() {
        AbstractC0924k.m3504i(m8965j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m6557D(Throwable th) {
        if (super.m8970p(th, m6562A(this.f5579h))) {
            this.f5580i.mo9226h(this.f5579h, th);
        }
    }

    /* JADX INFO: renamed from: z */
    private final InterfaceC4433n m6561z() {
        return new a();
    }

    /* JADX INFO: renamed from: A */
    protected final Map m6562A(InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        return producerContext.getExtras();
    }

    /* JADX INFO: renamed from: B */
    public final C4424i0 m6563B() {
        return this.f5579h;
    }

    /* JADX INFO: renamed from: E */
    protected void mo6564E(Object obj, int i10, InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        boolean zM19659d = AbstractC4411c.m19659d(i10);
        if (super.m8972t(obj, zM19659d, m6562A(producerContext)) && zM19659d) {
            this.f5580i.mo9224f(this.f5579h);
        }
    }

    @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.mo8958a()) {
            return true;
        }
        this.f5580i.mo9227i(this.f5579h);
        this.f5579h.m19674f();
        return true;
    }
}
