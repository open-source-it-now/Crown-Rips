package com.google.android.gms.internal.measurement;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import p573u8.AbstractC9148c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzna implements zzrt {
    private final boolean zza;

    public zzna(boolean z10) {
        this.zza = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzrt
    public final /* bridge */ /* synthetic */ Object zza(zzrs openContext) throws IOException {
        zznd zzndVarZzb;
        Intrinsics.checkNotNullParameter(openContext, "openContext");
        InputStream inputStreamZzc = zzst.zzc(openContext);
        try {
            int i10 = 4096;
            if (this.zza) {
                if (inputStreamZzc instanceof zzsf) {
                    long length = ((zzsf) inputStreamZzc).zza().length();
                    if (length == 0) {
                        i10 = UserVerificationMethods.USER_VERIFY_NONE;
                    } else if (length < 4096) {
                        i10 = (int) length;
                    }
                }
                zzndVarZzb = zznd.zzb(zzacv.zzM(inputStreamZzc, i10), true);
                Intrinsics.checkNotNullExpressionValue(zzndVarZzb, "parseFrom(...)");
            } else {
                zzndVarZzb = zznd.zzb(zzacv.zzM(inputStreamZzc, 4096), false);
                Intrinsics.checkNotNullExpressionValue(zzndVarZzb, "parseFrom(...)");
            }
            AbstractC9148c.m39313a(inputStreamZzc, null);
            return zzndVarZzb;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(inputStreamZzc, th);
                throw th2;
            }
        }
    }
}
