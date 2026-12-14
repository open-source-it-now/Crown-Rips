package com.facebook.react.views.textinput;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4983k extends InputConnectionWrapper {

    /* JADX INFO: renamed from: e */
    public static final a f19920e = new a(null);

    /* JADX INFO: renamed from: a */
    private final C4982j f19921a;

    /* JADX INFO: renamed from: b */
    private final EventDispatcher f19922b;

    /* JADX INFO: renamed from: c */
    private boolean f19923c;

    /* JADX INFO: renamed from: d */
    private String f19924d;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4983k(InputConnection target, ReactContext reactContext, C4982j editText, EventDispatcher eventDispatcher) {
        super(target, false);
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        this.f19921a = editText;
        this.f19922b = eventDispatcher;
    }

    /* JADX INFO: renamed from: a */
    private final void m21913a(String str) {
        if (Intrinsics.m34617b(str, "\n")) {
            str = "Enter";
        }
        this.f19922b.mo21136b(new C4987o(C4837b0.m21113f(this.f19921a), this.f19921a.getId(), str));
    }

    /* JADX INFO: renamed from: b */
    private final void m21914b(String str) {
        if (this.f19923c) {
            this.f19924d = str;
        } else {
            m21913a(str);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        this.f19923c = true;
        return super.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence text, int i10) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = text.toString();
        if (string.length() <= 2) {
            if (string.length() == 0) {
                string = "Backspace";
            }
            m21914b(string);
        }
        return super.commitText(text, i10);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        m21913a("Backspace");
        return super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        this.f19923c = false;
        String str = this.f19924d;
        if (str != null) {
            m21913a(str);
            this.f19924d = null;
        }
        return super.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            int unicodeChar = event.getUnicodeChar();
            boolean z10 = false;
            if (48 <= unicodeChar && unicodeChar < 58) {
                z10 = true;
            }
            int keyCode = event.getKeyCode();
            if (keyCode == 66) {
                m21913a("Enter");
            } else if (keyCode == 67) {
                m21913a("Backspace");
            } else if (z10) {
                m21913a(String.valueOf(event.getNumber()));
            }
        }
        return super.sendKeyEvent(event);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence text, int i10) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(text, "text");
        int selectionStart = this.f19921a.getSelectionStart();
        int selectionEnd = this.f19921a.getSelectionEnd();
        boolean composingText = super.setComposingText(text, i10);
        int selectionStart2 = this.f19921a.getSelectionStart();
        boolean z10 = selectionStart == selectionEnd;
        boolean z11 = selectionStart2 == selectionStart;
        if (selectionStart2 < selectionStart || selectionStart2 <= 0 || (!z10 && z11)) {
            strValueOf = "Backspace";
        } else {
            Editable text2 = this.f19921a.getText();
            strValueOf = String.valueOf(text2 != null ? Character.valueOf(text2.charAt(selectionStart2 - 1)) : null);
        }
        m21914b(strValueOf);
        return composingText;
    }
}
