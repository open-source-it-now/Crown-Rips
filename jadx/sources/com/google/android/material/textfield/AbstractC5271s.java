package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import p168O.C1759i;

/* JADX INFO: renamed from: com.google.android.material.textfield.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5271s {

    /* JADX INFO: renamed from: a */
    final TextInputLayout f21306a;

    /* JADX INFO: renamed from: b */
    final C5270r f21307b;

    /* JADX INFO: renamed from: c */
    final Context f21308c;

    /* JADX INFO: renamed from: d */
    final CheckableImageButton f21309d;

    AbstractC5271s(C5270r c5270r) {
        this.f21306a = c5270r.f21279a;
        this.f21307b = c5270r;
        this.f21308c = c5270r.getContext();
        this.f21309d = c5270r.m23584r();
    }

    /* JADX INFO: renamed from: c */
    int mo23473c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    int mo23474d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo23475e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    View.OnClickListener mo23476f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    View.OnFocusChangeListener mo23477g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    AccessibilityManager.TouchExplorationStateChangeListener mo23507h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    boolean mo23508i(int i10) {
        return true;
    }

    /* JADX INFO: renamed from: j */
    boolean mo23509j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    boolean mo23510k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    boolean mo23511l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    boolean mo23512m() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    final void m23598r() {
        this.f21307b.m23546L(false);
    }

    /* JADX INFO: renamed from: t */
    boolean mo23515t() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    void mo23513o(View view, C1759i c1759i) {
    }

    /* JADX INFO: renamed from: p */
    void mo23514p(View view, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: b */
    void mo23597b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* JADX INFO: renamed from: a */
    void mo23472a(Editable editable) {
    }

    /* JADX INFO: renamed from: n */
    void mo23478n(EditText editText) {
    }

    /* JADX INFO: renamed from: q */
    void mo23479q(boolean z10) {
    }

    /* JADX INFO: renamed from: s */
    void mo23480s() {
    }

    /* JADX INFO: renamed from: u */
    void mo23481u() {
    }
}
