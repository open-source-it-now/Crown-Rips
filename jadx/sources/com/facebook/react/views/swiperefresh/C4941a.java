package com.facebook.react.views.swiperefresh;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.swiperefreshlayout.widget.AbstractC3878c;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p381f4.C6469q;

/* JADX INFO: renamed from: com.facebook.react.views.swiperefresh.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4941a extends AbstractC3878c {

    /* JADX INFO: renamed from: h0 */
    private static final a f19732h0 = new a(null);

    /* JADX INFO: renamed from: a0 */
    private boolean f19733a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f19734b0;

    /* JADX INFO: renamed from: c0 */
    private float f19735c0;

    /* JADX INFO: renamed from: d0 */
    private final int f19736d0;

    /* JADX INFO: renamed from: e0 */
    private float f19737e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f19738f0;

    /* JADX INFO: renamed from: g0 */
    private boolean f19739g0;

    /* JADX INFO: renamed from: com.facebook.react.views.swiperefresh.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4941a(ReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f19736d0 = ViewConfiguration.get(reactContext).getScaledTouchSlop();
    }

    /* JADX INFO: renamed from: B */
    private final boolean m21640B(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f19737e0 = motionEvent.getX();
            this.f19738f0 = false;
        } else if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.f19737e0);
            if (this.f19738f0 || fAbs > this.f19736d0) {
                this.f19738f0 = true;
                return false;
            }
        }
        return true;
    }

    @Override // androidx.swiperefreshlayout.widget.AbstractC3878c
    /* JADX INFO: renamed from: c */
    public boolean mo17522c() {
        View childAt = getChildAt(0);
        return childAt != null ? childAt.canScrollVertically(-1) : super.mo17522c();
    }

    @Override // androidx.swiperefreshlayout.widget.AbstractC3878c, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!m21640B(ev) || !super.onInterceptTouchEvent(ev)) {
            return false;
        }
        C6469q.m27514b(this, ev);
        this.f19739g0 = true;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    @Override // androidx.swiperefreshlayout.widget.AbstractC3878c, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f19733a0) {
            return;
        }
        this.f19733a0 = true;
        setProgressViewOffset(this.f19735c0);
        setRefreshing(this.f19734b0);
    }

    @Override // androidx.swiperefreshlayout.widget.AbstractC3878c, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 1 && this.f19739g0) {
            C6469q.m27513a(this, ev);
            this.f19739g0 = false;
        }
        return super.onTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public final void setProgressViewOffset(float f10) {
        this.f19735c0 = f10;
        if (this.f19733a0) {
            int progressCircleDiameter = getProgressCircleDiameter();
            m17526s(false, Math.round(C4878z.m21281i(f10)) - progressCircleDiameter, Math.round(C4878z.m21281i(f10 + 64.0f)) - progressCircleDiameter);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.AbstractC3878c
    public void setRefreshing(boolean z10) {
        this.f19734b0 = z10;
        if (this.f19733a0) {
            super.setRefreshing(z10);
        }
    }
}
