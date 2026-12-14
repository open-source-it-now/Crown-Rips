package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: androidx.appcompat.widget.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3450x extends SeekBar {

    /* JADX INFO: renamed from: a */
    private final C3451y f12780a;

    public C3450x(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24262H);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f12780a.m13819h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f12780a.m13820i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f12780a.m13818g(canvas);
    }

    public C3450x(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        AbstractC3414V.m13649a(this, getContext());
        C3451y c3451y = new C3451y(this);
        this.f12780a = c3451y;
        c3451y.mo13809c(attributeSet, i10);
    }
}
