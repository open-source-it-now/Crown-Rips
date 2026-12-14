package com.facebook.react.views.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p592w3.C9294a;

/* JADX INFO: renamed from: com.facebook.react.views.text.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4958d {

    /* JADX INFO: renamed from: b */
    public static final a f19769b = new a(null);

    /* JADX INFO: renamed from: c */
    private static C4958d f19770c;

    /* JADX INFO: renamed from: a */
    private final C9294a f19771a;

    /* JADX INFO: renamed from: com.facebook.react.views.text.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4958d m21673a() {
            C4958d c4958d = C4958d.f19770c;
            if (c4958d != null) {
                return c4958d;
            }
            C4958d c4958d2 = new C4958d(C9294a.f34888c.m39814c(), null);
            C4958d.f19770c = c4958d2;
            return c4958d2;
        }

        private a() {
        }
    }

    public /* synthetic */ C4958d(C9294a c9294a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c9294a);
    }

    /* JADX INFO: renamed from: c */
    public final Typeface m21672c(String fontFamilyName, int i10, int i11, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        return this.f19771a.m39806e(fontFamilyName, i10, i11, assetManager);
    }

    private C4958d(C9294a c9294a) {
        this.f19771a = c9294a;
    }
}
