package p493o4;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8448b implements LineHeightSpan, InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final int f32132a;

    public C8448b(float f10) {
        this.f32132a = (int) Math.ceil(f10);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fm) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fm, "fm");
        int i14 = this.f32132a;
        int i15 = fm.ascent;
        double d10 = (i14 - ((-i15) + fm.descent)) / 2.0f;
        fm.ascent = i15 - ((int) Math.ceil(d10));
        fm.descent += (int) Math.floor(d10);
        if (i10 == 0) {
            fm.top = fm.ascent;
        }
        if (i11 == text.length()) {
            fm.bottom = fm.descent;
        }
    }
}
