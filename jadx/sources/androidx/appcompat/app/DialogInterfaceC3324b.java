package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.imageutils.JfifUtil;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: androidx.appcompat.app.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC3324b extends AbstractDialogC3338p implements DialogInterface {

    /* JADX INFO: renamed from: f */
    final AlertController f11788f;

    /* JADX INFO: renamed from: androidx.appcompat.app.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final AlertController.C3320b f11789a;

        /* JADX INFO: renamed from: b */
        private final int f11790b;

        public a(Context context) {
            this(context, DialogInterfaceC3324b.m12787m(context, 0));
        }

        /* JADX INFO: renamed from: a */
        public DialogInterfaceC3324b m12789a() {
            DialogInterfaceC3324b dialogInterfaceC3324b = new DialogInterfaceC3324b(this.f11789a.f11748a, this.f11790b);
            this.f11789a.m12771a(dialogInterfaceC3324b.f11788f);
            dialogInterfaceC3324b.setCancelable(this.f11789a.f11765r);
            if (this.f11789a.f11765r) {
                dialogInterfaceC3324b.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC3324b.setOnCancelListener(this.f11789a.f11766s);
            dialogInterfaceC3324b.setOnDismissListener(this.f11789a.f11767t);
            DialogInterface.OnKeyListener onKeyListener = this.f11789a.f11768u;
            if (onKeyListener != null) {
                dialogInterfaceC3324b.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC3324b;
        }

        /* JADX INFO: renamed from: b */
        public Context m12790b() {
            return this.f11789a.f11748a;
        }

        /* JADX INFO: renamed from: c */
        public a m12791c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C3320b c3320b = this.f11789a;
            c3320b.f11770w = listAdapter;
            c3320b.f11771x = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m12792d(View view) {
            this.f11789a.f11754g = view;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m12793e(Drawable drawable) {
            this.f11789a.f11751d = drawable;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m12794f(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.C3320b c3320b = this.f11789a;
            c3320b.f11769v = charSequenceArr;
            c3320b.f11771x = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m12795g(CharSequence charSequence) {
            this.f11789a.f11755h = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m12796h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C3320b c3320b = this.f11789a;
            c3320b.f11759l = charSequence;
            c3320b.f11761n = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m12797i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C3320b c3320b = this.f11789a;
            c3320b.f11762o = charSequence;
            c3320b.f11764q = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m12798j(DialogInterface.OnKeyListener onKeyListener) {
            this.f11789a.f11768u = onKeyListener;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a m12799k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C3320b c3320b = this.f11789a;
            c3320b.f11756i = charSequence;
            c3320b.f11758k = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a m12800l(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C3320b c3320b = this.f11789a;
            c3320b.f11770w = listAdapter;
            c3320b.f11771x = onClickListener;
            c3320b.f11741I = i10;
            c3320b.f11740H = true;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m12801m(CharSequence charSequence) {
            this.f11789a.f11753f = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public a m12802n(View view) {
            AlertController.C3320b c3320b = this.f11789a;
            c3320b.f11773z = view;
            c3320b.f11772y = 0;
            c3320b.f11737E = false;
            return this;
        }

        public a(Context context, int i10) {
            this.f11789a = new AlertController.C3320b(new ContextThemeWrapper(context, DialogInterfaceC3324b.m12787m(context, i10)));
            this.f11790b = i10;
        }
    }

    protected DialogInterfaceC3324b(Context context, int i10) {
        super(context, m12787m(context, i10));
        this.f11788f = new AlertController(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: m */
    static int m12787m(Context context, int i10) {
        if (((i10 >>> 24) & JfifUtil.MARKER_FIRST_BYTE) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC6390a.f24279l, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: l */
    public ListView m12788l() {
        return this.f11788f.m12756d();
    }

    @Override // androidx.appcompat.app.AbstractDialogC3338p, androidx.activity.DialogC3299k, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f11788f.m12757e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f11788f.m12758f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f11788f.m12759g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.AbstractDialogC3338p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f11788f.m12765p(charSequence);
    }
}
