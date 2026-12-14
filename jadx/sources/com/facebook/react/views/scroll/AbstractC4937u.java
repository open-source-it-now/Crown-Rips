package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.ViewGroup;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4937u {

    /* JADX INFO: renamed from: f */
    public static final a f19719f = new a(null);

    /* JADX INFO: renamed from: a */
    private final double f19720a;

    /* JADX INFO: renamed from: b */
    private final Rect f19721b;

    /* JADX INFO: renamed from: c */
    private final Rect f19722c;

    /* JADX INFO: renamed from: d */
    private final Rect f19723d;

    /* JADX INFO: renamed from: e */
    private final ViewGroup f19724e;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC4937u m21635a(ViewGroup scrollView) {
            Intrinsics.checkNotNullParameter(scrollView, "scrollView");
            return C1212b.m4526A() ? new C4939w(scrollView) : new C4938v(scrollView);
        }

        private a() {
        }
    }

    public AbstractC4937u(ViewGroup scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.f19720a = C1212b.m4541P();
        this.f19721b = new Rect();
        this.f19722c = new Rect();
        this.f19723d = new Rect();
        this.f19724e = scrollView;
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC4937u m21622a(ViewGroup viewGroup) {
        return f19719f.m21635a(viewGroup);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m21623k(AbstractC4937u abstractC4937u, InterfaceC4934r interfaceC4934r, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateModes");
        }
        if ((i10 & 1) != 0) {
            interfaceC4934r = null;
        }
        abstractC4937u.mo21632j(interfaceC4934r);
    }

    /* JADX INFO: renamed from: b */
    protected final Rect m21624b() {
        return this.f19721b;
    }

    /* JADX INFO: renamed from: c */
    protected final double m21625c() {
        return this.f19720a;
    }

    /* JADX INFO: renamed from: d */
    protected final Rect m21626d() {
        return this.f19723d;
    }

    /* JADX INFO: renamed from: e */
    protected final ViewGroup m21627e() {
        return this.f19724e;
    }

    /* JADX INFO: renamed from: f */
    protected abstract Collection mo21628f();

    /* JADX INFO: renamed from: g */
    protected final Rect m21629g() {
        return this.f19722c;
    }

    /* JADX INFO: renamed from: h */
    public void mo21630h(InterfaceC4934r virtualView) {
        Intrinsics.checkNotNullParameter(virtualView, "virtualView");
        if (mo21628f().add(virtualView)) {
            if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
                AbstractC1026a.m3951b("VirtualViewContainerState:add", "virtualViewID=" + virtualView.getVirtualViewID());
            }
        } else if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerState:update", "virtualViewID=" + virtualView.getVirtualViewID());
        }
        mo21632j(virtualView);
    }

    /* JADX INFO: renamed from: i */
    public void mo21631i(InterfaceC4934r virtualView) {
        Intrinsics.checkNotNullParameter(virtualView, "virtualView");
        mo21628f().remove(virtualView);
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerState:remove", "virtualViewID=" + virtualView.getVirtualViewID());
        }
    }

    /* JADX INFO: renamed from: j */
    protected abstract void mo21632j(InterfaceC4934r interfaceC4934r);

    /* JADX INFO: renamed from: l */
    protected final void m21633l() {
        this.f19724e.getDrawingRect(this.f19722c);
        if (this.f19722c.isEmpty()) {
            if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
                AbstractC1026a.m3951b("VirtualViewContainerState:updateRects", "scrollView visibleRect is empty");
            }
            this.f19723d.set(this.f19722c);
            return;
        }
        this.f19723d.set(this.f19722c);
        Rect rect = this.f19723d;
        rect.inset((int) (((double) (-rect.width())) * this.f19720a), (int) (((double) (-this.f19723d.height())) * this.f19720a));
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerState:updateRects", "visibleRect " + this.f19722c + " prerenderRect " + this.f19723d);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m21634m() {
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerState:updateState", "");
        }
        m21623k(this, null, 1, null);
    }
}
