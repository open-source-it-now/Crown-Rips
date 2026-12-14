package com.google.android.gms.auth.api.identity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p638authapi.zbad;
import com.google.android.gms.internal.p638authapi.zbaj;
import com.google.android.gms.internal.p638authapi.zbat;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class Identity {
    private Identity() {
    }

    public static AuthorizationClient getAuthorizationClient(Activity activity) {
        return new zbad((Activity) Preconditions.checkNotNull(activity), new zba(null));
    }

    public static CredentialSavingClient getCredentialSavingClient(Activity activity) {
        return new zbaj((Activity) Preconditions.checkNotNull(activity), new zbi());
    }

    public static SignInClient getSignInClient(Activity activity) {
        return new zbat((Activity) Preconditions.checkNotNull(activity), new zbv());
    }

    public static AuthorizationClient getAuthorizationClient(Context context) {
        return new zbad((Context) Preconditions.checkNotNull(context), new zba(null));
    }

    public static CredentialSavingClient getCredentialSavingClient(Context context) {
        return new zbaj((Context) Preconditions.checkNotNull(context), new zbi());
    }

    public static SignInClient getSignInClient(Context context) {
        return new zbat((Context) Preconditions.checkNotNull(context), new zbv());
    }
}
