package p578v1;

import android.text.TextUtils;
import com.facebook.C4322M;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;
import p430j3.C7754a;

/* JADX INFO: renamed from: v1.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9212j {

    /* JADX INFO: renamed from: a */
    public static final C9212j f34600a = new C9212j();

    private C9212j() {
    }

    /* JADX INFO: renamed from: a */
    public static final File m39578a() {
        if (C7754a.m33777c(C9212j.class)) {
            return null;
        }
        try {
            File file = new File(C4322M.m19014m().getFilesDir(), "facebook_ml/");
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9212j.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Map m39579c(File file) {
        Map map;
        Map map2 = null;
        if (C7754a.m33777c(C9212j.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(file, "file");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                int iAvailable = fileInputStream.available();
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                byte[] bArr = new byte[iAvailable];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                if (iAvailable < 4) {
                    return null;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i10 = byteBufferWrap.getInt();
                int i11 = i10 + 4;
                if (iAvailable < i11) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(new String(bArr, 4, i10, Charsets.UTF_8));
                JSONArray jSONArrayNames = jSONObject.names();
                int length = jSONArrayNames.length();
                String[] strArr = new String[length];
                for (int i12 = 0; i12 < length; i12++) {
                    strArr[i12] = jSONArrayNames.getString(i12);
                }
                AbstractC7967j.m34426v(strArr);
                HashMap map3 = new HashMap();
                int i13 = 0;
                while (i13 < length) {
                    String str = strArr[i13];
                    if (str == null) {
                        map = map2;
                    } else {
                        JSONArray jSONArray = jSONObject.getJSONArray(str);
                        int length2 = jSONArray.length();
                        int[] iArr = new int[length2];
                        int i14 = 1;
                        map = map2;
                        for (int i15 = 0; i15 < length2; i15++) {
                            try {
                                int i16 = jSONArray.getInt(i15);
                                iArr[i15] = i16;
                                i14 *= i16;
                            } catch (Exception unused) {
                                return map;
                            } catch (Throwable th) {
                                th = th;
                                C7754a.m33776b(th, C9212j.class);
                                return map;
                            }
                        }
                        int i17 = i14 * 4;
                        int i18 = i11 + i17;
                        if (i18 > iAvailable) {
                            return map;
                        }
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i11, i17);
                        byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                        C9203a c9203a = new C9203a(iArr);
                        byteBufferWrap2.asFloatBuffer().get(c9203a.m39515a(), 0, i14);
                        map3.put(str, c9203a);
                        i11 = i18;
                    }
                    i13++;
                    map2 = map;
                }
                return map3;
            } catch (Exception unused2) {
                return map2;
            }
        } catch (Throwable th2) {
            th = th2;
            map = map2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m39580b(String str) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(str, "str");
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.m34621f(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String strJoin = TextUtils.join(" ", (String[]) new Regex("\\s+").m34837g(str.subSequence(i10, length + 1).toString(), 0).toArray(new String[0]));
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(\" \", strArray)");
            return strJoin;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int[] m39581d(String texts, int i10) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(texts, "texts");
            int[] iArr = new int[i10];
            String strM39580b = m39580b(texts);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
            byte[] bytes = strM39580b.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            for (int i11 = 0; i11 < i10; i11++) {
                if (i11 < bytes.length) {
                    iArr[i11] = bytes[i11] & 255;
                } else {
                    iArr[i11] = 0;
                }
            }
            return iArr;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }
}
