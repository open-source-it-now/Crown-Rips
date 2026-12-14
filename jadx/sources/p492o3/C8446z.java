package p492o3;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.AbstractC3314c;
import androidx.activity.result.C3312a;
import androidx.activity.result.InterfaceC3313b;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.Fragment;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p050E1.AbstractC0506c;
import p050E1.AbstractC0507d;
import p362e.C6089c;

/* JADX INFO: renamed from: o3.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 I2\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0003J)\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010\u0017J\u000f\u0010.\u001a\u00020\bH\u0014¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\bH\u0014¢\u0006\u0004\b/\u0010\u0003R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u0010<\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u00188\u0006@BX\u0086.¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001aR0\u0010B\u001a\b\u0012\u0004\u0012\u00020(0=2\f\u00108\u001a\b\u0012\u0004\u0012\u00020(0=8\u0006@BX\u0086.¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020%8UX\u0094\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006J"}, m34231d2 = {"Lo3/z;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroidx/fragment/app/j;", "activity", "Lkotlin/Function1;", "Landroidx/activity/result/a;", "", "p", "(Landroidx/fragment/app/j;)Lkotlin/jvm/functions/Function1;", "Lo3/v$f;", "outcome", "u", "(Lo3/v$f;)V", "x", "q", "Landroid/app/Activity;", "r", "(Landroid/app/Activity;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lo3/v;", "l", "()Lo3/v;", "onDestroy", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onPause", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "outState", "onSaveInstanceState", "w", "v", "", "a", "Ljava/lang/String;", "callingPackage", "Lo3/v$e;", "b", "Lo3/v$e;", "request", "<set-?>", "c", "Lo3/v;", "o", "loginClient", "Landroidx/activity/result/c;", "d", "Landroidx/activity/result/c;", "m", "()Landroidx/activity/result/c;", "launcher", "e", "Landroid/view/View;", "progressBar", "n", "()I", "layoutResId", "f", "facebook-common_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public class C8446z extends Fragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String callingPackage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private C8442v.e request;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private C8442v loginClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private AbstractC3314c launcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private View progressBar;

    /* JADX INFO: renamed from: o3.z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractActivityC3701j f32129b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractActivityC3701j abstractActivityC3701j) {
            super(1);
            this.f32129b = abstractActivityC3701j;
        }

        /* JADX INFO: renamed from: a */
        public final void m36604a(C3312a result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.m12729b() == -1) {
                C8446z.this.m36601o().m36529v(C8442v.f32065s.m36539b(), result.m12729b(), result.m12728a());
            } else {
                this.f32129b.finish();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m36604a((C3312a) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: o3.z$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements C8442v.a {
        c() {
        }

        @Override // p492o3.C8442v.a
        /* JADX INFO: renamed from: a */
        public void mo36534a() {
            C8446z.this.m36597x();
        }

        @Override // p492o3.C8442v.a
        /* JADX INFO: renamed from: b */
        public void mo36535b() {
            C8446z.this.m36592q();
        }
    }

    /* JADX INFO: renamed from: p */
    private final Function1 m36591p(AbstractActivityC3701j activity) {
        return new b(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m36592q() {
        View view = this.progressBar;
        if (view == null) {
            Intrinsics.m34635t("progressBar");
            view = null;
        }
        view.setVisibility(8);
        m36602v();
    }

    /* JADX INFO: renamed from: r */
    private final void m36593r(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return;
        }
        this.callingPackage = callingActivity.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m36594s(C8446z this$0, C8442v.f outcome) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this$0.m36596u(outcome);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m36595t(Function1 tmp0, C3312a c3312a) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(c3312a);
    }

    /* JADX INFO: renamed from: u */
    private final void m36596u(C8442v.f outcome) {
        this.request = null;
        int i10 = outcome.f32103a == C8442v.f.a.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", outcome);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        AbstractActivityC3701j activity = getActivity();
        if (!isAdded() || activity == null) {
            return;
        }
        activity.setResult(i10, intent);
        activity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m36597x() {
        View view = this.progressBar;
        if (view == null) {
            Intrinsics.m34635t("progressBar");
            view = null;
        }
        view.setVisibility(0);
        m36603w();
    }

    /* JADX INFO: renamed from: l */
    protected C8442v m36598l() {
        return new C8442v(this);
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC3314c m36599m() {
        AbstractC3314c abstractC3314c = this.launcher;
        if (abstractC3314c != null) {
            return abstractC3314c;
        }
        Intrinsics.m34635t("launcher");
        return null;
    }

    /* JADX INFO: renamed from: n */
    protected int m36600n() {
        return AbstractC0507d.f1653c;
    }

    /* JADX INFO: renamed from: o */
    public final C8442v m36601o() {
        C8442v c8442v = this.loginClient;
        if (c8442v != null) {
            return c8442v;
        }
        Intrinsics.m34635t("loginClient");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        m36601o().m36529v(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundleExtra;
        super.onCreate(savedInstanceState);
        C8442v c8442vM36598l = savedInstanceState != null ? (C8442v) savedInstanceState.getParcelable("loginClient") : null;
        if (c8442vM36598l != null) {
            c8442vM36598l.m36531x(this);
        } else {
            c8442vM36598l = m36598l();
        }
        this.loginClient = c8442vM36598l;
        m36601o().m36532y(new C8442v.d() { // from class: o3.x
            @Override // p492o3.C8442v.d
            /* JADX INFO: renamed from: a */
            public final void mo36540a(C8442v.f fVar) {
                C8446z.m36594s(this.f32120a, fVar);
            }
        });
        AbstractActivityC3701j activity = getActivity();
        if (activity == null) {
            return;
        }
        m36593r(activity);
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.request = (C8442v.e) bundleExtra.getParcelable("request");
        }
        C6089c c6089c = new C6089c();
        final Function1 function1M36591p = m36591p(activity);
        AbstractC3314c abstractC3314cRegisterForActivityResult = registerForActivityResult(c6089c, new InterfaceC3313b() { // from class: o3.y
            @Override // androidx.activity.result.InterfaceC3313b
            /* JADX INFO: renamed from: a */
            public final void mo11081a(Object obj) {
                C8446z.m36595t(function1M36591p, (C3312a) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC3314cRegisterForActivityResult, "registerForActivityResul…andlerCallback(activity))");
        this.launcher = abstractC3314cRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(m36600n(), container, false);
        View viewFindViewById = viewInflate.findViewById(AbstractC0506c.f1648d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById<View>(…in_fragment_progress_bar)");
        this.progressBar = viewFindViewById;
        m36601o().m36530w(new c());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        m36601o().m36516d();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(AbstractC0506c.f1648d) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.callingPackage != null) {
            m36601o().m36533z(this.request);
            return;
        }
        Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
        AbstractActivityC3701j activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable("loginClient", m36601o());
    }

    /* JADX INFO: renamed from: v */
    protected void m36602v() {
    }

    /* JADX INFO: renamed from: w */
    protected void m36603w() {
    }
}
