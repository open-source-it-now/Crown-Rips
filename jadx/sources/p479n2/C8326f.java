package p479n2;

import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p146M1.AbstractC1460a;
import p442k2.InterfaceC7835a;
import p442k2.InterfaceC7838d;
import p456l2.InterfaceC8158b;
import p456l2.InterfaceC8159c;
import p506p2.C8581e;
import p506p2.C8587k;
import p506p2.C8588l;
import p506p2.InterfaceC8585i;
import p506p2.InterfaceC8586j;

/* JADX INFO: renamed from: n2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8326f implements InterfaceC8321a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7838d f31545a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8159c f31546b;

    /* JADX INFO: renamed from: c */
    private final C8587k f31547c;

    /* JADX INFO: renamed from: d */
    private final boolean f31548d;

    /* JADX INFO: renamed from: e */
    private final String f31549e;

    /* JADX INFO: renamed from: f */
    private final int f31550f;

    /* JADX INFO: renamed from: g */
    private final int f31551g;

    /* JADX INFO: renamed from: h */
    private InterfaceC8586j f31552h;

    /* JADX INFO: renamed from: i */
    private final int f31553i;

    /* JADX INFO: renamed from: j */
    private int f31554j;

    /* JADX INFO: renamed from: k */
    private final a f31555k;

    /* JADX INFO: renamed from: n2.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC8585i {

        /* JADX INFO: renamed from: a */
        private final int f31556a;

        a() {
            this.f31556a = C8326f.this.f31553i;
        }

        @Override // p506p2.InterfaceC8585i
        /* JADX INFO: renamed from: a */
        public int mo35857a() {
            return this.f31556a;
        }

        @Override // p506p2.InterfaceC8585i
        /* JADX INFO: renamed from: b */
        public int mo35858b() {
            return C8326f.this.f31554j;
        }

        @Override // p506p2.InterfaceC8585i
        /* JADX INFO: renamed from: c */
        public void mo35859c(int i10) {
            if (i10 != C8326f.this.f31554j) {
                C8326f c8326f = C8326f.this;
                c8326f.f31554j = AbstractC8056f.m34716k(i10, 1, c8326f.f31553i);
                InterfaceC8586j interfaceC8586jM35855l = C8326f.this.m35855l();
                if (interfaceC8586jM35855l != null) {
                    interfaceC8586jM35855l.mo37113c(C8326f.this.f31554j);
                }
            }
        }
    }

    public C8326f(String str, InterfaceC7838d animationInformation, InterfaceC8159c bitmapFrameRenderer, C8587k frameLoaderFactory, boolean z10) {
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        Intrinsics.checkNotNullParameter(frameLoaderFactory, "frameLoaderFactory");
        this.f31545a = animationInformation;
        this.f31546b = bitmapFrameRenderer;
        this.f31547c = frameLoaderFactory;
        this.f31548d = z10;
        this.f31549e = str == null ? String.valueOf(hashCode()) : str;
        this.f31550f = animationInformation.mo34039l();
        this.f31551g = animationInformation.mo34036h();
        int iM35854k = m35854k(animationInformation);
        this.f31553i = iM35854k;
        this.f31554j = iM35854k;
        this.f31555k = new a();
    }

    /* JADX INFO: renamed from: j */
    private final C8327g m35853j(int i10, int i11) {
        if (!this.f31548d) {
            return new C8327g(this.f31550f, this.f31551g);
        }
        int iG = this.f31550f;
        int iG2 = this.f31551g;
        if (i10 < iG || i11 < iG2) {
            double d10 = ((double) iG) / ((double) iG2);
            if (i11 > i10) {
                iG2 = AbstractC8056f.m34712g(i11, iG2);
                iG = (int) (((double) iG2) * d10);
            } else {
                iG = AbstractC8056f.m34712g(i10, iG);
                iG2 = (int) (((double) iG) / d10);
            }
        }
        return new C8327g(iG, iG2);
    }

    /* JADX INFO: renamed from: k */
    private final int m35854k(InterfaceC7838d interfaceC7838d) {
        return (int) AbstractC8056f.m34709d(TimeUnit.SECONDS.toMillis(1L) / ((long) (interfaceC7838d.mo34037i() / interfaceC7838d.mo34034a())), 1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final InterfaceC8586j m35855l() {
        if (this.f31552h == null) {
            this.f31552h = this.f31547c.m37125b(this.f31549e, this.f31546b, this.f31545a);
        }
        return this.f31552h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m35856m() {
        return Unit.f30640a;
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: a */
    public void mo35829a(int i10, int i11, Function0 function0) {
        if (i10 <= 0 || i11 <= 0 || this.f31550f <= 0 || this.f31551g <= 0) {
            return;
        }
        C8327g c8327gM35853j = m35853j(i10, i11);
        InterfaceC8586j interfaceC8586jM35855l = m35855l();
        if (interfaceC8586jM35855l != null) {
            int iM35861b = c8327gM35853j.m35861b();
            int iM35861b2 = c8327gM35853j.m35861b();
            if (function0 == null) {
                function0 = new Function0() { // from class: n2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8326f.m35856m();
                    }
                };
            }
            interfaceC8586jM35855l.mo37111a(iM35861b, iM35861b2, function0);
        }
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: b */
    public AbstractC1460a mo35830b(int i10, int i11, int i12) {
        C8327g c8327gM35853j = m35853j(i11, i12);
        InterfaceC8586j interfaceC8586jM35855l = m35855l();
        C8588l c8588lMo37112b = interfaceC8586jM35855l != null ? interfaceC8586jM35855l.mo37112b(i10, c8327gM35853j.m35861b(), c8327gM35853j.m35860a()) : null;
        if (c8588lMo37112b != null) {
            C8581e.f32378a.m37099h(this.f31555k, c8588lMo37112b);
        }
        if (c8588lMo37112b != null) {
            return c8588lMo37112b.m37128a();
        }
        return null;
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: c */
    public void mo35831c() {
        InterfaceC8586j interfaceC8586jM35855l = m35855l();
        if (interfaceC8586jM35855l != null) {
            C8587k.f32407d.m37127b(this.f31549e, interfaceC8586jM35855l);
        }
        this.f31552h = null;
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: d */
    public void mo35832d(InterfaceC8322b interfaceC8322b, InterfaceC8158b interfaceC8158b, InterfaceC7835a interfaceC7835a, int i10, Function0 function0) {
        InterfaceC8321a.a.m35837e(this, interfaceC8322b, interfaceC8158b, interfaceC7835a, i10, function0);
    }

    @Override // p479n2.InterfaceC8321a
    public void onStop() {
        InterfaceC8586j interfaceC8586jM35855l = m35855l();
        if (interfaceC8586jM35855l != null) {
            interfaceC8586jM35855l.onStop();
        }
        mo35831c();
    }
}
