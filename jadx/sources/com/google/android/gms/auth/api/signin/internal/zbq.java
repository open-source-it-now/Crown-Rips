package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zbq extends com.google.android.gms.internal.p638authapi.zbb implements zbr {
    public zbq() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.p638authapi.zbb
    protected final boolean zba(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) com.google.android.gms.internal.p638authapi.zbc.zba(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) com.google.android.gms.internal.p638authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p638authapi.zbc.zbd(parcel);
                zbb(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) com.google.android.gms.internal.p638authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p638authapi.zbc.zbd(parcel);
                zbc(status2);
                break;
            case 103:
                Status status3 = (Status) com.google.android.gms.internal.p638authapi.zbc.zba(parcel, Status.CREATOR);
                com.google.android.gms.internal.p638authapi.zbc.zbd(parcel);
                zbd(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
