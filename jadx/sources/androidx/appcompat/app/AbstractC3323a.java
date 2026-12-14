package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.appcompat.view.AbstractC3347b;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.app.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3323a {
    /* JADX INFO: renamed from: f */
    public boolean m12772f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo12773g();

    /* JADX INFO: renamed from: h */
    public abstract void mo12774h(boolean z10);

    /* JADX INFO: renamed from: i */
    public abstract int mo12775i();

    /* JADX INFO: renamed from: j */
    public abstract Context mo12776j();

    /* JADX INFO: renamed from: k */
    public boolean m12777k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo12778l(Configuration configuration);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo12780n(int i10, KeyEvent keyEvent);

    /* JADX INFO: renamed from: o */
    public boolean m12781o(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public boolean m12782p() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo12783q(boolean z10);

    /* JADX INFO: renamed from: r */
    public abstract void mo12784r(boolean z10);

    /* JADX INFO: renamed from: s */
    public abstract void mo12785s(CharSequence charSequence);

    /* JADX INFO: renamed from: t */
    public abstract AbstractC3347b mo12786t(AbstractC3347b.a aVar);

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f11787a;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f11787a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6399j.f24625t);
            this.f11787a = typedArrayObtainStyledAttributes.getInt(AbstractC6399j.f24630u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i10, int i11) {
            super(i10, i11);
            this.f11787a = 8388627;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f11787a = 0;
            this.f11787a = aVar.f11787a;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f11787a = 0;
        }
    }

    /* JADX INFO: renamed from: m */
    void m12779m() {
    }
}
