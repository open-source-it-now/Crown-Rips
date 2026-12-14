package p493o4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8465s extends ReplacementSpan implements InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final int f32155a;

    /* JADX INFO: renamed from: b */
    private final int f32156b;

    /* JADX INFO: renamed from: c */
    private final int f32157c;

    public C8465s(int i10, int i11, int i12) {
        this.f32155a = i10;
        this.f32156b = i11;
        this.f32157c = i12;
    }

    /* JADX INFO: renamed from: a */
    public final int m36619a() {
        return this.f32157c;
    }

    /* JADX INFO: renamed from: b */
    public final int m36620b() {
        return this.f32156b;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (fontMetricsInt != null) {
            int i12 = -this.f32157c;
            fontMetricsInt.ascent = i12;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i12;
            fontMetricsInt.bottom = 0;
        }
        return this.f32156b;
    }
}
