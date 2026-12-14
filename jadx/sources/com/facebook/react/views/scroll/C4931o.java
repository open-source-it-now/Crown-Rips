package com.facebook.react.views.scroll;

import android.os.SystemClock;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p124K3.C1212b;
import p144M.C1454e;
import p353d3.AbstractC6007a;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4931o extends AbstractC6457e {

    /* JADX INFO: renamed from: s */
    public static final a f19693s = new a(null);

    /* JADX INFO: renamed from: t */
    private static final String f19694t = C4931o.class.getSimpleName();

    /* JADX INFO: renamed from: u */
    private static final C1454e f19695u = new C1454e(3);

    /* JADX INFO: renamed from: i */
    private float f19696i;

    /* JADX INFO: renamed from: j */
    private float f19697j;

    /* JADX INFO: renamed from: k */
    private float f19698k;

    /* JADX INFO: renamed from: l */
    private float f19699l;

    /* JADX INFO: renamed from: m */
    private int f19700m;

    /* JADX INFO: renamed from: n */
    private int f19701n;

    /* JADX INFO: renamed from: o */
    private int f19702o;

    /* JADX INFO: renamed from: p */
    private int f19703p;

    /* JADX INFO: renamed from: q */
    private EnumC4932p f19704q;

    /* JADX INFO: renamed from: r */
    private long f19705r;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4931o m21611a(int i10, int i11, EnumC4932p enumC4932p, float f10, float f11, float f12, float f13, int i12, int i13, int i14, int i15) {
            C4931o c4931o = (C4931o) C4931o.f19695u.mo4847b();
            if (c4931o == null) {
                c4931o = new C4931o(null);
            }
            C4931o c4931o2 = c4931o;
            c4931o2.m21608x(i10, i11, enumC4932p, f10, f11, f12, f13, i12, i13, i14, i15);
            return c4931o2;
        }

        /* JADX INFO: renamed from: b */
        public final C4931o m21612b(int i10, EnumC4932p enumC4932p, float f10, float f11, float f12, float f13, int i11, int i12, int i13, int i14) {
            return m21611a(-1, i10, enumC4932p, f10, f11, f12, f13, i11, i12, i13, i14);
        }

        private a() {
        }
    }

    public /* synthetic */ C4931o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m21608x(int i10, int i11, EnumC4932p enumC4932p, float f10, float f11, float f12, float f13, int i12, int i13, int i14, int i15) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.m27475p(i10, i11, jUptimeMillis);
        this.f19704q = enumC4932p;
        this.f19696i = f10;
        this.f19697j = f11;
        this.f19698k = f12;
        this.f19699l = f13;
        this.f19700m = i12;
        this.f19701n = i13;
        this.f19702o = i14;
        this.f19703p = i15;
        this.f19705r = jUptimeMillis;
    }

    /* JADX INFO: renamed from: y */
    public static final C4931o m21609y(int i10, EnumC4932p enumC4932p, float f10, float f11, float f12, float f13, int i11, int i12, int i13, int i14) {
        return f19693s.m21612b(i10, enumC4932p, f10, f11, f12, f13, i11, i12, i13, i14);
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: a */
    public boolean mo18476a() {
        return this.f19704q == EnumC4932p.SCROLL;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("top", 0.0d);
        readableMapBuilder.put("bottom", 0.0d);
        readableMapBuilder.put("left", 0.0d);
        readableMapBuilder.put("right", 0.0d);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
        readableMapBuilder2.put("x", C4878z.m21279g(this.f19696i));
        readableMapBuilder2.put("y", C4878z.m21279g(this.f19697j));
        WritableMap writableMapCreateMap3 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder3 = new ReadableMapBuilder(writableMapCreateMap3);
        readableMapBuilder3.put("width", C4878z.m21279g(this.f19700m));
        readableMapBuilder3.put("height", C4878z.m21279g(this.f19701n));
        WritableMap writableMapCreateMap4 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder4 = new ReadableMapBuilder(writableMapCreateMap4);
        readableMapBuilder4.put("width", C4878z.m21279g(this.f19702o));
        readableMapBuilder4.put("height", C4878z.m21279g(this.f19703p));
        WritableMap writableMapCreateMap5 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder5 = new ReadableMapBuilder(writableMapCreateMap5);
        readableMapBuilder5.put("x", C4878z.m21279g(this.f19698k));
        readableMapBuilder5.put("y", C4878z.m21279g(this.f19699l));
        WritableMap writableMapCreateMap6 = Arguments.createMap();
        writableMapCreateMap6.putMap("contentInset", writableMapCreateMap);
        writableMapCreateMap6.putMap("contentOffset", writableMapCreateMap2);
        writableMapCreateMap6.putMap("contentSize", writableMapCreateMap3);
        writableMapCreateMap6.putMap("layoutMeasurement", writableMapCreateMap4);
        writableMapCreateMap6.putMap("velocity", writableMapCreateMap5);
        writableMapCreateMap6.putInt("target", m27472m());
        writableMapCreateMap6.putDouble("timestamp", this.f19705r);
        writableMapCreateMap6.putBoolean("responderIgnoreScroll", !C1212b.m4531F());
        return writableMapCreateMap6;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        EnumC4932p.a aVar = EnumC4932p.f19706a;
        Object objM25537c = AbstractC6007a.m25537c(this.f19704q);
        Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
        return aVar.m21615a((EnumC4932p) objM25537c);
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: u */
    public void mo21610u() {
        try {
            f19695u.mo4846a(this);
        } catch (IllegalStateException e10) {
            String TAG = f19694t;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ReactSoftExceptionLogger.logSoftException(TAG, e10);
        }
    }

    private C4931o() {
    }
}
