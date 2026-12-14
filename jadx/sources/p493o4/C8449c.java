package p493o4;

import android.content.res.AssetManager;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.facebook.react.views.text.C4964j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8449c extends MetricAffectingSpan implements InterfaceC8458l {

    /* JADX INFO: renamed from: f */
    public static final a f32133f = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f32134a;

    /* JADX INFO: renamed from: b */
    private final int f32135b;

    /* JADX INFO: renamed from: c */
    private final String f32136c;

    /* JADX INFO: renamed from: d */
    private final String f32137d;

    /* JADX INFO: renamed from: e */
    private final AssetManager f32138e;

    /* JADX INFO: renamed from: o4.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final void m36612b(Paint paint, int i10, int i11, String str, String str2, AssetManager assetManager) {
            Typeface typefaceM21704a = C4964j.m21704a(paint.getTypeface(), i10, i11, str2, assetManager);
            paint.setFontFeatureSettings(str);
            paint.setTypeface(typefaceM21704a);
            paint.setSubpixelText(true);
            paint.setLinearText(true);
        }

        private a() {
        }
    }

    public C8449c(int i10, int i11, String str, String str2, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.f32134a = i10;
        this.f32135b = i11;
        this.f32136c = str;
        this.f32137d = str2;
        this.f32138e = assetManager;
    }

    /* JADX INFO: renamed from: a */
    public final String m36607a() {
        return this.f32137d;
    }

    /* JADX INFO: renamed from: b */
    public final String m36608b() {
        return this.f32136c;
    }

    /* JADX INFO: renamed from: c */
    public final int m36609c() {
        int i10 = this.f32134a;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public final int m36610d() {
        int i10 = this.f32135b;
        if (i10 == -1) {
            return 400;
        }
        return i10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        f32133f.m36612b(ds, this.f32134a, this.f32135b, this.f32136c, this.f32137d, this.f32138e);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        f32133f.m36612b(paint, this.f32134a, this.f32135b, this.f32136c, this.f32137d, this.f32138e);
    }
}
