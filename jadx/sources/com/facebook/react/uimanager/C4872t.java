package com.facebook.react.uimanager;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p353d3.AbstractC6007a;
import p381f4.C6475w;
import p381f4.C6476x;
import p381f4.EnumC6477y;

/* JADX INFO: renamed from: com.facebook.react.uimanager.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4872t {

    /* JADX INFO: renamed from: a */
    private final ViewGroup f19356a;

    /* JADX INFO: renamed from: b */
    private int f19357b;

    /* JADX INFO: renamed from: c */
    private final float[] f19358c;

    /* JADX INFO: renamed from: d */
    private boolean f19359d;

    /* JADX INFO: renamed from: e */
    private long f19360e;

    /* JADX INFO: renamed from: f */
    private final C6476x f19361f;

    public C4872t(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.f19356a = viewGroup;
        this.f19357b = -1;
        this.f19358c = new float[2];
        this.f19360e = Long.MIN_VALUE;
        this.f19361f = new C6476x();
    }

    /* JADX INFO: renamed from: a */
    private final void m21233a(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f19357b == -1) {
            AbstractC1026a.m3944F("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        AbstractC6007a.m25536b(!this.f19359d, "Expected to not have already sent a cancel for this gesture");
        EventDispatcher eventDispatcher2 = (EventDispatcher) AbstractC6007a.m25537c(eventDispatcher);
        C6475w.a aVar = C6475w.f24981n;
        int iM21113f = C4837b0.m21113f(this.f19356a);
        int i10 = this.f19357b;
        EnumC6477y enumC6477y = EnumC6477y.CANCEL;
        long j10 = this.f19360e;
        float[] fArr = this.f19358c;
        eventDispatcher2.mo21136b(aVar.m27562a(iM21113f, i10, enumC6477y, motionEvent, j10, fArr[0], fArr[1], this.f19361f));
    }

    /* JADX INFO: renamed from: b */
    private final int m21234b(MotionEvent motionEvent) {
        return C4832Y.m21065c(motionEvent.getX(), motionEvent.getY(), this.f19356a, this.f19358c, null);
    }

    /* JADX INFO: renamed from: d */
    private final void m21235d(int i10, int i11, ReactContext reactContext) {
        UIManager uIManagerM21114g;
        if (reactContext == null || (uIManagerM21114g = C4837b0.m21114g(reactContext, 2)) == null) {
            return;
        }
        uIManagerM21114g.markActiveTouchForTag(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    private final void m21236g(int i10, int i11, ReactContext reactContext) {
        UIManager uIManagerM21114g;
        if (reactContext == null || (uIManagerM21114g = C4837b0.m21114g(reactContext, 2)) == null) {
            return;
        }
        uIManagerM21114g.sweepActiveTouchForTag(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public final void m21237c(MotionEvent ev, EventDispatcher eventDispatcher, ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        int action = ev.getAction() & JfifUtil.MARKER_FIRST_BYTE;
        if (action == 0) {
            if (this.f19357b != -1) {
                AbstractC1026a.m3959j("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.f19359d = false;
            this.f19360e = ev.getEventTime();
            this.f19357b = m21234b(ev);
            m21235d(C4837b0.m21113f(this.f19356a), this.f19357b, reactContext);
            C6475w.a aVar = C6475w.f24981n;
            int iM21113f = C4837b0.m21113f(this.f19356a);
            int i10 = this.f19357b;
            EnumC6477y enumC6477y = EnumC6477y.START;
            long j10 = this.f19360e;
            float[] fArr = this.f19358c;
            eventDispatcher.mo21136b(aVar.m27562a(iM21113f, i10, enumC6477y, ev, j10, fArr[0], fArr[1], this.f19361f));
            return;
        }
        if (this.f19359d) {
            return;
        }
        int i11 = this.f19357b;
        if (i11 == -1) {
            AbstractC1026a.m3959j("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            m21234b(ev);
            int iM21113f2 = C4837b0.m21113f(this.f19356a);
            C6475w.a aVar2 = C6475w.f24981n;
            int i12 = this.f19357b;
            EnumC6477y enumC6477y2 = EnumC6477y.END;
            long j11 = this.f19360e;
            float[] fArr2 = this.f19358c;
            eventDispatcher.mo21136b(aVar2.m27562a(iM21113f2, i12, enumC6477y2, ev, j11, fArr2[0], fArr2[1], this.f19361f));
            m21236g(iM21113f2, this.f19357b, reactContext);
            this.f19357b = -1;
            this.f19360e = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            m21234b(ev);
            C6475w.a aVar3 = C6475w.f24981n;
            int iM21113f3 = C4837b0.m21113f(this.f19356a);
            int i13 = this.f19357b;
            EnumC6477y enumC6477y3 = EnumC6477y.MOVE;
            long j12 = this.f19360e;
            float[] fArr3 = this.f19358c;
            eventDispatcher.mo21136b(aVar3.m27562a(iM21113f3, i13, enumC6477y3, ev, j12, fArr3[0], fArr3[1], this.f19361f));
            return;
        }
        if (action == 5) {
            C6475w.a aVar4 = C6475w.f24981n;
            int iM21113f4 = C4837b0.m21113f(this.f19356a);
            int i14 = this.f19357b;
            EnumC6477y enumC6477y4 = EnumC6477y.START;
            long j13 = this.f19360e;
            float[] fArr4 = this.f19358c;
            eventDispatcher.mo21136b(aVar4.m27562a(iM21113f4, i14, enumC6477y4, ev, j13, fArr4[0], fArr4[1], this.f19361f));
            return;
        }
        if (action == 6) {
            C6475w.a aVar5 = C6475w.f24981n;
            int iM21113f5 = C4837b0.m21113f(this.f19356a);
            int i15 = this.f19357b;
            EnumC6477y enumC6477y5 = EnumC6477y.END;
            long j14 = this.f19360e;
            float[] fArr5 = this.f19358c;
            eventDispatcher.mo21136b(aVar5.m27562a(iM21113f5, i15, enumC6477y5, ev, j14, fArr5[0], fArr5[1], this.f19361f));
            return;
        }
        if (action == 3) {
            if (this.f19361f.m27565c(ev.getDownTime())) {
                m21233a(ev, eventDispatcher);
            } else {
                AbstractC1026a.m3959j("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
            }
            m21236g(C4837b0.m21113f(this.f19356a), this.f19357b, reactContext);
            this.f19357b = -1;
            this.f19360e = Long.MIN_VALUE;
            return;
        }
        AbstractC1026a.m3944F("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + i11);
    }

    /* JADX INFO: renamed from: e */
    public final void m21238e(MotionEvent androidEvent, EventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(androidEvent, "androidEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        this.f19359d = false;
    }

    /* JADX INFO: renamed from: f */
    public final void m21239f(MotionEvent androidEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(androidEvent, "androidEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        if (this.f19359d) {
            return;
        }
        m21233a(androidEvent, eventDispatcher);
        this.f19359d = true;
        if (this.f19357b != -1) {
            m21236g(C4837b0.m21113f(this.f19356a), this.f19357b, reactContext);
        }
        this.f19357b = -1;
    }
}
