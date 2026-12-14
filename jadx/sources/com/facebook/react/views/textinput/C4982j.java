package com.facebook.react.views.textinput;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.text.method.QwertyKeyListener;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.C3438l;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.uimanager.C4801B;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.text.C4959e;
import com.facebook.react.views.text.C4964j;
import com.facebook.react.views.text.C4966l;
import com.facebook.react.views.text.C4969o;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p124K3.C1219i;
import p144M.InterfaceC1456g;
import p156N.AbstractC1618W;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6731v;
import p493o4.C8447a;
import p493o4.C8448b;
import p493o4.C8449c;
import p493o4.C8451e;
import p493o4.C8452f;
import p493o4.C8454h;
import p493o4.C8459m;
import p493o4.C8461o;
import p493o4.C8462p;
import p493o4.InterfaceC8458l;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4982j extends C3438l {

    /* JADX INFO: renamed from: V */
    public static final a f19878V = new a(null);

    /* JADX INFO: renamed from: W */
    private static final boolean f19879W;

    /* JADX INFO: renamed from: a0 */
    private static final KeyListener f19880a0;

    /* JADX INFO: renamed from: A */
    private InterfaceC4996x f19881A;

    /* JADX INFO: renamed from: B */
    private b f19882B;

    /* JADX INFO: renamed from: C */
    private boolean f19883C;

    /* JADX INFO: renamed from: D */
    private boolean f19884D;

    /* JADX INFO: renamed from: E */
    private final C4966l f19885E;

    /* JADX INFO: renamed from: F */
    private boolean f19886F;

    /* JADX INFO: renamed from: G */
    private String f19887G;

    /* JADX INFO: renamed from: H */
    private int f19888H;

    /* JADX INFO: renamed from: I */
    private int f19889I;

    /* JADX INFO: renamed from: J */
    private boolean f19890J;

    /* JADX INFO: renamed from: K */
    private boolean f19891K;

    /* JADX INFO: renamed from: L */
    private boolean f19892L;

    /* JADX INFO: renamed from: M */
    private boolean f19893M;

    /* JADX INFO: renamed from: N */
    private String f19894N;

    /* JADX INFO: renamed from: O */
    private EnumC6731v f19895O;

    /* JADX INFO: renamed from: P */
    private InterfaceC4830W f19896P;

    /* JADX INFO: renamed from: Q */
    private boolean f19897Q;

    /* JADX INFO: renamed from: R */
    private boolean f19898R;

    /* JADX INFO: renamed from: S */
    private EventDispatcher f19899S;

    /* JADX INFO: renamed from: T */
    private c f19900T;

    /* JADX INFO: renamed from: U */
    private String f19901U;

    /* JADX INFO: renamed from: i */
    private final InputMethodManager f19902i;

    /* JADX INFO: renamed from: n */
    private final String f19903n;

    /* JADX INFO: renamed from: o */
    private boolean f19904o;

    /* JADX INFO: renamed from: p */
    private final int f19905p;

    /* JADX INFO: renamed from: q */
    private final int f19906q;

    /* JADX INFO: renamed from: r */
    private int f19907r;

    /* JADX INFO: renamed from: s */
    private CopyOnWriteArrayList f19908s;

    /* JADX INFO: renamed from: t */
    private int f19909t;

    /* JADX INFO: renamed from: u */
    private int f19910u;

    /* JADX INFO: renamed from: v */
    private String f19911v;

    /* JADX INFO: renamed from: w */
    private List f19912w;

    /* JADX INFO: renamed from: x */
    private boolean f19913x;

    /* JADX INFO: renamed from: y */
    private InterfaceC4997y f19914y;

    /* JADX INFO: renamed from: z */
    private InterfaceC4973a f19915z;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final boolean m21910c(Editable editable, SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            if (i10 > spannableStringBuilder.length() || i11 > spannableStringBuilder.length()) {
                return false;
            }
            while (i10 < i11) {
                if (editable.charAt(i10) != spannableStringBuilder.charAt(i10)) {
                    return false;
                }
                i10++;
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m21911b() {
            return C4982j.f19879W;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements KeyListener {

        /* JADX INFO: renamed from: a */
        private int f19916a;

        /* JADX INFO: renamed from: a */
        public final void m21912a(int i10) {
            this.f19916a = i10;
        }

        @Override // android.text.method.KeyListener
        public void clearMetaKeyState(View view, Editable content, int i10) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(content, "content");
            C4982j.f19880a0.clearMetaKeyState(view, content, i10);
        }

        @Override // android.text.method.KeyListener
        public int getInputType() {
            return this.f19916a;
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyDown(View view, Editable text, int i10, KeyEvent event) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(event, "event");
            return C4982j.f19880a0.onKeyDown(view, text, i10, event);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyOther(View view, Editable text, KeyEvent event) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(event, "event");
            return C4982j.f19880a0.onKeyOther(view, text, event);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyUp(View view, Editable text, int i10, KeyEvent event) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(event, "event");
            return C4982j.f19880a0.onKeyUp(view, text, i10, event);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            Intrinsics.checkNotNullParameter(s10, "s");
            if (C4982j.this.m21894E() || (copyOnWriteArrayList = C4982j.this.f19908s) == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).afterTextChanged(s10);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            Intrinsics.checkNotNullParameter(s10, "s");
            if (C4982j.this.m21894E() || (copyOnWriteArrayList = C4982j.this.f19908s) == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).beforeTextChanged(s10, i10, i11, i12);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            Intrinsics.checkNotNullParameter(s10, "s");
            if (C4982j.f19878V.m21911b()) {
                AbstractC1026a.m3959j(C4982j.this.f19903n, "onTextChanged[" + C4982j.this.getId() + "]: " + ((Object) s10) + " " + i10 + " " + i11 + " " + i12);
            }
            if (!C4982j.this.m21894E() && (copyOnWriteArrayList = C4982j.this.f19908s) != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((TextWatcher) it.next()).onTextChanged(s10, i10, i11, i12);
                }
            }
            C4982j.this.m21872d0();
            C4982j.this.m21860M();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements ActionMode.Callback {
        d() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(menu, "menu");
            if (C4982j.this.f19891K) {
                return false;
            }
            menu.removeItem(R.id.pasteAsPlainText);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(menu, "menu");
            return true;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends C4801B {
        e(boolean z10, int i10) {
            super(C4982j.this, z10, i10);
        }

        @Override // com.facebook.react.uimanager.C4801B, p156N.C1622a
        /* JADX INFO: renamed from: j */
        public boolean mo6226j(View host, int i10, Bundle bundle) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (i10 != 16) {
                return super.mo6226j(host, i10, bundle);
            }
            Editable text = C4982j.this.getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int length = text.length();
            if (length > 0) {
                C4982j.this.setSelection(length);
            }
            return C4982j.this.m21861O();
        }
    }

    static {
        C9327a c9327a = C9327a.f34961a;
        f19879W = false;
        QwertyKeyListener instanceForFullKeyboard = QwertyKeyListener.getInstanceForFullKeyboard();
        Intrinsics.checkNotNullExpressionValue(instanceForFullKeyboard, "getInstanceForFullKeyboard(...)");
        f19880a0 = instanceForFullKeyboard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4982j(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        String simpleName = C4982j.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.f19903n = simpleName;
        this.f19888H = -1;
        this.f19889I = -1;
        this.f19895O = EnumC6731v.VISIBLE;
        Object systemService = context.getSystemService("input_method");
        Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.f19902i = (InputMethodManager) systemService;
        this.f19905p = getGravity() & 8388615;
        this.f19906q = getGravity() & 112;
        this.f19907r = 0;
        this.f19904o = false;
        this.f19913x = false;
        this.f19908s = null;
        this.f19909t = getInputType();
        if (this.f19882B == null) {
            this.f19882B = new b();
        }
        this.f19881A = null;
        this.f19885E = new C4966l();
        m21904u();
        AbstractC1618W.m6104i0(this, new e(isFocusable(), getImportantForAccessibility()));
        d dVar = new d();
        setCustomSelectionActionModeCallback(dVar);
        setCustomInsertionActionModeCallback(dVar);
    }

    /* JADX INFO: renamed from: D */
    private final boolean m21856D() {
        return (getInputType() & 144) != 0;
    }

    /* JADX INFO: renamed from: F */
    private final void m21857F(SpannableStringBuilder spannableStringBuilder) {
        Editable text = getText();
        if (text == null) {
            throw new IllegalStateException("Required value was null.");
        }
        for (Object obj : text.getSpans(0, length(), Object.class)) {
            int spanFlags = text.getSpanFlags(obj);
            boolean z10 = (spanFlags & 33) == 33;
            if (obj instanceof InterfaceC8458l) {
                text.removeSpan(obj);
            }
            if (z10) {
                int spanStart = text.getSpanStart(obj);
                int spanEnd = text.getSpanEnd(obj);
                text.removeSpan(obj);
                if (f19878V.m21910c(text, spannableStringBuilder, spanStart, spanEnd)) {
                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private final void m21858G(int i10, int i11) {
        if (i10 == -1 || i11 == -1) {
            return;
        }
        setSelection(m21890w(i10), m21890w(i11));
    }

    /* JADX INFO: renamed from: I */
    private final void m21859I(C4959e c4959e) {
        if (!(m21856D() && Intrinsics.m34617b(getText(), c4959e.m21676c())) && m21905v(c4959e.m21674a())) {
            if (f19879W) {
                AbstractC1026a.m3959j(this.f19903n, "maybeSetText[" + getId() + "]: current text: " + ((Object) getText()) + " update: " + ((Object) c4959e.m21676c()));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c4959e.m21676c());
            m21857F(spannableStringBuilder);
            m21864V(spannableStringBuilder);
            this.f19897Q = true;
            if (c4959e.m21676c().length() == 0) {
                setText((CharSequence) null);
            } else {
                Editable text = getText();
                if (text == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                text.replace(0, length(), spannableStringBuilder);
            }
            this.f19897Q = false;
            if (getBreakStrategy() != c4959e.m21678e()) {
                setBreakStrategy(c4959e.m21678e());
            }
            m21872d0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final void m21860M() {
        InterfaceC4973a interfaceC4973a = this.f19915z;
        if (interfaceC4973a != null) {
            interfaceC4973a.mo21855a();
        }
        m21862Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final boolean m21861O() {
        boolean zRequestFocus = super.requestFocus(130, null);
        if (isInTouchMode() && getShowSoftInputOnFocus()) {
            m21903T();
        }
        return zRequestFocus;
    }

    /* JADX INFO: renamed from: Q */
    private final void m21862Q() {
        ReactContext reactContextM21111d = C4837b0.m21111d(this);
        if (C9327a.f34966f || this.f19896P != null || reactContextM21111d.isBridgeless()) {
            return;
        }
        C4988p c4988p = new C4988p(this);
        UIManagerModule uIManagerModule = (UIManagerModule) reactContextM21111d.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), c4988p);
        }
    }

    /* JADX INFO: renamed from: U */
    private final void m21863U(SpannableStringBuilder spannableStringBuilder, Class cls, InterfaceC1456g interfaceC1456g) {
        Iterator itM34660a = AbstractC8021c.m34660a(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cls));
        while (itM34660a.hasNext()) {
            Object next = itM34660a.next();
            if (interfaceC1456g.test(next)) {
                spannableStringBuilder.removeSpan(next);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m21864V(SpannableStringBuilder spannableStringBuilder) {
        m21863U(spannableStringBuilder, C8451e.class, new InterfaceC1456g() { // from class: com.facebook.react.views.textinput.c
            @Override // p144M.InterfaceC1456g
            public final boolean test(Object obj) {
                return C4982j.m21865W(this.f19871a, (C8451e) obj);
            }
        });
        m21863U(spannableStringBuilder, C8452f.class, new InterfaceC1456g() { // from class: com.facebook.react.views.textinput.d
            @Override // p144M.InterfaceC1456g
            public final boolean test(Object obj) {
                return C4982j.m21866X(this.f19872a, (C8452f) obj);
            }
        });
        m21863U(spannableStringBuilder, C8454h.class, new InterfaceC1456g() { // from class: com.facebook.react.views.textinput.e
            @Override // p144M.InterfaceC1456g
            public final boolean test(Object obj) {
                return C4982j.m21867Y(this.f19873a, (C8454h) obj);
            }
        });
        m21863U(spannableStringBuilder, C8459m.class, new InterfaceC1456g() { // from class: com.facebook.react.views.textinput.f
            @Override // p144M.InterfaceC1456g
            public final boolean test(Object obj) {
                return C4982j.m21868Z(this.f19874a, (C8459m) obj);
            }
        });
        m21863U(spannableStringBuilder, C8462p.class, new InterfaceC1456g() { // from class: com.facebook.react.views.textinput.g
            @Override // p144M.InterfaceC1456g
            public final boolean test(Object obj) {
                return C4982j.m21869a0(this.f19875a, (C8462p) obj);
            }
        });
        m21863U(spannableStringBuilder, C8447a.class, new InterfaceC1456g() { // from class: com.facebook.react.views.textinput.h
            @Override // p144M.InterfaceC1456g
            public final boolean test(Object obj) {
                return C4982j.m21870b0(this.f19876a, (C8447a) obj);
            }
        });
        m21863U(spannableStringBuilder, C8449c.class, new InterfaceC1456g() { // from class: com.facebook.react.views.textinput.i
            @Override // p144M.InterfaceC1456g
            public final boolean test(Object obj) {
                return C4982j.m21871c0(this.f19877a, (C8449c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final boolean m21865W(C4982j c4982j, C8451e span) {
        Intrinsics.checkNotNullParameter(span, "span");
        return span.getSize() == c4982j.f19885E.m21778b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final boolean m21866X(C4982j c4982j, C8452f span) {
        Intrinsics.checkNotNullParameter(span, "span");
        int backgroundColor = span.getBackgroundColor();
        Integer numM21089j = C4834a.m21089j(c4982j);
        return numM21089j != null && backgroundColor == numM21089j.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final boolean m21867Y(C4982j c4982j, C8454h span) {
        Intrinsics.checkNotNullParameter(span, "span");
        return span.getForegroundColor() == c4982j.getCurrentTextColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final boolean m21868Z(C4982j c4982j, C8459m c8459m) {
        return (c4982j.getPaintFlags() & 16) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final boolean m21869a0(C4982j c4982j, C8462p c8462p) {
        return (c4982j.getPaintFlags() & 8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final boolean m21870b0(C4982j c4982j, C8447a span) {
        Intrinsics.checkNotNullParameter(span, "span");
        return span.m36606b() == c4982j.f19885E.m21779c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final boolean m21871c0(C4982j c4982j, C8449c span) {
        Intrinsics.checkNotNullParameter(span, "span");
        return span.m36609c() == c4982j.f19889I && Intrinsics.m34617b(span.m36607a(), c4982j.f19887G) && span.m36610d() == c4982j.f19888H && Intrinsics.m34617b(span.m36608b(), c4982j.getFontFeatureSettings());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final void m21872d0() {
        if (this.f19896P == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z10 = text == null || text.length() == 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (text != null && !z10) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e10) {
                ReactSoftExceptionLogger.logSoftException(this.f19903n, e10);
            }
        }
        if (z10 && getHint() != null) {
            CharSequence hint = getHint();
            Intrinsics.checkNotNullExpressionValue(hint, "getHint(...)");
            if (hint.length() > 0) {
                spannableStringBuilder.append(getHint());
            }
        }
        m21889t(spannableStringBuilder);
        spannableStringBuilder.setSpan(new C8461o(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        C4969o.f19838a.m21816C(getId(), spannableStringBuilder);
    }

    /* JADX INFO: renamed from: e0 */
    private final void m21874e0() {
        String str = this.f19901U;
        int i10 = 6;
        if (str != null) {
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        i10 = 7;
                    }
                    break;
                case -906336856:
                    if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                        i10 = 3;
                    }
                    break;
                case 3304:
                    if (str.equals("go")) {
                        i10 = 2;
                    }
                    break;
                case 3089282:
                    str.equals("done");
                    break;
                case 3377907:
                    if (str.equals("next")) {
                        i10 = 5;
                    }
                    break;
                case 3387192:
                    if (str.equals(DevicePublicKeyStringDef.NONE)) {
                        i10 = 1;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        i10 = 4;
                    }
                    break;
            }
        }
        if (this.f19913x) {
            i10 |= 33554432;
        }
        setImeOptions(i10);
    }

    private final c getTextWatcherDelegator() {
        if (this.f19900T == null) {
            this.f19900T = new c();
        }
        return this.f19900T;
    }

    /* JADX INFO: renamed from: t */
    private final void m21889t(SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.setSpan(new C8451e(this.f19885E.m21778b()), 0, spannableStringBuilder.length(), 16711698);
        spannableStringBuilder.setSpan(new C8454h(getCurrentTextColor()), 0, spannableStringBuilder.length(), 16711698);
        Integer numM21089j = C4834a.m21089j(this);
        if (numM21089j != null && numM21089j.intValue() != 0) {
            spannableStringBuilder.setSpan(new C8452f(numM21089j.intValue()), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 16) != 0) {
            spannableStringBuilder.setSpan(new C8459m(), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            spannableStringBuilder.setSpan(new C8462p(), 0, spannableStringBuilder.length(), 16711698);
        }
        float fM21779c = this.f19885E.m21779c();
        if (!Float.isNaN(fM21779c)) {
            spannableStringBuilder.setSpan(new C8447a(fM21779c), 0, spannableStringBuilder.length(), 16711698);
        }
        if (this.f19889I != -1 || this.f19888H != -1 || this.f19887G != null || getFontFeatureSettings() != null) {
            int i10 = this.f19889I;
            int i11 = this.f19888H;
            String fontFeatureSettings = getFontFeatureSettings();
            String str = this.f19887G;
            AssetManager assets = getContext().getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            spannableStringBuilder.setSpan(new C8449c(i10, i11, fontFeatureSettings, str, assets), 0, spannableStringBuilder.length(), 16711698);
        }
        float fM21780d = this.f19885E.m21780d();
        if (Float.isNaN(fM21780d)) {
            return;
        }
        spannableStringBuilder.setSpan(new C8448b(fM21780d), 0, spannableStringBuilder.length(), 16711698);
    }

    /* JADX INFO: renamed from: w */
    private final int m21890w(int i10) {
        int length;
        if (getText() == null) {
            length = 0;
        } else {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            length = text.length();
        }
        return (int) Math.max(0.0d, Math.min(i10, length));
    }

    /* JADX INFO: renamed from: A */
    protected final void m21891A() {
        this.f19902i.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: B */
    public final int m21892B() {
        int i10 = this.f19907r + 1;
        this.f19907r = i10;
        return i10;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m21893C() {
        return (getInputType() & 131072) != 0;
    }

    /* JADX INFO: renamed from: E */
    protected final boolean m21894E() {
        return this.f19904o;
    }

    /* JADX INFO: renamed from: H */
    public final void m21895H(int i10, int i11, int i12) {
        if (m21905v(i10)) {
            m21858G(i11, i12);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m21896J(C4959e reactTextUpdate) {
        Intrinsics.checkNotNullParameter(reactTextUpdate, "reactTextUpdate");
        this.f19904o = true;
        m21859I(reactTextUpdate);
        this.f19904o = false;
    }

    /* JADX INFO: renamed from: K */
    public final void m21897K(C4959e reactTextUpdate) {
        Intrinsics.checkNotNullParameter(reactTextUpdate, "reactTextUpdate");
        this.f19898R = true;
        m21859I(reactTextUpdate);
        this.f19898R = false;
    }

    /* JADX INFO: renamed from: L */
    public final void m21898L() {
        if (this.f19886F) {
            this.f19886F = false;
            Typeface typeface = getTypeface();
            int i10 = this.f19889I;
            int i11 = this.f19888H;
            String str = this.f19887G;
            AssetManager assets = getContext().getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            setTypeface(C4964j.m21704a(typeface, i10, i11, str, assets));
            boolean z10 = (this.f19889I == -1 && this.f19888H == -1 && this.f19887G == null && getFontFeatureSettings() == null) ? false : true;
            setPaintFlags(z10 ? getPaintFlags() | 128 : getPaintFlags() & (-129));
            setPaintFlags(z10 ? getPaintFlags() | 64 : getPaintFlags() & (-65));
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m21899N() {
        m21861O();
    }

    /* JADX INFO: renamed from: P */
    public final void m21900P(float f10, int i10) {
        C4834a.m21099u(this, (EnumC6718i) EnumC6718i.m29489b().get(i10), Float.isNaN(f10) ? null : new C4874v(C4878z.m21279g(f10), EnumC4875w.POINT));
    }

    /* JADX INFO: renamed from: R */
    public final boolean m21901R() {
        String str = this.f19911v;
        if (str == null) {
            return !m21893C();
        }
        return Intrinsics.m34617b(str, "blurAndSubmit");
    }

    /* JADX INFO: renamed from: S */
    public final boolean m21902S() {
        String str = this.f19911v;
        if (str == null) {
            return !m21893C();
        }
        return Intrinsics.m34617b(str, "submit") || Intrinsics.m34617b(str, "blurAndSubmit");
    }

    /* JADX INFO: renamed from: T */
    protected final boolean m21903T() {
        return this.f19902i.showSoftInput(this, 0);
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        if (this.f19908s == null) {
            this.f19908s = new CopyOnWriteArrayList();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f19908s;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(watcher);
        }
    }

    protected final void finalize() {
        if (f19879W) {
            AbstractC1026a.m3959j(this.f19903n, "finalize[" + getId() + "] delete cached spannable");
        }
        C4969o.f19838a.m21817n(getId());
    }

    public final boolean getDisableFullscreenUI() {
        return this.f19913x;
    }

    public final boolean getDisableTextDiffing$ReactAndroid_release() {
        return this.f19897Q;
    }

    public final List<String> getDragAndDropFilter() {
        return this.f19912w;
    }

    public final int getGravityHorizontal$ReactAndroid_release() {
        return getGravity() & 8388615;
    }

    public final int getGravityVertical$ReactAndroid_release() {
        return getGravity() & 112;
    }

    protected final int getNativeEventCount() {
        return this.f19907r;
    }

    public final String getReturnKeyType() {
        return this.f19901U;
    }

    public final int getStagedAutoCapitalize$ReactAndroid_release() {
        return this.f19910u;
    }

    public final int getStagedInputType() {
        return this.f19909t;
    }

    public final InterfaceC4830W getStateWrapper() {
        return this.f19896P;
    }

    public final String getSubmitBehavior() {
        return this.f19911v;
    }

    @Override // android.view.View
    public boolean isLayoutRequested() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setTextIsSelectable(true);
        m21858G(selectionStart, selectionEnd);
        if (this.f19890J && !this.f19892L) {
            m21861O();
        }
        this.f19892L = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (C1219i.m4569a() && C1212b.m4556o()) {
            m21904u();
        }
    }

    @Override // androidx.appcompat.widget.C3438l, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkNotNullParameter(outAttrs, "outAttrs");
        ReactContext reactContextM21111d = C4837b0.m21111d(this);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        if (inputConnectionOnCreateInputConnection != null && this.f19884D) {
            EventDispatcher eventDispatcher = this.f19899S;
            if (eventDispatcher == null) {
                throw new IllegalStateException("Required value was null.");
            }
            inputConnectionOnCreateInputConnection = new C4983k(inputConnectionOnCreateInputConnection, reactContextM21111d, this, eventDispatcher);
        }
        if (m21893C() && (m21901R() || m21902S())) {
            outAttrs.imeOptions &= -1073741825;
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // androidx.appcompat.widget.C3438l, android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List list = this.f19912w;
        if (list != null && event.getAction() == 1) {
            if (list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (event.getClipDescription().hasMimeType((String) it.next())) {
                }
            }
            return false;
        }
        return super.onDragEvent(event);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f19895O != EnumC6731v.VISIBLE) {
            C4834a.m21080a(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        InterfaceC4997y interfaceC4997y;
        super.onFocusChanged(z10, i10, rect);
        if (!z10 || (interfaceC4997y = this.f19914y) == null || interfaceC4997y == null) {
            return;
        }
        interfaceC4997y.mo21916a(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i10 != 66 || m21893C()) {
            return super.onKeyUp(i10, event);
        }
        m21891A();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        m21860M();
        if (this.f19893M && isFocused()) {
            selectAll();
            this.f19893M = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        InterfaceC4996x interfaceC4996x = this.f19881A;
        if (interfaceC4996x != null) {
            interfaceC4996x.mo21915a(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i10, int i11) {
        InterfaceC4997y interfaceC4997y;
        if (f19879W) {
            AbstractC1026a.m3959j(this.f19903n, "onSelectionChanged[" + getId() + "]: " + i10 + " " + i11);
        }
        super.onSelectionChanged(i10, i11);
        if (this.f19914y == null || !hasFocus() || (interfaceC4997y = this.f19914y) == null) {
            return;
        }
        interfaceC4997y.mo21916a(i10, i11);
    }

    @Override // androidx.appcompat.widget.C3438l, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (i10 == 16908322) {
            i10 = R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.f19883C = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.f19883C) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.f19883C = false;
        }
        return super.onTouchEvent(ev);
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f19908s;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(watcher);
            if (copyOnWriteArrayList.isEmpty()) {
                this.f19908s = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    public final void setAllowFontScaling(boolean z10) {
        if (this.f19885E.m21777a() != z10) {
            this.f19885E.m21783g(z10);
            m21904u();
        }
    }

    public final void setAutoFocus(boolean z10) {
        this.f19890J = z10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C4834a.m21093o(this, Integer.valueOf(i10));
    }

    public final void setBorderRadius(float f10) {
        m21900P(f10, EnumC6718i.BORDER_RADIUS.ordinal());
    }

    public final void setBorderStyle(String str) {
        C4834a.m21100v(this, str == null ? null : EnumC6720k.f26599a.m29496a(str));
    }

    public final void setContentSizeWatcher(InterfaceC4973a interfaceC4973a) {
        this.f19915z = interfaceC4973a;
    }

    public final void setContextMenuHidden(boolean z10) {
        this.f19891K = z10;
    }

    public final void setDisableFullscreenUI(boolean z10) {
        this.f19913x = z10;
        m21874e0();
    }

    public final void setDisableTextDiffing$ReactAndroid_release(boolean z10) {
        this.f19897Q = z10;
    }

    public final void setDragAndDropFilter(List<String> list) {
        this.f19912w = list;
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.f19899S = eventDispatcher;
    }

    public final void setFontFamily(String str) {
        this.f19887G = str;
        this.f19886F = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(String str) {
        if (Intrinsics.m34617b(str, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(str);
        this.f19886F = true;
    }

    public final void setFontSize(float f10) {
        this.f19885E.m21784h(f10);
        m21904u();
    }

    public final void setFontStyle(String str) {
        int iM21705b = C4964j.m21705b(str);
        if (iM21705b != this.f19889I) {
            this.f19889I = iM21705b;
            this.f19886F = true;
        }
    }

    public final void setFontWeight(String str) {
        int iM21707d = C4964j.m21707d(str);
        if (iM21707d != this.f19888H) {
            this.f19888H = iM21707d;
            this.f19886F = true;
        }
    }

    public final void setGravityHorizontal$ReactAndroid_release(int i10) {
        if (i10 == 0) {
            i10 = this.f19905p;
        }
        setGravity(i10 | (getGravity() & (-8388616)));
    }

    public final void setGravityVertical$ReactAndroid_release(int i10) {
        if (i10 == 0) {
            i10 = this.f19906q;
        }
        setGravity(i10 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int i10) {
        Typeface typeface = super.getTypeface();
        super.setInputType(i10);
        this.f19909t = i10;
        super.setTypeface(typeface);
        if (m21893C()) {
            setSingleLine(false);
        }
        if (this.f19882B == null) {
            this.f19882B = new b();
        }
        b bVar = this.f19882B;
        if (bVar != null) {
            bVar.m21912a(i10);
        }
        super.setKeyListener(this.f19882B);
    }

    public final void setLetterSpacingPt(float f10) {
        this.f19885E.m21785i(f10);
        m21904u();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        this.f19885E.m21786j(i10);
    }

    public final void setMaxFontSizeMultiplier(float f10) {
        if (f10 == this.f19885E.m21782f()) {
            return;
        }
        this.f19885E.m21787k(f10);
        m21904u();
    }

    protected final void setNativeEventCount(int i10) {
        this.f19907r = i10;
    }

    public final void setOnKeyPress(boolean z10) {
        this.f19884D = z10;
    }

    public final void setOverflow(String str) {
        if (str == null) {
            this.f19895O = EnumC6731v.VISIBLE;
        } else {
            EnumC6731v enumC6731vM29540a = EnumC6731v.f26662a.m29540a(str);
            if (enumC6731vM29540a == null) {
                enumC6731vM29540a = EnumC6731v.VISIBLE;
            }
            this.f19895O = enumC6731vM29540a;
        }
        invalidate();
    }

    public final void setPlaceholder(String str) {
        if (Intrinsics.m34617b(str, this.f19894N)) {
            return;
        }
        this.f19894N = str;
        setHint(str);
    }

    public final void setReturnKeyType(String str) {
        this.f19901U = str;
        m21874e0();
    }

    public final void setScrollWatcher(InterfaceC4996x interfaceC4996x) {
        this.f19881A = interfaceC4996x;
    }

    public final void setSelectTextOnFocus(boolean z10) {
        super.setSelectAllOnFocus(z10);
        this.f19893M = z10;
    }

    @Override // android.widget.EditText
    public void setSelection(int i10, int i11) {
        if (f19879W) {
            AbstractC1026a.m3959j(this.f19903n, "setSelection[" + getId() + "]: " + i10 + " " + i11);
        }
        super.setSelection(i10, i11);
    }

    public final void setSelectionWatcher$ReactAndroid_release(InterfaceC4997y interfaceC4997y) {
        this.f19914y = interfaceC4997y;
    }

    protected final void setSettingTextFromJS(boolean z10) {
        this.f19904o = z10;
    }

    protected final void setSettingTextFromState(boolean z10) {
        this.f19898R = z10;
    }

    public final void setStagedAutoCapitalize$ReactAndroid_release(int i10) {
        this.f19910u = i10;
    }

    public final void setStagedInputType(int i10) {
        this.f19909t = i10;
    }

    public final void setStateWrapper(InterfaceC4830W interfaceC4830W) {
        this.f19896P = interfaceC4830W;
    }

    public final void setSubmitBehavior(String str) {
        this.f19911v = str;
    }

    /* JADX INFO: renamed from: u */
    protected final void m21904u() {
        setTextSize(0, this.f19885E.m21778b());
        float fM21779c = this.f19885E.m21779c();
        if (Float.isNaN(fM21779c)) {
            return;
        }
        setLetterSpacing(fM21779c);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m21905v(int i10) {
        return i10 >= this.f19907r;
    }

    /* JADX INFO: renamed from: x */
    public final void m21906x() {
        super.clearFocus();
        m21891A();
    }

    /* JADX INFO: renamed from: y */
    public final void m21907y() {
        m21906x();
    }

    /* JADX INFO: renamed from: z */
    public final void m21908z() {
        if (getInputType() != this.f19909t) {
            int selectionStart = getSelectionStart();
            int selectionEnd = getSelectionEnd();
            setInputType(this.f19909t);
            m21858G(selectionStart, selectionEnd);
        }
    }
}
