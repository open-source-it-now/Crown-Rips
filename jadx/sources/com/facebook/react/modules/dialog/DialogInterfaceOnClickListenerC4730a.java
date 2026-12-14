package com.facebook.react.modules.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC3324b;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4685m;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p353d3.AbstractC6007a;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: com.facebook.react.modules.dialog.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u0018B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B!\b\u0011\u0012\f\u0010\u0007\u001a\b\u0018\u00010\u0005R\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0003\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0018\u00010\u0005R\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34231d2 = {"Lcom/facebook/react/modules/dialog/a;", "Landroidx/fragment/app/e;", "Landroid/content/DialogInterface$OnClickListener;", "<init>", "()V", "Lcom/facebook/react/modules/dialog/DialogModule$a;", "Lcom/facebook/react/modules/dialog/DialogModule;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/os/Bundle;", "arguments", "(Lcom/facebook/react/modules/dialog/DialogModule$a;Landroid/os/Bundle;)V", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "", "which", "", "onClick", "(Landroid/content/DialogInterface;I)V", "onDismiss", "(Landroid/content/DialogInterface;)V", "a", "Lcom/facebook/react/modules/dialog/DialogModule$a;", "b", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class DialogInterfaceOnClickListenerC4730a extends DialogInterfaceOnCancelListenerC3696e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DialogModule.DialogInterfaceOnClickListenerC4727a listener;

    /* JADX INFO: renamed from: com.facebook.react.modules.dialog.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final Dialog m20670a(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
            DialogInterfaceC3324b.a aVar = new DialogInterfaceC3324b.a(context);
            if (bundle.containsKey("title")) {
                String str = (String) AbstractC6007a.m25537c(bundle.getString("title"));
                Intrinsics.m34619d(str);
                aVar.m12792d(m20672d(context, str));
            }
            if (bundle.containsKey("button_positive")) {
                aVar.m12799k(bundle.getString("button_positive"), onClickListener);
            }
            if (bundle.containsKey("button_negative")) {
                aVar.m12796h(bundle.getString("button_negative"), onClickListener);
            }
            if (bundle.containsKey("button_neutral")) {
                aVar.m12797i(bundle.getString("button_neutral"), onClickListener);
            }
            if (bundle.containsKey("message")) {
                aVar.m12795g(bundle.getString("message"));
            }
            if (bundle.containsKey(FirebaseAnalytics.Param.ITEMS)) {
                aVar.m12794f(bundle.getCharSequenceArray(FirebaseAnalytics.Param.ITEMS), onClickListener);
            }
            DialogInterfaceC3324b dialogInterfaceC3324bM12789a = aVar.m12789a();
            Intrinsics.checkNotNullExpressionValue(dialogInterfaceC3324bM12789a, "create(...)");
            return dialogInterfaceC3324bM12789a;
        }

        /* JADX INFO: renamed from: b */
        private final Dialog m20671b(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            if (bundle.containsKey("title")) {
                String str = (String) AbstractC6007a.m25537c(bundle.getString("title"));
                Intrinsics.m34619d(str);
                builder.setCustomTitle(m20672d(context, str));
            }
            if (bundle.containsKey("button_positive")) {
                builder.setPositiveButton(bundle.getString("button_positive"), onClickListener);
            }
            if (bundle.containsKey("button_negative")) {
                builder.setNegativeButton(bundle.getString("button_negative"), onClickListener);
            }
            if (bundle.containsKey("button_neutral")) {
                builder.setNeutralButton(bundle.getString("button_neutral"), onClickListener);
            }
            if (bundle.containsKey("message")) {
                builder.setMessage(bundle.getString("message"));
            }
            if (bundle.containsKey(FirebaseAnalytics.Param.ITEMS)) {
                builder.setItems(bundle.getCharSequenceArray(FirebaseAnalytics.Param.ITEMS), onClickListener);
            }
            AlertDialog alertDialogCreate = builder.create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            return alertDialogCreate;
        }

        /* JADX INFO: renamed from: d */
        private final View m20672d(Context context, String str) {
            View viewInflate = LayoutInflater.from(context).inflate(AbstractC4685m.f18816a, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            Object objM25537c = AbstractC6007a.m25537c(viewInflate.findViewById(AbstractC4683k.f18800l));
            Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
            TextView textView = (TextView) objM25537c;
            textView.setText(str);
            textView.setFocusable(true);
            textView.setAccessibilityHeading(true);
            return viewInflate;
        }

        /* JADX INFO: renamed from: e */
        private final boolean m20673e(Context context) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC6399j.f24651y0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24435D0);
            typedArrayObtainStyledAttributes.recycle();
            return zHasValue;
        }

        /* JADX INFO: renamed from: c */
        public final Dialog m20674c(Context activityContext, Bundle arguments, DialogInterface.OnClickListener fragment) {
            Intrinsics.checkNotNullParameter(activityContext, "activityContext");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return m20673e(activityContext) ? m20670a(activityContext, arguments, fragment) : m20671b(activityContext, arguments, fragment);
        }

        private Companion() {
        }
    }

    public DialogInterfaceOnClickListenerC4730a() {
        this.listener = null;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int which) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        DialogModule.DialogInterfaceOnClickListenerC4727a dialogInterfaceOnClickListenerC4727a = this.listener;
        if (dialogInterfaceOnClickListenerC4727a != null) {
            dialogInterfaceOnClickListenerC4727a.onClick(dialog, which);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Companion companion = INSTANCE;
        AbstractActivityC3701j abstractActivityC3701jRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(abstractActivityC3701jRequireActivity, "requireActivity(...)");
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "requireArguments(...)");
        return companion.m20674c(abstractActivityC3701jRequireActivity, bundleRequireArguments, this);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogModule.DialogInterfaceOnClickListenerC4727a dialogInterfaceOnClickListenerC4727a = this.listener;
        if (dialogInterfaceOnClickListenerC4727a != null) {
            dialogInterfaceOnClickListenerC4727a.onDismiss(dialog);
        }
    }

    public DialogInterfaceOnClickListenerC4730a(DialogModule.DialogInterfaceOnClickListenerC4727a dialogInterfaceOnClickListenerC4727a, Bundle bundle) {
        this.listener = dialogInterfaceOnClickListenerC4727a;
        setArguments(bundle);
    }
}
