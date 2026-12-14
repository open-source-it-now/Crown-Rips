package p493o4;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.Intrinsics;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: o4.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8457k extends CharacterStyle implements UpdateAppearance, InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final float f32144a;

    public C8457k(float f10) {
        this.f32144a = f10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        paint.setAlpha(AbstractC9503a.m40371c(Color.alpha(paint.getColor()) * this.f32144a));
        int i10 = paint.bgColor;
        if (i10 != 0) {
            paint.bgColor = Color.argb(AbstractC9503a.m40371c(Color.alpha(i10) * this.f32144a), Color.red(paint.bgColor), Color.green(paint.bgColor), Color.blue(paint.bgColor));
        }
    }
}
