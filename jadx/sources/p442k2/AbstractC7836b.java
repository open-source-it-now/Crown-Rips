package p442k2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7836b implements InterfaceC7835a {

    /* JADX INFO: renamed from: e */
    public static final a f30376e = new a(null);

    /* JADX INFO: renamed from: a */
    private InterfaceC7835a f30377a;

    /* JADX INFO: renamed from: b */
    private int f30378b = -1;

    /* JADX INFO: renamed from: c */
    private ColorFilter f30379c;

    /* JADX INFO: renamed from: d */
    private Rect f30380d;

    /* JADX INFO: renamed from: k2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC7836b(InterfaceC7835a interfaceC7835a) {
        this.f30377a = interfaceC7835a;
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: a */
    public int mo34034a() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return 0;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34034a();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: b */
    public int mo34035b() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return 0;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34035b();
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: c */
    public int mo34027c() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return -1;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34027c();
    }

    @Override // p442k2.InterfaceC7835a
    public void clear() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a != null) {
            interfaceC7835a.clear();
        }
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: d */
    public void mo34028d(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a != null) {
            interfaceC7835a.mo34028d(bounds);
        }
        this.f30380d = bounds;
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: e */
    public int mo34029e() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return -1;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34029e();
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: g */
    public void mo34030g(ColorFilter colorFilter) {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a != null) {
            interfaceC7835a.mo34030g(colorFilter);
        }
        this.f30379c = colorFilter;
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: h */
    public int mo34036h() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return 0;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34036h();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: i */
    public int mo34037i() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return 0;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34037i();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: j */
    public int mo34038j(int i10) {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return 0;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34038j(i10);
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: k */
    public void mo34031k(int i10) {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a != null) {
            interfaceC7835a.mo34031k(i10);
        }
        this.f30378b = i10;
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: l */
    public int mo34039l() {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a == null) {
            return 0;
        }
        Intrinsics.m34619d(interfaceC7835a);
        return interfaceC7835a.mo34039l();
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: m */
    public void mo34032m(InterfaceC7835a.a aVar) {
        InterfaceC7835a interfaceC7835a = this.f30377a;
        if (interfaceC7835a != null) {
            interfaceC7835a.mo34032m(aVar);
        }
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: n */
    public boolean mo34033n(Drawable parent, Canvas canvas, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        InterfaceC7835a interfaceC7835a = this.f30377a;
        return interfaceC7835a != null && interfaceC7835a.mo34033n(parent, canvas, i10);
    }
}
