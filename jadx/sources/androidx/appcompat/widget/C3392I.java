package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.widget.C3573f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p036D.AbstractC0428a;
import p156N.C1633f0;
import p376f.AbstractC6390a;
import p400h.AbstractC6697a;

/* JADX INFO: renamed from: androidx.appcompat.widget.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3392I extends ListView {

    /* JADX INFO: renamed from: a */
    private final Rect f12395a;

    /* JADX INFO: renamed from: b */
    private int f12396b;

    /* JADX INFO: renamed from: c */
    private int f12397c;

    /* JADX INFO: renamed from: d */
    private int f12398d;

    /* JADX INFO: renamed from: e */
    private int f12399e;

    /* JADX INFO: renamed from: f */
    private int f12400f;

    /* JADX INFO: renamed from: i */
    private d f12401i;

    /* JADX INFO: renamed from: n */
    private boolean f12402n;

    /* JADX INFO: renamed from: o */
    private boolean f12403o;

    /* JADX INFO: renamed from: p */
    private boolean f12404p;

    /* JADX INFO: renamed from: q */
    private C1633f0 f12405q;

    /* JADX INFO: renamed from: r */
    private C3573f f12406r;

    /* JADX INFO: renamed from: s */
    f f12407s;

    /* JADX INFO: renamed from: androidx.appcompat.widget.I$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m13454a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.I$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {

        /* JADX INFO: renamed from: a */
        private static Method f12408a;

        /* JADX INFO: renamed from: b */
        private static Method f12409b;

        /* JADX INFO: renamed from: c */
        private static Method f12410c;

        /* JADX INFO: renamed from: d */
        private static boolean f12411d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f12408a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f12409b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f12410c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f12411d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        static boolean m13455a() {
            return f12411d;
        }

        /* JADX INFO: renamed from: b */
        static void m13456b(C3392I c3392i, int i10, View view) {
            try {
                f12408a.invoke(c3392i, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                f12409b.invoke(c3392i, Integer.valueOf(i10));
                f12410c.invoke(c3392i, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.I$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {
        /* JADX INFO: renamed from: a */
        static boolean m13457a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        /* JADX INFO: renamed from: b */
        static void m13458b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.I$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends AbstractC6697a {

        /* JADX INFO: renamed from: b */
        private boolean f12412b;

        d(Drawable drawable) {
            super(drawable);
            this.f12412b = true;
        }

        /* JADX INFO: renamed from: b */
        void m13459b(boolean z10) {
            this.f12412b = z10;
        }

        @Override // p400h.AbstractC6697a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f12412b) {
                super.draw(canvas);
            }
        }

        @Override // p400h.AbstractC6697a, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.f12412b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // p400h.AbstractC6697a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f12412b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // p400h.AbstractC6697a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f12412b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p400h.AbstractC6697a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z10, boolean z11) {
            if (this.f12412b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.I$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e {

        /* JADX INFO: renamed from: a */
        private static final Field f12413a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f12413a = declaredField;
        }

        /* JADX INFO: renamed from: a */
        static boolean m13460a(AbsListView absListView) {
            Field field = f12413a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        static void m13461b(AbsListView absListView, boolean z10) {
            Field field = f12413a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.I$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class f implements Runnable {
        f() {
        }

        /* JADX INFO: renamed from: a */
        public void m13462a() {
            C3392I c3392i = C3392I.this;
            c3392i.f12407s = null;
            c3392i.removeCallbacks(this);
        }

        /* JADX INFO: renamed from: b */
        public void m13463b() {
            C3392I.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            C3392I c3392i = C3392I.this;
            c3392i.f12407s = null;
            c3392i.drawableStateChanged();
        }
    }

    C3392I(Context context, boolean z10) {
        super(context, null, AbstractC6390a.f24293z);
        this.f12395a = new Rect();
        this.f12396b = 0;
        this.f12397c = 0;
        this.f12398d = 0;
        this.f12399e = 0;
        this.f12403o = z10;
        setCacheColorHint(0);
    }

    /* JADX INFO: renamed from: a */
    private void m13440a() {
        this.f12404p = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f12400f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C1633f0 c1633f0 = this.f12405q;
        if (c1633f0 != null) {
            c1633f0.m6282c();
            this.f12405q = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m13441b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    /* JADX INFO: renamed from: c */
    private void m13442c(Canvas canvas) {
        Drawable selector;
        if (this.f12395a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f12395a);
        selector.draw(canvas);
    }

    /* JADX INFO: renamed from: f */
    private void m13443f(int i10, View view) {
        Rect rect = this.f12395a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f12396b;
        rect.top -= this.f12397c;
        rect.right += this.f12398d;
        rect.bottom += this.f12399e;
        boolean zM13448k = m13448k();
        if (view.isEnabled() != zM13448k) {
            m13449l(!zM13448k);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m13444g(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = (selector == null || i10 == -1) ? false : true;
        if (z10) {
            selector.setVisible(false, false);
        }
        m13443f(i10, view);
        if (z10) {
            Rect rect = this.f12395a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            AbstractC0428a.m1621k(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m13445h(int i10, View view, float f10, float f11) {
        m13444g(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        AbstractC0428a.m1621k(selector, f10, f11);
    }

    /* JADX INFO: renamed from: i */
    private void m13446i(View view, int i10, float f10, float f11) {
        View childAt;
        this.f12404p = true;
        a.m13454a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f12400f;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f12400f = i10;
        a.m13454a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m13445h(i10, view, f10, f11);
        m13447j(false);
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: j */
    private void m13447j(boolean z10) {
        d dVar = this.f12401i;
        if (dVar != null) {
            dVar.m13459b(z10);
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m13448k() {
        return Build.VERSION.SDK_INT >= 33 ? c.m13457a(this) : e.m13460a(this);
    }

    /* JADX INFO: renamed from: l */
    private void m13449l(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.m13458b(this, z10);
        } else {
            e.m13461b(this, z10);
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m13450m() {
        return this.f12404p;
    }

    /* JADX INFO: renamed from: n */
    private void m13451n() {
        Drawable selector = getSelector();
        if (selector != null && m13450m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    /* JADX INFO: renamed from: d */
    public int mo13452d(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        View view = null;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i10, i18 > 0 ? View.MeasureSpec.makeMeasureSpec(i18, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i13) {
                return (i14 < 0 || i15 <= i14 || i17 <= 0 || measuredHeight == i13) ? i13 : i17;
            }
            if (i14 >= 0 && i15 >= i14) {
                i17 = measuredHeight;
            }
            i15++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m13442c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f12407s != null) {
            return;
        }
        super.drawableStateChanged();
        m13447j(true);
        m13451n();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: e */
    public boolean mo13453e(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        C3573f c3573f;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    z11 = false;
                } else {
                    z11 = false;
                    z10 = false;
                }
                if (z10 || z11) {
                    m13440a();
                }
                if (z10) {
                    c3573f = this.f12406r;
                    if (c3573f != null) {
                        c3573f.m14713m(false);
                    }
                    return z10;
                }
                if (this.f12406r == null) {
                    this.f12406r = new C3573f(this);
                }
                this.f12406r.m14713m(true);
                this.f12406r.onTouch(this, motionEvent);
                return z10;
            }
            z10 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z11 = false;
            z10 = false;
        } else {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                m13446i(childAt, iPointToPosition, x10, y10);
                if (actionMasked == 1) {
                    m13441b(childAt, iPointToPosition);
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            m13440a();
        } else {
            m13440a();
        }
        if (z10) {
            c3573f = this.f12406r;
            if (c3573f != null) {
                c3573f.m14713m(false);
            }
            return z10;
        }
        if (this.f12406r == null) {
            this.f12406r = new C3573f(this);
        }
        this.f12406r.m14713m(true);
        this.f12406r.onTouch(this, motionEvent);
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f12403o || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f12403o || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f12403o || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f12403o && this.f12402n) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f12407s = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f12407s == null) {
            f fVar = new f();
            this.f12407s = fVar;
            fVar.m13463b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i10 < 30 || !b.m13455a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.m13456b(this, iPointToPosition, childAt);
                }
            }
            m13451n();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f12400f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f12407s;
        if (fVar != null) {
            fVar.m13462a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z10) {
        this.f12402n = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f12401i = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f12396b = rect.left;
        this.f12397c = rect.top;
        this.f12398d = rect.right;
        this.f12399e = rect.bottom;
    }
}
