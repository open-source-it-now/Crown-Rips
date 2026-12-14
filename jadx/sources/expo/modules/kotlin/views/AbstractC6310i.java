package expo.modules.kotlin.views;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.InterfaceC4830W;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;

/* JADX INFO: renamed from: expo.modules.kotlin.views.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6310i extends LinearLayout {
    private final C2676d appContext;
    private final C6317p shadowNodeProxy;
    private final boolean shouldUseAndroidLayout;
    private InterfaceC4830W stateWrapper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6310i(Context context, C2676d appContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.shadowNodeProxy = new C6317p(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m26983c(AbstractC6310i abstractC6310i) {
        if (abstractC6310i.isAttachedToWindow() && abstractC6310i.isLayoutRequested()) {
            abstractC6310i.measureAndLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m26984d(AbstractC6310i abstractC6310i) {
        abstractC6310i.measureAndLayout();
    }

    public void clipToPaddingBox(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getClipToPadding()) {
            C4834a.m21080a(this, canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        clipToPaddingBox(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void forceLayout() {
        super.forceLayout();
        if (getShouldUseAndroidLayout() && isAttachedToWindow() && isLaidOut()) {
            post(new Runnable() { // from class: expo.modules.kotlin.views.h
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC6310i.m26983c(this.f23968a);
                }
            });
        }
    }

    public final C2676d getAppContext() {
        return this.appContext;
    }

    public final C6317p getShadowNodeProxy() {
        return this.shadowNodeProxy;
    }

    public boolean getShouldUseAndroidLayout() {
        return this.shouldUseAndroidLayout;
    }

    public final InterfaceC4830W getStateWrapper() {
        return this.stateWrapper;
    }

    public final void measureAndLayout() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (getShouldUseAndroidLayout()) {
            post(new Runnable() { // from class: expo.modules.kotlin.views.g
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC6310i.m26984d(this.f23967a);
                }
            });
        }
    }

    public final void setStateWrapper(InterfaceC4830W interfaceC4830W) {
        this.stateWrapper = interfaceC4830W;
    }
}
