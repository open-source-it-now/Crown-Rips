package p467m2;

import android.util.SparseArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p075G2.C0782c;
import p110J1.AbstractC1026a;
import p146M1.AbstractC1460a;
import p207R2.C2145o;
import p207R2.InterfaceC2136f;
import p456l2.InterfaceC8158b;

/* JADX INFO: renamed from: m2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8255b implements InterfaceC8158b {

    /* JADX INFO: renamed from: e */
    public static final a f31263e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final Class f31264f = C8255b.class;

    /* JADX INFO: renamed from: a */
    private final C0782c f31265a;

    /* JADX INFO: renamed from: b */
    private final boolean f31266b;

    /* JADX INFO: renamed from: c */
    private final SparseArray f31267c;

    /* JADX INFO: renamed from: d */
    private AbstractC1460a f31268d;

    /* JADX INFO: renamed from: m2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final AbstractC1460a m35360c(AbstractC1460a abstractC1460a) {
            InterfaceC2136f interfaceC2136fM8182x1 = InterfaceC2136f.m8182x1(abstractC1460a, C2145o.f7309d, 0);
            Intrinsics.checkNotNullExpressionValue(interfaceC2136fM8182x1, "of(...)");
            return AbstractC1460a.m5382C0(interfaceC2136fM8182x1);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC1460a m35361b(AbstractC1460a abstractC1460a) {
            try {
                if (AbstractC1460a.m5391x0(abstractC1460a)) {
                    Intrinsics.m34619d(abstractC1460a);
                    if (abstractC1460a.m5392B() instanceof InterfaceC2136f) {
                        Object objM5392B = abstractC1460a.m5392B();
                        Intrinsics.m34620e(objM5392B, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
                        return ((InterfaceC2136f) objM5392B).mo8173P();
                    }
                }
                return null;
            } finally {
                AbstractC1460a.m5390v(abstractC1460a);
            }
        }

        private a() {
        }
    }

    public C8255b(C0782c animatedFrameCache, boolean z10) {
        Intrinsics.checkNotNullParameter(animatedFrameCache, "animatedFrameCache");
        this.f31265a = animatedFrameCache;
        this.f31266b = z10;
        this.f31267c = new SparseArray();
    }

    /* JADX INFO: renamed from: f */
    private final synchronized void m35358f(int i10) {
        AbstractC1460a abstractC1460a = (AbstractC1460a) this.f31267c.get(i10);
        if (abstractC1460a != null) {
            this.f31267c.delete(i10);
            AbstractC1460a.m5390v(abstractC1460a);
            AbstractC1026a.m3972w(f31264f, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i10), this.f31267c);
        }
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: a */
    public synchronized AbstractC1460a mo35159a(int i10, int i11, int i12) {
        if (!this.f31266b) {
            return null;
        }
        return f31263e.m35361b(this.f31265a.m3118d());
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: b */
    public synchronized void mo35160b(int i10, AbstractC1460a bitmapReference, int i11) {
        Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
        m35358f(i10);
        AbstractC1460a abstractC1460aM35360c = null;
        try {
            abstractC1460aM35360c = f31263e.m35360c(bitmapReference);
            if (abstractC1460aM35360c != null) {
                AbstractC1460a.m5390v(this.f31268d);
                this.f31268d = this.f31265a.m3115a(i10, abstractC1460aM35360c);
            }
            AbstractC1460a.m5390v(abstractC1460aM35360c);
        } catch (Throwable th) {
            AbstractC1460a.m5390v(abstractC1460aM35360c);
            throw th;
        }
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: c */
    public synchronized void mo35161c(int i10, AbstractC1460a bitmapReference, int i11) {
        Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
        try {
            AbstractC1460a abstractC1460aM35360c = f31263e.m35360c(bitmapReference);
            if (abstractC1460aM35360c == null) {
                AbstractC1460a.m5390v(abstractC1460aM35360c);
                return;
            }
            AbstractC1460a abstractC1460aM3115a = this.f31265a.m3115a(i10, abstractC1460aM35360c);
            if (AbstractC1460a.m5391x0(abstractC1460aM3115a)) {
                AbstractC1460a.m5390v((AbstractC1460a) this.f31267c.get(i10));
                this.f31267c.put(i10, abstractC1460aM3115a);
                AbstractC1026a.m3972w(f31264f, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(i10), this.f31267c);
            }
            AbstractC1460a.m5390v(abstractC1460aM35360c);
        } catch (Throwable th) {
            AbstractC1460a.m5390v(null);
            throw th;
        }
    }

    @Override // p456l2.InterfaceC8158b
    public synchronized void clear() {
        try {
            AbstractC1460a.m5390v(this.f31268d);
            this.f31268d = null;
            int size = this.f31267c.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC1460a.m5390v((AbstractC1460a) this.f31267c.valueAt(i10));
            }
            this.f31267c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: d */
    public synchronized AbstractC1460a mo35162d(int i10) {
        return f31263e.m35361b(this.f31265a.m3117c(i10));
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: e */
    public synchronized AbstractC1460a mo35163e(int i10) {
        return f31263e.m35361b(AbstractC1460a.m5388o(this.f31268d));
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: p */
    public synchronized boolean mo35164p(int i10) {
        return this.f31265a.m3116b(i10);
    }
}
