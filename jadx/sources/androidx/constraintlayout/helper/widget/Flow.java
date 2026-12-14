package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.AbstractC3522i;
import androidx.constraintlayout.widget.AbstractC3524k;
import p564u.AbstractC9085l;
import p564u.C9078e;
import p564u.C9080g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends AbstractC3524k {

    /* JADX INFO: renamed from: r */
    private C9080g f13075r;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3524k, androidx.constraintlayout.widget.AbstractC3516c
    /* JADX INFO: renamed from: i */
    protected void mo14245i(AttributeSet attributeSet) {
        super.mo14245i(attributeSet);
        this.f13075r = new C9080g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3522i.f13690m1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3522i.f13699n1) {
                    this.f13075r.m39053w2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13708o1) {
                    this.f13075r.m39086C1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13798y1) {
                    this.f13075r.m39091H1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13807z1) {
                    this.f13075r.m39088E1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13717p1) {
                    this.f13075r.m39089F1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13726q1) {
                    this.f13075r.m39092I1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13735r1) {
                    this.f13075r.m39090G1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13744s1) {
                    this.f13075r.m39087D1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13566Y1) {
                    this.f13075r.m39038B2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13486O1) {
                    this.f13075r.m39046q2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13558X1) {
                    this.f13075r.m39037A2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13435I1) {
                    this.f13075r.m39040k2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13502Q1) {
                    this.f13075r.m39048s2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13453K1) {
                    this.f13075r.m39042m2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13518S1) {
                    this.f13075r.m39050u2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13470M1) {
                    this.f13075r.m39044o2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3522i.f13426H1) {
                    this.f13075r.m39039j2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3522i.f13494P1) {
                    this.f13075r.m39047r2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3522i.f13444J1) {
                    this.f13075r.m39041l2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3522i.f13510R1) {
                    this.f13075r.m39049t2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3522i.f13542V1) {
                    this.f13075r.m39055y2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3522i.f13462L1) {
                    this.f13075r.m39043n2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == AbstractC3522i.f13534U1) {
                    this.f13075r.m39054x2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == AbstractC3522i.f13478N1) {
                    this.f13075r.m39045p2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13550W1) {
                    this.f13075r.m39056z2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3522i.f13526T1) {
                    this.f13075r.m39051v2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f13208d = this.f13075r;
        m14290o();
    }

    @Override // androidx.constraintlayout.widget.AbstractC3516c
    /* JADX INFO: renamed from: j */
    public void mo14246j(C9078e c9078e, boolean z10) {
        this.f13075r.m39093n1(z10);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3516c, android.view.View
    protected void onMeasure(int i10, int i11) {
        mo14247p(this.f13075r, i10, i11);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3524k
    /* JADX INFO: renamed from: p */
    public void mo14247p(AbstractC9085l abstractC9085l, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (abstractC9085l == null) {
            setMeasuredDimension(0, 0);
        } else {
            abstractC9085l.mo39052w1(mode, size, mode2, size2);
            setMeasuredDimension(abstractC9085l.m39097r1(), abstractC9085l.m39096q1());
        }
    }

    public void setFirstHorizontalBias(float f10) {
        this.f13075r.m39039j2(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f13075r.m39040k2(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f13075r.m39041l2(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f13075r.m39042m2(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f13075r.m39043n2(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f13075r.m39044o2(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f13075r.m39045p2(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f13075r.m39046q2(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f13075r.m39051v2(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f13075r.m39053w2(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f13075r.m39086C1(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f13075r.m39087D1(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f13075r.m39089F1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f13075r.m39090G1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f13075r.m39092I1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f13075r.m39054x2(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f13075r.m39055y2(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f13075r.m39056z2(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f13075r.m39037A2(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f13075r.m39038B2(i10);
        requestLayout();
    }
}
