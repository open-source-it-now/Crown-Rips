package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C3396M;
import androidx.appcompat.widget.C3426d;
import com.google.android.material.internal.AbstractC5219e;
import com.google.android.material.internal.AbstractC5225k;
import java.util.List;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1794j;
import p269W4.AbstractC2753a;
import p355d5.AbstractC6011c;
import p376f.AbstractC6390a;
import p376f.AbstractC6398i;
import p395g5.C6671h;
import p432j5.AbstractC7759a;

/* JADX INFO: renamed from: com.google.android.material.textfield.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5274v extends C3426d {

    /* JADX INFO: renamed from: e */
    private final C3396M f21344e;

    /* JADX INFO: renamed from: f */
    private final AccessibilityManager f21345f;

    /* JADX INFO: renamed from: i */
    private final Rect f21346i;

    /* JADX INFO: renamed from: n */
    private final int f21347n;

    /* JADX INFO: renamed from: o */
    private final float f21348o;

    /* JADX INFO: renamed from: p */
    private ColorStateList f21349p;

    /* JADX INFO: renamed from: q */
    private int f21350q;

    /* JADX INFO: renamed from: r */
    private ColorStateList f21351r;

    /* JADX INFO: renamed from: com.google.android.material.textfield.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            C5274v c5274v = C5274v.this;
            Object objM13520u = i10 < 0 ? c5274v.f21344e.m13520u() : c5274v.getAdapter().getItem(i10);
            C5274v c5274v2 = C5274v.this;
            c5274v2.setText(c5274v2.convertSelectionToString(objM13520u), false);
            AdapterView.OnItemClickListener onItemClickListener = C5274v.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = C5274v.this.f21344e.m13523x();
                    i10 = C5274v.this.f21344e.m13522w();
                    j10 = C5274v.this.f21344e.m13521v();
                }
                onItemClickListener.onItemClick(C5274v.this.f21344e.mo13137i(), view, i10, j10);
            }
            C5274v.this.f21344e.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b extends ArrayAdapter {

        /* JADX INFO: renamed from: a */
        private ColorStateList f21353a;

        /* JADX INFO: renamed from: b */
        private ColorStateList f21354b;

        b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            m23669f();
        }

        /* JADX INFO: renamed from: a */
        private ColorStateList m23664a() {
            if (!m23666c() || !m23667d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{AbstractC2753a.m10691i(C5274v.this.f21350q, C5274v.this.f21351r.getColorForState(iArr2, 0)), AbstractC2753a.m10691i(C5274v.this.f21350q, C5274v.this.f21351r.getColorForState(iArr, 0)), C5274v.this.f21350q});
        }

        /* JADX INFO: renamed from: b */
        private Drawable m23665b() {
            if (!m23666c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(C5274v.this.f21350q);
            if (this.f21354b == null) {
                return colorDrawable;
            }
            colorDrawable.setTintList(this.f21353a);
            return new RippleDrawable(this.f21354b, colorDrawable, null);
        }

        /* JADX INFO: renamed from: c */
        private boolean m23666c() {
            return C5274v.this.f21350q != 0;
        }

        /* JADX INFO: renamed from: d */
        private boolean m23667d() {
            return C5274v.this.f21351r != null;
        }

        /* JADX INFO: renamed from: e */
        private ColorStateList m23668e() {
            if (!m23667d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{C5274v.this.f21351r.getColorForState(iArr, 0), 0});
        }

        /* JADX INFO: renamed from: f */
        void m23669f() {
            this.f21354b = m23668e();
            this.f21353a = m23664a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                textView.setBackground(C5274v.this.getText().toString().contentEquals(textView.getText()) ? m23665b() : null);
            }
            return view2;
        }
    }

    public C5274v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24280m);
    }

    /* JADX INFO: renamed from: f */
    private TextInputLayout m23658f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private boolean m23659g() {
        return m23661i() || m23660h();
    }

    /* JADX INFO: renamed from: h */
    private boolean m23660h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f21345f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f21345f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private boolean m23661i() {
        AccessibilityManager accessibilityManager = this.f21345f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: renamed from: j */
    private int m23662j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM23658f = m23658f();
        int i10 = 0;
        if (adapter == null || textInputLayoutM23658f == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f21344e.m13522w()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM23658f);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM13512g = this.f21344e.m13512g();
        if (drawableM13512g != null) {
            drawableM13512g.getPadding(this.f21346i);
            Rect rect = this.f21346i;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM23658f.getEndIconView().getMeasuredWidth();
    }

    /* JADX INFO: renamed from: k */
    private void m23663k() {
        TextInputLayout textInputLayoutM23658f = m23658f();
        if (textInputLayoutM23658f != null) {
            textInputLayoutM23658f.m23456s0();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m23659g()) {
            this.f21344e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f21349p;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM23658f = m23658f();
        return (textInputLayoutM23658f == null || !textInputLayoutM23658f.m23447T()) ? super.getHint() : textInputLayoutM23658f.getHint();
    }

    public float getPopupElevation() {
        return this.f21348o;
    }

    public int getSimpleItemSelectedColor() {
        return this.f21350q;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f21351r;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM23658f = m23658f();
        if (textInputLayoutM23658f != null && textInputLayoutM23658f.m23447T() && super.getHint() == null && AbstractC5219e.m23231b()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f21344e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m23662j()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (m23659g()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.f21344e.mo13516o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C3396M c3396m = this.f21344e;
        if (c3396m != null) {
            c3396m.m13513j(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f21349p = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C6671h) {
            ((C6671h) dropDownBackground).m29250a0(this.f21349p);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f21344e.m13505L(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        m23663k();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f21350q = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).m23669f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f21351r = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).m23669f();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (m23659g()) {
            this.f21344e.show();
        } else {
            super.showDropDown();
        }
    }

    public C5274v(Context context, AttributeSet attributeSet, int i10) {
        super(AbstractC7759a.m33791d(context, attributeSet, i10, 0), attributeSet, i10);
        this.f21346i = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context2, attributeSet, AbstractC1794j.f6276b1, i10, AbstractC6398i.f24418e, new int[0]);
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6283c1) && typedArrayM23263i.getInt(AbstractC1794j.f6283c1, 0) == 0) {
            setKeyListener(null);
        }
        this.f21347n = typedArrayM23263i.getResourceId(AbstractC1794j.f6304f1, AbstractC1791g.f6055j);
        this.f21348o = typedArrayM23263i.getDimensionPixelOffset(AbstractC1794j.f6290d1, AbstractC1787c.f5959S);
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6297e1)) {
            this.f21349p = ColorStateList.valueOf(typedArrayM23263i.getColor(AbstractC1794j.f6297e1, 0));
        }
        this.f21350q = typedArrayM23263i.getColor(AbstractC1794j.f6311g1, 0);
        this.f21351r = AbstractC6011c.m25551a(context2, typedArrayM23263i, AbstractC1794j.f6318h1);
        this.f21345f = (AccessibilityManager) context2.getSystemService("accessibility");
        C3396M c3396m = new C3396M(context2);
        this.f21344e = c3396m;
        c3396m.m13502I(true);
        c3396m.m13496C(this);
        c3396m.m13501H(2);
        c3396m.mo13516o(getAdapter());
        c3396m.m13504K(new a());
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6325i1)) {
            setSimpleItems(typedArrayM23263i.getResourceId(AbstractC1794j.f6325i1, 0));
        }
        typedArrayM23263i.recycle();
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f21347n, strArr));
    }
}
