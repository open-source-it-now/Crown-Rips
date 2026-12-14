package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC3267b;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractC3667E;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e;
import com.google.android.material.internal.AbstractC5217c;
import com.google.android.material.internal.AbstractC5228n;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p024C.C0226e;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p156N.InterfaceC1593F;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1788d;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1792h;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p281X4.ViewOnTouchListenerC2821a;
import p355d5.AbstractC6010b;
import p389g.AbstractC6628a;
import p395g5.C6671h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5200k<S> extends DialogInterfaceOnCancelListenerC3696e {

    /* JADX INFO: renamed from: I */
    static final Object f20860I = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: J */
    static final Object f20861J = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: K */
    static final Object f20862K = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: A */
    private TextView f20863A;

    /* JADX INFO: renamed from: B */
    private TextView f20864B;

    /* JADX INFO: renamed from: C */
    private CheckableImageButton f20865C;

    /* JADX INFO: renamed from: D */
    private C6671h f20866D;

    /* JADX INFO: renamed from: E */
    private Button f20867E;

    /* JADX INFO: renamed from: F */
    private boolean f20868F;

    /* JADX INFO: renamed from: G */
    private CharSequence f20869G;

    /* JADX INFO: renamed from: H */
    private CharSequence f20870H;

    /* JADX INFO: renamed from: a */
    private final LinkedHashSet f20871a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    private final LinkedHashSet f20872b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    private final LinkedHashSet f20873c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    private final LinkedHashSet f20874d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    private int f20875e;

    /* JADX INFO: renamed from: f */
    private AbstractC5206q f20876f;

    /* JADX INFO: renamed from: i */
    private C5190a f20877i;

    /* JADX INFO: renamed from: n */
    private C5198i f20878n;

    /* JADX INFO: renamed from: o */
    private int f20879o;

    /* JADX INFO: renamed from: p */
    private CharSequence f20880p;

    /* JADX INFO: renamed from: q */
    private boolean f20881q;

    /* JADX INFO: renamed from: r */
    private int f20882r;

    /* JADX INFO: renamed from: s */
    private int f20883s;

    /* JADX INFO: renamed from: t */
    private CharSequence f20884t;

    /* JADX INFO: renamed from: u */
    private int f20885u;

    /* JADX INFO: renamed from: v */
    private CharSequence f20886v;

    /* JADX INFO: renamed from: w */
    private int f20887w;

    /* JADX INFO: renamed from: x */
    private CharSequence f20888x;

    /* JADX INFO: renamed from: y */
    private int f20889y;

    /* JADX INFO: renamed from: z */
    private CharSequence f20890z;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1593F {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f20891a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f20892b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f20893c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f20894d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f20895e;

        a(int i10, View view, int i11, int i12, int i13) {
            this.f20891a = i10;
            this.f20892b = view;
            this.f20893c = i11;
            this.f20894d = i12;
            this.f20895e = i13;
        }

        @Override // p156N.InterfaceC1593F
        /* JADX INFO: renamed from: a */
        public C1669x0 mo1123a(View view, C1669x0 c1669x0) {
            C0226e c0226eM6400f = c1669x0.m6400f(C1669x0.o.m6462h());
            if (this.f20891a >= 0) {
                this.f20892b.getLayoutParams().height = this.f20891a + c0226eM6400f.f887b;
                View view2 = this.f20892b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f20892b;
            view3.setPadding(this.f20893c + c0226eM6400f.f886a, this.f20894d + c0226eM6400f.f887b, this.f20895e + c0226eM6400f.f888c, view3.getPaddingBottom());
            return c1669x0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC5205p {
        b() {
        }
    }

    /* JADX INFO: renamed from: A */
    private void m23042A(CheckableImageButton checkableImageButton) {
        this.f20865C.setContentDescription(this.f20882r == 1 ? checkableImageButton.getContext().getString(AbstractC1792h.f6081r) : checkableImageButton.getContext().getString(AbstractC1792h.f6083t));
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m23043j(C5200k c5200k, View view) {
        c5200k.m23046m();
        throw null;
    }

    /* JADX INFO: renamed from: k */
    private static Drawable m23044k(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AbstractC6628a.m29023b(context, AbstractC1788d.f5995b));
        stateListDrawable.addState(new int[0], AbstractC6628a.m29023b(context, AbstractC1788d.f5996c));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: l */
    private void m23045l(Window window) {
        if (this.f20868F) {
            return;
        }
        View viewFindViewById = requireView().findViewById(AbstractC1789e.f6025g);
        AbstractC5217c.m23224a(window, true, AbstractC5228n.m23274d(viewFindViewById), null);
        int paddingTop = viewFindViewById.getPaddingTop();
        AbstractC1618W.m6128u0(viewFindViewById, new a(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingLeft(), paddingTop, viewFindViewById.getPaddingRight()));
        this.f20868F = true;
    }

    /* JADX INFO: renamed from: m */
    private InterfaceC5193d m23046m() {
        AbstractC3267b.m12643a(getArguments().getParcelable("DATE_SELECTOR_KEY"));
        return null;
    }

    /* JADX INFO: renamed from: n */
    private static CharSequence m23047n(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    /* JADX INFO: renamed from: o */
    private String m23048o() {
        m23046m();
        requireContext();
        throw null;
    }

    /* JADX INFO: renamed from: q */
    private static int m23049q(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(AbstractC1787c.f5949I);
        int i10 = C5202m.m23063d().f20904d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(AbstractC1787c.f5951K) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(AbstractC1787c.f5954N));
    }

    /* JADX INFO: renamed from: r */
    private int m23050r(Context context) {
        int i10 = this.f20875e;
        if (i10 != 0) {
            return i10;
        }
        m23046m();
        throw null;
    }

    /* JADX INFO: renamed from: s */
    private void m23051s(Context context) {
        this.f20865C.setTag(f20862K);
        this.f20865C.setImageDrawable(m23044k(context));
        this.f20865C.setChecked(this.f20882r != 0);
        AbstractC1618W.m6104i0(this.f20865C, null);
        m23042A(this.f20865C);
        this.f20865C.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5200k.m23043j(this.f20859a, view);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    static boolean m23052t(Context context) {
        return m23055w(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: renamed from: u */
    private boolean m23053u() {
        return getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: v */
    static boolean m23054v(Context context) {
        return m23055w(context, AbstractC1785a.f5900D);
    }

    /* JADX INFO: renamed from: w */
    static boolean m23055w(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC6010b.m25548f(context, AbstractC1785a.f5922n, C5198i.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    /* JADX INFO: renamed from: x */
    private void m23056x() {
        int iM23050r = m23050r(requireContext());
        m23046m();
        C5198i c5198iM23030z = C5198i.m23030z(null, iM23050r, this.f20877i, null);
        this.f20878n = c5198iM23030z;
        AbstractC5206q abstractC5206qM23060j = c5198iM23030z;
        if (this.f20882r == 1) {
            m23046m();
            abstractC5206qM23060j = C5201l.m23060j(null, iM23050r, this.f20877i);
        }
        this.f20876f = abstractC5206qM23060j;
        m23057z();
        m23059y(m23058p());
        AbstractC3667E abstractC3667EM16111p = getChildFragmentManager().m16111p();
        abstractC3667EM16111p.m15818m(AbstractC1789e.f6042x, this.f20876f);
        abstractC3667EM16111p.mo15813h();
        this.f20876f.mo23034h(new b());
    }

    /* JADX INFO: renamed from: z */
    private void m23057z() {
        this.f20863A.setText((this.f20882r == 1 && m23053u()) ? this.f20870H : this.f20869G);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f20873c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f20875e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        AbstractC3267b.m12643a(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f20877i = (C5190a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        AbstractC3267b.m12643a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f20879o = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f20880p = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f20882r = bundle.getInt("INPUT_MODE_KEY");
        this.f20883s = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f20884t = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f20885u = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f20886v = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f20887w = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f20888x = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f20889y = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f20890z = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f20880p;
        if (text == null) {
            text = requireContext().getResources().getText(this.f20879o);
        }
        this.f20869G = text;
        this.f20870H = m23047n(text);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), m23050r(requireContext()));
        Context context = dialog.getContext();
        this.f20881q = m23052t(context);
        this.f20866D = new C6671h(context, null, AbstractC1785a.f5922n, AbstractC1793i.f6101m);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1794j.f6227T1, AbstractC1785a.f5922n, AbstractC1793i.f6101m);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC1794j.f6233U1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f20866D.m29243P(context);
        this.f20866D.m29250a0(ColorStateList.valueOf(color));
        this.f20866D.m29249Z(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f20881q ? AbstractC1791g.f6063r : AbstractC1791g.f6062q, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f20881q) {
            viewInflate.findViewById(AbstractC1789e.f6042x).setLayoutParams(new LinearLayout.LayoutParams(m23049q(context), -2));
        } else {
            viewInflate.findViewById(AbstractC1789e.f6043y).setLayoutParams(new LinearLayout.LayoutParams(m23049q(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(AbstractC1789e.f6004B);
        this.f20864B = textView;
        textView.setAccessibilityLiveRegion(1);
        this.f20865C = (CheckableImageButton) viewInflate.findViewById(AbstractC1789e.f6005C);
        this.f20863A = (TextView) viewInflate.findViewById(AbstractC1789e.f6006D);
        m23051s(context);
        this.f20867E = (Button) viewInflate.findViewById(AbstractC1789e.f6022d);
        m23046m();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f20874d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f20875e);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        C5190a.b bVar = new C5190a.b(this.f20877i);
        C5198i c5198i = this.f20878n;
        C5202m c5202mM23037u = c5198i == null ? null : c5198i.m23037u();
        if (c5202mM23037u != null) {
            bVar.m22996b(c5202mM23037u.f20906f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.m22995a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f20879o);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f20880p);
        bundle.putInt("INPUT_MODE_KEY", this.f20882r);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f20883s);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f20884t);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f20885u);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f20886v);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f20887w);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f20888x);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f20889y);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f20890z);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f20881q) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f20866D);
            m23045l(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC1787c.f5953M);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f20866D, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC2821a(requireDialog(), rect));
        }
        m23056x();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public void onStop() {
        this.f20876f.m23096i();
        super.onStop();
    }

    /* JADX INFO: renamed from: p */
    public String m23058p() {
        m23046m();
        getContext();
        throw null;
    }

    /* JADX INFO: renamed from: y */
    void m23059y(String str) {
        this.f20864B.setContentDescription(m23048o());
        this.f20864B.setText(str);
    }
}
