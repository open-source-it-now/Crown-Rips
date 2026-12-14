package com.facebook.reactnative.androidsdk;

import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.C4306C;
import com.facebook.C4326Q;
import com.facebook.C4330V;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.EnumC4332X;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p160N3.InterfaceC1700a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBGraphRequestModule.NAME)
public class FBGraphRequestModule extends ReactContextBaseJavaModule {
    public static final String NAME = "FBGraphRequest";
    private SparseArray<WritableMap> mResponses;

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBGraphRequestModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5023a implements C4330V.a {

        /* JADX INFO: renamed from: a */
        private int f20039a;

        /* JADX INFO: renamed from: b */
        private Callback f20040b;

        public C5023a(int i10, Callback callback) {
            this.f20039a = i10;
            this.f20040b = callback;
        }

        @Override // com.facebook.C4330V.a
        /* JADX INFO: renamed from: a */
        public void mo19156a(C4330V c4330v) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("result", "batch finished executing or timed out");
            this.f20040b.invoke(null, writableMapCreateMap, FBGraphRequestModule.this.mResponses.get(this.f20039a));
            FBGraphRequestModule.this.mResponses.remove(this.f20039a);
        }
    }

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBGraphRequestModule$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5024b implements C4326Q.b {

        /* JADX INFO: renamed from: a */
        private String f20042a;

        /* JADX INFO: renamed from: b */
        private int f20043b;

        public C5024b(int i10, int i11) {
            this.f20042a = String.valueOf(i10);
            this.f20043b = i11;
        }

        @Override // com.facebook.C4326Q.b
        /* JADX INFO: renamed from: a */
        public void mo19030a(C4331W c4331w) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushMap(FBGraphRequestModule.this.buildFacebookRequestError(c4331w.m19158b()));
            writableArrayCreateArray.pushMap(FBGraphRequestModule.this.buildGraphResponse(c4331w));
            ((WritableMap) FBGraphRequestModule.this.mResponses.get(this.f20043b)).putArray(this.f20042a, writableArrayCreateArray);
        }
    }

    public FBGraphRequestModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mResponses = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableMap buildFacebookRequestError(C4306C c4306c) {
        if (c4306c == null) {
            return null;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("requestStatusCode", c4306c.m18953k());
        writableMapCreateMap.putInt("errorCode", c4306c.m18945c());
        writableMapCreateMap.putInt("subErrorCode", c4306c.m18954l());
        if (c4306c.m18947e() != null) {
            writableMapCreateMap.putString("errorType", c4306c.m18947e());
        }
        if (c4306c.m18946d() != null) {
            writableMapCreateMap.putString("errorMessage", c4306c.m18946d());
        }
        if (c4306c.m18949g() != null) {
            writableMapCreateMap.putString("errorUserTitle", c4306c.m18949g());
        }
        if (c4306c.m18948f() != null) {
            writableMapCreateMap.putString("errorUserMessage", c4306c.m18948f());
        }
        if (c4306c.m18952j() != null) {
            writableMapCreateMap.putString("requestResultBody", c4306c.m18952j().toString());
        }
        if (c4306c.m18951i() != null) {
            writableMapCreateMap.putString("requestResult", c4306c.m18951i().toString());
        }
        if (c4306c.m18944b() != null) {
            writableMapCreateMap.putString("batchRequestResult", c4306c.m18944b().toString());
        }
        if (c4306c.m18950h() != null) {
            writableMapCreateMap.putString("exception", c4306c.m18950h().toString());
        }
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableMap buildGraphResponse(C4331W c4331w) {
        return c4331w.m19159c() != null ? convertJSONObject(c4331w.m19159c()) : Arguments.createMap();
    }

    private Bundle buildParameters(ReadableMap readableMap) {
        Bundle bundle = new Bundle();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableMap map = readableMap.getMap(strNextKey);
            if (map.hasKey("string")) {
                bundle.putString(strNextKey, map.getString("string"));
            }
        }
        return bundle;
    }

    private C4326Q buildRequest(ReadableMap readableMap) {
        C4326Q c4326q = new C4326Q();
        c4326q.m19054H(readableMap.getString("graphPath"));
        setConfig(c4326q, readableMap.getMap("config"));
        return c4326q;
    }

    private WritableArray convertJSONArray(JSONArray jSONArray) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                Object obj = jSONArray.get(i10);
                if (obj instanceof JSONObject) {
                    writableArrayCreateArray.pushMap(convertJSONObject((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    writableArrayCreateArray.pushArray(convertJSONArray((JSONArray) obj));
                } else if (obj instanceof String) {
                    writableArrayCreateArray.pushString((String) obj);
                } else if (obj instanceof Integer) {
                    writableArrayCreateArray.pushInt(((Integer) obj).intValue());
                } else if (obj instanceof Boolean) {
                    writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
                } else if (obj instanceof Double) {
                    writableArrayCreateArray.pushDouble(((Double) obj).doubleValue());
                }
            } catch (JSONException unused) {
            }
        }
        return writableArrayCreateArray;
    }

    private WritableMap convertJSONObject(JSONObject jSONObject) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    writableMapCreateMap.putMap(next, convertJSONObject((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    writableMapCreateMap.putArray(next, convertJSONArray((JSONArray) obj));
                } else if (obj instanceof String) {
                    writableMapCreateMap.putString(next, (String) obj);
                } else if (obj instanceof Integer) {
                    writableMapCreateMap.putInt(next, ((Integer) obj).intValue());
                } else if (obj instanceof Boolean) {
                    writableMapCreateMap.putBoolean(next, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Double) {
                    writableMapCreateMap.putDouble(next, ((Double) obj).doubleValue());
                }
            } catch (JSONException unused) {
            }
        }
        return writableMapCreateMap;
    }

    private void setConfig(C4326Q c4326q, ReadableMap readableMap) {
        if (readableMap == null) {
            c4326q.m19050D(C4335a.m19181d());
            return;
        }
        if (readableMap.hasKey("parameters")) {
            c4326q.m19056J(buildParameters(readableMap.getMap("parameters")));
        }
        if (readableMap.hasKey("httpMethod")) {
            c4326q.m19055I(EnumC4332X.valueOf(readableMap.getString("httpMethod")));
        }
        if (readableMap.hasKey("version")) {
            c4326q.m19058L(readableMap.getString("version"));
        }
        if (readableMap.hasKey("accessToken")) {
            c4326q.m19050D(new C4335a(readableMap.getString("accessToken"), C4335a.m19181d().m19185c(), C4335a.m19181d().m19195n(), null, null, null, null, null, null, null));
        } else {
            c4326q.m19050D(C4335a.m19181d());
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void start(ReadableArray readableArray, int i10, Callback callback) {
        int i11;
        int i12;
        C4330V c4330v = new C4330V();
        synchronized (this) {
            i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (this.mResponses.get(i12) == null) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            this.mResponses.put(i12, Arguments.createMap());
        }
        for (i11 = 0; i11 < readableArray.size(); i11++) {
            C4326Q c4326qBuildRequest = buildRequest(readableArray.getMap(i11));
            c4326qBuildRequest.m19051E(new C5024b(i11, i12));
            c4330v.add(c4326qBuildRequest);
        }
        c4330v.m19137E(i10);
        c4330v.m19140d(new C5023a(i12, callback));
        c4330v.m19143i();
    }
}
