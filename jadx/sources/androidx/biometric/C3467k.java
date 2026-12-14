package androidx.biometric;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC3324b;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.InterfaceC3759t;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.biometric.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3467k extends DialogInterfaceOnCancelListenerC3696e {

    /* JADX INFO: renamed from: a */
    final Handler f12903a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    final Runnable f12904b = new a();

    /* JADX INFO: renamed from: c */
    C3462f f12905c;

    /* JADX INFO: renamed from: d */
    private int f12906d;

    /* JADX INFO: renamed from: e */
    private int f12907e;

    /* JADX INFO: renamed from: f */
    private ImageView f12908f;

    /* JADX INFO: renamed from: i */
    TextView f12909i;

    /* JADX INFO: renamed from: androidx.biometric.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3467k.this.m14037n();
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C3467k.this.f12905c.m13975a0(true);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements InterfaceC3759t {
        c() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(Integer num) {
            C3467k c3467k = C3467k.this;
            c3467k.f12903a.removeCallbacks(c3467k.f12904b);
            C3467k.this.m14038p(num.intValue());
            C3467k.this.m14039q(num.intValue());
            C3467k c3467k2 = C3467k.this;
            c3467k2.f12903a.postDelayed(c3467k2.f12904b, 2000L);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements InterfaceC3759t {
        d() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(CharSequence charSequence) {
            C3467k c3467k = C3467k.this;
            c3467k.f12903a.removeCallbacks(c3467k.f12904b);
            C3467k.this.m14040r(charSequence);
            C3467k c3467k2 = C3467k.this;
            c3467k2.f12903a.postDelayed(c3467k2.f12904b, 2000L);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e {
        /* JADX INFO: renamed from: a */
        static void m14043a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.k$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class f {
        /* JADX INFO: renamed from: a */
        static int m14044a() {
            return AbstractC3470n.f12916a;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m14032j() {
        AbstractActivityC3701j activity = getActivity();
        if (activity == null) {
            return;
        }
        C3462f c3462f = (C3462f) new C3725G(activity).m16189a(C3462f.class);
        this.f12905c = c3462f;
        c3462f.m13992s().m16218h(this, new c());
        this.f12905c.m13990q().m16218h(this, new d());
    }

    /* JADX INFO: renamed from: k */
    private Drawable m14033k(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i10 == 0 && i11 == 1) {
            i12 = AbstractC3471o.f12918b;
        } else if (i10 == 1 && i11 == 2) {
            i12 = AbstractC3471o.f12917a;
        } else if (i10 == 2 && i11 == 1) {
            i12 = AbstractC3471o.f12918b;
        } else {
            if (i10 != 1 || i11 != 3) {
                return null;
            }
            i12 = AbstractC3471o.f12918b;
        }
        return AbstractC9471b.m40257f(context, i12);
    }

    /* JADX INFO: renamed from: l */
    private int m14034l(int i10) {
        Context context = getContext();
        AbstractActivityC3701j activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    /* JADX INFO: renamed from: m */
    static C3467k m14035m() {
        return new C3467k();
    }

    /* JADX INFO: renamed from: o */
    private boolean m14036o(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    /* JADX INFO: renamed from: n */
    void m14037n() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
        } else {
            this.f12905c.m13973Y(1);
            this.f12905c.m13971W(context.getString(AbstractC3474r.f12926c));
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f12905c.m13969U(true);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m14032j();
        this.f12906d = m14034l(f.m14044a());
        this.f12907e = m14034l(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e
    public Dialog onCreateDialog(Bundle bundle) {
        DialogInterfaceC3324b.a aVar = new DialogInterfaceC3324b.a(requireContext());
        aVar.m12801m(this.f12905c.m13997x());
        View viewInflate = LayoutInflater.from(aVar.m12790b()).inflate(AbstractC3473q.f12923a, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(AbstractC3472p.f12922d);
        if (textView != null) {
            CharSequence charSequenceM13996w = this.f12905c.m13996w();
            if (TextUtils.isEmpty(charSequenceM13996w)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceM13996w);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(AbstractC3472p.f12919a);
        if (textView2 != null) {
            CharSequence charSequenceM13989p = this.f12905c.m13989p();
            if (TextUtils.isEmpty(charSequenceM13989p)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceM13989p);
            }
        }
        this.f12908f = (ImageView) viewInflate.findViewById(AbstractC3472p.f12921c);
        this.f12909i = (TextView) viewInflate.findViewById(AbstractC3472p.f12920b);
        aVar.m12796h(AbstractC3458b.m13875c(this.f12905c.m13979f()) ? getString(AbstractC3474r.f12924a) : this.f12905c.m13995v(), new b());
        aVar.m12802n(viewInflate);
        DialogInterfaceC3324b dialogInterfaceC3324bM12789a = aVar.m12789a();
        dialogInterfaceC3324bM12789a.setCanceledOnTouchOutside(false);
        return dialogInterfaceC3324bM12789a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f12903a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f12905c.m13972X(0);
        this.f12905c.m13973Y(1);
        this.f12905c.m13971W(getString(AbstractC3474r.f12926c));
    }

    /* JADX INFO: renamed from: p */
    void m14038p(int i10) {
        int iM13991r;
        Drawable drawableM14033k;
        if (this.f12908f == null || (drawableM14033k = m14033k((iM13991r = this.f12905c.m13991r()), i10)) == null) {
            return;
        }
        this.f12908f.setImageDrawable(drawableM14033k);
        if (m14036o(iM13991r, i10)) {
            e.m14043a(drawableM14033k);
        }
        this.f12905c.m13972X(i10);
    }

    /* JADX INFO: renamed from: q */
    void m14039q(int i10) {
        TextView textView = this.f12909i;
        if (textView != null) {
            textView.setTextColor(i10 == 2 ? this.f12906d : this.f12907e);
        }
    }

    /* JADX INFO: renamed from: r */
    void m14040r(CharSequence charSequence) {
        TextView textView = this.f12909i;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
