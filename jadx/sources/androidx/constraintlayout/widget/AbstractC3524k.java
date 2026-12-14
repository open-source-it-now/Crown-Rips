package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import p564u.AbstractC9085l;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3524k extends AbstractC3516c {

    /* JADX INFO: renamed from: p */
    private boolean f13816p;

    /* JADX INFO: renamed from: q */
    private boolean f13817q;

    public AbstractC3524k(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3516c
    /* JADX INFO: renamed from: f */
    protected void mo14285f(ConstraintLayout constraintLayout) {
        m14284e(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3516c
    /* JADX INFO: renamed from: i */
    protected void mo14245i(AttributeSet attributeSet) {
        super.mo14245i(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3522i.f13690m1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3522i.f13753t1) {
                    this.f13816p = true;
                } else if (index == AbstractC3522i.f13363A1) {
                    this.f13817q = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC3516c, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f13816p || this.f13817q) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.f13206b; i10++) {
                    View viewM14260i = constraintLayout.m14260i(this.f13205a[i10]);
                    if (viewM14260i != null) {
                        if (this.f13816p) {
                            viewM14260i.setVisibility(visibility);
                        }
                        if (this.f13817q && elevation > 0.0f) {
                            viewM14260i.setTranslationZ(viewM14260i.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo14247p(AbstractC9085l abstractC9085l, int i10, int i11);

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        m14283d();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        m14283d();
    }
}
