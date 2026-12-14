package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5413m {
    /* JADX INFO: renamed from: a */
    public static int m23872a(int i10, int i11, String str) {
        String strM23876a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM23876a = AbstractC5414n.m23876a("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strM23876a = AbstractC5414n.m23876a("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM23876a);
    }

    /* JADX INFO: renamed from: b */
    public static int m23873b(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m23875d(i10, i11, FirebaseAnalytics.Param.INDEX));
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m23874c(int i10, int i11, int i12) {
        String strM23875d;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM23875d = m23875d(i10, i12, "start index");
            } else {
                strM23875d = (i11 < 0 || i11 > i12) ? m23875d(i11, i12, "end index") : AbstractC5414n.m23876a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM23875d);
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m23875d(int i10, int i11, String str) {
        if (i10 < 0) {
            return AbstractC5414n.m23876a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return AbstractC5414n.m23876a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }
}
