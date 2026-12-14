package p343c5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C3447u;
import androidx.core.widget.AbstractC3570c;
import com.google.android.material.internal.AbstractC5225k;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p269W4.AbstractC2753a;
import p355d5.AbstractC6011c;
import p376f.AbstractC6390a;
import p432j5.AbstractC7759a;

/* JADX INFO: renamed from: c5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C4075a extends C3447u {

    /* JADX INFO: renamed from: i */
    private static final int f16763i = AbstractC1793i.f6099k;

    /* JADX INFO: renamed from: n */
    private static final int[][] f16764n = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e */
    private ColorStateList f16765e;

    /* JADX INFO: renamed from: f */
    private boolean f16766f;

    public C4075a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24260F);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f16765e == null) {
            int iM10686d = AbstractC2753a.m10686d(this, AbstractC6390a.f24286s);
            int iM10686d2 = AbstractC2753a.m10686d(this, AbstractC1785a.f5911c);
            int iM10686d3 = AbstractC2753a.m10686d(this, AbstractC1785a.f5913e);
            int[][] iArr = f16764n;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = AbstractC2753a.m10692j(iM10686d3, iM10686d, 1.0f);
            iArr2[1] = AbstractC2753a.m10692j(iM10686d3, iM10686d2, 0.54f);
            iArr2[2] = AbstractC2753a.m10692j(iM10686d3, iM10686d2, 0.38f);
            iArr2[3] = AbstractC2753a.m10692j(iM10686d3, iM10686d2, 0.38f);
            this.f16765e = new ColorStateList(iArr, iArr2);
        }
        return this.f16765e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f16766f && AbstractC3570c.m14741b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f16766f = z10;
        if (z10) {
            AbstractC3570c.m14743d(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC3570c.m14743d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4075a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f16763i;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context2, attributeSet, AbstractC1794j.f6150G2, i10, i11, new int[0]);
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6156H2)) {
            AbstractC3570c.m14743d(this, AbstractC6011c.m25551a(context2, typedArrayM23263i, AbstractC1794j.f6156H2));
        }
        this.f16766f = typedArrayM23263i.getBoolean(AbstractC1794j.f6162I2, false);
        typedArrayM23263i.recycle();
    }
}
