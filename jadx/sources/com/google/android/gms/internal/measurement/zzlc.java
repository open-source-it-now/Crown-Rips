package com.google.android.gms.internal.measurement;

import android.content.Context;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzlc extends zzlt {
    private final Context zza;
    private final InterfaceC8990s zzb;

    zzlc(Context context, InterfaceC8990s interfaceC8990s) {
        this.zza = context;
        this.zzb = interfaceC8990s;
    }

    public final boolean equals(Object obj) {
        InterfaceC8990s interfaceC8990s;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzlt) {
            zzlt zzltVar = (zzlt) obj;
            if (this.zza.equals(zzltVar.zza()) && ((interfaceC8990s = this.zzb) != null ? interfaceC8990s.equals(zzltVar.zzb()) : zzltVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        InterfaceC8990s interfaceC8990s = this.zzb;
        return (interfaceC8990s == null ? 0 : interfaceC8990s.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.zzb);
        StringBuilder sb2 = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb2.append("FlagsContext{context=");
        sb2.append(string);
        sb2.append(", hermeticFileOverrides=");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    final InterfaceC8990s zzb() {
        return this.zzb;
    }
}
