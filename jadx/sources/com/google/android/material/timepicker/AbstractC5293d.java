package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C3518e;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1794j;
import p395g5.C6671h;
import p395g5.C6673j;

/* JADX INFO: renamed from: com.google.android.material.timepicker.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5293d extends ConstraintLayout {

    /* JADX INFO: renamed from: E */
    private final Runnable f21427E;

    /* JADX INFO: renamed from: F */
    private int f21428F;

    /* JADX INFO: renamed from: G */
    private C6671h f21429G;

    public AbstractC5293d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(AbstractC1791g.f6051f, this);
        setBackground(m23742C());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6348l3, i10, 0);
        this.f21428F = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6355m3, 0);
        this.f21427E = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f21426a.mo23716H();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: B */
    private void m23741B(List list, C3518e c3518e, int i10) {
        Iterator it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            c3518e.m14310g(((View) it.next()).getId(), AbstractC1789e.f6021c, i10, size);
            size += 360.0f / list.size();
        }
    }

    /* JADX INFO: renamed from: C */
    private Drawable m23742C() {
        C6671h c6671h = new C6671h();
        this.f21429G = c6671h;
        c6671h.m29247X(new C6673j(0.5f));
        this.f21429G.m29250a0(ColorStateList.valueOf(-1));
        return this.f21429G;
    }

    /* JADX INFO: renamed from: G */
    private static boolean m23743G(View view) {
        return "skip".equals(view.getTag());
    }

    /* JADX INFO: renamed from: I */
    private void m23744I() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f21427E);
            handler.post(this.f21427E);
        }
    }

    /* JADX INFO: renamed from: D */
    int m23745D(int i10) {
        int i11 = this.f21428F;
        return i10 == 2 ? Math.round(i11 * 0.66f) : i11;
    }

    /* JADX INFO: renamed from: E */
    public int m23746E() {
        return this.f21428F;
    }

    /* JADX INFO: renamed from: F */
    public void mo23715F(int i10) {
        this.f21428F = i10;
        mo23716H();
    }

    /* JADX INFO: renamed from: H */
    protected void mo23716H() {
        C3518e c3518e = new C3518e();
        c3518e.m14309f(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != AbstractC1789e.f6021c && !m23743G(childAt)) {
                int i11 = (Integer) childAt.getTag(AbstractC1789e.f6029k);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m23741B((List) entry.getValue(), c3518e, m23745D(((Integer) entry.getKey()).intValue()));
        }
        c3518e.m14306c(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        m23744I();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        mo23716H();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m23744I();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f21429G.m29250a0(ColorStateList.valueOf(i10));
    }
}
