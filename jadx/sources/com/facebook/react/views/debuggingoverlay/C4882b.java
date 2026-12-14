package com.facebook.react.views.debuggingoverlay;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.debuggingoverlay.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4882b extends View {

    /* JADX INFO: renamed from: a */
    private final Paint f19388a;

    /* JADX INFO: renamed from: b */
    private final HashMap f19389b;

    /* JADX INFO: renamed from: c */
    private final HashMap f19390c;

    /* JADX INFO: renamed from: d */
    private final Paint f19391d;

    /* JADX INFO: renamed from: e */
    private List f19392e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4882b(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.f19388a = paint;
        this.f19389b = new HashMap();
        this.f19390c = new HashMap();
        Paint paint2 = new Paint();
        this.f19391d = paint2;
        this.f19392e = new ArrayList();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(6.0f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-859248897);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m21292c(C4882b c4882b, int i10) {
        c4882b.f19389b.remove(Integer.valueOf(i10));
        c4882b.f19390c.remove(Integer.valueOf(i10));
        c4882b.invalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m21293b() {
        this.f19392e.clear();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        for (Object obj : this.f19389b.values()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            C4883c c4883c = (C4883c) obj;
            this.f19388a.setColor(c4883c.m21294a());
            canvas.drawRect(c4883c.m21296c(), this.f19388a);
            final int iM21295b = c4883c.m21295b();
            Runnable runnable = new Runnable() { // from class: com.facebook.react.views.debuggingoverlay.a
                @Override // java.lang.Runnable
                public final void run() {
                    C4882b.m21292c(this.f19386a, iM21295b);
                }
            };
            if (!this.f19390c.containsKey(Integer.valueOf(iM21295b))) {
                this.f19390c.put(Integer.valueOf(iM21295b), runnable);
                UiThreadUtil.runOnUiThread(runnable, 2000L);
            }
        }
        Iterator it = this.f19392e.iterator();
        while (it.hasNext()) {
            canvas.drawRect((RectF) it.next(), this.f19391d);
        }
    }

    public final void setHighlightedElementsRectangles(List<RectF> elementsRectangles) {
        Intrinsics.checkNotNullParameter(elementsRectangles, "elementsRectangles");
        this.f19392e = elementsRectangles;
        invalidate();
    }

    public final void setTraceUpdates(List<C4883c> traceUpdates) {
        Intrinsics.checkNotNullParameter(traceUpdates, "traceUpdates");
        for (C4883c c4883c : traceUpdates) {
            int iM21295b = c4883c.m21295b();
            if (this.f19390c.containsKey(Integer.valueOf(iM21295b))) {
                Runnable runnable = (Runnable) this.f19390c.get(Integer.valueOf(iM21295b));
                if (runnable != null) {
                    UiThreadUtil.removeOnUiThread(runnable);
                }
                this.f19390c.remove(Integer.valueOf(iM21295b));
            }
            this.f19389b.put(Integer.valueOf(iM21295b), c4883c);
        }
        invalidate();
    }
}
