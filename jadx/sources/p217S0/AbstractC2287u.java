package p217S0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.support.v4.media.session.AbstractC3267b;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.AbstractC8560s;
import okio.InterfaceC8538F;
import okio.InterfaceC8551j;
import p289Y0.C2902c;
import p289Y0.C2906g;
import p351d1.AbstractC6002w;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6418p;

/* JADX INFO: renamed from: S0.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2287u {

    /* JADX INFO: renamed from: a */
    private static final Map f7838a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Set f7839b = new HashSet();

    /* JADX INFO: renamed from: c */
    private static final byte[] f7840c = {80, 75, 3, 4};

    /* JADX INFO: renamed from: d */
    private static final byte[] f7841d = {31, -117, 8};

    /* JADX INFO: renamed from: A */
    public static C2258U m8912A(Context context, int i10, String str) {
        C2277k c2277kM11371a = str == null ? null : C2906g.m11370b().m11371a(str);
        if (c2277kM11371a != null) {
            return new C2258U(c2277kM11371a);
        }
        try {
            InterfaceC8551j interfaceC8551jM37040d = AbstractC8560s.m37040d(AbstractC8560s.m37046j(context.getResources().openRawResource(i10)));
            if (m8922K(interfaceC8551jM37040d).booleanValue()) {
                return m8917F(context, new ZipInputStream(interfaceC8551jM37040d.mo36853C()), str);
            }
            if (!m8920I(interfaceC8551jM37040d).booleanValue()) {
                return m8945t(AbstractC6100c.m25861h(interfaceC8551jM37040d), str);
            }
            try {
                return m8943r(new GZIPInputStream(interfaceC8551jM37040d.mo36853C()), str);
            } catch (IOException e10) {
                return new C2258U((Throwable) e10);
            }
        } catch (Resources.NotFoundException e11) {
            return new C2258U((Throwable) e11);
        }
    }

    /* JADX INFO: renamed from: B */
    public static C2260W m8913B(Context context, String str) {
        return m8914C(context, str, "url_" + str);
    }

    /* JADX INFO: renamed from: C */
    public static C2260W m8914C(final Context context, final String str, final String str2) {
        return m8935j(str2, new Callable() { // from class: S0.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2287u.m8928c(context, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: D */
    public static C2260W m8915D(final Context context, final ZipInputStream zipInputStream, final String str) {
        return m8935j(str, new Callable() { // from class: S0.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2287u.m8917F(context, zipInputStream, str);
            }
        }, new Runnable() { // from class: S0.p
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6418p.m27373c(zipInputStream);
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public static C2260W m8916E(ZipInputStream zipInputStream, String str) {
        return m8915D(null, zipInputStream, str);
    }

    /* JADX INFO: renamed from: F */
    public static C2258U m8917F(Context context, ZipInputStream zipInputStream, String str) {
        return m8918G(context, zipInputStream, str, true);
    }

    /* JADX INFO: renamed from: G */
    public static C2258U m8918G(Context context, ZipInputStream zipInputStream, String str, boolean z10) {
        try {
            return m8919H(context, zipInputStream, str);
        } finally {
            if (z10) {
                AbstractC6418p.m27373c(zipInputStream);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x014b A[Catch: IOException -> 0x02b0, TryCatch #4 {IOException -> 0x02b0, blocks: (B:7:0x0019, B:9:0x001f, B:12:0x0028, B:14:0x0034, B:75:0x017b, B:15:0x0039, B:17:0x0045, B:18:0x004a, B:20:0x0056, B:21:0x006f, B:24:0x0079, B:26:0x0081, B:28:0x0089, B:31:0x0093, B:33:0x009b, B:36:0x00a4, B:37:0x00a9, B:39:0x00bb, B:41:0x00dc, B:70:0x0141, B:72:0x014b, B:73:0x0168, B:69:0x0120, B:74:0x016c, B:5:0x000f, B:42:0x00e5, B:53:0x0106, B:68:0x011f, B:67:0x011c, B:64:0x0117, B:43:0x00ea, B:52:0x0103, B:63:0x0116, B:62:0x0113), top: B:131:0x000f, inners: #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x014b, please report this as an issue */
    /* JADX INFO: renamed from: H */
    private static C2258U m8919H(Context context, ZipInputStream zipInputStream, String str) {
        C2277k c2277kM11371a;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c2277kM11371a = null;
        } else {
            try {
                c2277kM11371a = C2906g.m11370b().m11371a(str);
            } catch (IOException e10) {
                return new C2258U((Throwable) e10);
            }
        }
        if (c2277kM11371a != null) {
            return new C2258U(c2277kM11371a);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C2277k c2277k = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                c2277k = (C2277k) m8947v(AbstractC6100c.m25861h(AbstractC8560s.m37040d(AbstractC8560s.m37046j(zipInputStream))), null, false).m8818b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new C2258U((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = zipInputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i10);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                AbstractC6407e.m27306c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                            }
                            map2.put(str3, typefaceCreateFromFile);
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    AbstractC6407e.m27307d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                    Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        AbstractC6407e.m27306c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile2);
                    nextEntry = zipInputStream.getNextEntry();
                }
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c2277k == null) {
            return new C2258U((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            C2253O c2253oM8936k = m8936k(c2277k, (String) entry.getKey());
            if (c2253oM8936k != null) {
                c2253oM8936k.m8811g(AbstractC6418p.m27383m((Bitmap) entry.getValue(), c2253oM8936k.m8810f(), c2253oM8936k.m8808d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z10 = false;
            for (C2902c c2902c : c2277k.m8896g().values()) {
                if (c2902c.m11353a().equals(entry2.getKey())) {
                    c2902c.m11357e((Typeface) entry2.getValue());
                    z10 = true;
                }
            }
            if (!z10) {
                AbstractC6407e.m27306c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it = c2277k.m8899j().entrySet().iterator();
            while (it.hasNext()) {
                C2253O c2253o = (C2253O) ((Map.Entry) it.next()).getValue();
                if (c2253o == null) {
                    return null;
                }
                String strM8807c = c2253o.m8807c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strM8807c.startsWith("data:") && strM8807c.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strM8807c.substring(strM8807c.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            c2253o.m8811g(AbstractC6418p.m27383m(bitmapDecodeByteArray, c2253o.m8810f(), c2253o.m8808d()));
                        }
                    } catch (IllegalArgumentException e11) {
                        AbstractC6407e.m27307d("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C2906g.m11370b().m11372c(str, c2277k);
        }
        return new C2258U(c2277k);
    }

    /* JADX INFO: renamed from: I */
    private static Boolean m8920I(InterfaceC8551j interfaceC8551j) {
        return m8923L(interfaceC8551j, f7841d);
    }

    /* JADX INFO: renamed from: J */
    private static boolean m8921J(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: K */
    private static Boolean m8922K(InterfaceC8551j interfaceC8551j) {
        return m8923L(interfaceC8551j, f7840c);
    }

    /* JADX INFO: renamed from: L */
    private static Boolean m8923L(InterfaceC8551j interfaceC8551j, byte[] bArr) {
        try {
            InterfaceC8551j interfaceC8551jPeek = interfaceC8551j.peek();
            for (byte b10 : bArr) {
                if (interfaceC8551jPeek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            interfaceC8551jPeek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            AbstractC6407e.m27305b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: M */
    private static void m8924M(boolean z10) {
        ArrayList arrayList = new ArrayList(f7839b);
        if (arrayList.size() <= 0) {
            return;
        }
        AbstractC3267b.m12643a(arrayList.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: N */
    private static String m8925N(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(m8921J(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8927b(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map map = f7838a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m8924M(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C2258U m8928c(Context context, String str, String str2) {
        C2258U c2258uM18373c = AbstractC2271e.m8856j(context).m18373c(context, str, str2);
        if (str2 != null && c2258uM18373c.m8818b() != null) {
            C2906g.m11370b().m11372c(str2, (C2277k) c2258uM18373c.m8818b());
        }
        return c2258uM18373c;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C2258U m8929d(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m8912A(context, i10, str);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m8934i(String str, AtomicBoolean atomicBoolean, C2277k c2277k) {
        Map map = f7838a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m8924M(true);
        }
    }

    /* JADX INFO: renamed from: j */
    private static C2260W m8935j(final String str, Callable callable, Runnable runnable) {
        C2277k c2277kM11371a = str == null ? null : C2906g.m11370b().m11371a(str);
        C2260W c2260w = c2277kM11371a != null ? new C2260W(c2277kM11371a) : null;
        if (str != null) {
            Map map = f7838a;
            if (map.containsKey(str)) {
                c2260w = (C2260W) map.get(str);
            }
        }
        if (c2260w != null) {
            if (runnable != null) {
                runnable.run();
            }
            return c2260w;
        }
        C2260W c2260w2 = new C2260W(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c2260w2.m8827d(new InterfaceC2254P() { // from class: S0.r
                @Override // p217S0.InterfaceC2254P
                public final void onResult(Object obj) {
                    AbstractC2287u.m8934i(str, atomicBoolean, (C2277k) obj);
                }
            });
            c2260w2.m8826c(new InterfaceC2254P() { // from class: S0.s
                @Override // p217S0.InterfaceC2254P
                public final void onResult(Object obj) {
                    AbstractC2287u.m8927b(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = f7838a;
                map2.put(str, c2260w2);
                if (map2.size() == 1) {
                    m8924M(false);
                }
            }
        }
        return c2260w2;
    }

    /* JADX INFO: renamed from: k */
    private static C2253O m8936k(C2277k c2277k, String str) {
        for (C2253O c2253o : c2277k.m8899j().values()) {
            if (c2253o.m8807c().equals(str)) {
                return c2253o;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static C2260W m8937l(Context context, String str) {
        return m8938m(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: m */
    public static C2260W m8938m(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m8935j(str2, new Callable() { // from class: S0.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2287u.m8940o(applicationContext, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: n */
    public static C2258U m8939n(Context context, String str) {
        return m8940o(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: o */
    public static C2258U m8940o(Context context, String str, String str2) {
        C2277k c2277kM11371a = str2 == null ? null : C2906g.m11370b().m11371a(str2);
        if (c2277kM11371a != null) {
            return new C2258U(c2277kM11371a);
        }
        try {
            return m8941p(context, context.getAssets().open(str), str2);
        } catch (IOException e10) {
            return new C2258U((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public static C2258U m8941p(Context context, InputStream inputStream, String str) {
        C2277k c2277kM11371a = str == null ? null : C2906g.m11370b().m11371a(str);
        if (c2277kM11371a != null) {
            return new C2258U(c2277kM11371a);
        }
        try {
            InterfaceC8551j interfaceC8551jM37040d = AbstractC8560s.m37040d(AbstractC8560s.m37046j(inputStream));
            if (m8922K(interfaceC8551jM37040d).booleanValue()) {
                return m8917F(context, new ZipInputStream(interfaceC8551jM37040d.mo36853C()), str);
            }
            return m8920I(interfaceC8551jM37040d).booleanValue() ? m8943r(new GZIPInputStream(interfaceC8551jM37040d.mo36853C()), str) : m8945t(AbstractC6100c.m25861h(interfaceC8551jM37040d), str);
        } catch (IOException e10) {
            return new C2258U((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public static C2260W m8942q(final InputStream inputStream, final String str) {
        return m8935j(str, new Callable() { // from class: S0.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2287u.m8943r(inputStream, str);
            }
        }, new Runnable() { // from class: S0.n
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6418p.m27373c(inputStream);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static C2258U m8943r(InputStream inputStream, String str) {
        return m8944s(inputStream, str, true);
    }

    /* JADX INFO: renamed from: s */
    public static C2258U m8944s(InputStream inputStream, String str, boolean z10) {
        return m8948w(AbstractC8560s.m37046j(inputStream), str, z10);
    }

    /* JADX INFO: renamed from: t */
    public static C2258U m8945t(AbstractC6100c abstractC6100c, String str) {
        return m8946u(abstractC6100c, str, true);
    }

    /* JADX INFO: renamed from: u */
    public static C2258U m8946u(AbstractC6100c abstractC6100c, String str, boolean z10) {
        return m8947v(abstractC6100c, str, z10);
    }

    /* JADX INFO: renamed from: v */
    private static C2258U m8947v(AbstractC6100c abstractC6100c, String str, boolean z10) {
        try {
            C2277k c2277kM11371a = str == null ? null : C2906g.m11370b().m11371a(str);
            if (c2277kM11371a != null) {
                return new C2258U(c2277kM11371a);
            }
            C2277k c2277kM25513a = AbstractC6002w.m25513a(abstractC6100c);
            if (str != null) {
                C2906g.m11370b().m11372c(str, c2277kM25513a);
            }
            return new C2258U(c2277kM25513a);
        } catch (Exception e10) {
            return new C2258U((Throwable) e10);
        } finally {
            if (z10) {
                AbstractC6418p.m27373c(abstractC6100c);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static C2258U m8948w(InterfaceC8538F interfaceC8538F, String str, boolean z10) {
        return m8947v(AbstractC6100c.m25861h(AbstractC8560s.m37040d(interfaceC8538F)), str, z10);
    }

    /* JADX INFO: renamed from: x */
    public static C2260W m8949x(Context context, int i10) {
        return m8950y(context, i10, m8925N(context, i10));
    }

    /* JADX INFO: renamed from: y */
    public static C2260W m8950y(Context context, final int i10, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m8935j(str, new Callable() { // from class: S0.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2287u.m8929d(weakReference, applicationContext, i10, str);
            }
        }, null);
    }

    /* JADX INFO: renamed from: z */
    public static C2258U m8951z(Context context, int i10) {
        return m8912A(context, i10, m8925N(context, i10));
    }
}
