package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.AbstractC3575h;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3445s extends PopupWindow {

    /* JADX INFO: renamed from: b */
    private static final boolean f12770b = false;

    /* JADX INFO: renamed from: a */
    private boolean f12771a;

    public C3445s(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        m13804a(context, attributeSet, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    private void m13804a(Context context, AttributeSet attributeSet, int i10, int i11) {
        C3419Z c3419zM13661v = C3419Z.m13661v(context, attributeSet, AbstractC6399j.f24524Y1, i10, i11);
        if (c3419zM13661v.m13680s(AbstractC6399j.f24533a2)) {
            m13805b(c3419zM13661v.m13662a(AbstractC6399j.f24533a2, false));
        }
        setBackgroundDrawable(c3419zM13661v.m13668g(AbstractC6399j.f24528Z1));
        c3419zM13661v.m13682x();
    }

    /* JADX INFO: renamed from: b */
    private void m13805b(boolean z10) {
        if (f12770b) {
            this.f12771a = z10;
        } else {
            AbstractC3575h.m14767a(this, z10);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f12770b && this.f12771a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f12770b && this.f12771a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f12770b && this.f12771a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
