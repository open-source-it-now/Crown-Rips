package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AbstractC3395L;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import p156N.AbstractC1618W;
import p376f.AbstractC6390a;
import p376f.AbstractC6395f;
import p376f.AbstractC6399j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class AlertController {

    /* JADX INFO: renamed from: A */
    NestedScrollView f11685A;

    /* JADX INFO: renamed from: C */
    private Drawable f11687C;

    /* JADX INFO: renamed from: D */
    private ImageView f11688D;

    /* JADX INFO: renamed from: E */
    private TextView f11689E;

    /* JADX INFO: renamed from: F */
    private TextView f11690F;

    /* JADX INFO: renamed from: G */
    private View f11691G;

    /* JADX INFO: renamed from: H */
    ListAdapter f11692H;

    /* JADX INFO: renamed from: J */
    private int f11694J;

    /* JADX INFO: renamed from: K */
    private int f11695K;

    /* JADX INFO: renamed from: L */
    int f11696L;

    /* JADX INFO: renamed from: M */
    int f11697M;

    /* JADX INFO: renamed from: N */
    int f11698N;

    /* JADX INFO: renamed from: O */
    int f11699O;

    /* JADX INFO: renamed from: P */
    private boolean f11700P;

    /* JADX INFO: renamed from: R */
    Handler f11702R;

    /* JADX INFO: renamed from: a */
    private final Context f11704a;

    /* JADX INFO: renamed from: b */
    final AbstractDialogC3338p f11705b;

    /* JADX INFO: renamed from: c */
    private final Window f11706c;

    /* JADX INFO: renamed from: d */
    private final int f11707d;

    /* JADX INFO: renamed from: e */
    private CharSequence f11708e;

    /* JADX INFO: renamed from: f */
    private CharSequence f11709f;

    /* JADX INFO: renamed from: g */
    ListView f11710g;

    /* JADX INFO: renamed from: h */
    private View f11711h;

    /* JADX INFO: renamed from: i */
    private int f11712i;

    /* JADX INFO: renamed from: j */
    private int f11713j;

    /* JADX INFO: renamed from: k */
    private int f11714k;

    /* JADX INFO: renamed from: l */
    private int f11715l;

    /* JADX INFO: renamed from: m */
    private int f11716m;

    /* JADX INFO: renamed from: o */
    Button f11718o;

    /* JADX INFO: renamed from: p */
    private CharSequence f11719p;

    /* JADX INFO: renamed from: q */
    Message f11720q;

    /* JADX INFO: renamed from: r */
    private Drawable f11721r;

    /* JADX INFO: renamed from: s */
    Button f11722s;

    /* JADX INFO: renamed from: t */
    private CharSequence f11723t;

    /* JADX INFO: renamed from: u */
    Message f11724u;

    /* JADX INFO: renamed from: v */
    private Drawable f11725v;

    /* JADX INFO: renamed from: w */
    Button f11726w;

    /* JADX INFO: renamed from: x */
    private CharSequence f11727x;

    /* JADX INFO: renamed from: y */
    Message f11728y;

    /* JADX INFO: renamed from: z */
    private Drawable f11729z;

    /* JADX INFO: renamed from: n */
    private boolean f11717n = false;

    /* JADX INFO: renamed from: B */
    private int f11686B = 0;

    /* JADX INFO: renamed from: I */
    int f11693I = -1;

    /* JADX INFO: renamed from: Q */
    private int f11701Q = 0;

    /* JADX INFO: renamed from: S */
    private final View.OnClickListener f11703S = new ViewOnClickListenerC3319a();

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a */
        private final int f11730a;

        /* JADX INFO: renamed from: b */
        private final int f11731b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6399j.f24543c2);
            this.f11731b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6399j.f24548d2, -1);
            this.f11730a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6399j.f24553e2, -1);
        }

        /* JADX INFO: renamed from: a */
        public void m12769a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f11730a, getPaddingRight(), z11 ? getPaddingBottom() : this.f11731b);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewOnClickListenerC3319a implements View.OnClickListener {
        ViewOnClickListenerC3319a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f11718o && (message3 = alertController.f11720q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f11722s || (message2 = alertController.f11724u) == null) {
                messageObtain = (view != alertController.f11726w || (message = alertController.f11728y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f11702R.obtainMessage(1, alertController2.f11705b).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3320b {

        /* JADX INFO: renamed from: A */
        public int f11733A;

        /* JADX INFO: renamed from: B */
        public int f11734B;

        /* JADX INFO: renamed from: C */
        public int f11735C;

        /* JADX INFO: renamed from: D */
        public int f11736D;

        /* JADX INFO: renamed from: F */
        public boolean[] f11738F;

        /* JADX INFO: renamed from: G */
        public boolean f11739G;

        /* JADX INFO: renamed from: H */
        public boolean f11740H;

        /* JADX INFO: renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f11742J;

        /* JADX INFO: renamed from: K */
        public Cursor f11743K;

        /* JADX INFO: renamed from: L */
        public String f11744L;

        /* JADX INFO: renamed from: M */
        public String f11745M;

        /* JADX INFO: renamed from: N */
        public AdapterView.OnItemSelectedListener f11746N;

        /* JADX INFO: renamed from: a */
        public final Context f11748a;

        /* JADX INFO: renamed from: b */
        public final LayoutInflater f11749b;

        /* JADX INFO: renamed from: d */
        public Drawable f11751d;

        /* JADX INFO: renamed from: f */
        public CharSequence f11753f;

        /* JADX INFO: renamed from: g */
        public View f11754g;

        /* JADX INFO: renamed from: h */
        public CharSequence f11755h;

        /* JADX INFO: renamed from: i */
        public CharSequence f11756i;

        /* JADX INFO: renamed from: j */
        public Drawable f11757j;

        /* JADX INFO: renamed from: k */
        public DialogInterface.OnClickListener f11758k;

        /* JADX INFO: renamed from: l */
        public CharSequence f11759l;

        /* JADX INFO: renamed from: m */
        public Drawable f11760m;

        /* JADX INFO: renamed from: n */
        public DialogInterface.OnClickListener f11761n;

        /* JADX INFO: renamed from: o */
        public CharSequence f11762o;

        /* JADX INFO: renamed from: p */
        public Drawable f11763p;

        /* JADX INFO: renamed from: q */
        public DialogInterface.OnClickListener f11764q;

        /* JADX INFO: renamed from: s */
        public DialogInterface.OnCancelListener f11766s;

        /* JADX INFO: renamed from: t */
        public DialogInterface.OnDismissListener f11767t;

        /* JADX INFO: renamed from: u */
        public DialogInterface.OnKeyListener f11768u;

        /* JADX INFO: renamed from: v */
        public CharSequence[] f11769v;

        /* JADX INFO: renamed from: w */
        public ListAdapter f11770w;

        /* JADX INFO: renamed from: x */
        public DialogInterface.OnClickListener f11771x;

        /* JADX INFO: renamed from: y */
        public int f11772y;

        /* JADX INFO: renamed from: z */
        public View f11773z;

        /* JADX INFO: renamed from: c */
        public int f11750c = 0;

        /* JADX INFO: renamed from: e */
        public int f11752e = 0;

        /* JADX INFO: renamed from: E */
        public boolean f11737E = false;

        /* JADX INFO: renamed from: I */
        public int f11741I = -1;

        /* JADX INFO: renamed from: O */
        public boolean f11747O = true;

        /* JADX INFO: renamed from: r */
        public boolean f11765r = true;

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends ArrayAdapter {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RecycleListView f11774a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f11774a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = C3320b.this.f11738F;
                if (zArr != null && zArr[i10]) {
                    this.f11774a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b extends CursorAdapter {

            /* JADX INFO: renamed from: a */
            private final int f11776a;

            /* JADX INFO: renamed from: b */
            private final int f11777b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ RecycleListView f11778c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ AlertController f11779d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f11778c = recycleListView;
                this.f11779d = alertController;
                Cursor cursor2 = getCursor();
                this.f11776a = cursor2.getColumnIndexOrThrow(C3320b.this.f11744L);
                this.f11777b = cursor2.getColumnIndexOrThrow(C3320b.this.f11745M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f11776a));
                this.f11778c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f11777b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C3320b.this.f11749b.inflate(this.f11779d.f11697M, viewGroup, false);
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AlertController f11781a;

            c(AlertController alertController) {
                this.f11781a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                C3320b.this.f11771x.onClick(this.f11781a.f11705b, i10);
                if (C3320b.this.f11740H) {
                    return;
                }
                this.f11781a.f11705b.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RecycleListView f11783a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AlertController f11784b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f11783a = recycleListView;
                this.f11784b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                boolean[] zArr = C3320b.this.f11738F;
                if (zArr != null) {
                    zArr[i10] = this.f11783a.isItemChecked(i10);
                }
                C3320b.this.f11742J.onClick(this.f11784b.f11705b, i10, this.f11783a.isItemChecked(i10));
            }
        }

        public C3320b(Context context) {
            this.f11748a = context;
            this.f11749b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX INFO: renamed from: b */
        private void m12770b(AlertController alertController) {
            C3320b c3320b;
            AlertController alertController2;
            ListAdapter c3322d;
            RecycleListView recycleListView = (RecycleListView) this.f11749b.inflate(alertController.f11696L, (ViewGroup) null);
            if (!this.f11739G) {
                c3320b = this;
                alertController2 = alertController;
                int i10 = c3320b.f11740H ? alertController2.f11698N : alertController2.f11699O;
                if (c3320b.f11743K != null) {
                    c3322d = new SimpleCursorAdapter(c3320b.f11748a, i10, c3320b.f11743K, new String[]{c3320b.f11744L}, new int[]{R.id.text1});
                } else {
                    c3322d = c3320b.f11770w;
                    if (c3322d == null) {
                        c3322d = new C3322d(c3320b.f11748a, i10, R.id.text1, c3320b.f11769v);
                    }
                }
            } else if (this.f11743K == null) {
                c3320b = this;
                c3322d = c3320b.new a(this.f11748a, alertController.f11697M, R.id.text1, this.f11769v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                c3320b = this;
                alertController2 = alertController;
                c3322d = c3320b.new b(c3320b.f11748a, c3320b.f11743K, false, recycleListView, alertController2);
            }
            alertController2.f11692H = c3322d;
            alertController2.f11693I = c3320b.f11741I;
            if (c3320b.f11771x != null) {
                recycleListView.setOnItemClickListener(c3320b.new c(alertController2));
            } else if (c3320b.f11742J != null) {
                recycleListView.setOnItemClickListener(c3320b.new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = c3320b.f11746N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (c3320b.f11740H) {
                recycleListView.setChoiceMode(1);
            } else if (c3320b.f11739G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f11710g = recycleListView;
        }

        /* JADX INFO: renamed from: a */
        public void m12771a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f11754g;
            if (view != null) {
                alertController.m12761k(view);
            } else {
                CharSequence charSequence = this.f11753f;
                if (charSequence != null) {
                    alertController.m12765p(charSequence);
                }
                Drawable drawable = this.f11751d;
                if (drawable != null) {
                    alertController.m12763m(drawable);
                }
                int i10 = this.f11750c;
                if (i10 != 0) {
                    alertController.m12762l(i10);
                }
                int i11 = this.f11752e;
                if (i11 != 0) {
                    alertController.m12762l(alertController.m12755c(i11));
                }
            }
            CharSequence charSequence2 = this.f11755h;
            if (charSequence2 != null) {
                alertController.m12764n(charSequence2);
            }
            CharSequence charSequence3 = this.f11756i;
            if (charSequence3 == null && this.f11757j == null) {
                alertController2 = alertController;
            } else {
                alertController.m12760j(-1, charSequence3, this.f11758k, null, this.f11757j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f11759l;
            if (charSequence4 != null || this.f11760m != null) {
                alertController2.m12760j(-2, charSequence4, this.f11761n, null, this.f11760m);
            }
            CharSequence charSequence5 = this.f11762o;
            if (charSequence5 != null || this.f11763p != null) {
                alertController2.m12760j(-3, charSequence5, this.f11764q, null, this.f11763p);
            }
            if (this.f11769v != null || this.f11743K != null || this.f11770w != null) {
                m12770b(alertController2);
            }
            View view2 = this.f11773z;
            if (view2 != null) {
                if (this.f11737E) {
                    alertController2.m12768s(view2, this.f11733A, this.f11734B, this.f11735C, this.f11736D);
                    return;
                } else {
                    alertController2.m12767r(view2);
                    return;
                }
            }
            int i12 = this.f11772y;
            if (i12 != 0) {
                alertController2.m12766q(i12);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class HandlerC3321c extends Handler {

        /* JADX INFO: renamed from: a */
        private WeakReference f11786a;

        public HandlerC3321c(DialogInterface dialogInterface) {
            this.f11786a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f11786a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3322d extends ArrayAdapter {
        public C3322d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, AbstractDialogC3338p abstractDialogC3338p, Window window) {
        this.f11704a = context;
        this.f11705b = abstractDialogC3338p;
        this.f11706c = window;
        this.f11702R = new HandlerC3321c(abstractDialogC3338p);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC6399j.f24444F, AbstractC6390a.f24278k, 0);
        this.f11694J = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24449G, 0);
        this.f11695K = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24458I, 0);
        this.f11696L = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24466K, 0);
        this.f11697M = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24470L, 0);
        this.f11698N = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24478N, 0);
        this.f11699O = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24462J, 0);
        this.f11700P = typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24474M, true);
        this.f11707d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6399j.f24454H, 0);
        typedArrayObtainStyledAttributes.recycle();
        abstractDialogC3338p.m12973k(1);
    }

    /* JADX INFO: renamed from: a */
    static boolean m12744a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m12744a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m12745b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: h */
    private ViewGroup m12746h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: i */
    private int m12747i() {
        int i10 = this.f11695K;
        if (i10 == 0) {
            return this.f11694J;
        }
        return this.f11701Q == 1 ? i10 : this.f11694J;
    }

    /* JADX INFO: renamed from: o */
    private void m12748o(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f11706c.findViewById(AbstractC6395f.f24377t);
        View viewFindViewById2 = this.f11706c.findViewById(AbstractC6395f.f24376s);
        AbstractC1618W.m6130v0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m12749t(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f11718o = button;
        button.setOnClickListener(this.f11703S);
        if (TextUtils.isEmpty(this.f11719p) && this.f11721r == null) {
            this.f11718o.setVisibility(8);
            i10 = 0;
        } else {
            this.f11718o.setText(this.f11719p);
            Drawable drawable = this.f11721r;
            if (drawable != null) {
                int i11 = this.f11707d;
                drawable.setBounds(0, 0, i11, i11);
                this.f11718o.setCompoundDrawables(this.f11721r, null, null, null);
            }
            this.f11718o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f11722s = button2;
        button2.setOnClickListener(this.f11703S);
        if (TextUtils.isEmpty(this.f11723t) && this.f11725v == null) {
            this.f11722s.setVisibility(8);
        } else {
            this.f11722s.setText(this.f11723t);
            Drawable drawable2 = this.f11725v;
            if (drawable2 != null) {
                int i12 = this.f11707d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f11722s.setCompoundDrawables(this.f11725v, null, null, null);
            }
            this.f11722s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f11726w = button3;
        button3.setOnClickListener(this.f11703S);
        if (TextUtils.isEmpty(this.f11727x) && this.f11729z == null) {
            this.f11726w.setVisibility(8);
        } else {
            this.f11726w.setText(this.f11727x);
            Drawable drawable3 = this.f11729z;
            if (drawable3 != null) {
                int i13 = this.f11707d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f11726w.setCompoundDrawables(this.f11729z, null, null, null);
            }
            this.f11726w.setVisibility(0);
            i10 |= 4;
        }
        if (m12754y(this.f11704a)) {
            if (i10 == 1) {
                m12745b(this.f11718o);
            } else if (i10 == 2) {
                m12745b(this.f11722s);
            } else if (i10 == 4) {
                m12745b(this.f11726w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: renamed from: u */
    private void m12750u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f11706c.findViewById(AbstractC6395f.f24378u);
        this.f11685A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f11685A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f11690F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f11709f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f11685A.removeView(this.f11690F);
        if (this.f11710g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f11685A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f11685A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f11710g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: v */
    private void m12751v(ViewGroup viewGroup) {
        View viewInflate = this.f11711h;
        if (viewInflate == null) {
            viewInflate = this.f11712i != 0 ? LayoutInflater.from(this.f11704a).inflate(this.f11712i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !m12744a(viewInflate)) {
            this.f11706c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f11706c.findViewById(AbstractC6395f.f24371n);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f11717n) {
            frameLayout.setPadding(this.f11713j, this.f11714k, this.f11715l, this.f11716m);
        }
        if (this.f11710g != null) {
            ((LinearLayout.LayoutParams) ((AbstractC3395L.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m12752w(ViewGroup viewGroup) {
        if (this.f11691G != null) {
            viewGroup.addView(this.f11691G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f11706c.findViewById(AbstractC6395f.f24356D).setVisibility(8);
            return;
        }
        this.f11688D = (ImageView) this.f11706c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f11708e) || !this.f11700P) {
            this.f11706c.findViewById(AbstractC6395f.f24356D).setVisibility(8);
            this.f11688D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f11706c.findViewById(AbstractC6395f.f24367j);
        this.f11689E = textView;
        textView.setText(this.f11708e);
        int i10 = this.f11686B;
        if (i10 != 0) {
            this.f11688D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.f11687C;
        if (drawable != null) {
            this.f11688D.setImageDrawable(drawable);
        } else {
            this.f11689E.setPadding(this.f11688D.getPaddingLeft(), this.f11688D.getPaddingTop(), this.f11688D.getPaddingRight(), this.f11688D.getPaddingBottom());
            this.f11688D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    private void m12753x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f11706c.findViewById(AbstractC6395f.f24375r);
        View viewFindViewById4 = viewFindViewById3.findViewById(AbstractC6395f.f24357E);
        View viewFindViewById5 = viewFindViewById3.findViewById(AbstractC6395f.f24370m);
        View viewFindViewById6 = viewFindViewById3.findViewById(AbstractC6395f.f24368k);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(AbstractC6395f.f24372o);
        m12751v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(AbstractC6395f.f24357E);
        View viewFindViewById8 = viewGroup.findViewById(AbstractC6395f.f24370m);
        View viewFindViewById9 = viewGroup.findViewById(AbstractC6395f.f24368k);
        ViewGroup viewGroupM12746h = m12746h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM12746h2 = m12746h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM12746h3 = m12746h(viewFindViewById9, viewFindViewById6);
        m12750u(viewGroupM12746h2);
        m12749t(viewGroupM12746h3);
        m12752w(viewGroupM12746h);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupM12746h == null || viewGroupM12746h.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupM12746h3 == null || viewGroupM12746h3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupM12746h2 != null && (viewFindViewById2 = viewGroupM12746h2.findViewById(AbstractC6395f.f24383z)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.f11685A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f11709f == null && this.f11710g == null) ? null : viewGroupM12746h.findViewById(AbstractC6395f.f24355C);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM12746h2 != null && (viewFindViewById = viewGroupM12746h2.findViewById(AbstractC6395f.f24353A)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f11710g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m12769a(z11, z12);
        }
        if (!z10) {
            View view = this.f11710g;
            if (view == null) {
                view = this.f11685A;
            }
            if (view != null) {
                m12748o(viewGroupM12746h2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f11710g;
        if (listView2 == null || (listAdapter = this.f11692H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.f11693I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    /* JADX INFO: renamed from: y */
    private static boolean m12754y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC6390a.f24277j, typedValue, true);
        return typedValue.data != 0;
    }

    /* JADX INFO: renamed from: c */
    public int m12755c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f11704a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: d */
    public ListView m12756d() {
        return this.f11710g;
    }

    /* JADX INFO: renamed from: e */
    public void m12757e() {
        this.f11705b.setContentView(m12747i());
        m12753x();
    }

    /* JADX INFO: renamed from: f */
    public boolean m12758f(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11685A;
        return nestedScrollView != null && nestedScrollView.mo14678A(keyEvent);
    }

    /* JADX INFO: renamed from: g */
    public boolean m12759g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11685A;
        return nestedScrollView != null && nestedScrollView.mo14678A(keyEvent);
    }

    /* JADX INFO: renamed from: j */
    public void m12760j(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f11702R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f11727x = charSequence;
            this.f11728y = message;
            this.f11729z = drawable;
        } else if (i10 == -2) {
            this.f11723t = charSequence;
            this.f11724u = message;
            this.f11725v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f11719p = charSequence;
            this.f11720q = message;
            this.f11721r = drawable;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m12761k(View view) {
        this.f11691G = view;
    }

    /* JADX INFO: renamed from: l */
    public void m12762l(int i10) {
        this.f11687C = null;
        this.f11686B = i10;
        ImageView imageView = this.f11688D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f11688D.setImageResource(this.f11686B);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m12763m(Drawable drawable) {
        this.f11687C = drawable;
        this.f11686B = 0;
        ImageView imageView = this.f11688D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f11688D.setImageDrawable(drawable);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m12764n(CharSequence charSequence) {
        this.f11709f = charSequence;
        TextView textView = this.f11690F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m12765p(CharSequence charSequence) {
        this.f11708e = charSequence;
        TextView textView = this.f11689E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m12766q(int i10) {
        this.f11711h = null;
        this.f11712i = i10;
        this.f11717n = false;
    }

    /* JADX INFO: renamed from: r */
    public void m12767r(View view) {
        this.f11711h = view;
        this.f11712i = 0;
        this.f11717n = false;
    }

    /* JADX INFO: renamed from: s */
    public void m12768s(View view, int i10, int i11, int i12, int i13) {
        this.f11711h = view;
        this.f11712i = 0;
        this.f11717n = true;
        this.f11713j = i10;
        this.f11714k = i11;
        this.f11715l = i12;
        this.f11716m = i13;
    }
}
