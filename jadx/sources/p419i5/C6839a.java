package p419i5;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C3385C;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6010b;
import p355d5.AbstractC6011c;
import p432j5.AbstractC7759a;

/* JADX INFO: renamed from: i5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6839a extends C3385C {
    public C6839a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX INFO: renamed from: t */
    private void m29917t(Resources.Theme theme, int i10) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i10, AbstractC1794j.f6210Q2);
        int iM29921x = m29921x(getContext(), typedArrayObtainStyledAttributes, AbstractC1794j.f6228T2, AbstractC1794j.f6240V2);
        typedArrayObtainStyledAttributes.recycle();
        if (iM29921x >= 0) {
            setLineHeight(iM29921x);
        }
    }

    /* JADX INFO: renamed from: u */
    private static boolean m29918u(Context context) {
        return AbstractC6010b.m25544b(context, AbstractC1785a.f5906J, true);
    }

    /* JADX INFO: renamed from: v */
    private static int m29919v(Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, AbstractC1794j.f6246W2, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6252X2, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: w */
    private void m29920w(AttributeSet attributeSet, int i10, int i11) {
        int iM29919v;
        Context context = getContext();
        if (m29918u(context)) {
            Resources.Theme theme = context.getTheme();
            if (m29922y(context, theme, attributeSet, i10, i11) || (iM29919v = m29919v(theme, attributeSet, i10, i11)) == -1) {
                return;
            }
            m29917t(theme, iM29919v);
        }
    }

    /* JADX INFO: renamed from: x */
    private static int m29921x(Context context, TypedArray typedArray, int... iArr) {
        int iM25553c = -1;
        for (int i10 = 0; i10 < iArr.length && iM25553c < 0; i10++) {
            iM25553c = AbstractC6011c.m25553c(context, typedArray, iArr[i10], -1);
        }
        return iM25553c;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m29922y(Context context, Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, AbstractC1794j.f6246W2, i10, i11);
        int iM29921x = m29921x(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6258Y2, AbstractC1794j.f6264Z2);
        typedArrayObtainStyledAttributes.recycle();
        return iM29921x != -1;
    }

    @Override // androidx.appcompat.widget.C3385C, android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (m29918u(context)) {
            m29917t(context.getTheme(), i10);
        }
    }

    public C6839a(Context context, AttributeSet attributeSet, int i10) {
        super(AbstractC7759a.m33791d(context, attributeSet, i10, 0), attributeSet, i10);
        m29920w(attributeSet, i10, 0);
    }
}
