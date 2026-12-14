package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.app.C3339q;
import androidx.appcompat.widget.C3385C;
import androidx.appcompat.widget.C3426d;
import androidx.appcompat.widget.C3430f;
import androidx.appcompat.widget.C3432g;
import androidx.appcompat.widget.C3447u;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.C5274v;
import p245U4.C2501a;
import p343c5.C4075a;
import p419i5.C6839a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialComponentsViewInflater extends C3339q {
    @Override // androidx.appcompat.app.C3339q
    /* JADX INFO: renamed from: c */
    protected C3426d mo12980c(Context context, AttributeSet attributeSet) {
        return new C5274v(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C3339q
    /* JADX INFO: renamed from: d */
    protected C3430f mo12981d(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C3339q
    /* JADX INFO: renamed from: e */
    protected C3432g mo12982e(Context context, AttributeSet attributeSet) {
        return new C2501a(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C3339q
    /* JADX INFO: renamed from: k */
    protected C3447u mo12988k(Context context, AttributeSet attributeSet) {
        return new C4075a(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C3339q
    /* JADX INFO: renamed from: o */
    protected C3385C mo12992o(Context context, AttributeSet attributeSet) {
        return new C6839a(context, attributeSet);
    }
}
