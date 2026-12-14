package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.C3419Z;
import p376f.AbstractC6390a;
import p376f.AbstractC6395f;
import p376f.AbstractC6396g;
import p376f.AbstractC6399j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC3367k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a */
    private C3363g f12063a;

    /* JADX INFO: renamed from: b */
    private ImageView f12064b;

    /* JADX INFO: renamed from: c */
    private RadioButton f12065c;

    /* JADX INFO: renamed from: d */
    private TextView f12066d;

    /* JADX INFO: renamed from: e */
    private CheckBox f12067e;

    /* JADX INFO: renamed from: f */
    private TextView f12068f;

    /* JADX INFO: renamed from: i */
    private ImageView f12069i;

    /* JADX INFO: renamed from: n */
    private ImageView f12070n;

    /* JADX INFO: renamed from: o */
    private LinearLayout f12071o;

    /* JADX INFO: renamed from: p */
    private Drawable f12072p;

    /* JADX INFO: renamed from: q */
    private int f12073q;

    /* JADX INFO: renamed from: r */
    private Context f12074r;

    /* JADX INFO: renamed from: s */
    private boolean f12075s;

    /* JADX INFO: renamed from: t */
    private Drawable f12076t;

    /* JADX INFO: renamed from: u */
    private boolean f12077u;

    /* JADX INFO: renamed from: v */
    private LayoutInflater f12078v;

    /* JADX INFO: renamed from: w */
    private boolean f12079w;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24257C);
    }

    /* JADX INFO: renamed from: a */
    private void m13106a(View view) {
        m13107b(view, -1);
    }

    /* JADX INFO: renamed from: b */
    private void m13107b(View view, int i10) {
        LinearLayout linearLayout = this.f12071o;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13108c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(AbstractC6396g.f24391h, (ViewGroup) this, false);
        this.f12067e = checkBox;
        m13106a(checkBox);
    }

    /* JADX INFO: renamed from: f */
    private void m13109f() {
        ImageView imageView = (ImageView) getInflater().inflate(AbstractC6396g.f24392i, (ViewGroup) this, false);
        this.f12064b = imageView;
        m13107b(imageView, 0);
    }

    /* JADX INFO: renamed from: g */
    private void m13110g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(AbstractC6396g.f24394k, (ViewGroup) this, false);
        this.f12065c = radioButton;
        m13106a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f12078v == null) {
            this.f12078v = LayoutInflater.from(getContext());
        }
        return this.f12078v;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f12069i;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f12070n;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f12070n.getLayoutParams();
        rect.top += this.f12070n.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    /* JADX INFO: renamed from: d */
    public boolean mo13098d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    /* JADX INFO: renamed from: e */
    public void mo13099e(C3363g c3363g, int i10) {
        this.f12063a = c3363g;
        setVisibility(c3363g.isVisible() ? 0 : 8);
        setTitle(c3363g.m13225i(this));
        setCheckable(c3363g.isCheckable());
        m13111h(c3363g.m13219A(), c3363g.m13223g());
        setIcon(c3363g.getIcon());
        setEnabled(c3363g.isEnabled());
        setSubMenuArrowVisible(c3363g.hasSubMenu());
        setContentDescription(c3363g.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    public C3363g getItemData() {
        return this.f12063a;
    }

    /* JADX INFO: renamed from: h */
    public void m13111h(boolean z10, char c10) {
        int i10 = (z10 && this.f12063a.m13219A()) ? 0 : 8;
        if (i10 == 0) {
            this.f12068f.setText(this.f12063a.m13224h());
        }
        if (this.f12068f.getVisibility() != i10) {
            this.f12068f.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f12072p);
        TextView textView = (TextView) findViewById(AbstractC6395f.f24354B);
        this.f12066d = textView;
        int i10 = this.f12073q;
        if (i10 != -1) {
            textView.setTextAppearance(this.f12074r, i10);
        }
        this.f12068f = (TextView) findViewById(AbstractC6395f.f24379v);
        ImageView imageView = (ImageView) findViewById(AbstractC6395f.f24382y);
        this.f12069i = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f12076t);
        }
        this.f12070n = (ImageView) findViewById(AbstractC6395f.f24374q);
        this.f12071o = (LinearLayout) findViewById(AbstractC6395f.f24369l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f12064b != null && this.f12075s) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f12064b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f12065c == null && this.f12067e == null) {
            return;
        }
        if (this.f12063a.m13229m()) {
            if (this.f12065c == null) {
                m13110g();
            }
            compoundButton = this.f12065c;
            view = this.f12067e;
        } else {
            if (this.f12067e == null) {
                m13108c();
            }
            compoundButton = this.f12067e;
            view = this.f12065c;
        }
        if (z10) {
            compoundButton.setChecked(this.f12063a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f12067e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f12065c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f12063a.m13229m()) {
            if (this.f12065c == null) {
                m13110g();
            }
            compoundButton = this.f12065c;
        } else {
            if (this.f12067e == null) {
                m13108c();
            }
            compoundButton = this.f12067e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f12079w = z10;
        this.f12075s = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f12070n;
        if (imageView != null) {
            imageView.setVisibility((this.f12077u || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f12063a.m13242z() || this.f12079w;
        if (z10 || this.f12075s) {
            ImageView imageView = this.f12064b;
            if (imageView == null && drawable == null && !this.f12075s) {
                return;
            }
            if (imageView == null) {
                m13109f();
            }
            if (drawable == null && !this.f12075s) {
                this.f12064b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f12064b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f12064b.getVisibility() != 0) {
                this.f12064b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f12066d.getVisibility() != 8) {
                this.f12066d.setVisibility(8);
            }
        } else {
            this.f12066d.setText(charSequence);
            if (this.f12066d.getVisibility() != 0) {
                this.f12066d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        C3419Z c3419zM13661v = C3419Z.m13661v(getContext(), attributeSet, AbstractC6399j.f24504T1, i10, 0);
        this.f12072p = c3419zM13661v.m13668g(AbstractC6399j.f24512V1);
        this.f12073q = c3419zM13661v.m13675n(AbstractC6399j.f24508U1, -1);
        this.f12075s = c3419zM13661v.m13662a(AbstractC6399j.f24516W1, false);
        this.f12074r = context;
        this.f12076t = c3419zM13661v.m13668g(AbstractC6399j.f24520X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, AbstractC6390a.f24293z, 0);
        this.f12077u = typedArrayObtainStyledAttributes.hasValue(0);
        c3419zM13661v.m13682x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
