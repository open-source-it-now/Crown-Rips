package com.google.android.gms.internal.measurement;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzok implements Comparable {
    private static final AtomicReferenceFieldUpdater zzc = AtomicReferenceFieldUpdater.newUpdater(zzok.class, Object.class, "zzb");
    private final String zza;
    private volatile Object zzb;

    /* synthetic */ zzok(String str, byte[] bArr, byte[] bArr2) {
        this.zza = str;
        this.zzb = bArr;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.zza.compareTo((String) obj);
    }

    final /* synthetic */ String zza() {
        return this.zza;
    }

    final /* synthetic */ void zzb(byte[] bArr, boolean z10) {
        Object obj;
        byte[][] bArr2;
        int i10 = 0;
        do {
            obj = this.zzb;
            if (!(obj instanceof byte[])) {
                byte[][] bArr3 = (byte[][]) obj;
                while (true) {
                    int length = bArr3.length;
                    if (i10 >= length) {
                        bArr2 = (byte[][]) Arrays.copyOf(bArr3, length + 1);
                        bArr2[length] = bArr;
                        break;
                    } else if (Arrays.equals(bArr, bArr3[i10])) {
                        return;
                    } else {
                        i10++;
                    }
                }
            } else {
                byte[] bArr4 = (byte[]) obj;
                if (Arrays.equals(bArr, bArr4)) {
                    return;
                }
                i10 = 1;
                bArr2 = new byte[][]{bArr4, bArr};
            }
        } while (!AbstractC3507b.m14233a(zzc, this, obj, bArr2));
    }
}
