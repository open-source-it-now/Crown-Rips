package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;
import p564u.C9078e;
import p564u.InterfaceC9082i;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3516c extends View {

    /* JADX INFO: renamed from: a */
    protected int[] f13205a;

    /* JADX INFO: renamed from: b */
    protected int f13206b;

    /* JADX INFO: renamed from: c */
    protected Context f13207c;

    /* JADX INFO: renamed from: d */
    protected InterfaceC9082i f13208d;

    /* JADX INFO: renamed from: e */
    protected boolean f13209e;

    /* JADX INFO: renamed from: f */
    protected String f13210f;

    /* JADX INFO: renamed from: i */
    protected String f13211i;

    /* JADX INFO: renamed from: n */
    private View[] f13212n;

    /* JADX INFO: renamed from: o */
    protected HashMap f13213o;

    public AbstractC3516c(Context context) {
        super(context);
        this.f13205a = new int[32];
        this.f13209e = false;
        this.f13212n = null;
        this.f13213o = new HashMap();
        this.f13207c = context;
        mo14245i(null);
    }

    /* JADX INFO: renamed from: a */
    private void m14278a(String str) {
        if (str == null || str.length() == 0 || this.f13207c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM14282h = m14282h(strTrim);
        if (iM14282h != 0) {
            this.f13213o.put(Integer.valueOf(iM14282h), strTrim);
            m14279b(iM14282h);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    /* JADX INFO: renamed from: b */
    private void m14279b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f13206b + 1;
        int[] iArr = this.f13205a;
        if (i11 > iArr.length) {
            this.f13205a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f13205a;
        int i12 = this.f13206b;
        iArr2[i12] = i10;
        this.f13206b = i12 + 1;
    }

    /* JADX INFO: renamed from: c */
    private void m14280c(String str) {
        if (str == null || str.length() == 0 || this.f13207c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.C3512b) && strTrim.equals(((ConstraintLayout.C3512b) layoutParams).f13130b0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m14279b(childAt.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private int m14281g(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f13207c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    private int m14282h(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM14281g = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objM14259g = constraintLayout.m14259g(0, str);
            if (objM14259g instanceof Integer) {
                iM14281g = ((Integer) objM14259g).intValue();
            }
        }
        if (iM14281g == 0 && constraintLayout != null) {
            iM14281g = m14281g(constraintLayout, str);
        }
        if (iM14281g == 0) {
            try {
                iM14281g = AbstractC3521h.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM14281g == 0 ? this.f13207c.getResources().getIdentifier(str, "id", this.f13207c.getPackageName()) : iM14281g;
    }

    /* JADX INFO: renamed from: d */
    protected void m14283d() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m14284e((ConstraintLayout) parent);
    }

    /* JADX INFO: renamed from: e */
    protected void m14284e(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f13206b; i10++) {
            View viewM14260i = constraintLayout.m14260i(this.f13205a[i10]);
            if (viewM14260i != null) {
                viewM14260i.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewM14260i.setTranslationZ(viewM14260i.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f13205a, this.f13206b);
    }

    /* JADX INFO: renamed from: i */
    protected void mo14245i(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3522i.f13690m1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3522i.f13408F1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f13210f = string;
                    setIds(string);
                } else if (index == AbstractC3522i.f13417G1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f13211i = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo14246j(C9078e c9078e, boolean z10);

    /* JADX INFO: renamed from: n */
    public void m14289n(ConstraintLayout constraintLayout) {
        String str;
        int iM14281g;
        if (isInEditMode()) {
            setIds(this.f13210f);
        }
        InterfaceC9082i interfaceC9082i = this.f13208d;
        if (interfaceC9082i == null) {
            return;
        }
        interfaceC9082i.mo39078b();
        for (int i10 = 0; i10 < this.f13206b; i10++) {
            int i11 = this.f13205a[i10];
            View viewM14260i = constraintLayout.m14260i(i11);
            if (viewM14260i == null && (iM14281g = m14281g(constraintLayout, (str = (String) this.f13213o.get(Integer.valueOf(i11))))) != 0) {
                this.f13205a[i10] = iM14281g;
                this.f13213o.put(Integer.valueOf(iM14281g), str);
                viewM14260i = constraintLayout.m14260i(iM14281g);
            }
            if (viewM14260i != null) {
                this.f13208d.mo39077a(constraintLayout.m14261p(viewM14260i));
            }
        }
        this.f13208d.mo39079c(constraintLayout.f13082c);
    }

    /* JADX INFO: renamed from: o */
    public void m14290o() {
        if (this.f13208d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C3512b) {
            ((ConstraintLayout.C3512b) layoutParams).f13168u0 = (C9078e) this.f13208d;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f13210f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f13211i;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f13209e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f13210f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f13206b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m14278a(str.substring(i10));
                return;
            } else {
                m14278a(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f13211i = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f13206b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m14280c(str.substring(i10));
                return;
            } else {
                m14280c(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f13210f = null;
        this.f13206b = 0;
        for (int i10 : iArr) {
            m14279b(i10);
        }
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f13210f == null) {
            m14279b(i10);
        }
    }

    public AbstractC3516c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13205a = new int[32];
        this.f13209e = false;
        this.f13212n = null;
        this.f13213o = new HashMap();
        this.f13207c = context;
        mo14245i(attributeSet);
    }

    /* JADX INFO: renamed from: f */
    protected void mo14285f(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: k */
    public void m14286k(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: l */
    public void m14287l(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: m */
    public void m14288m(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }
}
