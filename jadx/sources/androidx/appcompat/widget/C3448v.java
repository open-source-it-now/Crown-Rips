package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: androidx.appcompat.widget.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3448v extends RatingBar {

    /* JADX INFO: renamed from: a */
    private final C3446t f12779a;

    public C3448v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24261G);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        Bitmap bitmapM13808b = this.f12779a.m13808b();
        if (bitmapM13808b != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapM13808b.getWidth() * getNumStars(), i10, 0), getMeasuredHeight());
        }
    }

    public C3448v(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        AbstractC3414V.m13649a(this, getContext());
        C3446t c3446t = new C3446t(this);
        this.f12779a = c3446t;
        c3446t.mo13809c(attributeSet, i10);
    }
}
