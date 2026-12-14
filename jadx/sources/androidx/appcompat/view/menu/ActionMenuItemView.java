package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AbstractC3429e0;
import androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C3385C;
import p376f.AbstractC6399j;
import p439k.InterfaceC7813e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C3385C implements InterfaceC3367k.a, View.OnClickListener, ActionMenuView.InterfaceC3379a {

    /* JADX INFO: renamed from: n */
    C3363g f12048n;

    /* JADX INFO: renamed from: o */
    private CharSequence f12049o;

    /* JADX INFO: renamed from: p */
    private Drawable f12050p;

    /* JADX INFO: renamed from: q */
    C3361e.b f12051q;

    /* JADX INFO: renamed from: r */
    private AbstractViewOnTouchListenerC3394K f12052r;

    /* JADX INFO: renamed from: s */
    AbstractC3356b f12053s;

    /* JADX INFO: renamed from: t */
    private boolean f12054t;

    /* JADX INFO: renamed from: u */
    private boolean f12055u;

    /* JADX INFO: renamed from: v */
    private int f12056v;

    /* JADX INFO: renamed from: w */
    private int f12057w;

    /* JADX INFO: renamed from: x */
    private int f12058x;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C3355a extends AbstractViewOnTouchListenerC3394K {
        public C3355a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K
        /* JADX INFO: renamed from: b */
        public InterfaceC7813e mo13101b() {
            AbstractC3356b abstractC3356b = ActionMenuItemView.this.f12053s;
            if (abstractC3356b != null) {
                return abstractC3356b.mo13103a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K
        /* JADX INFO: renamed from: c */
        protected boolean mo13102c() {
            InterfaceC7813e interfaceC7813eMo13101b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C3361e.b bVar = actionMenuItemView.f12051q;
            return bVar != null && bVar.mo13104a(actionMenuItemView.f12048n) && (interfaceC7813eMo13101b = mo13101b()) != null && interfaceC7813eMo13101b.mo13135a();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3356b {
        /* JADX INFO: renamed from: a */
        public abstract InterfaceC7813e mo13103a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: u */
    private boolean m13094u() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    private void m13095v() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f12049o);
        if (this.f12050p != null && (!this.f12048n.m13220B() || (!this.f12054t && !this.f12055u))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f12049o : null);
        CharSequence contentDescription = this.f12048n.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z12 ? null : this.f12048n.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f12048n.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            AbstractC3429e0.m13735a(this, z12 ? null : this.f12048n.getTitle());
        } else {
            AbstractC3429e0.m13735a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3379a
    /* JADX INFO: renamed from: a */
    public boolean mo13096a() {
        return m13100t();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3379a
    /* JADX INFO: renamed from: c */
    public boolean mo13097c() {
        return m13100t() && this.f12048n.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    /* JADX INFO: renamed from: d */
    public boolean mo13098d() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    /* JADX INFO: renamed from: e */
    public void mo13099e(C3363g c3363g, int i10) {
        this.f12048n = c3363g;
        setIcon(c3363g.getIcon());
        setTitle(c3363g.m13225i(this));
        setId(c3363g.getItemId());
        setVisibility(c3363g.isVisible() ? 0 : 8);
        setEnabled(c3363g.isEnabled());
        if (c3363g.hasSubMenu() && this.f12052r == null) {
            this.f12052r = new C3355a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    public C3363g getItemData() {
        return this.f12048n;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C3361e.b bVar = this.f12051q;
        if (bVar != null) {
            bVar.mo13104a(this.f12048n);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f12054t = m13094u();
        m13095v();
    }

    @Override // androidx.appcompat.widget.C3385C, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        boolean zM13100t = m13100t();
        if (zM13100t && (i12 = this.f12057w) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f12056v) : this.f12056v;
        if (mode != 1073741824 && this.f12056v > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (zM13100t || this.f12050p == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f12050p.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC3394K abstractViewOnTouchListenerC3394K;
        if (this.f12048n.hasSubMenu() && (abstractViewOnTouchListenerC3394K = this.f12052r) != null && abstractViewOnTouchListenerC3394K.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f12055u != z10) {
            this.f12055u = z10;
            C3363g c3363g = this.f12048n;
            if (c3363g != null) {
                c3363g.m13221c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f12050p = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f12058x;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        m13095v();
    }

    public void setItemInvoker(C3361e.b bVar) {
        this.f12051q = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f12057w = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(AbstractC3356b abstractC3356b) {
        this.f12053s = abstractC3356b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f12049o = charSequence;
        m13095v();
    }

    /* JADX INFO: renamed from: t */
    public boolean m13100t() {
        return !TextUtils.isEmpty(getText());
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f12054t = m13094u();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6399j.f24635v, i10, 0);
        this.f12056v = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6399j.f24640w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f12058x = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f12057w = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }
}
