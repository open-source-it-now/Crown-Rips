package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import java.util.Calendar;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p173O4.AbstractC1789e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a */
    private final Calendar f20785a;

    /* JADX INFO: renamed from: b */
    private final boolean f20786b;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5189a extends C1622a {
        C5189a() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6926r0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m22979a(int i10, Rect rect) {
        if (i10 == 33) {
            setSelection(getAdapter().m23086k());
        } else if (i10 == 130) {
            setSelection(getAdapter().m23081b());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5203n getAdapter() {
        return (C5203n) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C5203n adapter = getAdapter();
        adapter.getClass();
        int iMax = Math.max(adapter.m23081b(), getFirstVisiblePosition());
        int iMin = Math.min(adapter.m23086k(), getLastVisiblePosition());
        adapter.getItem(iMax);
        adapter.getItem(iMin);
        throw null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            m22979a(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1 || (selectedItemPosition >= getAdapter().m23081b() && selectedItemPosition <= getAdapter().m23086k())) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter().m23081b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.f20786b) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i10) {
        if (i10 < getAdapter().m23081b()) {
            super.setSelection(getAdapter().m23081b());
        } else {
            super.setSelection(i10);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20785a = AbstractC5209t.m23108i();
        if (C5200k.m23052t(getContext())) {
            setNextFocusLeftId(AbstractC1789e.f6019a);
            setNextFocusRightId(AbstractC1789e.f6022d);
        }
        this.f20786b = C5200k.m23054v(getContext());
        AbstractC1618W.m6104i0(this, new C5189a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C5203n)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C5203n.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
