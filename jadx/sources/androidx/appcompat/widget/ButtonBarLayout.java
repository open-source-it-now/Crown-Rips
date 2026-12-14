package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import p156N.AbstractC1618W;
import p376f.AbstractC6395f;
import p376f.AbstractC6399j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f12353a;

    /* JADX INFO: renamed from: b */
    private boolean f12354b;

    /* JADX INFO: renamed from: c */
    private int f12355c;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12355c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6399j.f24479N0);
        AbstractC1618W.m6100g0(this, context, AbstractC6399j.f24479N0, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f12353a = typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24483O0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f12353a);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m13355a(int i10) {
        int childCount = getChildCount();
        while (i10 < childCount) {
            if (getChildAt(i10).getVisibility() == 0) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private boolean m13356b() {
        return this.f12354b;
    }

    private void setStacked(boolean z10) {
        if (this.f12354b != z10) {
            if (!z10 || this.f12353a) {
                this.f12354b = z10;
                setOrientation(z10 ? 1 : 0);
                setGravity(z10 ? 8388613 : 80);
                View viewFindViewById = findViewById(AbstractC6395f.f24380w);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z10 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec;
        boolean z10;
        int size = View.MeasureSpec.getSize(i10);
        int paddingBottom = 0;
        if (this.f12353a) {
            if (size > this.f12355c && m13356b()) {
                setStacked(false);
            }
            this.f12355c = size;
        }
        if (m13356b() || View.MeasureSpec.getMode(i10) != 1073741824) {
            iMakeMeasureSpec = i10;
            z10 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z10 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i11);
        if (this.f12353a && !m13356b() && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z10 = true;
        }
        if (z10) {
            super.onMeasure(i10, i11);
        }
        int iM13355a = m13355a(0);
        if (iM13355a >= 0) {
            View childAt = getChildAt(iM13355a);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (m13356b()) {
                int iM13355a2 = m13355a(iM13355a + 1);
                if (iM13355a2 >= 0) {
                    paddingTop += getChildAt(iM13355a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (AbstractC1618W.m6133x(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i11 == 0) {
                super.onMeasure(i10, i11);
            }
        }
    }

    public void setAllowStacking(boolean z10) {
        if (this.f12353a != z10) {
            this.f12353a = z10;
            if (!z10 && m13356b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
