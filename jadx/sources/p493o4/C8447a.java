package p493o4;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8447a extends MetricAffectingSpan implements InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final float f32131a;

    public C8447a(float f10) {
        this.f32131a = f10;
    }

    /* JADX INFO: renamed from: a */
    private final void m36605a(TextPaint textPaint) {
        if (Float.isNaN(this.f32131a)) {
            return;
        }
        textPaint.setLetterSpacing(this.f32131a);
    }

    /* JADX INFO: renamed from: b */
    public final float m36606b() {
        return this.f32131a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        m36605a(paint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        m36605a(paint);
    }
}
