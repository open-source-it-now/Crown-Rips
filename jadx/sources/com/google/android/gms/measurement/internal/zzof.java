package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzabw;
import com.google.android.gms.internal.measurement.zzabx;
import com.google.common.collect.AbstractC5446i;
import com.google.common.collect.AbstractC5447j;
import com.google.common.collect.AbstractC5448k;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzof {
    static final AbstractC5446i zza = AbstractC5446i.m23924G("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");
    public static final /* synthetic */ int zzb = 0;

    static String zza(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    static int zzb(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    static final boolean zzc(zzabw zzabwVar, AbstractC5447j abstractC5447j, AbstractC5447j abstractC5447j2, AbstractC5448k abstractC5448k, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        int i15;
        int i16;
        AbstractC5448k abstractC5448k2;
        String str4;
        zzoe zzoeVar;
        char c10;
        int iZze = zze(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (iZze > 0) {
            i16 = i12;
            if (i16 == 1) {
                i15 = i11;
                if (i15 != 1) {
                    i16 = 1;
                } else {
                    i15 = 1;
                    i16 = 1;
                }
            } else {
                i15 = i11;
            }
            cArr[iZze] = '2';
        } else {
            i15 = i11;
            i16 = i12;
        }
        if (zzi(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i14, str, str2, str3, z10, z11, true) == zzabx.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c10 = '3';
        } else {
            int i17 = i14;
            if (zzabwVar == zzabw.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                abstractC5448k2 = abstractC5448k;
                str4 = str;
                if (i17 == 1) {
                    if (abstractC5448k2.contains(str4)) {
                        if (iZze > 0 && cArr[iZze] != '2') {
                            cArr[iZze] = '1';
                        }
                        return true;
                    }
                    i17 = 1;
                }
            } else {
                abstractC5448k2 = abstractC5448k;
                str4 = str;
            }
            if (abstractC5447j.containsKey(zzabwVar) && (zzoeVar = (zzoe) abstractC5447j.get(zzabwVar)) != null) {
                int iOrdinal = zzoeVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return zzi(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) == zzabx.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? zzh(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) : zzg(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                        }
                        if (iOrdinal == 3) {
                            return zzi(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k2, cArr, i10, i15, i16, i13, i17, str4, str2, str3, z10, z11, true) == zzabx.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? zzg(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) : zzh(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                        }
                        c10 = '0';
                    } else if (zzi(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) != zzabx.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return zzh(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                    }
                } else if (zzi(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) != zzabx.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return zzg(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                }
                c10 = '8';
            } else {
                c10 = '0';
            }
        }
        if (iZze <= 0 || cArr[iZze] == '2') {
            return false;
        }
        cArr[iZze] = c10;
        return false;
    }

    public static final Map zzd(AbstractC5447j abstractC5447j, AbstractC5447j abstractC5447j2, AbstractC5448k abstractC5448k, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        if (!z12) {
            return AbstractC5447j.m23948i();
        }
        zzabw zzabwVar = zzabw.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        zzabx zzabxVar = (zzabx) abstractC5447j2.get(zzabwVar);
        zzabw zzabwVar2 = zzabw.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        zzabx zzabxVar2 = (zzabx) abstractC5447j2.get(zzabwVar2);
        zzabw zzabwVar3 = zzabw.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        zzabx zzabxVar3 = (zzabx) abstractC5447j2.get(zzabwVar3);
        zzabw zzabwVar4 = zzabw.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        zzabx zzabxVar4 = (zzabx) abstractC5447j2.get(zzabwVar4);
        return AbstractC5447j.m23946a().m23964f("Version", "2").m23964f("VendorConsent", true != z10 ? "0" : "1").m23964f("VendorLegitimateInterest", true != z11 ? "0" : "1").m23964f("gdprApplies", i12 != 1 ? "0" : "1").m23964f("EnableAdvertiserConsentMode", i11 != 1 ? "0" : "1").m23964f("PolicyVersion", String.valueOf(i13)).m23964f("CmpSdkID", String.valueOf(i10)).m23964f("PurposeOneTreatment", i14 != 1 ? "0" : "1").m23964f("PublisherCC", str).m23964f("PublisherRestrictions1", String.valueOf(zzabxVar != null ? zzabxVar.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza())).m23964f("PublisherRestrictions3", String.valueOf(zzabxVar2 != null ? zzabxVar2.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza())).m23964f("PublisherRestrictions4", String.valueOf(zzabxVar3 != null ? zzabxVar3.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza())).m23964f("PublisherRestrictions7", String.valueOf(zzabxVar4 != null ? zzabxVar4.zza() : zzabx.PURPOSE_RESTRICTION_UNDEFINED.zza())).m23967i(AbstractC5447j.m23949j("Purpose1", zzf(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true), "Purpose3", zzf(zzabwVar2, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true), "Purpose4", zzf(zzabwVar3, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true), "Purpose7", zzf(zzabwVar4, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true))).m23967i(AbstractC5447j.m23950k("AuthorizePurpose1", true != zzc(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "AuthorizePurpose3", true != zzc(zzabwVar2, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "AuthorizePurpose4", true != zzc(zzabwVar3, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "AuthorizePurpose7", true != zzc(zzabwVar4, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "PurposeDiagnostics", new String(cArr))).m23963c();
    }

    private static final int zze(zzabw zzabwVar, AbstractC5447j abstractC5447j, AbstractC5447j abstractC5447j2, AbstractC5448k abstractC5448k, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        if (zzabwVar == zzabw.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzabwVar == zzabw.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzabwVar == zzabw.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzabwVar == zzabw.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private static final String zzf(zzabw zzabwVar, AbstractC5447j abstractC5447j, AbstractC5447j abstractC5447j2, AbstractC5448k abstractC5448k, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str2) || str2.length() < zzabwVar.zza()) ? "0" : String.valueOf(str2.charAt(zzabwVar.zza() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= zzabwVar.zza()) {
            strValueOf = String.valueOf(str3.charAt(zzabwVar.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    private static final boolean zzg(zzabw zzabwVar, AbstractC5447j abstractC5447j, AbstractC5447j abstractC5447j2, AbstractC5448k abstractC5448k, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        char c10;
        int iZze = zze(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (!z10) {
            c10 = '4';
        } else {
            if (str2.length() >= zzabwVar.zza()) {
                char cCharAt = str2.charAt(zzabwVar.zza() - 1);
                boolean z13 = cCharAt == '1';
                if (iZze > 0 && cArr[iZze] != '2') {
                    cArr[iZze] = cCharAt != '1' ? '6' : '1';
                }
                return z13;
            }
            c10 = '0';
        }
        if (iZze > 0 && cArr[iZze] != '2') {
            cArr[iZze] = c10;
        }
        return false;
    }

    private static final boolean zzh(zzabw zzabwVar, AbstractC5447j abstractC5447j, AbstractC5447j abstractC5447j2, AbstractC5448k abstractC5448k, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        char c10;
        int iZze = zze(zzabwVar, abstractC5447j, abstractC5447j2, abstractC5448k, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (!z11) {
            c10 = '5';
        } else {
            if (str3.length() >= zzabwVar.zza()) {
                char cCharAt = str3.charAt(zzabwVar.zza() - 1);
                boolean z13 = cCharAt == '1';
                if (iZze > 0 && cArr[iZze] != '2') {
                    cArr[iZze] = cCharAt != '1' ? '7' : '1';
                }
                return z13;
            }
            c10 = '0';
        }
        if (iZze > 0 && cArr[iZze] != '2') {
            cArr[iZze] = c10;
        }
        return false;
    }

    private static final zzabx zzi(zzabw zzabwVar, AbstractC5447j abstractC5447j, AbstractC5447j abstractC5447j2, AbstractC5448k abstractC5448k, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        return (zzabx) abstractC5447j2.getOrDefault(zzabwVar, zzabx.PURPOSE_RESTRICTION_UNDEFINED);
    }
}
