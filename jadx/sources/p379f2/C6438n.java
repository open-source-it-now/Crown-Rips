package p379f2;

import android.graphics.Canvas;
import android.graphics.drawable.NinePatchDrawable;
import kotlin.jvm.internal.Intrinsics;
import p291Y2.C2918b;

/* JADX INFO: renamed from: f2.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6438n extends AbstractC6437m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6438n(NinePatchDrawable ninePatchDrawable) {
        super(ninePatchDrawable);
        Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
    }

    @Override // p379f2.AbstractC6437m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (C2918b.m11442d()) {
            C2918b.m11439a("RoundedNinePatchDrawable#draw");
        }
        if (!mo27440i()) {
            super.draw(canvas);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
                return;
            }
            return;
        }
        mo27441l();
        m27452k();
        canvas.clipPath(this.f24856e);
        super.draw(canvas);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }
}
