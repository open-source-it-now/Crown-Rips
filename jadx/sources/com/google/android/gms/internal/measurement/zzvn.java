package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.common.collect.AbstractC5436F;
import com.google.common.collect.AbstractC5447j;
import com.google.common.collect.AbstractC5448k;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import p546s5.AbstractC8985n;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzvn implements zzws {
    private final zzws zza;
    private final UUID zzb;
    private final String zzc;
    private final String zzd;
    private Thread zze;

    zzvn(String str, zzws zzwsVar, zzwq zzwqVar) {
        this.zzd = (String) AbstractC8985n.m38504j(str);
        this.zza = zzwsVar;
        this.zzb = zzwsVar.zzc();
        this.zzc = zzwsVar.zzd();
        zzxb zzxbVar = zzwqVar.zzc;
        this.zze = Thread.currentThread();
    }

    public static String zzcL(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // com.google.android.gms.internal.measurement.zzwt, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = zzvy.zzb;
        AbstractC8985n.m38504j(this);
        zzwq zzwqVarZzd = zzvy.zzd();
        zzws zzwsVar = zzwqVarZzd.zzb;
        if (zzwsVar == null) {
            String strZze = zze();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZze).length() + 101);
            sb2.append("Tried to end [");
            sb2.append(strZze);
            sb2.append("], but no trace was active. This is caused by mismatched or missing calls to beginSpan.");
            throw new zzvv(sb2.toString());
        }
        if (this == zzwsVar) {
            zzvy.zzc(zzwqVarZzd, zzwsVar.zzb());
            this.zze = null;
            return;
        }
        String strZze2 = zze();
        String strZze3 = zzwsVar.zze();
        StringBuilder sb3 = new StringBuilder(String.valueOf(strZze2).length() + 79 + String.valueOf(strZze3).length() + 1);
        sb3.append("Tried to end span ");
        sb3.append(strZze2);
        sb3.append(", but that span is not the current span. The current span is ");
        sb3.append(strZze3);
        sb3.append(".");
        throw new zzvw(sb3.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.android.gms.internal.measurement.zzvn] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.google.android.gms.internal.measurement.zzws] */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.google.android.gms.internal.measurement.zzws] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.measurement.zzws] */
    /* JADX WARN: Type inference failed for: r1v21, types: [com.google.android.gms.internal.measurement.zzws] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.measurement.zzws] */
    /* JADX WARN: Type inference failed for: r6v11 */
    public final String toString() {
        int i10 = zzvy.zzb;
        ?? Zzb = this;
        int i11 = 0;
        int length = 0;
        while (Zzb != 0) {
            i11++;
            length += Zzb.zze().length();
            Zzb = Zzb.zzb();
            if (Zzb != 0) {
                length += 4;
            }
        }
        if (i11 > 250) {
            int i12 = i11 - 1;
            String[] strArr = new String[i11];
            ?? Zzb2 = this;
            while (i12 >= 0) {
                strArr[i12] = Zzb2.zze();
                i12--;
                Zzb2 = Zzb2.zzb();
            }
            AbstractC5447j.a aVarM23946a = AbstractC5447j.m23946a();
            AbstractC5436F it = AbstractC5448k.m23975n(strArr).iterator();
            int i13 = 0;
            while (it.hasNext()) {
                aVarM23946a.m23964f(it.next(), Integer.valueOf(i13));
                i13++;
            }
            AbstractC5447j abstractC5447jM23963c = aVarM23946a.m23963c();
            int i14 = i11 >> 2;
            zzwo zzwoVar = null;
            if (abstractC5447jM23963c.size() <= i14) {
                int[] iArr = new int[i11 + 1];
                for (int i15 = 0; i15 < i11; i15++) {
                    iArr[i15] = ((Integer) abstractC5447jM23963c.get(strArr[i15])).intValue();
                }
                iArr[i11] = abstractC5447jM23963c.size();
                zzwo zzwoVarZzd = zzwp.zza(iArr).zzd();
                if (zzwoVarZzd.zzc * (zzwoVarZzd.zzb - zzwoVarZzd.zza) >= i14) {
                    zzwoVar = zzwoVarZzd;
                }
            }
            String str = "";
            if (zzwoVar != null) {
                int i16 = zzwoVar.zza;
                String strConcat = i16 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i16))).concat(" -> ") : "";
                int i17 = zzwoVar.zzb;
                int i18 = zzwoVar.zzc;
                int i19 = ((i17 - i16) * i18) + i16;
                str = String.format(Locale.US, "%s{%s}x%d%s", strConcat, TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i16, i17)), Integer.valueOf(i18), i19 < i11 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i19, i11)))) : "");
            }
            if (!str.isEmpty()) {
                return str;
            }
        }
        char[] cArr = new char[length];
        while (this != 0) {
            String strZze = this.zze();
            length -= strZze.length();
            strZze.getChars(0, strZze.length(), cArr, length);
            this = this.zzb();
            if (this != 0) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final Thread zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final zzws zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final UUID zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final String zze() {
        return this.zzd;
    }

    zzvn(String str, UUID uuid, String str2, zzwq zzwqVar) {
        this.zzd = (String) AbstractC8985n.m38504j(str);
        this.zza = null;
        this.zzb = uuid;
        this.zzc = str2;
        zzxb zzxbVar = zzwqVar.zzc;
        this.zze = Thread.currentThread();
    }
}
