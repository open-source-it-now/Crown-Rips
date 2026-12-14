package p392g2;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import p379f2.C6431g;
import p379f2.InterfaceC6423E;
import p379f2.InterfaceC6424F;

/* JADX INFO: renamed from: g2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6649c extends C6431g implements InterfaceC6423E {

    /* JADX INFO: renamed from: e */
    Drawable f25960e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6424F f25961f;

    public C6649c(Drawable drawable) {
        super(drawable);
        this.f25960e = null;
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isVisible()) {
            InterfaceC6424F interfaceC6424F = this.f25961f;
            if (interfaceC6424F != null) {
                interfaceC6424F.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.f25960e;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f25960e.draw(canvas);
            }
        }
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // p379f2.InterfaceC6423E
    /* JADX INFO: renamed from: m */
    public void mo27393m(InterfaceC6424F interfaceC6424F) {
        this.f25961f = interfaceC6424F;
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        InterfaceC6424F interfaceC6424F = this.f25961f;
        if (interfaceC6424F != null) {
            interfaceC6424F.mo12467g(z10);
        }
        return super.setVisible(z10, z11);
    }

    /* JADX INFO: renamed from: x */
    public void m29115x(Drawable drawable) {
        this.f25960e = drawable;
        invalidateSelf();
    }
}
