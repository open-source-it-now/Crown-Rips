package com.facebook.react.views.image;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.messaging.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: com.facebook.react.views.image.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4889b extends AbstractC6457e {

    /* JADX INFO: renamed from: p */
    public static final a f19402p = new a(null);

    /* JADX INFO: renamed from: i */
    private final int f19403i;

    /* JADX INFO: renamed from: j */
    private final String f19404j;

    /* JADX INFO: renamed from: k */
    private final String f19405k;

    /* JADX INFO: renamed from: l */
    private final int f19406l;

    /* JADX INFO: renamed from: m */
    private final int f19407m;

    /* JADX INFO: renamed from: n */
    private final int f19408n;

    /* JADX INFO: renamed from: o */
    private final int f19409o;

    /* JADX INFO: renamed from: com.facebook.react.views.image.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4889b m21301a(int i10, int i11, Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new C4889b(i10, i11, 1, throwable.getMessage(), null, 0, 0, 0, 0, null);
        }

        /* JADX INFO: renamed from: b */
        public final C4889b m21302b(int i10, int i11) {
            return new C4889b(i10, i11, 3, null, null, 0, 0, 0, 0, 504, null);
        }

        /* JADX INFO: renamed from: c */
        public final C4889b m21303c(int i10, int i11, String str, int i12, int i13) {
            return new C4889b(i10, i11, 2, null, str, i12, i13, 0, 0, null);
        }

        /* JADX INFO: renamed from: d */
        public final C4889b m21304d(int i10, int i11) {
            return new C4889b(i10, i11, 4, null, null, 0, 0, 0, 0, 504, null);
        }

        /* JADX INFO: renamed from: e */
        public final C4889b m21305e(int i10, int i11, String str, int i12, int i13) {
            return new C4889b(i10, i11, 5, null, str, 0, 0, i12, i13, null);
        }

        /* JADX INFO: renamed from: f */
        public final String m21306f(int i10) {
            if (i10 == 1) {
                return "topError";
            }
            if (i10 == 2) {
                return "topLoad";
            }
            if (i10 == 3) {
                return "topLoadEnd";
            }
            if (i10 == 4) {
                return "topLoadStart";
            }
            if (i10 == 5) {
                return "topProgress";
            }
            throw new IllegalStateException(("Invalid image event: " + i10).toString());
        }

        private a() {
        }
    }

    public /* synthetic */ C4889b(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str, str2, i13, i14, i15, i16);
    }

    /* JADX INFO: renamed from: v */
    private final WritableMap m21300v() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", this.f19405k);
        writableMapCreateMap.putDouble("width", this.f19406l);
        writableMapCreateMap.putDouble("height", this.f19407m);
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: f */
    public short mo18477f() {
        return (short) this.f19403i;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i10 = this.f19403i;
        if (i10 == 1) {
            writableMapCreateMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, this.f19404j);
            return writableMapCreateMap;
        }
        if (i10 == 2) {
            writableMapCreateMap.putMap("source", m21300v());
            return writableMapCreateMap;
        }
        if (i10 != 5) {
            return writableMapCreateMap;
        }
        writableMapCreateMap.putInt("loaded", this.f19408n);
        writableMapCreateMap.putInt("total", this.f19409o);
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, ((double) this.f19408n) / ((double) this.f19409o));
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return f19402p.m21306f(this.f19403i);
    }

    /* synthetic */ C4889b(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, (i17 & 8) != 0 ? null : str, (i17 & 16) != 0 ? null : str2, (i17 & 32) != 0 ? 0 : i13, (i17 & 64) != 0 ? 0 : i14, (i17 & 128) != 0 ? 0 : i15, (i17 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 0 : i16);
    }

    private C4889b(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16) {
        super(i10, i11);
        this.f19403i = i12;
        this.f19404j = str;
        this.f19405k = str2;
        this.f19406l = i13;
        this.f19407m = i14;
        this.f19408n = i15;
        this.f19409o = i16;
    }
}
