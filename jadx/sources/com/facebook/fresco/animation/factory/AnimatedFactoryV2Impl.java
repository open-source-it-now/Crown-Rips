package com.facebook.fresco.animation.factory;

import android.content.Context;
import android.graphics.Rect;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.concurrent.ExecutorService;
import p051E2.C0514e;
import p051E2.InterfaceC0510a;
import p063F2.C0601e;
import p063F2.InterfaceC0597a;
import p063F2.InterfaceC0600d;
import p074G1.C0774d;
import p074G1.C0779i;
import p074G1.InterfaceExecutorServiceC0777g;
import p075G2.C0780a;
import p075G2.InterfaceC0781b;
import p087H2.C0854a;
import p098I1.AbstractC0928o;
import p098I1.InterfaceC0927n;
import p111J2.AbstractC1032d;
import p123K2.InterfaceC1198n;
import p135L2.C1303c;
import p147M2.InterfaceC1506p;
import p183P2.InterfaceC1902c;
import p195Q2.InterfaceC2065a;
import p207R2.C2141k;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2146p;
import p543s2.C8931d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class AnimatedFactoryV2Impl implements InterfaceC0597a {

    /* JADX INFO: renamed from: a */
    private final AbstractC1032d f17404a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1506p f17405b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1198n f17406c;

    /* JADX INFO: renamed from: d */
    private final boolean f17407d;

    /* JADX INFO: renamed from: e */
    private InterfaceC0600d f17408e;

    /* JADX INFO: renamed from: f */
    private InterfaceC0781b f17409f;

    /* JADX INFO: renamed from: g */
    private C0854a f17410g;

    /* JADX INFO: renamed from: h */
    private InterfaceC2065a f17411h;

    /* JADX INFO: renamed from: i */
    private InterfaceExecutorServiceC0777g f17412i;

    /* JADX INFO: renamed from: j */
    private int f17413j;

    /* JADX INFO: renamed from: k */
    private final boolean f17414k;

    /* JADX INFO: renamed from: l */
    private int f17415l;

    /* JADX INFO: renamed from: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4347a implements InterfaceC1902c {
        C4347a() {
        }

        @Override // p183P2.InterfaceC1902c
        /* JADX INFO: renamed from: a */
        public InterfaceC2135e mo7367a(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c) {
            return AnimatedFactoryV2Impl.this.m19274n().mo2378a(c2141k, c1303c, c1303c.f4303i);
        }
    }

    /* JADX INFO: renamed from: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4348b implements InterfaceC0781b {
        C4348b() {
        }

        @Override // p075G2.InterfaceC0781b
        /* JADX INFO: renamed from: a */
        public InterfaceC0510a mo3112a(C0514e c0514e, Rect rect) {
            return new C0780a(AnimatedFactoryV2Impl.this.m19273m(), c0514e, rect, AnimatedFactoryV2Impl.this.f17407d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4349c implements InterfaceC0781b {
        C4349c() {
        }

        @Override // p075G2.InterfaceC0781b
        /* JADX INFO: renamed from: a */
        public InterfaceC0510a mo3112a(C0514e c0514e, Rect rect) {
            return new C0780a(AnimatedFactoryV2Impl.this.m19273m(), c0514e, rect, AnimatedFactoryV2Impl.this.f17407d);
        }
    }

    public AnimatedFactoryV2Impl(AbstractC1032d abstractC1032d, InterfaceC1506p interfaceC1506p, InterfaceC1198n interfaceC1198n, boolean z10, boolean z11, int i10, int i11, InterfaceExecutorServiceC0777g interfaceExecutorServiceC0777g) {
        this.f17404a = abstractC1032d;
        this.f17405b = interfaceC1506p;
        this.f17406c = interfaceC1198n;
        this.f17413j = i10;
        this.f17414k = z11;
        this.f17407d = z10;
        this.f17412i = interfaceExecutorServiceC0777g;
        this.f17415l = i11;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Integer m19265e() {
        return 2;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Integer m19266f() {
        return 3;
    }

    /* JADX INFO: renamed from: j */
    private InterfaceC0600d m19270j() {
        return new C0601e(new C4349c(), this.f17404a, this.f17414k);
    }

    /* JADX INFO: renamed from: k */
    private C8931d m19271k() {
        InterfaceC0927n interfaceC0927n = new InterfaceC0927n() { // from class: s2.b
            @Override // p098I1.InterfaceC0927n
            public final Object get() {
                return AnimatedFactoryV2Impl.m19265e();
            }
        };
        ExecutorService c0774d = this.f17412i;
        if (c0774d == null) {
            c0774d = new C0774d(this.f17405b.mo5525a());
        }
        InterfaceC0927n interfaceC0927n2 = new InterfaceC0927n() { // from class: s2.c
            @Override // p098I1.InterfaceC0927n
            public final Object get() {
                return AnimatedFactoryV2Impl.m19266f();
            }
        };
        InterfaceC0927n interfaceC0927n3 = AbstractC0928o.f2926b;
        return new C8931d(m19272l(), C0779i.m3103A(), c0774d, RealtimeSinceBootClock.get(), this.f17404a, this.f17406c, interfaceC0927n, interfaceC0927n2, interfaceC0927n3, AbstractC0928o.m3510a(Boolean.valueOf(this.f17414k)), AbstractC0928o.m3510a(Boolean.valueOf(this.f17407d)), AbstractC0928o.m3510a(Integer.valueOf(this.f17413j)), AbstractC0928o.m3510a(Integer.valueOf(this.f17415l)));
    }

    /* JADX INFO: renamed from: l */
    private InterfaceC0781b m19272l() {
        if (this.f17409f == null) {
            this.f17409f = new C4348b();
        }
        return this.f17409f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public C0854a m19273m() {
        if (this.f17410g == null) {
            this.f17410g = new C0854a();
        }
        return this.f17410g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public InterfaceC0600d m19274n() {
        if (this.f17408e == null) {
            this.f17408e = m19270j();
        }
        return this.f17408e;
    }

    @Override // p063F2.InterfaceC0597a
    /* JADX INFO: renamed from: a */
    public InterfaceC2065a mo2372a(Context context) {
        if (this.f17411h == null) {
            this.f17411h = m19271k();
        }
        return this.f17411h;
    }

    @Override // p063F2.InterfaceC0597a
    /* JADX INFO: renamed from: b */
    public InterfaceC1902c mo2373b() {
        return new C4347a();
    }

    @Override // p063F2.InterfaceC0597a
    /* JADX INFO: renamed from: c */
    public InterfaceC1902c mo2374c() {
        return new InterfaceC1902c() { // from class: s2.a
            @Override // p183P2.InterfaceC1902c
            /* JADX INFO: renamed from: a */
            public final InterfaceC2135e mo7367a(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c) {
                return this.f33463a.m19274n().mo2379b(c2141k, c1303c, c1303c.f4303i);
            }
        };
    }
}
