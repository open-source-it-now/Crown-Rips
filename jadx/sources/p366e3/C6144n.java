package p366e3;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e;
import com.facebook.C4322M;
import com.facebook.C5106z;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000  2\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0003R$\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, m34231d2 = {"Le3/n;", "Landroidx/fragment/app/e;", "<init>", "()V", "Landroid/os/Bundle;", "values", "Lcom/facebook/z;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "o", "(Landroid/os/Bundle;Lcom/facebook/z;)V", "p", "(Landroid/os/Bundle;)V", "savedInstanceState", "onCreate", "l", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onResume", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "a", "Landroid/app/Dialog;", "getInnerDialog", "()Landroid/app/Dialog;", "q", "(Landroid/app/Dialog;)V", "innerDialog", "b", "facebook-common_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class C6144n extends DialogInterfaceOnCancelListenerC3696e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Dialog innerDialog;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m26289m(C6144n this$0, Bundle bundle, C5106z c5106z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m26291o(bundle, c5106z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m26290n(C6144n this$0, Bundle bundle, C5106z c5106z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m26292p(bundle);
    }

    /* JADX INFO: renamed from: o */
    private final void m26291o(Bundle values, C5106z error) {
        AbstractActivityC3701j activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "fragmentActivity.intent");
        activity.setResult(error == null ? -1 : 0, C6117M.m25995p(intent, values, error));
        activity.finish();
    }

    /* JADX INFO: renamed from: p */
    private final void m26292p(Bundle values) {
        AbstractActivityC3701j activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        if (values == null) {
            values = new Bundle();
        }
        intent.putExtras(values);
        activity.setResult(-1, intent);
        activity.finish();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: l */
    public final void m26293l() {
        AbstractActivityC3701j activity;
        DialogC6129Z dialogC6129ZM26306a;
        if (this.innerDialog == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "intent");
            Bundle bundleM25970A = C6117M.m25970A(intent);
            if (bundleM25970A != null ? bundleM25970A.getBoolean("is_fallback", false) : false) {
                String string = bundleM25970A != null ? bundleM25970A.getString(ImagesContract.URL) : null;
                if (C6124U.m26091e0(string)) {
                    C6124U.m26105l0("FacebookDialogFragment", "Cannot start a fallback WebDialog with an empty/missing 'url'");
                    activity.finish();
                    return;
                }
                C8014J c8014j = C8014J.f30729a;
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{C4322M.m19015n()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                DialogC6148r.a aVar = DialogC6148r.f23307w;
                Intrinsics.m34620e(string, "null cannot be cast to non-null type kotlin.String");
                dialogC6129ZM26306a = aVar.m26306a(activity, string, str);
                dialogC6129ZM26306a.m26174B(new DialogC6129Z.d() { // from class: e3.m
                    @Override // p366e3.DialogC6129Z.d
                    /* JADX INFO: renamed from: a */
                    public final void mo26195a(Bundle bundle, C5106z c5106z) {
                        C6144n.m26290n(this.f23292a, bundle, c5106z);
                    }
                });
            } else {
                String string2 = bundleM25970A != null ? bundleM25970A.getString("action") : null;
                Bundle bundle = bundleM25970A != null ? bundleM25970A.getBundle("params") : null;
                if (C6124U.m26091e0(string2)) {
                    C6124U.m26105l0("FacebookDialogFragment", "Cannot start a WebDialog with an empty/missing 'actionName'");
                    activity.finish();
                    return;
                } else {
                    Intrinsics.m34620e(string2, "null cannot be cast to non-null type kotlin.String");
                    dialogC6129ZM26306a = new DialogC6129Z.a(activity, string2, bundle).m26189h(new DialogC6129Z.d() { // from class: e3.l
                        @Override // p366e3.DialogC6129Z.d
                        /* JADX INFO: renamed from: a */
                        public final void mo26195a(Bundle bundle2, C5106z c5106z) {
                            C6144n.m26289m(this.f23291a, bundle2, c5106z);
                        }
                    }).mo26183a();
                }
            }
            this.innerDialog = dialogC6129ZM26306a;
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if ((this.innerDialog instanceof DialogC6129Z) && isResumed()) {
            Dialog dialog = this.innerDialog;
            Intrinsics.m34620e(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((DialogC6129Z) dialog).m26179x();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m26293l();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = this.innerDialog;
        if (dialog != null) {
            Intrinsics.m34620e(dialog, "null cannot be cast to non-null type android.app.Dialog");
            return dialog;
        }
        m26291o(null, null);
        setShowsDialog(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog dialog = this.innerDialog;
        if (dialog instanceof DialogC6129Z) {
            Intrinsics.m34620e(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((DialogC6129Z) dialog).m26179x();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m26294q(Dialog dialog) {
        this.innerDialog = dialog;
    }
}
