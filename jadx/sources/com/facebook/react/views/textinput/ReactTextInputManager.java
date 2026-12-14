package com.facebook.react.views.textinput;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.mapbuffer.InterfaceC4545a;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4873u;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.scroll.EnumC4932p;
import com.facebook.react.views.text.C4955a;
import com.facebook.react.views.text.C4959e;
import com.facebook.react.views.text.C4964j;
import com.facebook.react.views.text.C4965k;
import com.facebook.react.views.text.C4969o;
import com.facebook.react.views.text.InterfaceC4963i;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import p110J1.AbstractC1026a;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;
import p342c4.InterfaceC4074b;
import p381f4.C6455c;
import p381f4.C6463k;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6729t;
import p462l8.AbstractC8213r;
import p481n4.C8332c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 »\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002¼\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0012\"\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001c\u0010 J\u0017\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030!H\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0$H\u0016¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0$H\u0016¢\u0006\u0004\b(\u0010'J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0$H\u0016¢\u0006\u0004\b)\u0010'J)\u0010.\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010,H\u0017¢\u0006\u0004\b.\u0010/J)\u0010.\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u00100J\u001f\u00102\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00101\u001a\u00020%H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00104\u001a\u00020\bH\u0007¢\u0006\u0004\b5\u0010\u0011J\u001f\u00108\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010=\u001a\u000206H\u0007¢\u0006\u0004\b>\u00109J!\u0010@\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010?\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b@\u0010<J!\u0010B\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bB\u0010<J!\u0010D\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010C\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010<J\u001f\u0010L\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010K\u001a\u00020FH\u0007¢\u0006\u0004\bL\u0010IJ!\u0010N\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010M\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bN\u0010<J\u001f\u0010P\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010O\u001a\u00020FH\u0007¢\u0006\u0004\bP\u0010IJ\u001f\u0010R\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010Q\u001a\u00020FH\u0007¢\u0006\u0004\bR\u0010IJ\u001f\u0010T\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010S\u001a\u00020FH\u0007¢\u0006\u0004\bT\u0010IJ\u001f\u0010V\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010U\u001a\u000206H\u0007¢\u0006\u0004\bV\u00109J\u001f\u0010X\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010W\u001a\u00020FH\u0007¢\u0006\u0004\bX\u0010IJ!\u0010Z\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010Y\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bZ\u0010<J!\u0010\\\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010[\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\\\u0010]J!\u0010^\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010[\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b^\u0010]J!\u0010_\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010[\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b_\u0010]J!\u0010`\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010[\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b`\u0010]J\u001f\u0010b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010a\u001a\u00020FH\u0007¢\u0006\u0004\bb\u0010IJ\u001f\u0010d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010c\u001a\u00020FH\u0007¢\u0006\u0004\bd\u0010IJ\u001f\u0010f\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010e\u001a\u00020FH\u0007¢\u0006\u0004\bf\u0010IJ!\u0010g\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010[\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bg\u0010]J!\u0010i\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010h\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bi\u0010]J!\u0010k\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010j\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bk\u0010<J!\u0010m\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010l\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bm\u0010<J!\u0010o\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010n\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bo\u0010<J\u001f\u0010q\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010p\u001a\u00020\bH\u0007¢\u0006\u0004\bq\u0010\u0011J\u001f\u0010s\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010r\u001a\u00020FH\u0007¢\u0006\u0004\bs\u0010IJ\u001f\u0010u\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010t\u001a\u00020\bH\u0007¢\u0006\u0004\bu\u0010\u0011J!\u0010w\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010v\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bw\u0010]J!\u0010y\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010x\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\by\u0010<J!\u0010{\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010z\u001a\u0004\u0018\u00010FH\u0007¢\u0006\u0004\b{\u0010|J\u001f\u0010~\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010}\u001a\u00020FH\u0007¢\u0006\u0004\b~\u0010IJ!\u0010\u0080\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u007f\u001a\u00020FH\u0007¢\u0006\u0005\b\u0080\u0001\u0010IJ$\u0010\u0083\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J$\u0010\u0086\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0086\u0001\u0010<J$\u0010\u0088\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0088\u0001\u0010<J$\u0010\u008a\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0005\b\u008a\u0001\u0010EJ\"\u0010\u008c\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u008b\u0001\u001a\u00020FH\u0007¢\u0006\u0005\b\u008c\u0001\u0010IJ$\u0010\u008e\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u008e\u0001\u0010<J,\u0010\u0091\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u008f\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u000206H\u0007¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J$\u0010\u0094\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0094\u0001\u0010<J\"\u0010\u0095\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0095\u0001\u001a\u00020FH\u0007¢\u0006\u0005\b\u0095\u0001\u0010IJ\"\u0010\u0097\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0096\u0001\u001a\u00020FH\u0007¢\u0006\u0005\b\u0097\u0001\u0010IJ$\u0010\u0099\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0099\u0001\u0010<J,\u0010\u009b\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u008f\u0001\u001a\u00020\b2\u0007\u0010\u009a\u0001\u001a\u000206H\u0007¢\u0006\u0006\b\u009b\u0001\u0010\u0092\u0001J-\u0010\u009c\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u008f\u0001\u001a\u00020\b2\b\u0010[\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J$\u0010\u009f\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u009f\u0001\u0010<J\u001a\u0010 \u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0006\b \u0001\u0010¡\u0001J$\u0010¤\u0001\u001a\u00020\u000f2\u0007\u0010¢\u0001\u001a\u00020\u00182\u0007\u0010£\u0001\u001a\u00020\u0002H\u0014¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001d\u0010¦\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0$H\u0016¢\u0006\u0005\b¦\u0001\u0010'J>\u0010«\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010§\u0001\u001a\u00020\b2\u0007\u0010¨\u0001\u001a\u00020\b2\u0007\u0010©\u0001\u001a\u00020\b2\u0007\u0010ª\u0001\u001a\u00020\bH\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J0\u0010±\u0001\u001a\u0004\u0018\u00010%2\u0006\u0010\r\u001a\u00020\u00022\b\u0010®\u0001\u001a\u00030\u00ad\u00012\b\u0010°\u0001\u001a\u00030¯\u0001H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J,\u0010\u000b\u001a\u0004\u0018\u00010%2\u0006\u0010\r\u001a\u00020\u00022\b\u0010®\u0001\u001a\u00030\u00ad\u00012\b\u0010´\u0001\u001a\u00030³\u0001¢\u0006\u0005\b\u000b\u0010µ\u0001R)\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u001f\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001¨\u0006½\u0001"}, m34231d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/textinput/j;", "Lcom/facebook/react/uimanager/u;", "<init>", "()V", "", "text", "", "mostRecentEventCount", "Lcom/facebook/react/views/text/e;", "getReactTextUpdate", "(Ljava/lang/String;I)Lcom/facebook/react/views/text/e;", "view", "mode", "", "setImportantForAutofill", "(Lcom/facebook/react/views/textinput/j;I)V", "", "hints", "setAutofillHints", "(Lcom/facebook/react/views/textinput/j;[Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/X;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/textinput/j;", "createShadowNodeInstance", "()Lcom/facebook/react/uimanager/u;", "Lcom/facebook/react/views/text/i;", "reactTextViewManagerCallback", "(Lcom/facebook/react/views/text/i;)Lcom/facebook/react/uimanager/u;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "", "", "getExportedCustomBubblingEventTypeConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "getCommandsMap", "reactEditText", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lcom/facebook/react/views/textinput/j;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "extraData", "updateExtraData", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/Object;)V", "lineHeight", "setLineHeight", "", "fontSize", "setFontSize", "(Lcom/facebook/react/views/textinput/j;F)V", "fontFamily", "setFontFamily", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/String;)V", "maxFontSizeMultiplier", "setMaxFontSizeMultiplier", "fontWeight", "setFontWeight", "fontStyle", "setFontStyle", "fontVariant", "setFontVariant", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/bridge/ReadableArray;)V", "", "includepad", "setIncludeFontPadding", "(Lcom/facebook/react/views/textinput/j;Z)V", "value", "onSelectionChange", "setOnSelectionChange", "submitBehavior", "setSubmitBehavior", "onContentSizeChange", "setOnContentSizeChange", "onScroll", "setOnScroll", "onKeyPress", "setOnKeyPress", "letterSpacing", "setLetterSpacing", "allowFontScaling", "setAllowFontScaling", "placeholder", "setPlaceholder", "color", "setPlaceholderTextColor", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/Integer;)V", "setSelectionColor", "setSelectionHandleColor", "setCursorColor", "caretHidden", "setCaretHidden", "contextMenuHidden", "setContextMenuHidden", "selectTextOnFocus", "setSelectTextOnFocus", "setColor", "underlineColor", "setUnderlineColor", "textAlign", "setTextAlign", "textAlignVertical", "setTextAlignVertical", "resource", "setInlineImageLeft", "padding", "setInlineImagePadding", "editable", "setEditable", "numLines", "setNumLines", "maxLength", "setMaxLength", "autoComplete", "setTextContentType", "autoCorrect", "setAutoCorrect", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/Boolean;)V", "multiline", "setMultiline", "password", "setSecureTextEntry", "Lcom/facebook/react/bridge/Dynamic;", "autoCapitalize", "setAutoCapitalize", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/bridge/Dynamic;)V", "keyboardType", "setKeyboardType", "returnKeyType", "setReturnKeyType", "acceptDragAndDropTypes", "setAcceptDragAndDropTypes", "disableFullscreenUI", "setDisableFullscreenUI", "returnKeyLabel", "setReturnKeyLabel", FirebaseAnalytics.Param.INDEX, "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/textinput/j;IF)V", "borderStyle", "setBorderStyle", "showKeyboardOnFocus", "autoFocus", "setAutoFocus", "textDecorationLineString", "setTextDecorationLine", "width", "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/textinput/j;ILjava/lang/Integer;)V", "overflow", "setOverflow", "onAfterUpdateTransaction", "(Lcom/facebook/react/views/textinput/j;)V", "reactContext", "editText", "addEventEmitters", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/textinput/j;)V", "getExportedViewConstants", "left", "top", "right", "bottom", "setPadding", "(Lcom/facebook/react/views/textinput/j;IIII)V", "Lcom/facebook/react/uimanager/N;", "props", "Lcom/facebook/react/uimanager/W;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;", "Lcom/facebook/react/common/mapbuffer/a;", "state", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/common/mapbuffer/a;)Ljava/lang/Object;", "Lcom/facebook/react/views/text/i;", "getReactTextViewManagerCallback", "()Lcom/facebook/react/views/text/i;", "setReactTextViewManagerCallback", "(Lcom/facebook/react/views/text/i;)V", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = ReactTextInputManager.REACT_CLASS)
public class ReactTextInputManager extends BaseViewManager<C4982j, C4873u> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String[] DRAWABLE_HANDLE_FIELDS;
    private static final String[] DRAWABLE_HANDLE_RESOURCES;
    private static final InputFilter[] EMPTY_FILTERS;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP;
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    private static final String TAG;
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    private InterfaceC4963i reactTextViewManagerCallback;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.ReactTextInputManager$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final void m21850f(C4982j c4982j) {
            if ((c4982j.getStagedInputType() & ReactTextInputManager.INPUT_TYPE_KEYBOARD_NUMBERED) == 0 || (c4982j.getStagedInputType() & 128) == 0) {
                return;
            }
            m21854j(c4982j, 128, 16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final EventDispatcher m21851g(ReactContext reactContext, C4982j c4982j) {
            return C4837b0.m21109b(reactContext);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final void m21852h(C4982j c4982j) {
            int stagedAutoCapitalize$ReactAndroid_release = (c4982j.getStagedInputType() & 15) == 1 ? c4982j.getStagedAutoCapitalize$ReactAndroid_release() | (c4982j.getStagedInputType() & (-28673)) : c4982j.getStagedInputType() & (-16385);
            if (c4982j.getStagedInputType() != stagedAutoCapitalize$ReactAndroid_release) {
                c4982j.setStagedInputType(stagedAutoCapitalize$ReactAndroid_release);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public final boolean m21853i() {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            String lowerCase = MANUFACTURER.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return Build.VERSION.SDK_INT == 29 && StringsKt.m34864Q(lowerCase, "xiaomi", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final void m21854j(C4982j c4982j, int i10, int i11) {
            c4982j.setStagedInputType((c4982j.getStagedInputType() & (~i10)) | i11);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = ReactTextInputManager.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
        REACT_PROPS_AUTOFILL_HINTS_MAP = AbstractC7944L.m34336l(AbstractC8213r.m35247a("2fa-app-otp", "2faAppOTPCode"), AbstractC8213r.m35247a("birthdate-day", "birthDateDay"), AbstractC8213r.m35247a("birthdate-full", "birthDateFull"), AbstractC8213r.m35247a("birthdate-month", "birthDateMonth"), AbstractC8213r.m35247a("birthdate-year", "birthDateYear"), AbstractC8213r.m35247a("cc-csc", "creditCardSecurityCode"), AbstractC8213r.m35247a("cc-exp", "creditCardExpirationDate"), AbstractC8213r.m35247a("cc-exp-day", "creditCardExpirationDay"), AbstractC8213r.m35247a("cc-exp-month", "creditCardExpirationMonth"), AbstractC8213r.m35247a("cc-exp-year", "creditCardExpirationYear"), AbstractC8213r.m35247a("cc-number", "creditCardNumber"), AbstractC8213r.m35247a(Scopes.EMAIL, "emailAddress"), AbstractC8213r.m35247a("email-otp", "emailOTPCode"), AbstractC8213r.m35247a("flight-confirmation-code", "flightConfirmationCode"), AbstractC8213r.m35247a("flight-number", "flightNumber"), AbstractC8213r.m35247a("gender", "gender"), AbstractC8213r.m35247a("gift-card-number", "giftCardNumber"), AbstractC8213r.m35247a("gift-card-pin", "giftCardPIN"), AbstractC8213r.m35247a("loyalty-account-number", "loyaltyAccountNumber"), AbstractC8213r.m35247a(AppMeasurementSdk.ConditionalUserProperty.NAME, "personName"), AbstractC8213r.m35247a("name-family", "personFamilyName"), AbstractC8213r.m35247a("name-given", "personGivenName"), AbstractC8213r.m35247a("name-middle", "personMiddleName"), AbstractC8213r.m35247a("name-middle-initial", "personMiddleInitial"), AbstractC8213r.m35247a("name-prefix", "personNamePrefix"), AbstractC8213r.m35247a("name-suffix", "personNameSuffix"), AbstractC8213r.m35247a("password", "password"), AbstractC8213r.m35247a("password-new", "newPassword"), AbstractC8213r.m35247a("postal-address", "postalAddress"), AbstractC8213r.m35247a("postal-address-country", "addressCountry"), AbstractC8213r.m35247a("postal-address-dependent-locality", "dependentLocality"), AbstractC8213r.m35247a("postal-address-extended", "extendedAddress"), AbstractC8213r.m35247a("postal-address-extended-postal-code", "extendedPostalCode"), AbstractC8213r.m35247a("postal-address-locality", "addressLocality"), AbstractC8213r.m35247a("postal-address-region", "addressRegion"), AbstractC8213r.m35247a("postal-address-unit", "aptNumber"), AbstractC8213r.m35247a("postal-code", "postalCode"), AbstractC8213r.m35247a("promo-code", "promoCode"), AbstractC8213r.m35247a("street-address", "streetAddress"), AbstractC8213r.m35247a("sms-otp", "smsOTPCode"), AbstractC8213r.m35247a("tel", "phoneNumber"), AbstractC8213r.m35247a("tel-country-code", "phoneCountryCode"), AbstractC8213r.m35247a("tel-national", "phoneNational"), AbstractC8213r.m35247a("tel-device", "phoneNumberDevice"), AbstractC8213r.m35247a("upi-vpa", "upiVirtualPaymentAddress"), AbstractC8213r.m35247a("wifi-password", "wifiPassword"), AbstractC8213r.m35247a("username", "username"), AbstractC8213r.m35247a("username-new", "newUsername"));
        EMPTY_FILTERS = new InputFilter[0];
        DRAWABLE_HANDLE_RESOURCES = new String[]{"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
        DRAWABLE_HANDLE_FIELDS = new String[]{"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$2(C4831X c4831x, C4982j c4982j, View view, boolean z10) {
        int iM21062c = c4831x.m21062c();
        EventDispatcher eventDispatcherM21851g = INSTANCE.m21851g(c4831x, c4982j);
        if (z10) {
            if (eventDispatcherM21851g != null) {
                eventDispatcherM21851g.mo21136b(new C6463k(iM21062c, c4982j.getId()));
            }
        } else {
            if (eventDispatcherM21851g != null) {
                eventDispatcherM21851g.mo21136b(new C6455c(iM21062c, c4982j.getId()));
            }
            if (eventDispatcherM21851g != null) {
                eventDispatcherM21851g.mo21136b(new C4986n(iM21062c, c4982j.getId(), String.valueOf(c4982j.getText())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addEventEmitters$lambda$3(C4982j c4982j, C4831X c4831x, TextView textView, int i10, KeyEvent keyEvent) {
        EventDispatcher eventDispatcherM21851g;
        if ((i10 & JfifUtil.MARKER_FIRST_BYTE) == 0 && i10 != 0) {
            return true;
        }
        boolean zM21893C = c4982j.m21893C();
        boolean zM21902S = c4982j.m21902S();
        boolean zM21901R = c4982j.m21901R();
        if (zM21902S && (eventDispatcherM21851g = INSTANCE.m21851g(c4831x, c4982j)) != null) {
            eventDispatcherM21851g.mo21136b(new C4992t(c4831x.m21062c(), c4982j.getId(), String.valueOf(c4982j.getText())));
        }
        if (zM21901R) {
            c4982j.m21906x();
        }
        return zM21901R || zM21902S || !zM21893C || i10 == 5 || i10 == 7;
    }

    private final C4959e getReactTextUpdate(String text, int mostRecentEventCount) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) text);
        return new C4959e(spannableStringBuilder, mostRecentEventCount, 0, 0, 0);
    }

    private final void setAutofillHints(C4982j view, String... hints) {
        view.setAutofillHints((String[]) Arrays.copyOf(hints, hints.length));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("focusTextInput", 1), AbstractC8213r.m35247a("blurTextInput", 2));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(AbstractC7944L.m34336l(AbstractC8213r.m35247a("topSubmitEditing", AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onSubmitEditing"), AbstractC8213r.m35247a("captured", "onSubmitEditingCapture"))))), AbstractC8213r.m35247a("topEndEditing", AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onEndEditing"), AbstractC8213r.m35247a("captured", "onEndEditingCapture"))))), AbstractC8213r.m35247a("topKeyPress", AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onKeyPress"), AbstractC8213r.m35247a("captured", "onKeyPressCapture")))))));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(AbstractC7944L.m34330f(AbstractC8213r.m35247a(EnumC4932p.f19706a.m21615a(EnumC4932p.SCROLL), AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onScroll")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return AbstractC7944L.m34330f(AbstractC8213r.m35247a("AutoCapitalizationType", AbstractC7944L.m34336l(AbstractC8213r.m35247a(DevicePublicKeyStringDef.NONE, 0), AbstractC8213r.m35247a("characters", 4096), AbstractC8213r.m35247a("words", 8192), AbstractC8213r.m35247a("sentences", Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE)))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    protected final InterfaceC4963i getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends C4873u> getShadowNodeClass() {
        return C4873u.class;
    }

    @InterfaceC4073a(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(C4982j view, ReadableArray acceptDragAndDropTypes) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (acceptDragAndDropTypes == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = acceptDragAndDropTypes.size();
        for (int i10 = 0; i10 < size; i10++) {
            String string = acceptDragAndDropTypes.getString(i10);
            if (string != null) {
                arrayList.add(string);
            }
        }
        view.setDragAndDropFilter(arrayList);
    }

    @InterfaceC4073a(defaultBoolean = true, name = "allowFontScaling")
    public final void setAllowFontScaling(C4982j view, boolean allowFontScaling) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAllowFontScaling(allowFontScaling);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    @InterfaceC4073a(name = "autoCapitalize")
    public final void setAutoCapitalize(C4982j view, Dynamic autoCapitalize) {
        int iAsInt;
        String strAsString;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(autoCapitalize, "autoCapitalize");
        if (autoCapitalize.getType() == ReadableType.Number) {
            iAsInt = autoCapitalize.asInt();
        } else if (autoCapitalize.getType() == ReadableType.String && (strAsString = autoCapitalize.asString()) != null) {
            switch (strAsString.hashCode()) {
                case 3387192:
                    if (!strAsString.equals(DevicePublicKeyStringDef.NONE)) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 0;
                    }
                    break;
                case 113318569:
                    if (!strAsString.equals("words")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 8192;
                    }
                    break;
                case 490141296:
                    strAsString.equals("sentences");
                    iAsInt = 16384;
                    break;
                case 1245424234:
                    if (!strAsString.equals("characters")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 4096;
                    }
                    break;
                default:
                    iAsInt = 16384;
                    break;
            }
        } else {
            iAsInt = 16384;
        }
        view.setStagedAutoCapitalize$ReactAndroid_release(iAsInt);
    }

    @InterfaceC4073a(name = "autoCorrect")
    public final void setAutoCorrect(C4982j view, Boolean autoCorrect) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "view");
        Companion companion = INSTANCE;
        if (Intrinsics.m34617b(autoCorrect, Boolean.TRUE)) {
            i10 = 32768;
        } else {
            i10 = Intrinsics.m34617b(autoCorrect, Boolean.FALSE) ? 524288 : 0;
        }
        companion.m21854j(view, 557056, i10);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(C4982j view, boolean autoFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAutoFocus(autoFocus);
    }

    @InterfaceC4074b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(C4982j view, int index, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21098t(view, EnumC6729t.ALL, color);
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(C4982j view, int index, float borderRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21099u(view, (EnumC6718i) EnumC6718i.m29489b().get(index), Float.isNaN(borderRadius) ? null : new C4874v(borderRadius, EnumC4875w.POINT));
    }

    @InterfaceC4073a(name = "borderStyle")
    public final void setBorderStyle(C4982j view, String borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21100v(view, borderStyle != null ? EnumC6720k.f26599a.m29496a(borderStyle) : null);
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(C4982j view, int index, float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21101w(view, (EnumC6729t) EnumC6729t.m29532b().get(index), Float.valueOf(width));
    }

    @InterfaceC4073a(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(C4982j view, boolean caretHidden) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getStagedInputType() == 32 && INSTANCE.m21853i()) {
            return;
        }
        view.setCursorVisible(!caretHidden);
    }

    @InterfaceC4073a(customType = "Color", name = "color")
    public final void setColor(C4982j view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (color != null) {
            view.setTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ColorStateList colorStateListM21664b = C4955a.m21664b(context);
        if (colorStateListM21664b != null) {
            view.setTextColor(colorStateListM21664b);
            return;
        }
        Context context2 = view.getContext();
        ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Could not get default text color from View Context: " + (context2 != null ? context2.getClass().getCanonicalName() : "null")));
    }

    @InterfaceC4073a(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(C4982j view, boolean contextMenuHidden) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setContextMenuHidden(contextMenuHidden);
    }

    @InterfaceC4073a(customType = "Color", name = "cursorColor")
    public final void setCursorColor(C4982j view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable textCursorDrawable = view.getTextCursorDrawable();
        if (textCursorDrawable != null) {
            if (color != null) {
                textCursorDrawable.setColorFilter(new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN));
            } else {
                textCursorDrawable.clearColorFilter();
            }
            view.setTextCursorDrawable(textCursorDrawable);
        }
    }

    @InterfaceC4073a(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(C4982j view, boolean disableFullscreenUI) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDisableFullscreenUI(disableFullscreenUI);
    }

    @InterfaceC4073a(defaultBoolean = true, name = "editable")
    public final void setEditable(C4982j view, boolean editable) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEnabled(editable);
    }

    @InterfaceC4073a(name = "fontFamily")
    public final void setFontFamily(C4982j view, String fontFamily) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontFamily(fontFamily);
    }

    @InterfaceC4073a(defaultFloat = 14.0f, name = "fontSize")
    public final void setFontSize(C4982j view, float fontSize) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontSize(fontSize);
    }

    @InterfaceC4073a(name = "fontStyle")
    public final void setFontStyle(C4982j view, String fontStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontStyle(fontStyle);
    }

    @InterfaceC4073a(name = "fontVariant")
    public final void setFontVariant(C4982j view, ReadableArray fontVariant) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontFeatureSettings(C4964j.m21706c(fontVariant));
    }

    @InterfaceC4073a(name = "fontWeight")
    public final void setFontWeight(C4982j view, String fontWeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontWeight(fontWeight);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    @InterfaceC4073a(name = "importantForAutofill")
    public final void setImportantForAutofill(C4982j view, String value) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "view");
        if (value == null) {
            i10 = 0;
        } else {
            int iHashCode = value.hashCode();
            if (iHashCode != 3521) {
                if (iHashCode != 119527) {
                    if (iHashCode != 1723649149) {
                        if (iHashCode == 1828836387 && value.equals("yesExcludeDescendants")) {
                            i10 = 4;
                        } else {
                            i10 = 0;
                        }
                    } else if (value.equals("noExcludeDescendants")) {
                        i10 = 8;
                    } else {
                        i10 = 0;
                    }
                } else if (value.equals("yes")) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            } else if (value.equals("no")) {
                i10 = 2;
            } else {
                i10 = 0;
            }
        }
        setImportantForAutofill(view, i10);
    }

    @InterfaceC4073a(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(C4982j view, boolean includepad) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setIncludeFontPadding(includepad);
    }

    @InterfaceC4073a(name = "inlineImageLeft")
    public final void setInlineImageLeft(C4982j view, String resource) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setCompoundDrawablesWithIntrinsicBounds(C8332c.m35880d(context, resource), 0, 0, 0);
    }

    @InterfaceC4073a(name = "inlineImagePadding")
    public final void setInlineImagePadding(C4982j view, int padding) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setCompoundDrawablePadding(padding);
    }

    @InterfaceC4073a(name = "keyboardType")
    public final void setKeyboardType(C4982j view, String keyboardType) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = 1;
        if (StringsKt.m35022w(KEYBOARD_TYPE_NUMERIC, keyboardType, true)) {
            i10 = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (StringsKt.m35022w(KEYBOARD_TYPE_NUMBER_PAD, keyboardType, true)) {
            i10 = 2;
        } else if (StringsKt.m35022w(KEYBOARD_TYPE_DECIMAL_PAD, keyboardType, true)) {
            i10 = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (StringsKt.m35022w(KEYBOARD_TYPE_EMAIL_ADDRESS, keyboardType, true)) {
            if (INSTANCE.m21853i()) {
                view.setCursorVisible(false);
            }
            i10 = 33;
        } else if (StringsKt.m35022w(KEYBOARD_TYPE_PHONE_PAD, keyboardType, true)) {
            i10 = 3;
        } else if (StringsKt.m35022w(KEYBOARD_TYPE_VISIBLE_PASSWORD, keyboardType, true)) {
            i10 = 144;
        } else if (StringsKt.m35022w("url", keyboardType, true)) {
            i10 = 16;
        }
        Companion companion = INSTANCE;
        companion.m21854j(view, 15, i10);
        companion.m21850f(view);
    }

    @InterfaceC4073a(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(C4982j view, float letterSpacing) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLetterSpacingPt(letterSpacing);
    }

    @InterfaceC4073a(defaultFloat = 0.0f, name = "lineHeight")
    public final void setLineHeight(C4982j view, int lineHeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLineHeight(lineHeight);
    }

    @InterfaceC4073a(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public final void setMaxFontSizeMultiplier(C4982j view, float maxFontSizeMultiplier) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[PHI: r0
  0x0045: PHI (r0v10 android.text.InputFilter[]) = (r0v8 android.text.InputFilter[]), (r0v0 android.text.InputFilter[]), (r0v0 android.text.InputFilter[]) binds: [B:31:0x006e, B:8:0x0017, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @InterfaceC4073a(name = "maxLength")
    public final void setMaxLength(C4982j view, Integer maxLength) {
        Intrinsics.checkNotNullParameter(view, "view");
        InputFilter[] filters = view.getFilters();
        InputFilter[] inputFilterArr = EMPTY_FILTERS;
        if (maxLength == null) {
            Intrinsics.m34619d(filters);
            if (filters.length == 0) {
                filters = inputFilterArr;
            } else {
                LinkedList linkedList = new LinkedList();
                Iterator itM34660a = AbstractC8021c.m34660a(filters);
                while (itM34660a.hasNext()) {
                    InputFilter inputFilter = (InputFilter) itM34660a.next();
                    if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                        linkedList.add(inputFilter);
                    }
                }
                if (linkedList.isEmpty()) {
                    filters = inputFilterArr;
                } else {
                    filters = (InputFilter[]) linkedList.toArray(new InputFilter[0]);
                }
            }
        } else {
            Intrinsics.m34619d(filters);
            if (filters.length == 0) {
                filters = new InputFilter[]{new InputFilter.LengthFilter(maxLength.intValue())};
            } else {
                int length = filters.length;
                boolean z10 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    if (filters[i10] instanceof InputFilter.LengthFilter) {
                        filters[i10] = new InputFilter.LengthFilter(maxLength.intValue());
                        z10 = true;
                    }
                }
                if (!z10) {
                    inputFilterArr = new InputFilter[filters.length + 1];
                    System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                    filters[filters.length] = new InputFilter.LengthFilter(maxLength.intValue());
                    filters = inputFilterArr;
                }
            }
        }
        view.setFilters(filters);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "multiline")
    public final void setMultiline(C4982j view, boolean multiline) {
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.m21854j(view, multiline ? 0 : 131072, multiline ? 131072 : 0);
    }

    @InterfaceC4073a(defaultInt = 1, name = "numberOfLines")
    public final void setNumLines(C4982j view, int numLines) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLines(numLines);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(C4982j view, boolean onContentSizeChange) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (onContentSizeChange) {
            view.setContentSizeWatcher(new C4985m(view));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @InterfaceC4073a(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(C4982j view, boolean onKeyPress) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnKeyPress(onKeyPress);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(C4982j view, boolean onScroll) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (onScroll) {
            view.setScrollWatcher(new C4994v(view));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @InterfaceC4073a(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(C4982j view, boolean onSelectionChange) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (onSelectionChange) {
            view.setSelectionWatcher$ReactAndroid_release(new C4995w(view));
        } else {
            view.setSelectionWatcher$ReactAndroid_release(null);
        }
    }

    @InterfaceC4073a(name = "overflow")
    public final void setOverflow(C4982j view, String overflow) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverflow(overflow);
    }

    @InterfaceC4073a(name = "placeholder")
    public final void setPlaceholder(C4982j view, String placeholder) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPlaceholder(placeholder);
    }

    @InterfaceC4073a(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(C4982j view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (color != null) {
            view.setHintTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setHintTextColor(C4955a.m21666d(context));
    }

    protected final void setReactTextViewManagerCallback(InterfaceC4963i interfaceC4963i) {
        this.reactTextViewManagerCallback = interfaceC4963i;
    }

    @InterfaceC4073a(name = "returnKeyLabel")
    public final void setReturnKeyLabel(C4982j view, String returnKeyLabel) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setImeActionLabel(returnKeyLabel, IME_ACTION_ID);
    }

    @InterfaceC4073a(name = "returnKeyType")
    public final void setReturnKeyType(C4982j view, String returnKeyType) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setReturnKeyType(returnKeyType);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(C4982j view, boolean password) {
        Intrinsics.checkNotNullParameter(view, "view");
        Companion companion = INSTANCE;
        companion.m21854j(view, 144, password ? 128 : 0);
        companion.m21850f(view);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(C4982j view, boolean selectTextOnFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSelectTextOnFocus(selectTextOnFocus);
    }

    @InterfaceC4073a(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(C4982j view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (color != null) {
            view.setHighlightColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setHighlightColor(C4955a.m21665c(context));
    }

    @InterfaceC4073a(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(C4982j view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable textSelectHandle = view.getTextSelectHandle();
        Drawable drawableMutate = textSelectHandle != null ? textSelectHandle.mutate() : null;
        if (drawableMutate == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
        Drawable drawableMutate2 = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
        if (drawableMutate2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Drawable textSelectHandleRight = view.getTextSelectHandleRight();
        Drawable drawableMutate3 = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
        if (drawableMutate3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (color != null) {
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN);
            drawableMutate.setColorFilter(blendModeColorFilter);
            drawableMutate2.setColorFilter(blendModeColorFilter);
            drawableMutate3.setColorFilter(blendModeColorFilter);
        } else {
            drawableMutate.clearColorFilter();
            drawableMutate2.clearColorFilter();
            drawableMutate3.clearColorFilter();
        }
        view.setTextSelectHandle(drawableMutate);
        view.setTextSelectHandleLeft(drawableMutate2);
        view.setTextSelectHandleRight(drawableMutate3);
    }

    @InterfaceC4073a(name = "submitBehavior")
    public final void setSubmitBehavior(C4982j view, String submitBehavior) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSubmitBehavior(submitBehavior);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (r5.equals("auto") == false) goto L26;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "textAlign")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTextAlign(C4982j view, String textAlign) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.m34617b("justify", textAlign)) {
            view.setJustificationMode(1);
            view.setGravityHorizontal$ReactAndroid_release(3);
            return;
        }
        view.setJustificationMode(0);
        if (textAlign != null) {
            switch (textAlign.hashCode()) {
                case -1364013995:
                    if (textAlign.equals("center")) {
                        view.setGravityHorizontal$ReactAndroid_release(1);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + textAlign);
                    view.setGravityHorizontal$ReactAndroid_release(0);
                    break;
                case 3005871:
                    break;
                case 3317767:
                    if (textAlign.equals("left")) {
                        view.setGravityHorizontal$ReactAndroid_release(3);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + textAlign);
                    view.setGravityHorizontal$ReactAndroid_release(0);
                    break;
                case 108511772:
                    if (textAlign.equals("right")) {
                        view.setGravityHorizontal$ReactAndroid_release(5);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + textAlign);
                    view.setGravityHorizontal$ReactAndroid_release(0);
                    break;
                default:
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + textAlign);
                    view.setGravityHorizontal$ReactAndroid_release(0);
                    break;
            }
            return;
        }
        view.setGravityHorizontal$ReactAndroid_release(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r4.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTextAlignVertical(C4982j view, String textAlignVertical) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (textAlignVertical != null) {
            switch (textAlignVertical.hashCode()) {
                case -1383228885:
                    if (textAlignVertical.equals("bottom")) {
                        view.setGravityVertical$ReactAndroid_release(80);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical$ReactAndroid_release(0);
                    break;
                case -1364013995:
                    if (textAlignVertical.equals("center")) {
                        view.setGravityVertical$ReactAndroid_release(16);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical$ReactAndroid_release(0);
                    break;
                case 115029:
                    if (textAlignVertical.equals("top")) {
                        view.setGravityVertical$ReactAndroid_release(48);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical$ReactAndroid_release(0);
                    break;
                case 3005871:
                    break;
                default:
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical$ReactAndroid_release(0);
                    break;
            }
            return;
        }
        view.setGravityVertical$ReactAndroid_release(0);
    }

    @InterfaceC4073a(name = "autoComplete")
    public final void setTextContentType(C4982j view, String autoComplete) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (autoComplete == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if (Intrinsics.m34617b("off", autoComplete)) {
            setImportantForAutofill(view, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (!map.containsKey(autoComplete)) {
            AbstractC1026a.m3944F("ReactNative", "Invalid autoComplete: " + autoComplete);
            setImportantForAutofill(view, 2);
            return;
        }
        String[] strArr = new String[1];
        String str = map.get(autoComplete);
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        strArr[0] = str;
        setAutofillHints(view, strArr);
    }

    @InterfaceC4073a(name = "textDecorationLine")
    public final void setTextDecorationLine(C4982j view, String textDecorationLineString) {
        List listM;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (textDecorationLineString == null) {
            return;
        }
        List listM34837g = new Regex(" ").m34837g(textDecorationLineString, 0);
        if (listM34837g.isEmpty()) {
            listM = CollectionsKt.m34527m();
            break;
        }
        ListIterator listIterator = listM34837g.listIterator(listM34837g.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listM = CollectionsKt.m34255M0(listM34837g, listIterator.nextIndex() + 1);
                    break;
                }
            } else {
                listM = CollectionsKt.m34527m();
                break;
            }
        }
        for (String str : (String[]) listM.toArray(new String[0])) {
            if (Intrinsics.m34617b(str, "underline")) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (Intrinsics.m34617b(str, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @InterfaceC4073a(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(C4982j view, Integer underlineColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable drawableMutate = background.mutate();
                if (drawableMutate == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                background = drawableMutate;
            } catch (NullPointerException e10) {
                AbstractC1026a.m3960k(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e10);
            }
        }
        if (underlineColor == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(underlineColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @InterfaceC4073a(defaultBoolean = true, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(C4982j view, boolean showKeyboardOnFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setShowSoftInputOnFocus(showKeyboardOnFocus);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final C4831X reactContext, final C4982j editText) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setEventDispatcher(INSTANCE.m21851g(reactContext, editText));
        editText.addTextChangedListener(new C4993u(reactContext, editText));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.facebook.react.views.textinput.q
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                ReactTextInputManager.addEventEmitters$lambda$2(reactContext, editText, view, z10);
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.facebook.react.views.textinput.r
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return ReactTextInputManager.addEventEmitters$lambda$3(editText, reactContext, textView, i10, keyEvent);
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C4873u createShadowNodeInstance() {
        return new C4873u();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C4982j createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C4982j c4982j = new C4982j(context);
        c4982j.setInputType(c4982j.getInputType() & (-131073));
        c4982j.setReturnKeyType("done");
        c4982j.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return c4982j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C4982j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterUpdateTransaction(view);
        view.m21898L();
        INSTANCE.m21852h(view);
        view.m21908z();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(C4982j view, int left, int top, int right, int bottom) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(C4982j view, Object extraData) {
        int length;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        if (extraData instanceof C4959e) {
            if (view.getSelectionStart() == view.getSelectionEnd()) {
                Editable text = view.getText();
                length = ((C4959e) extraData).m21676c().length() - ((text != null ? text.length() : 0) - view.getSelectionStart());
            } else {
                length = -1;
            }
            int i10 = length;
            C4959e c4959e = (C4959e) extraData;
            view.m21897K(c4959e);
            view.m21895H(c4959e.m21674a(), length, i10);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C4982j view, C4815N props, InterfaceC4830W stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        if (C4982j.f19878V.m21911b()) {
            AbstractC1026a.m3959j(TAG, "updateState: [" + view.getId() + "]");
        }
        if (view.getStateWrapper() == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(view, props, stateDataMapBuffer);
        }
        return null;
    }

    private final void setImportantForAutofill(C4982j view, int mode) {
        view.setImportantForAutofill(mode);
    }

    public final C4873u createShadowNodeInstance(InterfaceC4963i reactTextViewManagerCallback) {
        return new C4873u();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C4982j reactEditText, int commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(reactEditText, "reactEditText");
        if (commandId == 1) {
            receiveCommand(reactEditText, "focus", args);
        } else if (commandId == 2) {
            receiveCommand(reactEditText, "blur", args);
        } else {
            if (commandId != 4) {
                return;
            }
            receiveCommand(reactEditText, "setTextAndSelection", args);
        }
    }

    public final Object getReactTextUpdate(C4982j view, C4815N props, InterfaceC4545a state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getCount() == 0) {
            return null;
        }
        InterfaceC4545a interfaceC4545aMo20173f1 = state.mo20173f1(0);
        InterfaceC4545a interfaceC4545aMo20173f2 = state.mo20173f1(1);
        C4969o c4969o = C4969o.f19838a;
        AssetManager assets = view.getContext().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        Spannable spannableM21818o = c4969o.m21818o(assets, interfaceC4545aMo20173f1, this.reactTextViewManagerCallback);
        C4965k.a aVar = C4965k.f19800C;
        return C4959e.f19772f.m21679a(spannableM21818o, state.getInt(3), aVar.m21775f(props, c4969o.m21819v(interfaceC4545aMo20173f1), view.getGravityHorizontal$ReactAndroid_release()), aVar.m21776g(interfaceC4545aMo20173f2.getString(2)), aVar.m21773d(props, view.getJustificationMode()));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C4982j reactEditText, String commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(reactEditText, "reactEditText");
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        switch (commandId.hashCode()) {
            case -1699362314:
                if (!commandId.equals("blurTextInput")) {
                    return;
                }
                break;
            case 3027047:
                if (!commandId.equals("blur")) {
                    return;
                }
                break;
            case 97604824:
                if (!commandId.equals("focus")) {
                    return;
                }
                reactEditText.m21899N();
                return;
            case 1427010500:
                if (commandId.equals("setTextAndSelection")) {
                    if (args != null) {
                        int i10 = args.getInt(0);
                        if (i10 == -1) {
                            return;
                        }
                        int i11 = args.getInt(2);
                        int i12 = args.getInt(3);
                        if (i12 == -1) {
                            i12 = i11;
                        }
                        if (!args.isNull(1)) {
                            reactEditText.m21896J(getReactTextUpdate(args.getString(1), i10));
                        }
                        reactEditText.m21895H(i10, i11, i12);
                        return;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                return;
            case 1690703013:
                if (!commandId.equals("focusTextInput")) {
                    return;
                }
                reactEditText.m21899N();
                return;
            default:
                return;
        }
        reactEditText.m21907y();
    }
}
