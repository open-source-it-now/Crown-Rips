package p256V3;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okio.C8549h;
import p124K3.C1212b;

/* JADX INFO: renamed from: V3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2647e {

    /* JADX INFO: renamed from: a */
    public static final C2647e f9364a = new C2647e();

    private C2647e() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m10238a(RequestBody requestBody) {
        List<MultipartBody.Part> listM40498deprecated_parts;
        RequestBody requestBodyM10258b;
        if (requestBody == null) {
            return null;
        }
        C2650h c2650h = requestBody instanceof C2650h ? (C2650h) requestBody : null;
        if (c2650h != null && (requestBodyM10258b = c2650h.m10258b()) != null) {
            requestBody = requestBodyM10258b;
        }
        if (requestBody.isOneShot()) {
            return "[Preview unavailable]";
        }
        if ((requestBody instanceof MultipartBody) && ((listM40498deprecated_parts = ((MultipartBody) requestBody).m40498deprecated_parts()) == null || !listM40498deprecated_parts.isEmpty())) {
            Iterator<T> it = listM40498deprecated_parts.iterator();
            while (it.hasNext()) {
                if (((MultipartBody.Part) it.next()).getBody().isOneShot()) {
                    return "[Preview unavailable]";
                }
            }
        }
        try {
            C8549h c8549h = new C8549h();
            requestBody.writeTo(c8549h);
            long jM36977c = c8549h.m36977c();
            if (jM36977c <= 524288) {
                return c8549h.mo36875l1();
            }
            return c8549h.m36952I1(524288L) + "... (truncated, " + jM36977c + " bytes total)";
        } catch (IOException unused) {
            return "[Preview unavailable]";
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Map m10239b(Headers headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM40467deprecated_size = headers.m40467deprecated_size();
        for (int i10 = 0; i10 < iM40467deprecated_size; i10++) {
            String strName = headers.name(i10);
            if (linkedHashMap.containsKey(strName)) {
                linkedHashMap.put(strName, linkedHashMap.get(strName) + ", " + headers.value(i10));
            } else {
                linkedHashMap.put(strName, headers.value(i10));
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: c */
    public static final void m10240c(String devToolsRequestId, String requestUrl, String requestMethod, Map requestHeaders, String str, long j10) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        if (C1212b.m4560s()) {
            if (str == null) {
                str = "";
            }
            InspectorNetworkReporter.reportRequestStart(devToolsRequestId, requestUrl, requestMethod, requestHeaders, str, j10);
            InspectorNetworkReporter.reportConnectionTiming(devToolsRequestId, requestHeaders);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m10241d(ReactApplicationContext reactApplicationContext, int i10, String devToolsRequestId, WritableMap data, byte[] rawData) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        if (C1212b.m4560s()) {
            String strEncodeToString = Base64.encodeToString(rawData, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            InspectorNetworkReporter.maybeStoreResponseBody(devToolsRequestId, strEncodeToString, true);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i10);
            writableArrayCreateArray.pushMap(data);
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m10242e(ReactApplicationContext reactApplicationContext, int i10, String devToolsRequestId, String str, String responseType) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        if (C1212b.m4560s()) {
            InspectorNetworkReporter.maybeStoreResponseBody(devToolsRequestId, str == null ? "" : str, Intrinsics.m34617b(responseType, "base64"));
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add(str);
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m10243f(ReactApplicationContext reactApplicationContext, int i10, long j10, long j11) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add((int) j10);
            readableArrayBuilder.add((int) j11);
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkDataProgress", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m10244g(ReactApplicationContext reactApplicationContext, int i10, long j10, long j11) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add((int) j10);
            readableArrayBuilder.add((int) j11);
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didSendNetworkData", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m10245h(ReactApplicationContext reactApplicationContext, int i10, String devToolsRequestId, String str, long j10, long j11) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        if (C1212b.m4560s() && str != null) {
            InspectorNetworkReporter.reportDataReceived(devToolsRequestId, str);
            InspectorNetworkReporter.maybeStoreResponseBodyIncremental(devToolsRequestId, str);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add(str);
            readableArrayBuilder.add((int) j10);
            readableArrayBuilder.add((int) j11);
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkIncrementalData", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m10246i(ReactApplicationContext reactApplicationContext, int i10, String devToolsRequestId, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        if (C1212b.m4560s()) {
            InspectorNetworkReporter.reportRequestFailed(devToolsRequestId, false);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add(str);
            if (Intrinsics.m34617b(th != null ? th.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m10247j(ReactApplicationContext reactApplicationContext, int i10, String devToolsRequestId, long j10) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        if (C1212b.m4560s()) {
            InspectorNetworkReporter.reportResponseEnd(devToolsRequestId, j10);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.addNull();
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m10248k(ReactApplicationContext reactApplicationContext, int i10, String devToolsRequestId, String str, int i11, Map headers, long j10) {
        int i12;
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Bundle bundle = new Bundle();
        for (Map.Entry entry : headers.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (C1212b.m4560s()) {
            i12 = i11;
            InspectorNetworkReporter.reportResponseStart(devToolsRequestId, str == null ? "" : str, i12, headers, j10);
        } else {
            i12 = i11;
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i10);
            writableArrayCreateArray.pushInt(i12);
            writableArrayCreateArray.pushMap(Arguments.fromBundle(bundle));
            writableArrayCreateArray.pushString(str);
            Unit unit = Unit.f30640a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkResponse", writableArrayCreateArray);
        }
    }
}
