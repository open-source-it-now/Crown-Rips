package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.Charset;
import p144M.AbstractC1451b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    static final PorterDuff.Mode f13993k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f13994a;

    /* JADX INFO: renamed from: b */
    Object f13995b;

    /* JADX INFO: renamed from: c */
    public byte[] f13996c;

    /* JADX INFO: renamed from: d */
    public Parcelable f13997d;

    /* JADX INFO: renamed from: e */
    public int f13998e;

    /* JADX INFO: renamed from: f */
    public int f13999f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f14000g;

    /* JADX INFO: renamed from: h */
    PorterDuff.Mode f14001h;

    /* JADX INFO: renamed from: i */
    public String f14002i;

    /* JADX INFO: renamed from: j */
    public String f14003j;

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3558a {
        /* JADX INFO: renamed from: a */
        static int m14635a(Object obj) {
            return C3560c.m14641a(obj);
        }

        /* JADX INFO: renamed from: b */
        static String m14636b(Object obj) {
            return C3560c.m14642b(obj);
        }

        /* JADX INFO: renamed from: c */
        static int m14637c(Object obj) {
            return C3560c.m14643c(obj);
        }

        /* JADX INFO: renamed from: d */
        static Uri m14638d(Object obj) {
            return C3560c.m14644d(obj);
        }

        /* JADX INFO: renamed from: e */
        static Icon m14639e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f13994a) {
                case -1:
                    return (Icon) iconCompat.f13995b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f13995b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m14627f(), iconCompat.f13998e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f13995b, iconCompat.f13998e, iconCompat.f13999f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f13995b);
                    break;
                case 5:
                    iconCreateWithBitmap = C3559b.m14640a((Bitmap) iconCompat.f13995b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = C3561d.m14645a(iconCompat.m14629h());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m14629h());
                        }
                        InputStream inputStreamM14630i = iconCompat.m14630i(context);
                        if (inputStreamM14630i == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m14629h());
                        }
                        iconCreateWithBitmap = C3559b.m14640a(BitmapFactory.decodeStream(inputStreamM14630i));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f14000g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f14001h;
            if (mode != IconCompat.f13993k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3559b {
        /* JADX INFO: renamed from: a */
        static Icon m14640a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3560c {
        /* JADX INFO: renamed from: a */
        static int m14641a(Object obj) {
            return ((Icon) obj).getResId();
        }

        /* JADX INFO: renamed from: b */
        static String m14642b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        /* JADX INFO: renamed from: c */
        static int m14643c(Object obj) {
            return ((Icon) obj).getType();
        }

        /* JADX INFO: renamed from: d */
        static Uri m14644d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3561d {
        /* JADX INFO: renamed from: a */
        static Icon m14645a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f13994a = -1;
        this.f13996c = null;
        this.f13997d = null;
        this.f13998e = 0;
        this.f13999f = 0;
        this.f14000g = null;
        this.f14001h = f13993k;
        this.f14002i = null;
    }

    /* JADX INFO: renamed from: a */
    static Bitmap m14621a(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static IconCompat m14622b(Bitmap bitmap) {
        AbstractC1451b.m5367c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f13995b = bitmap;
        return iconCompat;
    }

    /* JADX INFO: renamed from: c */
    public static IconCompat m14623c(Resources resources, String str, int i10) {
        AbstractC1451b.m5367c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f13998e = i10;
        if (resources != null) {
            try {
                iconCompat.f13995b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f13995b = str;
        }
        iconCompat.f14003j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: n */
    private static String m14624n(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: d */
    public Bitmap m14625d() {
        int i10 = this.f13994a;
        if (i10 == -1) {
            Object obj = this.f13995b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f13995b;
        }
        if (i10 == 5) {
            return m14621a((Bitmap) this.f13995b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    /* JADX INFO: renamed from: e */
    public int m14626e() {
        int i10 = this.f13994a;
        if (i10 == -1) {
            return C3558a.m14635a(this.f13995b);
        }
        if (i10 == 2) {
            return this.f13998e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: f */
    public String m14627f() {
        int i10 = this.f13994a;
        if (i10 == -1) {
            return C3558a.m14636b(this.f13995b);
        }
        if (i10 == 2) {
            String str = this.f14003j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f13995b).split(":", -1)[0] : this.f14003j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* JADX INFO: renamed from: g */
    public int m14628g() {
        int i10 = this.f13994a;
        return i10 == -1 ? C3558a.m14637c(this.f13995b) : i10;
    }

    /* JADX INFO: renamed from: h */
    public Uri m14629h() {
        int i10 = this.f13994a;
        if (i10 == -1) {
            return C3558a.m14638d(this.f13995b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f13995b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX INFO: renamed from: i */
    public InputStream m14630i(Context context) {
        Uri uriM14629h = m14629h();
        String scheme = uriM14629h.getScheme();
        if (FirebaseAnalytics.Param.CONTENT.equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM14629h);
            } catch (Exception e10) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM14629h, e10);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f13995b));
        } catch (FileNotFoundException e11) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM14629h, e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m14631j() {
        this.f14001h = PorterDuff.Mode.valueOf(this.f14002i);
        switch (this.f13994a) {
            case -1:
                Parcelable parcelable = this.f13997d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f13995b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f13997d;
                if (parcelable2 != null) {
                    this.f13995b = parcelable2;
                    return;
                }
                byte[] bArr = this.f13996c;
                this.f13995b = bArr;
                this.f13994a = 3;
                this.f13998e = 0;
                this.f13999f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f13996c, Charset.forName("UTF-16"));
                this.f13995b = str;
                if (this.f13994a == 2 && this.f14003j == null) {
                    this.f14003j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f13995b = this.f13996c;
                return;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m14632k(boolean z10) {
        this.f14002i = this.f14001h.name();
        switch (this.f13994a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f13997d = (Parcelable) this.f13995b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f13997d = (Parcelable) this.f13995b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f13995b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f13996c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f13996c = ((String) this.f13995b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f13996c = (byte[]) this.f13995b;
                return;
            case 4:
            case 6:
                this.f13996c = this.f13995b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    /* JADX INFO: renamed from: l */
    public Icon m14633l() {
        return m14634m(null);
    }

    /* JADX INFO: renamed from: m */
    public Icon m14634m(Context context) {
        return C3558a.m14639e(this, context);
    }

    public String toString() {
        if (this.f13994a == -1) {
            return String.valueOf(this.f13995b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(m14624n(this.f13994a));
        switch (this.f13994a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f13995b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f13995b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f14003j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(m14626e())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f13998e);
                if (this.f13999f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f13999f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f13995b);
                break;
        }
        if (this.f14000g != null) {
            sb2.append(" tint=");
            sb2.append(this.f14000g);
        }
        if (this.f14001h != f13993k) {
            sb2.append(" mode=");
            sb2.append(this.f14001h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    IconCompat(int i10) {
        this.f13996c = null;
        this.f13997d = null;
        this.f13998e = 0;
        this.f13999f = 0;
        this.f14000g = null;
        this.f14001h = f13993k;
        this.f14002i = null;
        this.f13994a = i10;
    }
}
