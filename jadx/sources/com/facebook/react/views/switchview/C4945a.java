package com.facebook.react.views.switchview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.appcompat.widget.AbstractC3413U;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.switchview.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4945a extends AbstractC3413U {

    /* JADX INFO: renamed from: d0 */
    private boolean f19742d0;

    /* JADX INFO: renamed from: e0 */
    private Integer f19743e0;

    /* JADX INFO: renamed from: f0 */
    private Integer f19744f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4945a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f19742d0 = true;
    }

    /* JADX INFO: renamed from: r */
    private final ColorStateList m21642r(int i10) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{i10});
    }

    /* JADX INFO: renamed from: s */
    public final void m21643s(Drawable drawable, Integer num) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (num == null) {
            drawable.clearColorFilter();
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        setBackground(new RippleDrawable(m21642r(i10), new ColorDrawable(i10), null));
    }

    @Override // androidx.appcompat.widget.AbstractC3413U, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f19742d0 || isChecked() == z10) {
            super.setChecked(isChecked());
            return;
        }
        this.f19742d0 = false;
        super.setChecked(z10);
        setTrackColor(z10);
    }

    public final void setOn(boolean z10) {
        if (isChecked() != z10) {
            super.setChecked(z10);
            setTrackColor(z10);
        }
        this.f19742d0 = true;
    }

    public final void setThumbColor(Integer num) {
        Drawable thumbDrawable = super.getThumbDrawable();
        Intrinsics.checkNotNullExpressionValue(thumbDrawable, "getThumbDrawable(...)");
        m21643s(thumbDrawable, num);
        if (num == null || !(super.getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateListM21642r = m21642r(num.intValue());
        Drawable background = super.getBackground();
        Intrinsics.m34620e(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        ((RippleDrawable) background).setColor(colorStateListM21642r);
    }

    public final void setTrackColor(Integer num) {
        Drawable trackDrawable = super.getTrackDrawable();
        Intrinsics.checkNotNullExpressionValue(trackDrawable, "getTrackDrawable(...)");
        m21643s(trackDrawable, num);
    }

    public final void setTrackColorForFalse(Integer num) {
        if (Intrinsics.m34617b(num, this.f19743e0)) {
            return;
        }
        this.f19743e0 = num;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.f19743e0);
    }

    public final void setTrackColorForTrue(Integer num) {
        if (Intrinsics.m34617b(num, this.f19744f0)) {
            return;
        }
        this.f19744f0 = num;
        if (isChecked()) {
            setTrackColor(this.f19744f0);
        }
    }

    private final void setTrackColor(boolean z10) {
        Integer num = this.f19744f0;
        if (num == null && this.f19743e0 == null) {
            return;
        }
        if (!z10) {
            num = this.f19743e0;
        }
        setTrackColor(num);
    }
}
