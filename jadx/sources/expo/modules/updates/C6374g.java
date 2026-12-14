package expo.modules.updates;

import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import expo.modules.updates.C6374g;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p200Q7.C2076a;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;
import p573u8.AbstractC9154i;

/* JADX INFO: renamed from: expo.modules.updates.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6374g {

    /* JADX INFO: renamed from: a */
    public static final C6374g f24218a = new C6374g();

    /* JADX INFO: renamed from: b */
    private static final String f24219b = C6374g.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static final char[] f24220c;

    /* JADX INFO: renamed from: d */
    private static final Lazy f24221d;

    /* JADX INFO: renamed from: expo.modules.updates.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24222a;

        static {
            int[] iArr = new int[C6360d.a.values().length];
            try {
                iArr[C6360d.a.f24190a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C6360d.a.f24191b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C6360d.a.f24192c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C6360d.a.f24193d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24222a = iArr;
        }
    }

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        f24220c = charArray;
        f24221d = AbstractC8202g.m35228a(new Function0() { // from class: M7.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6374g.m27262b();
            }
        });
    }

    private C6374g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Pattern m27262b() {
        return Pattern.compile(";\\s*(?:\\s*([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)\\s*=\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?\\s*");
    }

    /* JADX INFO: renamed from: f */
    private final Pattern m27263f() {
        Object value = f24221d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Pattern) value;
    }

    /* JADX INFO: renamed from: c */
    public final String m27264c(C2076a asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        String strM8011e = asset.m8011e();
        if (asset.m8016j() != null) {
            return asset.m8016j() + strM8011e;
        }
        return "asset-" + new Date().getTime() + "-" + new Random().nextInt() + strM8011e;
    }

    /* JADX INFO: renamed from: d */
    public final Map m27265d(String stringifiedJSON) throws Exception {
        Intrinsics.checkNotNullParameter(stringifiedJSON, "stringifiedJSON");
        JSONObject jSONObject = new JSONObject(stringifiedJSON);
        Iterator<String> itKeys = jSONObject.keys();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put(next, (String) obj);
            } catch (ClassCastException unused) {
                throw new Exception("The values in the JSON object must be strings");
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public final File m27266e(Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getFilesDir(), ".expo-internal");
        if (file.exists()) {
            if (file.isFile()) {
                throw new Exception("File already exists at the location of the Updates Directory: " + file + " ; aborting");
            }
        } else if (!file.mkdir()) {
            throw new Exception("Failed to create Updates Directory: mkdir() returned false");
        }
        return file;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m27267g(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        if (filename.length() > 0 && !Intrinsics.m34617b(filename, ".") && !Intrinsics.m34617b(filename, "..")) {
            for (int i10 = 0; i10 < filename.length(); i10++) {
                char cCharAt = filename.charAt(i10);
                if (cCharAt != '/' && cCharAt != '\\' && cCharAt != 0) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m27268h(File source, File destination) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (!source.exists()) {
            throw new IOException("File download was successful, but temp file " + source.getAbsolutePath() + " does not exist");
        }
        if (source.renameTo(destination)) {
            return;
        }
        Log.w(f24219b, "Atomic rename of " + source.getAbsolutePath() + " to " + destination.getAbsolutePath() + " failed; falling back to copy");
        try {
            AbstractC9154i.m39344r(source, destination, true, 0, 4, null);
        } catch (Exception e10) {
            throw new IOException("File download was successful, but an exception occurred: " + e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m27269i(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Matcher matcher = m27263f().matcher(str);
        int iC0 = StringsKt.m34888c0(str, ';', 0, false, 6, null);
        while (iC0 < str.length()) {
            matcher.region(iC0, str.length());
            if (!matcher.lookingAt()) {
                String strSubstring = str.substring(iC0);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + strSubstring + "\" for: \"" + str + "\"").toString());
            }
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                iC0 = matcher.end();
            } else {
                String strGroup2 = matcher.group(2);
                if (strGroup2 == null) {
                    strGroup2 = matcher.group(3);
                } else if (StringsKt.m35015K(strGroup2, "'", false, 2, null) && StringsKt.m35021v(strGroup2, "'", false, 2, null) && strGroup2.length() > 2) {
                    strGroup2 = strGroup2.substring(1, strGroup2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strGroup2, "substring(...)");
                }
                if (!linkedHashMap.containsKey(strGroup)) {
                    linkedHashMap.put(strGroup, strGroup2);
                }
                iC0 = matcher.end();
            }
        }
        return (String) linkedHashMap.get(AppMeasurementSdk.ConditionalUserProperty.NAME);
    }

    /* JADX INFO: renamed from: j */
    public final Date m27270j(String dateString) throws ParseException {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'X'", Locale.US).parse(dateString);
            Intrinsics.m34620e(date, "null cannot be cast to non-null type java.util.Date");
            return date;
        } catch (Exception unused) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date2 = simpleDateFormat.parse(dateString);
            Intrinsics.m34620e(date2, "null cannot be cast to non-null type java.util.Date");
            return date2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final byte[] m27271k(File file) throws NoSuchAlgorithmException, IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            byte[] bArr = new byte[8192];
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                DigestInputStream digestInputStream = new DigestInputStream(fileInputStream, MessageDigest.getInstance("SHA-256"));
                do {
                    try {
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(digestInputStream, th);
                            throw th2;
                        }
                    }
                } while (digestInputStream.read(bArr) != -1);
                byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                AbstractC9148c.m39313a(digestInputStream, null);
                AbstractC9148c.m39313a(fileInputStream, null);
                return bArrDigest;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9148c.m39313a(fileInputStream, th3);
                    throw th4;
                }
            }
        } catch (IOException e10) {
            Log.e(f24219b, "Failed to checksum file via SHA-256: " + file, e10);
            throw e10;
        } catch (NoSuchAlgorithmException e11) {
            Log.e(f24219b, "Failed to checksum file via SHA-256: " + file, e11);
            throw e11;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m27272l(C6360d updatesConfiguration, C2766g logger, Context context) {
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = a.f24222a[updatesConfiguration.m27149e().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    return true;
                }
                throw new C8206k();
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                logger.m10733f("Could not determine active network connection is metered; not checking for updates", new Exception("Null ConnectivityManager system service"), EnumC2761b.Unknown);
                return false;
            }
            if (!connectivityManager.isActiveNetworkMetered()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final String m27273m(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        String strEncodeToString = Base64.encodeToString(bytes, 11);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: renamed from: n */
    public final byte[] m27274n(InputStream inputStream, File destination, String str) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(destination, "destination");
        DigestInputStream digestInputStream = new DigestInputStream(inputStream, MessageDigest.getInstance("SHA-256"));
        try {
            File file = new File(destination.getAbsolutePath() + ".tmp");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        AbstractC9147b.m39311b(digestInputStream, fileOutputStream, 0, 2, null);
                        fileOutputStream.getFD().sync();
                        Unit unit = Unit.f30640a;
                        AbstractC9148c.m39313a(fileOutputStream, null);
                        AbstractC9148c.m39313a(digestInputStream, null);
                        byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
                        C6374g c6374g = f24218a;
                        Intrinsics.m34619d(bArrDigest);
                        String strM27273m = c6374g.m27273m(bArrDigest);
                        if (str != null && !Intrinsics.m34617b(str, strM27273m)) {
                            throw new IOException("File download was successful but base64url-encoded SHA-256 did not match expected; expected: " + str + "; actual: " + strM27273m);
                        }
                        c6374g.m27268h(file, destination);
                        file.delete();
                        AbstractC9148c.m39313a(digestInputStream, null);
                        return bArrDigest;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC9148c.m39313a(digestInputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                file.delete();
                throw th5;
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC9148c.m39313a(digestInputStream, th6);
                throw th7;
            }
        }
    }
}
