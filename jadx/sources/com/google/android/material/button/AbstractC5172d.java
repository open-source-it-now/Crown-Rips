package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.gms.common.api.Api;
import com.google.android.material.internal.AbstractC5225k;
import com.google.android.material.internal.AbstractC5228n;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p395g5.C6664a;
import p395g5.C6675l;
import p395g5.C6679p;
import p395g5.C6680q;
import p395g5.C6681r;
import p395g5.InterfaceC6667d;
import p432j5.AbstractC7759a;

/* JADX INFO: renamed from: com.google.android.material.button.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5172d extends LinearLayout {

    /* JADX INFO: renamed from: q */
    private static final int f20587q = AbstractC1793i.f6093e;

    /* JADX INFO: renamed from: a */
    private final List f20588a;

    /* JADX INFO: renamed from: b */
    private final List f20589b;

    /* JADX INFO: renamed from: c */
    private final b f20590c;

    /* JADX INFO: renamed from: d */
    private final Comparator f20591d;

    /* JADX INFO: renamed from: e */
    private Integer[] f20592e;

    /* JADX INFO: renamed from: f */
    C6679p f20593f;

    /* JADX INFO: renamed from: i */
    private C6680q f20594i;

    /* JADX INFO: renamed from: n */
    private int f20595n;

    /* JADX INFO: renamed from: o */
    private C6681r f20596o;

    /* JADX INFO: renamed from: p */
    private boolean f20597p;

    /* JADX INFO: renamed from: com.google.android.material.button.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements MaterialButton.InterfaceC5165b {
        private b() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC5165b
        /* JADX INFO: renamed from: a */
        public void mo22580a(MaterialButton materialButton, boolean z10) {
            AbstractC5172d.this.invalidate();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC5172d(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f20587q;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f20588a = new ArrayList();
        this.f20589b = new ArrayList();
        this.f20590c = new b();
        this.f20591d = new Comparator() { // from class: com.google.android.material.button.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC5172d.m22599a(this.f20586a, (MaterialButton) obj, (MaterialButton) obj2);
            }
        };
        this.f20597p = true;
        Context context2 = getContext();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context2, attributeSet, AbstractC1794j.f6155H1, i10, i11, new int[0]);
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6173K1)) {
            this.f20596o = C6681r.m29433b(context2, typedArrayM23263i, AbstractC1794j.f6173K1);
        }
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6185M1)) {
            C6680q c6680qM29410b = C6680q.m29410b(context2, typedArrayM23263i, AbstractC1794j.f6185M1);
            this.f20594i = c6680qM29410b;
            if (c6680qM29410b == null) {
                this.f20594i = new C6680q.b(C6675l.m29279b(context2, typedArrayM23263i.getResourceId(AbstractC1794j.f6185M1, 0), typedArrayM23263i.getResourceId(AbstractC1794j.f6191N1, 0)).m29325m()).m29430j();
            }
        }
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6179L1)) {
            this.f20593f = C6679p.m29401b(context2, typedArrayM23263i, AbstractC1794j.f6179L1, new C6664a(0.0f));
        }
        this.f20595n = typedArrayM23263i.getDimensionPixelSize(AbstractC1794j.f6167J1, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM23263i.getBoolean(AbstractC1794j.f6161I1, true));
        typedArrayM23263i.recycle();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m22599a(AbstractC5172d abstractC5172d, MaterialButton materialButton, MaterialButton materialButton2) {
        abstractC5172d.getClass();
        int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(abstractC5172d.indexOfChild(materialButton), abstractC5172d.indexOfChild(materialButton2));
    }

    /* JADX INFO: renamed from: b */
    private void m22600b() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonM22611f = m22611f(i10);
            MaterialButton materialButtonM22611f2 = m22611f(i10 - 1);
            if (this.f20595n <= 0) {
                iMin = Math.min(materialButtonM22611f.getStrokeWidth(), materialButtonM22611f2.getStrokeWidth());
                materialButtonM22611f.setShouldDrawSurfaceColorStroke(true);
                materialButtonM22611f2.setShouldDrawSurfaceColorStroke(true);
            } else {
                materialButtonM22611f.setShouldDrawSurfaceColorStroke(false);
                materialButtonM22611f2.setShouldDrawSurfaceColorStroke(false);
                iMin = 0;
            }
            LinearLayout.LayoutParams layoutParamsM22610d = m22610d(materialButtonM22611f);
            if (getOrientation() == 0) {
                layoutParamsM22610d.setMarginEnd(0);
                layoutParamsM22610d.setMarginStart(this.f20595n - iMin);
                layoutParamsM22610d.topMargin = 0;
            } else {
                layoutParamsM22610d.bottomMargin = 0;
                layoutParamsM22610d.topMargin = this.f20595n - iMin;
                layoutParamsM22610d.setMarginStart(0);
            }
            materialButtonM22611f.setLayoutParams(layoutParamsM22610d);
        }
        m22608m(firstVisibleChildIndex);
    }

    /* JADX INFO: renamed from: c */
    private void m22601c() {
        if (this.f20596o == null || getChildCount() == 0) {
            return;
        }
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int iMin = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (int i10 = firstVisibleChildIndex; i10 <= lastVisibleChildIndex; i10++) {
            if (m22606j(i10)) {
                int iM22602e = m22602e(i10);
                if (i10 != firstVisibleChildIndex && i10 != lastVisibleChildIndex) {
                    iM22602e /= 2;
                }
                iMin = Math.min(iMin, iM22602e);
            }
        }
        int i11 = firstVisibleChildIndex;
        while (i11 <= lastVisibleChildIndex) {
            if (m22606j(i11)) {
                m22611f(i11).setSizeChange(this.f20596o);
                m22611f(i11).setWidthChangeMax((i11 == firstVisibleChildIndex || i11 == lastVisibleChildIndex) ? iMin : iMin * 2);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m22602e(int i10) {
        if (!m22606j(i10) || this.f20596o == null) {
            return 0;
        }
        int iMax = Math.max(0, this.f20596o.m29438c(m22611f(i10).getWidth()));
        MaterialButton materialButtonM22605i = m22605i(i10);
        int allowedWidthDecrease = materialButtonM22605i == null ? 0 : materialButtonM22605i.getAllowedWidthDecrease();
        MaterialButton materialButtonM22603g = m22603g(i10);
        return Math.min(iMax, allowedWidthDecrease + (materialButtonM22603g != null ? materialButtonM22603g.getAllowedWidthDecrease() : 0));
    }

    /* JADX INFO: renamed from: g */
    private MaterialButton m22603g(int i10) {
        int childCount = getChildCount();
        do {
            i10++;
            if (i10 >= childCount) {
                return null;
            }
        } while (!m22606j(i10));
        return m22611f(i10);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m22606j(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m22606j(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    private C6680q.b m22604h(boolean z10, boolean z11, int i10) {
        C6680q c6680q = this.f20594i;
        if (c6680q == null || (!z10 && !z11)) {
            c6680q = (C6680q) this.f20589b.get(i10);
        }
        return c6680q == null ? new C6680q.b((C6675l) this.f20588a.get(i10)) : c6680q.m29417i();
    }

    /* JADX INFO: renamed from: i */
    private MaterialButton m22605i(int i10) {
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (m22606j(i11)) {
                return m22611f(i11);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private boolean m22606j(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: l */
    private void m22607l() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            m22611f(i10).m22577o();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m22608m(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m22611f(i10).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.setMarginEnd(0);
            layoutParams.setMarginStart(0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m22609n() {
        TreeMap treeMap = new TreeMap(this.f20591d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(m22611f(i10), Integer.valueOf(i10));
        }
        this.f20592e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        m22607l();
        this.f20597p = true;
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.f20590c);
        this.f20588a.add(materialButton.getShapeAppearanceModel());
        this.f20589b.add(materialButton.getStateListShapeAppearanceModel());
        materialButton.setEnabled(isEnabled());
    }

    /* JADX INFO: renamed from: d */
    LinearLayout.LayoutParams m22610d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m22609n();
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: renamed from: f */
    MaterialButton m22611f(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    public C6681r getButtonSizeChange() {
        return this.f20596o;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f20592e;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i11;
    }

    public InterfaceC6667d getInnerCornerSize() {
        return this.f20593f.m29407e();
    }

    public C6679p getInnerCornerSizeStateList() {
        return this.f20593f;
    }

    public C6675l getShapeAppearance() {
        C6680q c6680q = this.f20594i;
        if (c6680q == null) {
            return null;
        }
        return c6680q.m29414c(true);
    }

    public int getSpacing() {
        return this.f20595n;
    }

    public C6680q getStateListShapeAppearance() {
        return this.f20594i;
    }

    /* JADX INFO: renamed from: k */
    void m22612k(MaterialButton materialButton, int i10) {
        int iIndexOfChild = indexOfChild(materialButton);
        if (iIndexOfChild < 0) {
            return;
        }
        MaterialButton materialButtonM22605i = m22605i(iIndexOfChild);
        MaterialButton materialButtonM22603g = m22603g(iIndexOfChild);
        if (materialButtonM22605i == null && materialButtonM22603g == null) {
            return;
        }
        if (materialButtonM22605i == null) {
            materialButtonM22603g.setDisplayedWidthDecrease(i10);
        }
        if (materialButtonM22603g == null) {
            materialButtonM22605i.setDisplayedWidthDecrease(i10);
        }
        if (materialButtonM22605i == null || materialButtonM22603g == null) {
            return;
        }
        materialButtonM22605i.setDisplayedWidthDecrease(i10 / 2);
        materialButtonM22603g.setDisplayedWidthDecrease((i10 + 1) / 2);
    }

    /* JADX INFO: renamed from: o */
    void m22613o() {
        int iM29413h;
        if (!(this.f20593f == null && this.f20594i == null) && this.f20597p) {
            this.f20597p = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i10 = 0;
            while (i10 < childCount) {
                MaterialButton materialButtonM22611f = m22611f(i10);
                if (materialButtonM22611f.getVisibility() != 8) {
                    boolean z10 = i10 == firstVisibleChildIndex;
                    boolean z11 = i10 == lastVisibleChildIndex;
                    C6680q.b bVarM22604h = m22604h(z10, z11, i10);
                    boolean z12 = getOrientation() == 0;
                    boolean zM23277g = AbstractC5228n.m23277g(this);
                    if (z12) {
                        iM29413h = z10 ? 5 : 0;
                        if (z11) {
                            iM29413h |= 10;
                        }
                        if (zM23277g) {
                            iM29413h = C6680q.m29413h(iM29413h);
                        }
                    } else {
                        iM29413h = z10 ? 3 : 0;
                        if (z11) {
                            iM29413h |= 12;
                        }
                    }
                    C6680q c6680qM29430j = bVarM22604h.m29431n(this.f20593f, ~iM29413h).m29430j();
                    if (c6680qM29430j.m29416f()) {
                        materialButtonM22611f.setStateListShapeAppearanceModel(c6680qM29430j);
                    } else {
                        materialButtonM22611f.setShapeAppearanceModel(c6680qM29430j.m29414c(true));
                    }
                }
                i10++;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            m22607l();
            m22601c();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        m22613o();
        m22600b();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f20588a.remove(iIndexOfChild);
            this.f20589b.remove(iIndexOfChild);
        }
        this.f20597p = true;
        m22613o();
        m22607l();
        m22600b();
    }

    public void setButtonSizeChange(C6681r c6681r) {
        if (this.f20596o != c6681r) {
            this.f20596o = c6681r;
            m22601c();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            m22611f(i10).setEnabled(z10);
        }
    }

    public void setInnerCornerSize(InterfaceC6667d interfaceC6667d) {
        this.f20593f = C6679p.m29402c(interfaceC6667d);
        this.f20597p = true;
        m22613o();
        invalidate();
    }

    public void setInnerCornerSizeStateList(C6679p c6679p) {
        this.f20593f = c6679p;
        this.f20597p = true;
        m22613o();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (getOrientation() != i10) {
            this.f20597p = true;
        }
        super.setOrientation(i10);
    }

    public void setShapeAppearance(C6675l c6675l) {
        this.f20594i = new C6680q.b(c6675l).m29430j();
        this.f20597p = true;
        m22613o();
        invalidate();
    }

    public void setSpacing(int i10) {
        this.f20595n = i10;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(C6680q c6680q) {
        this.f20594i = c6680q;
        this.f20597p = true;
        m22613o();
        invalidate();
    }
}
