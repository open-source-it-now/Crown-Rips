package com.google.android.recaptcha.internal;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p573u8.AbstractC9163r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhp implements zzhn {
    private final Lazy zza;

    public zzhp() {
        int i10 = zzby.zza;
        this.zza = AbstractC8202g.m35228a(zzho.zza);
    }

    @Override // com.google.android.recaptcha.internal.zzhn
    public final zzxn zza(String str, zzzd zzzdVar) throws zzcg {
        zzhl zzhlVarZza = null;
        try {
            try {
                zzhlVarZza = ((zzhm) this.zza.getValue()).zza(str);
                zzhlVarZza.zzc();
                zzhlVarZza.zze(zzzdVar.zzd());
                zzts zztsVarZza = zzhlVarZza.zza(zzxn.zzj());
                Intrinsics.m34619d(zztsVarZza);
                zzxn zzxnVar = (zzxn) zztsVarZza;
                zzhlVarZza.zzd();
                return zzxnVar;
            } catch (zzcg e10) {
                if (zzhlVarZza == null || !Intrinsics.m34617b(e10.zza(), zzcd.zzax)) {
                    throw e10;
                }
                try {
                    throw zzcf.zza(zzzj.zzg(zzhlVarZza.zzb().getErrorStream()).zzi());
                } catch (Exception e11) {
                    throw new zzcg(zzce.zzc, zzcd.zzG, e11.getMessage(), null, 8, null);
                }
            } catch (Exception e12) {
                throw new zzcg(zzce.zzc, zzcd.zzF, e12.getMessage(), null, 8, null);
            }
        } catch (Throwable th) {
            if (zzhlVarZza == null) {
                throw th;
            }
            zzhlVarZza.zzd();
            throw th;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzhn
    public final String zzb(String str) throws zzcg {
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                Intrinsics.m34620e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestProperty("Accept", "application/x-protobuffer");
                httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() != 200) {
                    throw new zzcg(zzce.zzc, new zzcd(httpURLConnection.getResponseCode()), null, null, 12, null);
                }
                try {
                    return AbstractC9163r.m39357h(Intrinsics.m34617b("gzip", httpURLConnection.getContentEncoding()) ? new InputStreamReader(new GZIPInputStream(httpURLConnection.getInputStream())) : new InputStreamReader(httpURLConnection.getInputStream()));
                } catch (Exception unused) {
                    throw new zzcg(zzce.zzc, zzcd.zzP, null, null, 12, null);
                }
            } catch (Exception unused2) {
                throw new zzcg(zzce.zzc, zzcd.zzO, null, null, 12, null);
            }
        } catch (Exception unused3) {
            throw new zzcg(zzce.zzb, zzcd.zzN, null, null, 12, null);
        }
    }
}
