package com.facebook.soloader;

import android.content.Context;

/* JADX INFO: renamed from: com.facebook.soloader.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5043B extends C5044C {
    public C5043B(String str, String str2) {
        super(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static C5043B m22078b(String str, Context context, AbstractC5046E[] abstractC5046EArr) {
        StringBuilder sb2 = new StringBuilder("couldn't find DSO to load: ");
        sb2.append(str);
        sb2.append("\n\texisting SO sources: ");
        for (int i10 = 0; i10 < abstractC5046EArr.length; i10++) {
            sb2.append("\n\t\tSoSource ");
            sb2.append(i10);
            sb2.append(": ");
            sb2.append(abstractC5046EArr[i10].toString());
        }
        if (context != null) {
            sb2.append("\n\tNative lib dir: ");
            sb2.append(context.getApplicationInfo().nativeLibraryDir);
            sb2.append("\n");
        }
        return new C5043B(str, sb2.toString());
    }
}
