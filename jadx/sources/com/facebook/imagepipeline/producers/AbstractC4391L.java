package com.facebook.imagepipeline.producers;

import com.google.android.gms.common.internal.ImagesContract;
import java.io.InputStream;
import java.util.concurrent.Executor;
import p098I1.AbstractC0915b;
import p134L1.InterfaceC1297i;
import p146M1.AbstractC1460a;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4391L implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final Executor f17758a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1297i f17759b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.L$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC4426j0 {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C2807b f17760f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ InterfaceC4414d0 f17761i;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC4410b0 f17762n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC4433n interfaceC4433n, InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, String str, C2807b c2807b, InterfaceC4414d0 interfaceC4414d1, InterfaceC4410b0 interfaceC4410b1) {
            super(interfaceC4433n, interfaceC4414d0, interfaceC4410b0, str);
            this.f17760f = c2807b;
            this.f17761i = interfaceC4414d1;
            this.f17762n = interfaceC4410b1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo3098b(C2141k c2141k) {
            C2141k.m8189h(c2141k);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public C2141k mo3099c() {
            C2141k c2141kMo19512d = AbstractC4391L.this.mo19512d(this.f17760f);
            if (c2141kMo19512d == null) {
                this.f17761i.mo9221c(this.f17762n, AbstractC4391L.this.mo19513f(), false);
                this.f17762n.mo19656o(ImagesContract.LOCAL, "fetch");
                return null;
            }
            c2141kMo19512d.m8216v1();
            this.f17761i.mo9221c(this.f17762n, AbstractC4391L.this.mo19513f(), true);
            this.f17762n.mo19656o(ImagesContract.LOCAL, "fetch");
            this.f17762n.mo8164F("image_color_space", c2141kMo19512d.m8214p());
            return c2141kMo19512d;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.L$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4426j0 f17764a;

        b(AbstractC4426j0 abstractC4426j0) {
            this.f17764a = abstractC4426j0;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            this.f17764a.m3097a();
        }
    }

    protected AbstractC4391L(Executor executor, InterfaceC1297i interfaceC1297i) {
        this.f17758a = executor;
        this.f17759b = interfaceC1297i;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
        C2807b c2807bMo19653h = interfaceC4410b0.mo19653h();
        interfaceC4410b0.mo19656o(ImagesContract.LOCAL, "fetch");
        a aVar = new a(interfaceC4433n, interfaceC4414d0Mo19658x0, interfaceC4410b0, mo19513f(), c2807bMo19653h, interfaceC4414d0Mo19658x0, interfaceC4410b0);
        interfaceC4410b0.mo19654i(new b(aVar));
        this.f17758a.execute(aVar);
    }

    /* JADX INFO: renamed from: c */
    protected C2141k m19523c(InputStream inputStream, int i10) {
        AbstractC1460a abstractC1460aM5382C0 = null;
        try {
            abstractC1460aM5382C0 = i10 <= 0 ? AbstractC1460a.m5382C0(this.f17759b.mo4861c(inputStream)) : AbstractC1460a.m5382C0(this.f17759b.mo4862d(inputStream, i10));
            C2141k c2141k = new C2141k(abstractC1460aM5382C0);
            AbstractC0915b.m3481b(inputStream);
            AbstractC1460a.m5390v(abstractC1460aM5382C0);
            return c2141k;
        } catch (Throwable th) {
            AbstractC0915b.m3481b(inputStream);
            AbstractC1460a.m5390v(abstractC1460aM5382C0);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    protected abstract C2141k mo19512d(C2807b c2807b);

    /* JADX INFO: renamed from: e */
    protected C2141k m19524e(InputStream inputStream, int i10) {
        return m19523c(inputStream, i10);
    }

    /* JADX INFO: renamed from: f */
    protected abstract String mo19513f();
}
