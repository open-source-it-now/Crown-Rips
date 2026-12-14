package com.facebook.react.views.scroll;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.facebook.imageutils.JfifUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4933q {

    /* JADX INFO: renamed from: a */
    private VelocityTracker f19715a;

    /* JADX INFO: renamed from: b */
    private float f19716b;

    /* JADX INFO: renamed from: c */
    private float f19717c;

    /* JADX INFO: renamed from: a */
    public final void m21616a(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.f19715a == null) {
            this.f19715a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f19715a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(ev);
            int action = ev.getAction() & JfifUtil.MARKER_FIRST_BYTE;
            if (action == 1 || action == 3) {
                velocityTracker.computeCurrentVelocity(1);
                this.f19716b = velocityTracker.getXVelocity();
                this.f19717c = velocityTracker.getYVelocity();
                velocityTracker.recycle();
                this.f19715a = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m21617b() {
        return this.f19716b;
    }

    /* JADX INFO: renamed from: c */
    public final float m21618c() {
        return this.f19717c;
    }
}
