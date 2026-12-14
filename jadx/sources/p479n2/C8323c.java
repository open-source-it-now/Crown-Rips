package p479n2;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p111J2.AbstractC1032d;
import p146M1.AbstractC1460a;
import p442k2.InterfaceC7835a;
import p456l2.InterfaceC8158b;
import p456l2.InterfaceC8159c;

/* JADX INFO: renamed from: n2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8323c implements InterfaceC8322b {

    /* JADX INFO: renamed from: a */
    private final AbstractC1032d f31532a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8159c f31533b;

    /* JADX INFO: renamed from: c */
    private final Bitmap.Config f31534c;

    /* JADX INFO: renamed from: d */
    private final ExecutorService f31535d;

    /* JADX INFO: renamed from: e */
    private final Class f31536e;

    /* JADX INFO: renamed from: f */
    private final SparseArray f31537f;

    /* JADX INFO: renamed from: n2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final InterfaceC7835a f31538a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC8158b f31539b;

        /* JADX INFO: renamed from: c */
        private final int f31540c;

        /* JADX INFO: renamed from: d */
        private final int f31541d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C8323c f31542e;

        public a(C8323c c8323c, InterfaceC7835a animationBackend, InterfaceC8158b bitmapFrameCache, int i10, int i11) {
            Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
            Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
            this.f31542e = c8323c;
            this.f31538a = animationBackend;
            this.f31539b = bitmapFrameCache;
            this.f31540c = i10;
            this.f31541d = i11;
        }

        /* JADX INFO: renamed from: a */
        private final boolean m35846a(int i10, int i11) {
            AbstractC1460a abstractC1460aMo35159a;
            int i12 = 2;
            try {
                if (i11 == 1) {
                    abstractC1460aMo35159a = this.f31539b.mo35159a(i10, this.f31538a.mo34029e(), this.f31538a.mo34027c());
                } else {
                    if (i11 != 2) {
                        AbstractC1460a.m5390v(null);
                        return false;
                    }
                    abstractC1460aMo35159a = this.f31542e.f31532a.m3999b(this.f31538a.mo34029e(), this.f31538a.mo34027c(), this.f31542e.f31534c);
                    i12 = -1;
                }
                AbstractC1460a abstractC1460a = abstractC1460aMo35159a;
                boolean zM35847b = m35847b(i10, abstractC1460a, i11);
                AbstractC1460a.m5390v(abstractC1460a);
                return (zM35847b || i12 == -1) ? zM35847b : m35846a(i10, i12);
            } catch (RuntimeException e10) {
                AbstractC1026a.m3941C(this.f31542e.f31536e, "Failed to create frame bitmap", e10);
                return false;
            } finally {
                AbstractC1460a.m5390v(null);
            }
        }

        /* JADX INFO: renamed from: b */
        private final boolean m35847b(int i10, AbstractC1460a abstractC1460a, int i11) {
            if (AbstractC1460a.m5391x0(abstractC1460a) && abstractC1460a != null) {
                InterfaceC8159c interfaceC8159c = this.f31542e.f31533b;
                Object objM5392B = abstractC1460a.m5392B();
                Intrinsics.checkNotNullExpressionValue(objM5392B, "get(...)");
                if (interfaceC8159c.mo35165a(i10, (Bitmap) objM5392B)) {
                    AbstractC1026a.m3971v(this.f31542e.f31536e, "Frame %d ready.", Integer.valueOf(i10));
                    synchronized (this.f31542e.f31537f) {
                        this.f31539b.mo35161c(i10, abstractC1460a, i11);
                        Unit unit = Unit.f30640a;
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f31539b.mo35164p(this.f31540c)) {
                    AbstractC1026a.m3971v(this.f31542e.f31536e, "Frame %d is cached already.", Integer.valueOf(this.f31540c));
                    SparseArray sparseArray = this.f31542e.f31537f;
                    C8323c c8323c = this.f31542e;
                    synchronized (sparseArray) {
                        c8323c.f31537f.remove(this.f31541d);
                        Unit unit = Unit.f30640a;
                    }
                    return;
                }
                if (m35846a(this.f31540c, 1)) {
                    AbstractC1026a.m3971v(this.f31542e.f31536e, "Prepared frame %d.", Integer.valueOf(this.f31540c));
                } else {
                    AbstractC1026a.m3957h(this.f31542e.f31536e, "Could not prepare frame %d.", Integer.valueOf(this.f31540c));
                }
                SparseArray sparseArray2 = this.f31542e.f31537f;
                C8323c c8323c2 = this.f31542e;
                synchronized (sparseArray2) {
                    c8323c2.f31537f.remove(this.f31541d);
                    Unit unit2 = Unit.f30640a;
                }
            } catch (Throwable th) {
                SparseArray sparseArray3 = this.f31542e.f31537f;
                C8323c c8323c3 = this.f31542e;
                synchronized (sparseArray3) {
                    c8323c3.f31537f.remove(this.f31541d);
                    Unit unit3 = Unit.f30640a;
                    throw th;
                }
            }
        }
    }

    public C8323c(AbstractC1032d platformBitmapFactory, InterfaceC8159c bitmapFrameRenderer, Bitmap.Config bitmapConfig, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(platformBitmapFactory, "platformBitmapFactory");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        this.f31532a = platformBitmapFactory;
        this.f31533b = bitmapFrameRenderer;
        this.f31534c = bitmapConfig;
        this.f31535d = executorService;
        this.f31536e = C8323c.class;
        this.f31537f = new SparseArray();
    }

    /* JADX INFO: renamed from: g */
    private final int m35845g(InterfaceC7835a interfaceC7835a, int i10) {
        return (interfaceC7835a.hashCode() * 31) + i10;
    }

    @Override // p479n2.InterfaceC8322b
    /* JADX INFO: renamed from: a */
    public boolean mo35839a(InterfaceC8158b bitmapFrameCache, InterfaceC7835a animationBackend, int i10) {
        Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
        Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
        int iM35845g = m35845g(animationBackend, i10);
        synchronized (this.f31537f) {
            if (this.f31537f.get(iM35845g) != null) {
                AbstractC1026a.m3971v(this.f31536e, "Already scheduled decode job for frame %d", Integer.valueOf(i10));
                return true;
            }
            if (bitmapFrameCache.mo35164p(i10)) {
                AbstractC1026a.m3971v(this.f31536e, "Frame %d is cached already.", Integer.valueOf(i10));
                return true;
            }
            a aVar = new a(this, animationBackend, bitmapFrameCache, i10, iM35845g);
            this.f31537f.put(iM35845g, aVar);
            this.f31535d.execute(aVar);
            Unit unit = Unit.f30640a;
            return true;
        }
    }
}
