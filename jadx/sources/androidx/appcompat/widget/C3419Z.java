package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p012B.AbstractC0100k;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.Z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3419Z {

    /* JADX INFO: renamed from: a */
    private final Context f12633a;

    /* JADX INFO: renamed from: b */
    private final TypedArray f12634b;

    /* JADX INFO: renamed from: c */
    private TypedValue f12635c;

    private C3419Z(Context context, TypedArray typedArray) {
        this.f12633a = context;
        this.f12634b = typedArray;
    }

    /* JADX INFO: renamed from: t */
    public static C3419Z m13659t(Context context, int i10, int[] iArr) {
        return new C3419Z(context, context.obtainStyledAttributes(i10, iArr));
    }

    /* JADX INFO: renamed from: u */
    public static C3419Z m13660u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C3419Z(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: v */
    public static C3419Z m13661v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new C3419Z(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    /* JADX INFO: renamed from: a */
    public boolean m13662a(int i10, boolean z10) {
        return this.f12634b.getBoolean(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public int m13663b(int i10, int i11) {
        return this.f12634b.getColor(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public ColorStateList m13664c(int i10) {
        int resourceId;
        ColorStateList colorStateListM29022a;
        return (!this.f12634b.hasValue(i10) || (resourceId = this.f12634b.getResourceId(i10, 0)) == 0 || (colorStateListM29022a = AbstractC6628a.m29022a(this.f12633a, resourceId)) == null) ? this.f12634b.getColorStateList(i10) : colorStateListM29022a;
    }

    /* JADX INFO: renamed from: d */
    public float m13665d(int i10, float f10) {
        return this.f12634b.getDimension(i10, f10);
    }

    /* JADX INFO: renamed from: e */
    public int m13666e(int i10, int i11) {
        return this.f12634b.getDimensionPixelOffset(i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public int m13667f(int i10, int i11) {
        return this.f12634b.getDimensionPixelSize(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public Drawable m13668g(int i10) {
        int resourceId;
        return (!this.f12634b.hasValue(i10) || (resourceId = this.f12634b.getResourceId(i10, 0)) == 0) ? this.f12634b.getDrawable(i10) : AbstractC6628a.m29023b(this.f12633a, resourceId);
    }

    /* JADX INFO: renamed from: h */
    public Drawable m13669h(int i10) {
        int resourceId;
        if (!this.f12634b.hasValue(i10) || (resourceId = this.f12634b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return C3437k.m13758b().m13763d(this.f12633a, resourceId, true);
    }

    /* JADX INFO: renamed from: i */
    public float m13670i(int i10, float f10) {
        return this.f12634b.getFloat(i10, f10);
    }

    /* JADX INFO: renamed from: j */
    public Typeface m13671j(int i10, int i11, AbstractC0100k.e eVar) {
        int resourceId = this.f12634b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f12635c == null) {
            this.f12635c = new TypedValue();
        }
        return AbstractC0100k.m439i(this.f12633a, resourceId, this.f12635c, i11, eVar);
    }

    /* JADX INFO: renamed from: k */
    public int m13672k(int i10, int i11) {
        return this.f12634b.getInt(i10, i11);
    }

    /* JADX INFO: renamed from: l */
    public int m13673l(int i10, int i11) {
        return this.f12634b.getInteger(i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public int m13674m(int i10, int i11) {
        return this.f12634b.getLayoutDimension(i10, i11);
    }

    /* JADX INFO: renamed from: n */
    public int m13675n(int i10, int i11) {
        return this.f12634b.getResourceId(i10, i11);
    }

    /* JADX INFO: renamed from: o */
    public String m13676o(int i10) {
        return this.f12634b.getString(i10);
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m13677p(int i10) {
        return this.f12634b.getText(i10);
    }

    /* JADX INFO: renamed from: q */
    public CharSequence[] m13678q(int i10) {
        return this.f12634b.getTextArray(i10);
    }

    /* JADX INFO: renamed from: r */
    public TypedArray m13679r() {
        return this.f12634b;
    }

    /* JADX INFO: renamed from: s */
    public boolean m13680s(int i10) {
        return this.f12634b.hasValue(i10);
    }

    /* JADX INFO: renamed from: w */
    public TypedValue m13681w(int i10) {
        return this.f12634b.peekValue(i10);
    }

    /* JADX INFO: renamed from: x */
    public void m13682x() {
        this.f12634b.recycle();
    }
}
