package com.facebook.react.views.textinput;

import android.text.SpannableStringBuilder;
import android.widget.EditText;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4988p {

    /* JADX INFO: renamed from: a */
    private final SpannableStringBuilder f19939a;

    /* JADX INFO: renamed from: b */
    private final float f19940b;

    /* JADX INFO: renamed from: c */
    private final int f19941c;

    /* JADX INFO: renamed from: d */
    private final int f19942d;

    /* JADX INFO: renamed from: e */
    private final int f19943e;

    /* JADX INFO: renamed from: f */
    private final int f19944f;

    /* JADX INFO: renamed from: g */
    private final CharSequence f19945g;

    public C4988p(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.f19939a = new SpannableStringBuilder(editText.getText());
        this.f19940b = editText.getTextSize();
        this.f19941c = editText.getMinLines();
        this.f19942d = editText.getMaxLines();
        this.f19943e = editText.getInputType();
        this.f19944f = editText.getBreakStrategy();
        this.f19945g = editText.getHint();
    }
}
