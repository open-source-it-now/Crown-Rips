package p132L;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import p144M.AbstractC1451b;

/* JADX INFO: renamed from: L.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1278b implements Spannable {

    /* JADX INFO: renamed from: L.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final TextPaint f4233a;

        /* JADX INFO: renamed from: b */
        private final TextDirectionHeuristic f4234b;

        /* JADX INFO: renamed from: c */
        private final int f4235c;

        /* JADX INFO: renamed from: d */
        private final int f4236d;

        /* JADX INFO: renamed from: e */
        final PrecomputedText.Params f4237e;

        public a(PrecomputedText.Params params) {
            this.f4233a = params.getTextPaint();
            this.f4234b = params.getTextDirection();
            this.f4235c = params.getBreakStrategy();
            this.f4236d = params.getHyphenationFrequency();
            this.f4237e = params;
        }

        /* JADX INFO: renamed from: a */
        public boolean m4812a(a aVar) {
            if (this.f4235c != aVar.m4813b() || this.f4236d != aVar.m4814c() || this.f4233a.getTextSize() != aVar.m4816e().getTextSize() || this.f4233a.getTextScaleX() != aVar.m4816e().getTextScaleX() || this.f4233a.getTextSkewX() != aVar.m4816e().getTextSkewX() || this.f4233a.getLetterSpacing() != aVar.m4816e().getLetterSpacing() || !TextUtils.equals(this.f4233a.getFontFeatureSettings(), aVar.m4816e().getFontFeatureSettings()) || this.f4233a.getFlags() != aVar.m4816e().getFlags() || !this.f4233a.getTextLocales().equals(aVar.m4816e().getTextLocales())) {
                return false;
            }
            if (this.f4233a.getTypeface() == null) {
                return aVar.m4816e().getTypeface() == null;
            }
            return this.f4233a.getTypeface().equals(aVar.m4816e().getTypeface());
        }

        /* JADX INFO: renamed from: b */
        public int m4813b() {
            return this.f4235c;
        }

        /* JADX INFO: renamed from: c */
        public int m4814c() {
            return this.f4236d;
        }

        /* JADX INFO: renamed from: d */
        public TextDirectionHeuristic m4815d() {
            return this.f4234b;
        }

        /* JADX INFO: renamed from: e */
        public TextPaint m4816e() {
            return this.f4233a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m4812a(aVar) && this.f4234b == aVar.m4815d();
        }

        public int hashCode() {
            return AbstractC1451b.m5366b(Float.valueOf(this.f4233a.getTextSize()), Float.valueOf(this.f4233a.getTextScaleX()), Float.valueOf(this.f4233a.getTextSkewX()), Float.valueOf(this.f4233a.getLetterSpacing()), Integer.valueOf(this.f4233a.getFlags()), this.f4233a.getTextLocales(), this.f4233a.getTypeface(), Boolean.valueOf(this.f4233a.isElegantTextHeight()), this.f4234b, Integer.valueOf(this.f4235c), Integer.valueOf(this.f4236d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f4233a.getTextSize());
            sb2.append(", textScaleX=" + this.f4233a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f4233a.getTextSkewX());
            sb2.append(", letterSpacing=" + this.f4233a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f4233a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f4233a.getTextLocales());
            sb2.append(", typeface=" + this.f4233a.getTypeface());
            sb2.append(", variationSettings=" + this.f4233a.getFontVariationSettings());
            sb2.append(", textDir=" + this.f4234b);
            sb2.append(", breakStrategy=" + this.f4235c);
            sb2.append(", hyphenationFrequency=" + this.f4236d);
            sb2.append("}");
            return sb2.toString();
        }
    }
}
