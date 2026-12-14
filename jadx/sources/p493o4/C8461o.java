package p493o4;

import android.text.TextPaint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8461o implements InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final TextPaint f32146a;

    public C8461o(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        this.f32146a = textPaint;
    }

    /* JADX INFO: renamed from: a */
    public final TextPaint m36617a() {
        return this.f32146a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8461o) && Intrinsics.m34617b(this.f32146a, ((C8461o) obj).f32146a);
    }

    public int hashCode() {
        return this.f32146a.hashCode();
    }

    public String toString() {
        return "ReactTextPaintHolderSpan(textPaint=" + this.f32146a + ")";
    }
}
