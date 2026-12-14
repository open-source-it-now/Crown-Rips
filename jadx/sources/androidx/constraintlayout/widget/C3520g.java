package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3520g extends View {
    public C3520g(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i10) {
        ConstraintLayout.C3512b c3512b = (ConstraintLayout.C3512b) getLayoutParams();
        c3512b.f13127a = i10;
        setLayoutParams(c3512b);
    }

    public void setGuidelineEnd(int i10) {
        ConstraintLayout.C3512b c3512b = (ConstraintLayout.C3512b) getLayoutParams();
        c3512b.f13129b = i10;
        setLayoutParams(c3512b);
    }

    public void setGuidelinePercent(float f10) {
        ConstraintLayout.C3512b c3512b = (ConstraintLayout.C3512b) getLayoutParams();
        c3512b.f13131c = f10;
        setLayoutParams(c3512b);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
    }
}
