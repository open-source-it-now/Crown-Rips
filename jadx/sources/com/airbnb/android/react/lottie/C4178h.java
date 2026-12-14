package com.airbnb.android.react.lottie;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.views.text.C4958d;
import com.google.firebase.messaging.ServiceStarter;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p217S0.AbstractC2266b;
import p217S0.C2267b0;
import p217S0.C2269c0;
import p217S0.C2276j;
import p217S0.EnumC2265a0;
import p217S0.InterfaceC2257T;
import p289Y0.C2904e;
import p391g1.C6645c;
import p431j4.C7758d;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: com.airbnb.android.react.lottie.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4178h {

    /* JADX INFO: renamed from: a */
    private final WeakReference f16977a;

    /* JADX INFO: renamed from: b */
    private final String f16978b;

    /* JADX INFO: renamed from: c */
    private boolean f16979c;

    /* JADX INFO: renamed from: d */
    private String f16980d;

    /* JADX INFO: renamed from: e */
    private ImageView.ScaleType f16981e;

    /* JADX INFO: renamed from: f */
    private String f16982f;

    /* JADX INFO: renamed from: g */
    private Boolean f16983g;

    /* JADX INFO: renamed from: h */
    private Boolean f16984h;

    /* JADX INFO: renamed from: i */
    private Boolean f16985i;

    /* JADX INFO: renamed from: j */
    private ReadableArray f16986j;

    /* JADX INFO: renamed from: k */
    private ReadableArray f16987k;

    /* JADX INFO: renamed from: l */
    private EnumC2265a0 f16988l;

    /* JADX INFO: renamed from: m */
    private Integer f16989m;

    /* JADX INFO: renamed from: n */
    private String f16990n;

    /* JADX INFO: renamed from: o */
    private String f16991o;

    /* JADX INFO: renamed from: p */
    private String f16992p;

    /* JADX INFO: renamed from: q */
    private Float f16993q;

    /* JADX INFO: renamed from: r */
    private Boolean f16994r;

    /* JADX INFO: renamed from: s */
    private Boolean f16995s;

    /* JADX INFO: renamed from: t */
    private Float f16996t;

    /* JADX INFO: renamed from: com.airbnb.android.react.lottie.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC2266b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C2276j f16997a;

        a(C2276j c2276j) {
            this.f16997a = c2276j;
        }

        @Override // p217S0.AbstractC2266b
        /* JADX INFO: renamed from: a */
        public Typeface mo8837a(String fontFamily) {
            Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
            C4958d c4958dM21673a = C4958d.f19769b.m21673a();
            AssetManager assets = this.f16997a.getContext().getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            return c4958dM21673a.m21672c(fontFamily, -1, -1, assets);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        @Override // p217S0.AbstractC2266b
        /* JADX INFO: renamed from: b */
        public Typeface mo8838b(String fontFamily, String fontStyle, String fontName) {
            int i10;
            Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
            Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
            Intrinsics.checkNotNullParameter(fontName, "fontName");
            switch (fontStyle) {
                case "Medium":
                    i10 = ServiceStarter.ERROR_UNKNOWN;
                    break;
                case "Normal":
                case "Regular":
                    i10 = 400;
                    break;
                case "Bold":
                    i10 = 700;
                    break;
                case "Thin":
                    i10 = 100;
                    break;
                case "Black":
                    i10 = 900;
                    break;
                case "Light":
                    i10 = 200;
                    break;
                default:
                    i10 = -1;
                    break;
            }
            C4958d c4958dM21673a = C4958d.f19769b.m21673a();
            AssetManager assets = this.f16997a.getContext().getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            return c4958dM21673a.m21672c(fontName, -1, i10, assets);
        }
    }

    public C4178h(C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f16978b = "lottie-react-native";
        this.f16977a = new WeakReference(view);
        view.setFontAssetDelegate(new a(view));
    }

    /* JADX INFO: renamed from: b */
    private final void m18785b(ReadableMap readableMap, C2276j c2276j) {
        int iIntValue;
        List listM;
        if (readableMap.getType("color") == ReadableType.Map) {
            ReadableMap map = readableMap.getMap("color");
            Context context = c2276j.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Integer color = ColorPropConverter.getColor(map, context);
            iIntValue = color != null ? color.intValue() : 0;
        } else {
            iIntValue = readableMap.getInt("color");
        }
        String str = readableMap.getString("keypath") + ".**";
        String strQuote = Pattern.quote(".");
        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
        List listM34837g = new Regex(strQuote).m34837g(str, 0);
        if (listM34837g.isEmpty()) {
            listM = CollectionsKt.m34527m();
        } else {
            ListIterator listIterator = listM34837g.listIterator(listM34837g.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listM = CollectionsKt.m34255M0(listM34837g, listIterator.nextIndex() + 1);
                }
            }
            listM = CollectionsKt.m34527m();
        }
        String[] strArr = (String[]) listM.toArray(new String[0]);
        c2276j.m8874k(new C2904e((String[]) Arrays.copyOf(strArr, strArr.length)), InterfaceC2257T.f7668N, new C6645c(new C2267b0(iIntValue)));
    }

    /* JADX INFO: renamed from: a */
    public final void m18786a() {
        Object objM35233b;
        C2276j c2276j = (C2276j) this.f16977a.get();
        if (c2276j == null) {
            return;
        }
        ReadableArray readableArray = this.f16987k;
        if (readableArray != null && readableArray.size() > 0) {
            C2269c0 c2269c0 = new C2269c0(c2276j);
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (map != null) {
                    c2269c0.m8845e(map.getString("find"), map.getString("replace"));
                }
            }
            c2276j.setTextDelegate(c2269c0);
        }
        String str = this.f16990n;
        if (str != null) {
            c2276j.m8884z(str, String.valueOf(str.hashCode()));
            this.f16990n = null;
        }
        String str2 = this.f16991o;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                c2276j.m8882x(new FileInputStream(file), String.valueOf(str2.hashCode()));
            } else {
                c2276j.m8870A(str2, String.valueOf(str2.hashCode()));
            }
            this.f16991o = null;
        }
        String str3 = this.f16992p;
        if (str3 != null) {
            File file2 = new File(str3);
            if (file2.exists()) {
                c2276j.m8883y(new ZipInputStream(new FileInputStream(file2)), String.valueOf(str3.hashCode()));
                this.f16992p = null;
                return;
            }
            try {
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(Uri.parse(str3).getScheme());
            } catch (Throwable th) {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            if (C8208m.m35237f(objM35233b)) {
                objM35233b = null;
            }
            String str4 = (String) objM35233b;
            if (str4 != null) {
                if (Intrinsics.m34617b(str4, "file")) {
                    String path = Uri.parse(str3).getPath();
                    if (path != null) {
                        c2276j.m8883y(new ZipInputStream(new FileInputStream(new File(path))), String.valueOf(str3.hashCode()));
                    } else {
                        Log.w(this.f16978b, "URI path is null for asset: " + str3);
                    }
                } else {
                    c2276j.setAnimationFromUrl(str3);
                }
                this.f16992p = null;
                return;
            }
            int identifier = c2276j.getResources().getIdentifier(str3, "raw", c2276j.getContext().getPackageName());
            if (identifier == 0) {
                C7758d.m33784a("Animation for " + str3 + " was not found in raw resources");
                return;
            }
            c2276j.setAnimation(identifier);
            this.f16979c = false;
            this.f16992p = null;
        }
        if (this.f16979c) {
            c2276j.setAnimation(this.f16980d);
            this.f16979c = false;
        }
        Float f10 = this.f16993q;
        if (f10 != null) {
            c2276j.setProgress(f10.floatValue());
            this.f16993q = null;
        }
        Boolean bool = this.f16994r;
        if (bool != null) {
            c2276j.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.f16994r = null;
        }
        Boolean bool2 = this.f16995s;
        if (bool2 != null && bool2.booleanValue() && !c2276j.m8877s()) {
            c2276j.m8879u();
        }
        Float f11 = this.f16996t;
        if (f11 != null) {
            c2276j.setSpeed(f11.floatValue());
            this.f16996t = null;
        }
        ImageView.ScaleType scaleType = this.f16981e;
        if (scaleType != null) {
            c2276j.setScaleType(scaleType);
            this.f16981e = null;
        }
        EnumC2265a0 enumC2265a0 = this.f16988l;
        if (enumC2265a0 != null) {
            c2276j.setRenderMode(enumC2265a0);
            this.f16988l = null;
        }
        Integer num = this.f16989m;
        if (num != null) {
            c2276j.setLayerType(num.intValue(), null);
        }
        String str5 = this.f16982f;
        if (str5 != null) {
            c2276j.setImageAssetsFolder(str5);
            this.f16982f = null;
        }
        Boolean bool3 = this.f16983g;
        if (bool3 != null) {
            c2276j.m8876o(bool3.booleanValue());
            this.f16983g = null;
        }
        Boolean bool4 = this.f16984h;
        if (bool4 != null) {
            c2276j.setApplyingOpacityToLayersEnabled(bool4.booleanValue());
            this.f16984h = null;
        }
        Boolean bool5 = this.f16985i;
        if (bool5 != null) {
            c2276j.setSafeMode(bool5.booleanValue());
            this.f16985i = null;
        }
        ReadableArray readableArray2 = this.f16986j;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return;
        }
        int size2 = readableArray2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ReadableMap map2 = readableArray2.getMap(i11);
            if (map2 != null) {
                m18785b(map2, c2276j);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m18787c(String str) {
        this.f16990n = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m18788d(String str) {
        this.f16980d = str;
        this.f16979c = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m18789e(String str) {
        this.f16991o = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m18790f(Boolean bool) {
        this.f16984h = bool;
    }

    /* JADX INFO: renamed from: g */
    public final void m18791g(Boolean bool) {
        this.f16995s = bool;
    }

    /* JADX INFO: renamed from: h */
    public final void m18792h(ReadableArray readableArray) {
        this.f16986j = readableArray;
    }

    /* JADX INFO: renamed from: i */
    public final void m18793i(Boolean bool) {
        this.f16983g = bool;
    }

    /* JADX INFO: renamed from: j */
    public final void m18794j(Boolean bool) {
        this.f16985i = bool;
    }

    /* JADX INFO: renamed from: k */
    public final void m18795k(String str) {
        this.f16982f = str;
    }

    /* JADX INFO: renamed from: l */
    public final void m18796l(Integer num) {
        this.f16989m = num;
    }

    /* JADX INFO: renamed from: m */
    public final void m18797m(Boolean bool) {
        this.f16994r = bool;
    }

    /* JADX INFO: renamed from: n */
    public final void m18798n(Float f10) {
        this.f16993q = f10;
    }

    /* JADX INFO: renamed from: o */
    public final void m18799o(EnumC2265a0 enumC2265a0) {
        this.f16988l = enumC2265a0;
    }

    /* JADX INFO: renamed from: p */
    public final void m18800p(ImageView.ScaleType scaleType) {
        this.f16981e = scaleType;
    }

    /* JADX INFO: renamed from: q */
    public final void m18801q(String str) {
        this.f16992p = str;
    }

    /* JADX INFO: renamed from: r */
    public final void m18802r(Float f10) {
        this.f16996t = f10;
    }

    /* JADX INFO: renamed from: s */
    public final void m18803s(ReadableArray readableArray) {
        this.f16987k = readableArray;
    }
}
