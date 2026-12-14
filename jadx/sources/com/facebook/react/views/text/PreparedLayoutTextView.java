package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.InterfaceC4807F;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p405h4.EnumC6731v;
import p493o4.AbstractC8450d;
import p493o4.C8455i;
import p493o4.C8456j;
import p636z8.AbstractC9503a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0004\b\u0001\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0003$\r\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0011¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010'\u001a\u00020\u00182\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010(J)\u0010.\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00182\u0006\u0010&\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u00104J\u001f\u0010\u001d\u001a\u00020\b2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000205H\u0016¢\u0006\u0004\b\u001d\u00108R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020:098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010>R.\u0010G\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010N\u001a\u00020H2\u0006\u0010A\u001a\u00020H8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010T\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0013\u0010X\u001a\u0004\u0018\u00010U8G¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Y"}, m34231d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/uimanager/F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "T", "", "x", "y", "Ljava/lang/Class;", "clazz", "c", "(IILjava/lang/Class;)Ljava/lang/Object;", "d", "(II)I", "", "e", "()V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "start", "end", "f", "(II)V", "a", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "dispatchHoverEvent", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "hasOverlappingRendering", "()Z", "", "touchX", "touchY", "(FF)I", "", "Landroid/text/style/ClickableSpan;", "Ljava/util/List;", "clickableSpans", "Lcom/facebook/react/views/text/PreparedLayoutTextView$c;", "Lcom/facebook/react/views/text/PreparedLayoutTextView$c;", "selection", "Lcom/facebook/react/views/text/PreparedLayout;", "value", "Lcom/facebook/react/views/text/PreparedLayout;", "getPreparedLayout", "()Lcom/facebook/react/views/text/PreparedLayout;", "setPreparedLayout", "(Lcom/facebook/react/views/text/PreparedLayout;)V", "preparedLayout", "Lh4/v;", "Lh4/v;", "getOverflow", "()Lh4/v;", "setOverflow", "(Lh4/v;)V", "overflow", "Ljava/lang/Integer;", "getSelectionColor", "()Ljava/lang/Integer;", "setSelectionColor", "(Ljava/lang/Integer;)V", "selectionColor", "", "getText", "()Ljava/lang/CharSequence;", "text", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class PreparedLayoutTextView extends ViewGroup implements InterfaceC4807F {

    /* JADX INFO: renamed from: f */
    private static final C4949b f19753f = new C4949b(null);

    /* JADX INFO: renamed from: i */
    private static final Paint f19754i = new Paint();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private List clickableSpans;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private C4950c selection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private PreparedLayout preparedLayout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private EnumC6731v overflow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Integer selectionColor;

    /* JADX INFO: renamed from: com.facebook.react.views.text.PreparedLayoutTextView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4948a {

        /* JADX INFO: renamed from: a */
        public static final C4948a f19760a = new C4948a();

        /* JADX INFO: renamed from: b */
        private static List f19761b;

        /* JADX INFO: renamed from: c */
        private static List f19762c;

        private C4948a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m21655a(Layout layout, Canvas canvas, Path path, Paint paint) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (path != null) {
                if (f19761b == null) {
                    f19761b = new ArrayList();
                }
                if (f19762c == null) {
                    f19762c = new ArrayList();
                }
            }
            layout.draw(canvas, f19761b, f19762c, path, paint, 0);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.text.PreparedLayoutTextView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4949b {
        public /* synthetic */ C4949b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final List m21657b(CharSequence charSequence) {
            if (!(charSequence instanceof Spanned)) {
                return CollectionsKt.m34527m();
            }
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < charSequence.length()) {
                Spanned spanned = (Spanned) charSequence;
                int iNextSpanTransition = spanned.nextSpanTransition(i10, charSequence.length(), ClickableSpan.class);
                Object[] spans = spanned.getSpans(i10, iNextSpanTransition, ClickableSpan.class);
                Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                CollectionsKt.m34544D(arrayList, spans);
                i10 = iNextSpanTransition;
            }
            return arrayList;
        }

        private C4949b() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.text.PreparedLayoutTextView$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4950c {

        /* JADX INFO: renamed from: a */
        private int f19763a;

        /* JADX INFO: renamed from: b */
        private int f19764b;

        /* JADX INFO: renamed from: c */
        private Path f19765c;

        public C4950c(int i10, int i11, Path path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.f19763a = i10;
            this.f19764b = i11;
            this.f19765c = path;
        }

        /* JADX INFO: renamed from: a */
        public final int m21658a() {
            return this.f19764b;
        }

        /* JADX INFO: renamed from: b */
        public final Path m21659b() {
            return this.f19765c;
        }

        /* JADX INFO: renamed from: c */
        public final int m21660c() {
            return this.f19763a;
        }

        /* JADX INFO: renamed from: d */
        public final void m21661d(int i10) {
            this.f19764b = i10;
        }

        /* JADX INFO: renamed from: e */
        public final void m21662e(int i10) {
            this.f19763a = i10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreparedLayoutTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clickableSpans = CollectionsKt.m34527m();
        this.overflow = EnumC6731v.VISIBLE;
        setWillNotDraw(false);
    }

    /* JADX INFO: renamed from: c */
    private final Object m21650c(int x10, int y10, Class clazz) {
        int iM21651d = m21651d(x10, y10);
        if (iM21651d < 0) {
            return null;
        }
        CharSequence text = getText();
        Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
        if (spanned == null) {
            return null;
        }
        Object[] spans = spanned.getSpans(iM21651d, iM21651d, clazz);
        Intrinsics.m34619d(spans);
        if (spans.length == 0) {
            return null;
        }
        if (spans.length > 2) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator itM34660a = AbstractC8021c.m34660a(spans);
        while (itM34660a.hasNext()) {
            Object next = itM34660a.next();
            int spanFlags = spanned.getSpanFlags(next);
            int i10 = spanFlags & 18;
            int spanStart = (i10 == 0 && (spanFlags & 17) == 0) ? spanned.getSpanStart(next) + 1 : spanned.getSpanStart(next);
            int spanEnd = (i10 == 0 && (spanFlags & 34) == 0) ? spanned.getSpanEnd(next) - 1 : spanned.getSpanEnd(next);
            if (iM21651d >= spanStart && iM21651d <= spanEnd) {
                return next;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private final int m21651d(int x10, int y10) {
        Layout layout;
        float width;
        float paragraphRight;
        int paddingLeft = x10 - getPaddingLeft();
        int paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        int iC = y10 - (paddingTop + (preparedLayout != null ? AbstractC9503a.m40371c(preparedLayout.getVerticalOffset()) : 0));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        if (preparedLayout2 != null && (layout = preparedLayout2.getLayout()) != null) {
            int lineForVertical = layout.getLineForVertical(iC);
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                width = layout.getLineLeft(lineForVertical);
                paragraphRight = layout.getLineRight(lineForVertical);
            } else {
                boolean z10 = layout.getParagraphDirection(lineForVertical) == -1;
                width = z10 ? layout.getWidth() - layout.getLineMax(lineForVertical) : layout.getParagraphLeft(lineForVertical);
                paragraphRight = z10 ? layout.getParagraphRight(lineForVertical) : layout.getLineMax(lineForVertical);
            }
            float f10 = paddingLeft;
            if (f10 >= width && f10 <= paragraphRight) {
                try {
                    return layout.getOffsetForHorizontal(lineForVertical, f10);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m21652a() {
        this.selection = null;
        invalidate();
    }

    @Override // com.facebook.react.uimanager.InterfaceC4807F
    /* JADX INFO: renamed from: b */
    public int mo20993b(float touchX, float touchY) {
        C8455i c8455i = (C8455i) m21650c(AbstractC9503a.m40371c(touchX), AbstractC9503a.m40371c(touchY), C8455i.class);
        if (c8455i != null) {
            int iM36615a = c8455i.m36615a();
            PreparedLayout preparedLayout = this.preparedLayout;
            Integer numValueOf = preparedLayout != null ? Integer.valueOf(preparedLayout.getReactTags()[iM36615a]) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.dispatchHoverEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1622a c1622aM6105j = AbstractC1618W.m6105j(this);
        return ((c1622aM6105j instanceof C4961g) && ((C4961g) c1622aM6105j).m8617w(event)) || super.dispatchKeyEvent(event);
    }

    /* JADX INFO: renamed from: e */
    public final void m21653e() {
        C4834a.m21092n(this);
        setOverflow(EnumC6731v.VISIBLE);
        this.clickableSpans = CollectionsKt.m34527m();
        this.selection = null;
        this.selectionColor = null;
        setPreparedLayout(null);
    }

    /* JADX INFO: renamed from: f */
    public final void m21654f(int start, int end) {
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Layout layout = preparedLayout.getLayout();
        if (start < 0 || end > layout.getText().length() || start >= end) {
            throw new IllegalArgumentException("setSelection start and end are not in valid range. start: " + start + ", end: " + end + ", text length: " + layout.getText().length());
        }
        C4950c c4950c = this.selection;
        if (c4950c == null) {
            Path path = new Path();
            layout.getSelectionPath(start, end, path);
            this.selection = new C4950c(start, end, path);
        } else {
            c4950c.m21662e(start);
            c4950c.m21661d(end);
            layout.getSelectionPath(start, end, c4950c.m21659b());
        }
        invalidate();
    }

    public final EnumC6731v getOverflow() {
        return this.overflow;
    }

    public final PreparedLayout getPreparedLayout() {
        return this.preparedLayout;
    }

    public final Integer getSelectionColor() {
        return this.selectionColor;
    }

    public final CharSequence getText() {
        Layout layout;
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null || (layout = preparedLayout.getLayout()) == null) {
            return null;
        }
        return layout.getText();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        AbstractC8450d[] abstractC8450dArr;
        int iM21665c;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.overflow != EnumC6731v.VISIBLE) {
            C4834a.m21080a(this, canvas);
        }
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        canvas.translate(paddingLeft, paddingTop + (preparedLayout != null ? preparedLayout.getVerticalOffset() : 0.0f));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        Layout layout = preparedLayout2 != null ? preparedLayout2.getLayout() : null;
        if (layout != null) {
            if (this.selection != null) {
                Paint paint = f19754i;
                Integer num = this.selectionColor;
                if (num != null) {
                    iM21665c = num.intValue();
                } else {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iM21665c = C4955a.m21665c(context);
                }
                paint.setColor(iM21665c);
            }
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned == null || (abstractC8450dArr = (AbstractC8450d[]) spanned.getSpans(0, spanned.length(), AbstractC8450d.class)) == null) {
                abstractC8450dArr = new AbstractC8450d[0];
            }
            if (spanned != null && abstractC8450dArr.length > 0) {
                AbstractC8450d abstractC8450d = abstractC8450dArr[0];
                spanned.getSpanStart(null);
                spanned.getSpanEnd(null);
                throw null;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                C4948a c4948a = C4948a.f19760a;
                C4950c c4950c = this.selection;
                c4948a.m21655a(layout, canvas, c4950c != null ? c4950c.m21659b() : null, f19754i);
            } else {
                C4950c c4950c2 = this.selection;
                layout.draw(canvas, c4950c2 != null ? c4950c2.m21659b() : null, f19754i, 0);
            }
            if (spanned == null || abstractC8450dArr.length <= 0) {
                return;
            }
            AbstractC8450d abstractC8450d2 = abstractC8450dArr[0];
            spanned.getSpanStart(null);
            spanned.getSpanEnd(null);
            throw null;
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        if (!this.clickableSpans.isEmpty() && !gainFocus) {
            m21652a();
        }
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        C1622a c1622aM6105j = AbstractC1618W.m6105j(this);
        if (c1622aM6105j == null || !(c1622aM6105j instanceof C4961g)) {
            return;
        }
        ((C4961g) c1622aM6105j).m8605I(gainFocus, direction, previouslyFocusedRect);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled() || this.clickableSpans.isEmpty()) {
            return super.onTouchEvent(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 3) {
            m21652a();
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) m21650c((int) event.getX(), (int) event.getY(), ClickableSpan.class);
        if (clickableSpan == null) {
            m21652a();
            return super.onTouchEvent(event);
        }
        if (actionMasked == 1) {
            m21652a();
            if (!(clickableSpan instanceof C8456j)) {
                clickableSpan.onClick(this);
            }
        }
        return true;
    }

    public final void setOverflow(EnumC6731v value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.overflow != value) {
            this.overflow = value;
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    public final void setPreparedLayout(PreparedLayout preparedLayout) {
        List listM;
        Layout layout;
        CharSequence text;
        Layout layout2;
        if (Intrinsics.m34617b(this.preparedLayout, preparedLayout)) {
            return;
        }
        C4950c c4950c = this.selection;
        if (c4950c != null) {
            if (preparedLayout == null) {
                m21652a();
            } else {
                PreparedLayout preparedLayout2 = this.preparedLayout;
                if (Intrinsics.m34617b(String.valueOf((preparedLayout2 == null || (layout2 = preparedLayout2.getLayout()) == null) ? null : layout2.getText()), preparedLayout.getLayout().getText().toString())) {
                    preparedLayout.getLayout().getSelectionPath(c4950c.m21660c(), c4950c.m21658a(), c4950c.m21659b());
                } else {
                    m21652a();
                }
            }
        }
        if (preparedLayout == null || (layout = preparedLayout.getLayout()) == null || (text = layout.getText()) == null || (listM = f19753f.m21657b(text)) == null) {
            listM = CollectionsKt.m34527m();
        }
        this.clickableSpans = listM;
        this.preparedLayout = preparedLayout;
        invalidate();
    }

    public final void setSelectionColor(Integer num) {
        this.selectionColor = num;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }
}
