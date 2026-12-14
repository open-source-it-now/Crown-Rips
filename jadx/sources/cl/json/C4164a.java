package cl.json;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p205R0.AbstractC2119n;
import p205R0.C2106a;
import p205R0.C2107b;
import p205R0.C2108c;
import p205R0.C2109d;
import p205R0.C2110e;
import p205R0.C2111f;
import p205R0.C2112g;
import p205R0.C2113h;
import p205R0.C2114i;
import p205R0.C2115j;
import p205R0.C2116k;
import p205R0.C2117l;
import p205R0.C2118m;
import p205R0.C2121p;
import p205R0.C2122q;
import p205R0.C2123r;
import p205R0.C2124s;
import p205R0.C2125t;
import p205R0.C2126u;
import p205R0.C2127v;

/* JADX INFO: renamed from: cl.json.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4164a implements ActivityEventListener {

    /* JADX INFO: renamed from: a */
    static ReactApplicationContext f16930a;

    /* JADX INFO: renamed from: cl.json.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f16931a;

        static {
            int[] iArr = new int[b.values().length];
            f16931a = iArr;
            try {
                iArr[b.generic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16931a[b.facebook.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16931a[b.facebookstories.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16931a[b.pagesmanager.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16931a[b.twitter.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16931a[b.whatsapp.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16931a[b.whatsappbusiness.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16931a[b.instagram.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16931a[b.instagramstories.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f16931a[b.googleplus.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f16931a[b.email.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f16931a[b.pinterest.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f16931a[b.sms.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f16931a[b.snapchat.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f16931a[b.messenger.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f16931a[b.linkedin.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f16931a[b.telegram.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f16931a[b.viber.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f16931a[b.discord.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    /* JADX INFO: renamed from: cl.json.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        facebook,
        facebookstories,
        generic,
        pagesmanager,
        twitter,
        whatsapp,
        whatsappbusiness,
        instagram,
        instagramstories,
        googleplus,
        email,
        pinterest,
        messenger,
        snapchat,
        sms,
        linkedin,
        telegram,
        viber,
        discord;

        /* JADX INFO: renamed from: b */
        public static AbstractC2119n m18723b(String str, ReactApplicationContext reactApplicationContext) {
            switch (a.f16931a[valueOf(str).ordinal()]) {
                case 1:
                    return new C2111f(reactApplicationContext);
                case 2:
                    return new C2109d(reactApplicationContext);
                case 3:
                    return new C2110e(reactApplicationContext);
                case 4:
                    return new C2108c(reactApplicationContext);
                case 5:
                    return new C2124s(reactApplicationContext);
                case 6:
                    return new C2127v(reactApplicationContext);
                case 7:
                    return new C2126u(reactApplicationContext);
                case 8:
                    return new C2113h(reactApplicationContext);
                case 9:
                    return new C2114i(reactApplicationContext);
                case 10:
                    return new C2112g(reactApplicationContext);
                case 11:
                    return new C2107b(reactApplicationContext);
                case 12:
                    return new C2117l(reactApplicationContext);
                case 13:
                    return new C2118m(reactApplicationContext);
                case 14:
                    return new C2121p(reactApplicationContext);
                case 15:
                    return new C2116k(reactApplicationContext);
                case 16:
                    return new C2115j(reactApplicationContext);
                case 17:
                    return new C2123r(reactApplicationContext);
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    return new C2125t(reactApplicationContext);
                case 19:
                    return new C2106a(reactApplicationContext);
                default:
                    return null;
            }
        }
    }

    public C4164a(ReactApplicationContext reactApplicationContext) {
        f16930a = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    /* JADX INFO: renamed from: a */
    public Map m18716a() {
        HashMap map = new HashMap();
        for (b bVar : b.values()) {
            map.put(bVar.toString().toUpperCase(Locale.ROOT), bVar.toString());
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public void m18717b(String str, Promise promise) {
        try {
            String scheme = Uri.parse(str).getScheme();
            if (scheme == null || !scheme.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                promise.resolve(Boolean.FALSE);
            } else {
                promise.resolve(Boolean.TRUE);
            }
        } catch (Exception e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            e10.printStackTrace(System.out);
            promise.reject(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18718c(String str, Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(AbstractC2119n.m8136k(str, f16930a)));
        } catch (Exception e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            promise.reject(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18719d(int i10, int i11, Intent intent) {
        if (i10 == 16845) {
            if (i11 == 0) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean(FirebaseAnalytics.Param.SUCCESS, false);
                writableMapCreateMap.putString("message", "CANCELED");
                C2122q.m8147b(writableMapCreateMap);
                return;
            }
            if (i11 == -1) {
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putBoolean(FirebaseAnalytics.Param.SUCCESS, true);
                C2122q.m8147b(writableMapCreateMap2);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m18720e(ReadableMap readableMap, Promise promise) {
        C2122q.m8150e(promise);
        try {
            new C2111f(f16930a).mo8127l(readableMap);
        } catch (ActivityNotFoundException e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            e10.printStackTrace(System.out);
            C2122q.m8146a("not_available");
        } catch (Exception e11) {
            Log.e(NativeRNShareSpec.NAME, e11.getMessage());
            e11.printStackTrace(System.out);
            C2122q.m8146a(e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public void m18721f(ReadableMap readableMap, Promise promise) {
        C2122q.m8150e(promise);
        if (!AbstractC2119n.m8135j("social", readableMap)) {
            C2122q.m8146a("key 'social' missing in options");
            return;
        }
        try {
            AbstractC2119n abstractC2119nM18723b = b.m18723b(readableMap.getString("social"), f16930a);
            if (abstractC2119nM18723b == null) {
                throw new ActivityNotFoundException("Invalid share activity");
            }
            abstractC2119nM18723b.mo8127l(readableMap);
        } catch (ActivityNotFoundException e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            e10.printStackTrace(System.out);
            C2122q.m8146a(e10.getMessage());
        } catch (Exception e11) {
            Log.e(NativeRNShareSpec.NAME, e11.getMessage());
            e11.printStackTrace(System.out);
            C2122q.m8146a(e11.getMessage());
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        m18719d(i10, i11, intent);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
