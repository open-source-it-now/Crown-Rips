package p207R2;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: R2.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2140j extends AbstractC2138h implements InterfaceC2137g {

    /* JADX INFO: renamed from: d */
    private Drawable f7288d;

    /* JADX INFO: renamed from: e */
    private boolean f7289e;

    public C2140j(Drawable drawable) {
        this.f7288d = drawable;
    }

    @Override // p207R2.InterfaceC2135e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7288d = null;
        this.f7289e = true;
    }

    @Override // p207R2.InterfaceC2135e, p207R2.InterfaceC2143m
    public int getHeight() {
        Drawable drawable = this.f7288d;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicHeight());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p207R2.InterfaceC2135e, p207R2.InterfaceC2143m
    public int getWidth() {
        Drawable drawable = this.f7288d;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p207R2.InterfaceC2135e
    public boolean isClosed() {
        return this.f7289e;
    }

    @Override // p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: y */
    public int mo8176y() {
        return getWidth() * getHeight() * 4;
    }

    @Override // p207R2.InterfaceC2137g
    /* JADX INFO: renamed from: y0 */
    public Drawable mo8183y0() {
        Drawable.ConstantState constantState;
        Drawable drawable = this.f7288d;
        if (drawable == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }
}
