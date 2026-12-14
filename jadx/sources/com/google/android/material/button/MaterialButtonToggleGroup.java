package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.google.android.material.internal.AbstractC5225k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p395g5.C6664a;
import p395g5.C6679p;
import p432j5.AbstractC7759a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialButtonToggleGroup extends AbstractC5172d {

    /* JADX INFO: renamed from: x */
    private static final int f20576x = AbstractC1793i.f6100l;

    /* JADX INFO: renamed from: r */
    private final LinkedHashSet f20577r;

    /* JADX INFO: renamed from: s */
    private boolean f20578s;

    /* JADX INFO: renamed from: t */
    private boolean f20579t;

    /* JADX INFO: renamed from: u */
    private boolean f20580u;

    /* JADX INFO: renamed from: v */
    private final int f20581v;

    /* JADX INFO: renamed from: w */
    private Set f20582w;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5167a extends C1622a {
        C5167a() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6928s0(C1759i.g.m6962b(0, 1, MaterialButtonToggleGroup.this.m22589u(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5168b {
        /* JADX INFO: renamed from: a */
        void mo22597a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1785a.f5921m);
    }

    private String getChildrenA11yClassName() {
        return (this.f20579t ? RadioButton.class : ToggleButton.class).getName();
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && m22585j(i11)) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: j */
    private boolean m22585j(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: r */
    private void m22587r(int i10, boolean z10) {
        if (i10 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i10);
            return;
        }
        HashSet hashSet = new HashSet(this.f20582w);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f20579t && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.f20580u || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        m22591y(hashSet);
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setA11yClassName(getChildrenA11yClassName());
    }

    /* JADX INFO: renamed from: t */
    private void m22588t(int i10, boolean z10) {
        Iterator it = this.f20577r.iterator();
        while (it.hasNext()) {
            ((InterfaceC5168b) it.next()).mo22597a(this, i10, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public int m22589u(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && m22585j(i11)) {
                i10++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    private void m22590x(int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.f20578s = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.f20578s = false;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m22591y(Set set) {
        Set set2 = this.f20582w;
        this.f20582w = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = m22611f(i10).getId();
            m22590x(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                m22588t(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    /* JADX INFO: renamed from: z */
    private void m22592z() {
        String childrenA11yClassName = getChildrenA11yClassName();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            m22611f(i10).setA11yClassName(childrenA11yClassName);
        }
    }

    @Override // com.google.android.material.button.AbstractC5172d, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setupButtonChild(materialButton);
        m22587r(materialButton.getId(), materialButton.isChecked());
        AbstractC1618W.m6104i0(materialButton, new C5167a());
    }

    public int getCheckedButtonId() {
        if (!this.f20579t || this.f20582w.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f20582w.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = m22611f(i10).getId();
            if (this.f20582w.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f20581v;
        if (i10 != -1) {
            m22591y(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1759i.m6842W0(accessibilityNodeInfo).m6926r0(C1759i.f.m6960b(1, getVisibleButtonCount(), false, m22595v() ? 1 : 2));
    }

    /* JADX INFO: renamed from: q */
    public void m22593q(InterfaceC5168b interfaceC5168b) {
        this.f20577r.add(interfaceC5168b);
    }

    /* JADX INFO: renamed from: s */
    public void m22594s() {
        m22591y(new HashSet());
    }

    public void setSelectionRequired(boolean z10) {
        this.f20580u = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f20579t != z10) {
            this.f20579t = z10;
            m22594s();
        }
        m22592z();
    }

    /* JADX INFO: renamed from: v */
    public boolean m22595v() {
        return this.f20579t;
    }

    /* JADX INFO: renamed from: w */
    void m22596w(MaterialButton materialButton, boolean z10) {
        if (this.f20578s) {
            return;
        }
        m22587r(materialButton.getId(), z10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f20576x;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f20577r = new LinkedHashSet();
        this.f20578s = false;
        this.f20582w = new HashSet();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(getContext(), attributeSet, AbstractC1794j.f6197O1, i10, i11, new int[0]);
        setSingleSelection(typedArrayM23263i.getBoolean(AbstractC1794j.f6221S1, false));
        this.f20581v = typedArrayM23263i.getResourceId(AbstractC1794j.f6209Q1, -1);
        this.f20580u = typedArrayM23263i.getBoolean(AbstractC1794j.f6215R1, false);
        if (this.f20593f == null) {
            this.f20593f = C6679p.m29402c(new C6664a(0.0f));
        }
        setEnabled(typedArrayM23263i.getBoolean(AbstractC1794j.f6203P1, true));
        typedArrayM23263i.recycle();
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
