package com.facebook.react.views.text;

import android.text.Spanned;
import android.text.style.ClickableSpan;

/* JADX INFO: renamed from: com.facebook.react.views.text.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4962h {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final boolean m21703b(Spanned spanned, ClickableSpan[] clickableSpanArr) {
        if (clickableSpanArr.length != 1) {
            return false;
        }
        ClickableSpan clickableSpan = clickableSpanArr[0];
        return spanned.getSpanStart(clickableSpan) == 0 && spanned.getSpanEnd(clickableSpan) == spanned.length();
    }
}
