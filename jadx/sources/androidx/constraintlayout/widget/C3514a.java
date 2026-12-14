package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p564u.C9074a;
import p564u.C9078e;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3514a extends AbstractC3516c {

    /* JADX INFO: renamed from: p */
    private int f13184p;

    /* JADX INFO: renamed from: q */
    private int f13185q;

    /* JADX INFO: renamed from: r */
    private C9074a f13186r;

    public C3514a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* JADX INFO: renamed from: p */
    private void m14273p(C9078e c9078e, int i10, boolean z10) {
        this.f13185q = i10;
        if (z10) {
            int i11 = this.f13184p;
            if (i11 == 5) {
                this.f13185q = 1;
            } else if (i11 == 6) {
                this.f13185q = 0;
            }
        } else {
            int i12 = this.f13184p;
            if (i12 == 5) {
                this.f13185q = 0;
            } else if (i12 == 6) {
                this.f13185q = 1;
            }
        }
        if (c9078e instanceof C9074a) {
            ((C9074a) c9078e).m38842u1(this.f13185q);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f13186r.m38836o1();
    }

    public int getMargin() {
        return this.f13186r.m38838q1();
    }

    public int getType() {
        return this.f13184p;
    }

    @Override // androidx.constraintlayout.widget.AbstractC3516c
    /* JADX INFO: renamed from: i */
    protected void mo14245i(AttributeSet attributeSet) {
        super.mo14245i(attributeSet);
        this.f13186r = new C9074a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3522i.f13690m1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3522i.f13381C1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3522i.f13372B1) {
                    this.f13186r.m38841t1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == AbstractC3522i.f13390D1) {
                    this.f13186r.m38843v1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f13208d = this.f13186r;
        m14290o();
    }

    @Override // androidx.constraintlayout.widget.AbstractC3516c
    /* JADX INFO: renamed from: j */
    public void mo14246j(C9078e c9078e, boolean z10) {
        m14273p(c9078e, this.f13184p, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f13186r.m38841t1(z10);
    }

    public void setDpMargin(int i10) {
        this.f13186r.m38843v1((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f13186r.m38843v1(i10);
    }

    public void setType(int i10) {
        this.f13184p = i10;
    }
}
