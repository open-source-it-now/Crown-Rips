package com.facebook.react.views.virtual.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.uimanager.InterfaceC4805D;
import com.facebook.react.uimanager.InterfaceC4811J;
import com.facebook.react.views.scroll.AbstractC4937u;
import com.facebook.react.views.scroll.InterfaceC4934r;
import com.facebook.react.views.scroll.InterfaceC4935s;
import com.facebook.react.views.view.C5007f;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p462l8.C8206k;
import p508p4.EnumC8591a;
import p508p4.EnumC8595e;
import p508p4.InterfaceC8592b;

/* JADX INFO: renamed from: com.facebook.react.views.virtual.view.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC5012a extends C5007f implements InterfaceC4934r, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: D */
    private EnumC8591a f20007D;

    /* JADX INFO: renamed from: E */
    private InterfaceC8592b f20008E;

    /* JADX INFO: renamed from: F */
    private EnumC8595e f20009F;

    /* JADX INFO: renamed from: G */
    private InterfaceC4935s f20010G;

    /* JADX INFO: renamed from: H */
    private final Rect f20011H;

    /* JADX INFO: renamed from: I */
    private final Rect f20012I;

    /* JADX INFO: renamed from: J */
    private final Rect f20013J;

    /* JADX INFO: renamed from: K */
    private int f20014K;

    /* JADX INFO: renamed from: L */
    private int f20015L;

    /* JADX INFO: renamed from: M */
    private boolean f20016M;

    /* JADX INFO: renamed from: com.facebook.react.views.virtual.view.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20017a;

        static {
            int[] iArr = new int[EnumC8591a.values().length];
            try {
                iArr[EnumC8591a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8591a.Prerender.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8591a.Hidden.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20017a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnLayoutChangeListenerC5012a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f20009F = EnumC8595e.Unknown;
        this.f20011H = new Rect();
        this.f20012I = new Rect();
        this.f20013J = new Rect();
    }

    /* JADX INFO: renamed from: M */
    private final void m21966M() {
        m21968P(false);
    }

    /* JADX INFO: renamed from: O */
    private final void m21967O() {
        AbstractC4937u virtualViewContainerState;
        if (!Intrinsics.m34617b(this.f20011H, getContainerRelativeRect())) {
            InterfaceC4935s interfaceC4935s = this.f20010G;
            if (interfaceC4935s != null) {
                if (interfaceC4935s != null && (virtualViewContainerState = interfaceC4935s.getVirtualViewContainerState()) != null) {
                    virtualViewContainerState.mo21630h(this);
                }
                this.f20011H.set(getContainerRelativeRect());
                return;
            }
            return;
        }
        if (AbstractC5013b.f20018a && C1212b.m4527B()) {
            AbstractC1026a.m3951b("ReactVirtualView:[" + getVirtualViewID() + "]:reportRectChangeToContainer", "no rect change " + getContainerRelativeRect());
        }
    }

    /* JADX INFO: renamed from: P */
    private final InterfaceC4935s m21968P(boolean z10) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof InterfaceC4935s) {
                return (InterfaceC4935s) parent;
            }
            if (parent instanceof InterfaceC4811J) {
                return null;
            }
            if (parent instanceof View) {
                View view = (View) parent;
                view.removeOnLayoutChangeListener(this);
                if (z10) {
                    view.addOnLayoutChangeListener(this);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    private final void m21969Q() {
        InterfaceC4935s interfaceC4935s = this.f20010G;
        if (interfaceC4935s == null) {
            return;
        }
        this.f20014K = 0;
        this.f20015L = 0;
        for (ViewParent parent = getParent(); parent != null && !Intrinsics.m34617b(parent, interfaceC4935s); parent = parent.getParent()) {
            if (parent instanceof View) {
                View view = (View) parent;
                this.f20014K += view.getLeft();
                this.f20015L += view.getTop();
            }
        }
        getContainerRelativeRect().set(getLeft() + this.f20014K, getTop() + this.f20015L, getRight() + this.f20014K, getBottom() + this.f20015L);
    }

    private final InterfaceC4935s getScrollView() {
        return m21968P(true);
    }

    /* JADX INFO: renamed from: N */
    public final void m21970N() {
        this.f20010G = getScrollView();
        if (this.f20016M) {
            m21969Q();
            m21967O();
        }
        if (AbstractC5013b.f20018a && C1212b.m4527B()) {
            AbstractC1026a.m3951b("ReactVirtualView:[" + getVirtualViewID() + "]:doAttachedToWindow", "");
        }
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4934r
    /* JADX INFO: renamed from: b */
    public void mo21619b(EnumC8591a newMode, Rect thresholdRect) {
        InterfaceC8592b interfaceC8592b;
        InterfaceC8592b interfaceC8592b2;
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        Intrinsics.checkNotNullParameter(thresholdRect, "thresholdRect");
        if (this.f20008E == null || this.f20010G == null) {
            return;
        }
        EnumC8591a enumC8591a = EnumC8591a.Visible;
        if (newMode == enumC8591a) {
            mo20990c(null);
        }
        EnumC8591a enumC8591a2 = this.f20007D;
        if (newMode == enumC8591a2) {
            if (AbstractC5013b.f20018a && C1212b.m4527B()) {
                AbstractC1026a.m3951b("ReactVirtualView:[" + getVirtualViewID() + "]:onModeChange", "no change " + newMode);
                return;
            }
            return;
        }
        this.f20007D = newMode;
        if (AbstractC5013b.f20018a && C1212b.m4527B()) {
            AbstractC1026a.m3951b("ReactVirtualView:[" + getVirtualViewID() + "]:onModeChange", enumC8591a2 + "->" + newMode);
        }
        if (enumC8591a2 == enumC8591a) {
            mo20990c(null);
        }
        int i10 = a.f20017a[newMode.ordinal()];
        if (i10 == 1) {
            if ((enumC8591a2 == null || enumC8591a2 == EnumC8591a.Hidden || this.f20009F != EnumC8595e.Rendered) && (interfaceC8592b = this.f20008E) != null) {
                interfaceC8592b.mo21972a(enumC8591a, getContainerRelativeRect(), thresholdRect, true);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (enumC8591a2 == enumC8591a || (interfaceC8592b2 = this.f20008E) == null) {
                return;
            }
            interfaceC8592b2.mo21972a(EnumC8591a.Prerender, getContainerRelativeRect(), thresholdRect, false);
            return;
        }
        if (i10 != 3) {
            throw new C8206k();
        }
        InterfaceC8592b interfaceC8592b3 = this.f20008E;
        if (interfaceC8592b3 != null) {
            interfaceC8592b3.mo21972a(EnumC8591a.Hidden, getContainerRelativeRect(), thresholdRect, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.views.view.C5007f, com.facebook.react.uimanager.InterfaceC4805D
    /* JADX INFO: renamed from: c */
    public void mo20990c(Set set) {
        if (get_removeClippedSubviews$ReactAndroid_release()) {
            if (this.f20010G == null) {
                super.mo20990c(set);
                return;
            }
            Rect clippingRect$ReactAndroid_release = getClippingRect$ReactAndroid_release();
            if (clippingRect$ReactAndroid_release == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InterfaceC4935s interfaceC4935s = this.f20010G;
            if (interfaceC4935s == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Intrinsics.m34620e(interfaceC4935s, "null cannot be cast to non-null type com.facebook.react.uimanager.ReactClippingViewGroup");
            InterfaceC4805D interfaceC4805D = (InterfaceC4805D) interfaceC4935s;
            if (interfaceC4805D.getRemoveClippedSubviews()) {
                interfaceC4805D.mo20991g(clippingRect$ReactAndroid_release);
            } else {
                ((View) interfaceC4805D).getDrawingRect(clippingRect$ReactAndroid_release);
            }
            clippingRect$ReactAndroid_release.intersect(getContainerRelativeRect());
            clippingRect$ReactAndroid_release.offset(-getContainerRelativeRect().left, -getContainerRelativeRect().top);
            if (Intrinsics.m34617b(this.f20012I, clippingRect$ReactAndroid_release)) {
                return;
            }
            m21953H(clippingRect$ReactAndroid_release, set);
            this.f20012I.set(clippingRect$ReactAndroid_release);
        }
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4934r
    public Rect getContainerRelativeRect() {
        return this.f20013J;
    }

    public final EnumC8591a getMode$ReactAndroid_release() {
        return this.f20007D;
    }

    public final InterfaceC8592b getModeChangeEmitter$ReactAndroid_release() {
        return this.f20008E;
    }

    public final String getNativeId$ReactAndroid_release() {
        Object tag = getTag(AbstractC4683k.f18788J);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final EnumC8595e getRenderState$ReactAndroid_release() {
        return this.f20009F;
    }

    @Override // com.facebook.react.views.scroll.InterfaceC4934r
    public String getVirtualViewID() {
        String nativeId$ReactAndroid_release = getNativeId$ReactAndroid_release();
        if (nativeId$ReactAndroid_release == null) {
            nativeId$ReactAndroid_release = "unknown";
        }
        return nativeId$ReactAndroid_release + ":::" + getId();
    }

    @Override // com.facebook.react.views.view.C5007f, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m21970N();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo21960w();
    }

    @Override // com.facebook.react.views.view.C5007f, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f20016M = true;
        if (z10) {
            Rect containerRelativeRect = getContainerRelativeRect();
            int i14 = this.f20014K;
            int i15 = this.f20015L;
            containerRelativeRect.set(i10 + i14, i11 + i15, i12 + i14, i13 + i15);
            if (AbstractC5013b.f20018a && C1212b.m4527B()) {
                AbstractC1026a.m3951b("ReactVirtualView:[" + getVirtualViewID() + "]:onLayout", "containerRelativeRect=" + getContainerRelativeRect());
            }
            m21967O();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i14 == i10 && i15 == i11) {
            return;
        }
        m21969Q();
        if (AbstractC5013b.f20018a && C1212b.m4527B()) {
            AbstractC1026a.m3951b("ReactVirtualView:[" + getVirtualViewID() + "]:onLayoutChange", "containerRelativeRect=" + getContainerRelativeRect());
        }
        m21967O();
    }

    @Override // com.facebook.react.views.view.C5007f, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        getContainerRelativeRect().set(getLeft() + this.f20014K, getTop() + this.f20015L, getRight() + this.f20014K, getBottom() + this.f20015L);
        if (AbstractC5013b.f20018a && C1212b.m4527B()) {
            AbstractC1026a.m3951b("ReactVirtualView:[" + getVirtualViewID() + "]:onSizeChanged", "container=" + getContainerRelativeRect());
        }
        m21967O();
    }

    public final void setMode$ReactAndroid_release(EnumC8591a enumC8591a) {
        this.f20007D = enumC8591a;
    }

    public final void setModeChangeEmitter$ReactAndroid_release(InterfaceC8592b interfaceC8592b) {
        this.f20008E = interfaceC8592b;
    }

    public final void setRenderState$ReactAndroid_release(EnumC8595e enumC8595e) {
        Intrinsics.checkNotNullParameter(enumC8595e, "<set-?>");
        this.f20009F = enumC8595e;
    }

    @Override // com.facebook.react.views.view.C5007f
    /* JADX INFO: renamed from: w */
    public void mo21960w() {
        AbstractC4937u virtualViewContainerState;
        m21966M();
        InterfaceC4935s interfaceC4935s = this.f20010G;
        if (interfaceC4935s != null && (virtualViewContainerState = interfaceC4935s.getVirtualViewContainerState()) != null) {
            virtualViewContainerState.mo21631i(this);
        }
        this.f20010G = null;
        this.f20007D = null;
        this.f20008E = null;
        this.f20016M = false;
        this.f20011H.setEmpty();
        this.f20012I.setEmpty();
        getContainerRelativeRect().setEmpty();
    }
}
