package okhttp3.internal.http;

import com.google.android.gms.common.internal.ImagesContract;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.C8549h;
import okio.C8552k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\u001f\"\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006&"}, m34231d2 = {"Lokhttp3/Headers;", "", "headerName", "", "Lokhttp3/Challenge;", "parseChallenges", "(Lokhttp3/Headers;Ljava/lang/String;)Ljava/util/List;", "Lokio/h;", "", "result", "", "readChallengeHeader", "(Lokio/h;Ljava/util/List;)V", "", "skipCommasAndWhitespace", "(Lokio/h;)Z", "", "prefix", "startsWith", "(Lokio/h;B)Z", "readQuotedString", "(Lokio/h;)Ljava/lang/String;", "readToken", "Lokhttp3/CookieJar;", "Lokhttp3/HttpUrl;", ImagesContract.URL, "headers", "receiveHeaders", "(Lokhttp3/CookieJar;Lokhttp3/HttpUrl;Lokhttp3/Headers;)V", "Lokhttp3/Response;", "promisesBody", "(Lokhttp3/Response;)Z", "response", "hasBody", "Lokio/k;", "QUOTED_STRING_DELIMITERS", "Lokio/k;", "TOKEN_DELIMITERS", "okhttp"}, m34232k = 2, m34233mv = {1, 6, 0}, m34235xi = 48)
public final class HttpHeaders {
    private static final C8552k QUOTED_STRING_DELIMITERS;
    private static final C8552k TOKEN_DELIMITERS;

    static {
        C8552k.a aVar = C8552k.f32288d;
        QUOTED_STRING_DELIMITERS = aVar.m37022g("\"\\");
        TOKEN_DELIMITERS = aVar.m37022g("\t ,=");
    }

    public static final boolean hasBody(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return promisesBody(response);
    }

    public static final List<Challenge> parseChallenges(Headers headers, String headerName) {
        Intrinsics.checkNotNullParameter(headers, "<this>");
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            if (StringsKt.m35022w(headerName, headers.name(i10), true)) {
                try {
                    readChallengeHeader(new C8549h().mo36947B0(headers.value(i10)), arrayList);
                } catch (EOFException e10) {
                    Platform.INSTANCE.get().log("Unable to parse challenge", 5, e10);
                }
            }
            i10 = i11;
        }
        return arrayList;
    }

    public static final boolean promisesBody(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        if (Intrinsics.m34617b(response.request().method(), "HEAD")) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && Util.headersContentLength(response) == -1 && !StringsKt.m35022w("chunked", Response.header$default(response, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x007b A[EDGE_INSN: B:59:0x007b->B:28:0x007b BREAK  A[LOOP:2: B:22:0x0068->B:49:0x00bb], SYNTHETIC] */
    private static final void readChallengeHeader(C8549h c8549h, List<Challenge> list) throws EOFException {
        String token;
        while (true) {
            String token2 = null;
            while (true) {
                if (token2 == null) {
                    skipCommasAndWhitespace(c8549h);
                    token2 = readToken(c8549h);
                    if (token2 == null) {
                        return;
                    }
                }
                boolean zSkipCommasAndWhitespace = skipCommasAndWhitespace(c8549h);
                String token3 = readToken(c8549h);
                if (token3 == null) {
                    if (c8549h.mo36864b0()) {
                        list.add(new Challenge(token2, (Map<String, String>) AbstractC7944L.m34333i()));
                        return;
                    }
                    return;
                }
                int iSkipAll = Util.skipAll(c8549h, (byte) 61);
                boolean zSkipCommasAndWhitespace2 = skipCommasAndWhitespace(c8549h);
                if (zSkipCommasAndWhitespace || !(zSkipCommasAndWhitespace2 || c8549h.mo36864b0())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iSkipAll2 = iSkipAll + Util.skipAll(c8549h, (byte) 61);
                    while (true) {
                        if (token3 == null) {
                            token3 = readToken(c8549h);
                            if (skipCommasAndWhitespace(c8549h)) {
                                break;
                            }
                            iSkipAll2 = Util.skipAll(c8549h, (byte) 61);
                            if (iSkipAll2 == 0) {
                                break;
                            }
                            if (iSkipAll2 <= 1 || skipCommasAndWhitespace(c8549h)) {
                                return;
                            }
                            if (startsWith(c8549h, (byte) 34)) {
                                token = readQuotedString(c8549h);
                            } else {
                                token = readToken(c8549h);
                            }
                            if (token != null || ((String) linkedHashMap.put(token3, token)) != null) {
                                return;
                            }
                            if (skipCommasAndWhitespace(c8549h) && !c8549h.mo36864b0()) {
                                return;
                            } else {
                                token3 = null;
                            }
                        } else {
                            if (iSkipAll2 == 0) {
                                break;
                                break;
                            }
                            if (iSkipAll2 <= 1) {
                                return;
                            }
                            if (startsWith(c8549h, (byte) 34)) {
                                token = readQuotedString(c8549h);
                            } else {
                                token = readToken(c8549h);
                            }
                            if (token != null) {
                                return;
                            }
                            if (skipCommasAndWhitespace(c8549h)) {
                            }
                            token3 = null;
                        }
                    }
                    list.add(new Challenge(token2, linkedHashMap));
                    token2 = token3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, Intrinsics.m34628m(token3, StringsKt.m35005A("=", iSkipAll)));
                    Intrinsics.checkNotNullExpressionValue(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    list.add(new Challenge(token2, (Map<String, String>) mapSingletonMap));
                }
            }
        }
    }

    private static final String readQuotedString(C8549h c8549h) throws EOFException {
        if (c8549h.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C8549h c8549h2 = new C8549h();
        while (true) {
            long jMo36873k0 = c8549h.mo36873k0(QUOTED_STRING_DELIMITERS);
            if (jMo36873k0 == -1) {
                return null;
            }
            if (c8549h.m36950F(jMo36873k0) == 34) {
                c8549h2.write(c8549h, jMo36873k0);
                c8549h.readByte();
                return c8549h2.mo36875l1();
            }
            if (c8549h.size() == jMo36873k0 + 1) {
                return null;
            }
            c8549h2.write(c8549h, jMo36873k0);
            c8549h.readByte();
            c8549h2.write(c8549h, 1L);
        }
    }

    private static final String readToken(C8549h c8549h) {
        long jMo36873k0 = c8549h.mo36873k0(TOKEN_DELIMITERS);
        if (jMo36873k0 == -1) {
            jMo36873k0 = c8549h.size();
        }
        if (jMo36873k0 != 0) {
            return c8549h.m36952I1(jMo36873k0);
        }
        return null;
    }

    public static final void receiveHeaders(CookieJar cookieJar, HttpUrl url, Headers headers) {
        Intrinsics.checkNotNullParameter(cookieJar, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.INSTANCE.parseAll(url, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(url, all);
    }

    private static final boolean skipCommasAndWhitespace(C8549h c8549h) throws EOFException {
        boolean z10 = false;
        while (!c8549h.mo36864b0()) {
            byte bM36950F = c8549h.m36950F(0L);
            if (bM36950F == 44) {
                c8549h.readByte();
                z10 = true;
            } else {
                if (bM36950F != 32 && bM36950F != 9) {
                    break;
                }
                c8549h.readByte();
            }
        }
        return z10;
    }

    private static final boolean startsWith(C8549h c8549h, byte b10) {
        return !c8549h.mo36864b0() && c8549h.m36950F(0L) == b10;
    }
}
