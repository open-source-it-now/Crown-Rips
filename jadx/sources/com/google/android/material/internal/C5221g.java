package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.gms.common.api.Api;

/* JADX INFO: renamed from: com.google.android.material.internal.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5221g {

    /* JADX INFO: renamed from: o */
    static final int f21046o = 1;

    /* JADX INFO: renamed from: a */
    private CharSequence f21047a;

    /* JADX INFO: renamed from: b */
    private final TextPaint f21048b;

    /* JADX INFO: renamed from: c */
    private final int f21049c;

    /* JADX INFO: renamed from: e */
    private int f21051e;

    /* JADX INFO: renamed from: l */
    private boolean f21058l;

    /* JADX INFO: renamed from: n */
    private InterfaceC5222h f21060n;

    /* JADX INFO: renamed from: d */
    private int f21050d = 0;

    /* JADX INFO: renamed from: f */
    private Layout.Alignment f21052f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g */
    private int f21053g = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: h */
    private float f21054h = 0.0f;

    /* JADX INFO: renamed from: i */
    private float f21055i = 1.0f;

    /* JADX INFO: renamed from: j */
    private int f21056j = f21046o;

    /* JADX INFO: renamed from: k */
    private boolean f21057k = true;

    /* JADX INFO: renamed from: m */
    private TextUtils.TruncateAt f21059m = null;

    /* JADX INFO: renamed from: com.google.android.material.internal.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends Exception {
    }

    private C5221g(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f21047a = charSequence;
        this.f21048b = textPaint;
        this.f21049c = i10;
        this.f21051e = charSequence.length();
    }

    /* JADX INFO: renamed from: b */
    public static C5221g m23232b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new C5221g(charSequence, textPaint, i10);
    }

    /* JADX INFO: renamed from: a */
    public StaticLayout m23233a() {
        if (this.f21047a == null) {
            this.f21047a = "";
        }
        int iMax = Math.max(0, this.f21049c);
        CharSequence charSequenceEllipsize = this.f21047a;
        if (this.f21053g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f21048b, iMax, this.f21059m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f21051e);
        this.f21051e = iMin;
        if (this.f21058l && this.f21053g == 1) {
            this.f21052f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f21050d, iMin, this.f21048b, iMax);
        builderObtain.setAlignment(this.f21052f);
        builderObtain.setIncludePad(this.f21057k);
        builderObtain.setTextDirection(this.f21058l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f21059m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f21053g);
        float f10 = this.f21054h;
        if (f10 != 0.0f || this.f21055i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f21055i);
        }
        if (this.f21053g > 1) {
            builderObtain.setHyphenationFrequency(this.f21056j);
        }
        InterfaceC5222h interfaceC5222h = this.f21060n;
        if (interfaceC5222h != null) {
            interfaceC5222h.mo23242a(builderObtain);
        }
        return builderObtain.build();
    }

    /* JADX INFO: renamed from: c */
    public C5221g m23234c(Layout.Alignment alignment) {
        this.f21052f = alignment;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C5221g m23235d(TextUtils.TruncateAt truncateAt) {
        this.f21059m = truncateAt;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C5221g m23236e(int i10) {
        this.f21056j = i10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C5221g m23237f(boolean z10) {
        this.f21057k = z10;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C5221g m23238g(boolean z10) {
        this.f21058l = z10;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C5221g m23239h(float f10, float f11) {
        this.f21054h = f10;
        this.f21055i = f11;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C5221g m23240i(int i10) {
        this.f21053g = i10;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C5221g m23241j(InterfaceC5222h interfaceC5222h) {
        this.f21060n = interfaceC5222h;
        return this;
    }
}
