package p493o4;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8464r extends CharacterStyle implements InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final float f32151a;

    /* JADX INFO: renamed from: b */
    private final float f32152b;

    /* JADX INFO: renamed from: c */
    private final float f32153c;

    /* JADX INFO: renamed from: d */
    private final int f32154d;

    public C8464r(float f10, float f11, float f12, int i10) {
        this.f32151a = f10;
        this.f32152b = f11;
        this.f32153c = f12;
        this.f32154d = i10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        textPaint.setShadowLayer(this.f32153c, this.f32151a, this.f32152b, this.f32154d);
    }
}
