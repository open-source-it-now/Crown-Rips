package com.facebook;

import android.content.ContentProvider;
import java.util.Arrays;
import java.util.UUID;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5079w extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public static final a f20196a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final String f20197b = AbstractC5079w.class.getName();

    /* JADX INFO: renamed from: com.facebook.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m22226a(String str, UUID callId, String str2) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            C8014J c8014j = C8014J.f30729a;
            String str3 = String.format("%s%s/%s/%s", Arrays.copyOf(new Object[]{"content://com.facebook.app.FacebookContentProvider", str, callId.toString(), str2}, 4));
            Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
            return str3;
        }

        private a() {
        }
    }
}
