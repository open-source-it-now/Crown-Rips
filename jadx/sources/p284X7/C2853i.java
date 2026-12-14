package p284X7;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p212R7.EnumC2168b;
import p462l8.AbstractC8202g;
import p635z7.C9500b;

/* JADX INFO: renamed from: X7.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2853i implements InterfaceC2861q {

    /* JADX INFO: renamed from: o */
    public static final a f10223o = new a(null);

    /* JADX INFO: renamed from: p */
    private static final String f10224p = InterfaceC2861q.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final C9500b f10225a;

    /* JADX INFO: renamed from: b */
    private final UUID f10226b;

    /* JADX INFO: renamed from: c */
    private final String f10227c;

    /* JADX INFO: renamed from: d */
    private final Date f10228d;

    /* JADX INFO: renamed from: e */
    private final String f10229e;

    /* JADX INFO: renamed from: f */
    private final JSONObject f10230f;

    /* JADX INFO: renamed from: g */
    private final JSONArray f10231g;

    /* JADX INFO: renamed from: h */
    private final JSONObject f10232h;

    /* JADX INFO: renamed from: i */
    private final Uri f10233i;

    /* JADX INFO: renamed from: j */
    private final Map f10234j;

    /* JADX INFO: renamed from: k */
    private final Lazy f10235k;

    /* JADX INFO: renamed from: l */
    private final Lazy f10236l;

    /* JADX INFO: renamed from: m */
    private final Lazy f10237m;

    /* JADX INFO: renamed from: n */
    private final Lazy f10238n;

    /* JADX INFO: renamed from: X7.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2853i m11152a(C9500b manifest, JSONObject jSONObject, C6360d configuration) throws JSONException, IOException {
            Date date;
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            UUID uuidFromString = UUID.fromString(manifest.m40359l());
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
            String strM27163s = configuration.m27163s();
            try {
                date = C6374g.f24218a.m27270j(manifest.m40358j());
            } catch (ParseException e10) {
                Log.e(C2853i.f10224p, "Could not parse manifest createdAt string; falling back to current time", e10);
                date = new Date();
            }
            C2853i c2853i = new C2853i(manifest, uuidFromString, strM27163s, date, manifest.m40361n(), manifest.m40360m(), manifest.m40357i(), jSONObject, configuration.m27164t(), configuration.m27160p(), null);
            for (C2076a c2076a : c2853i.mo11136b()) {
                C6374g c6374g = C6374g.f24218a;
                String strM27264c = c6374g.m27264c(c2076a);
                if (!c6374g.m27267g(strM27264c)) {
                    throw new IOException("Update " + manifest.m40359l() + " could not be loaded because the asset filename \"" + strM27264c + "\" is not a valid filename. Assets are stored under their key and file extension, so neither may contain a path separator. Check the server that produced this manifest.");
                }
            }
            return c2853i;
        }

        private a() {
        }
    }

    public /* synthetic */ C2853i(C9500b c9500b, UUID uuid, String str, Date date, String str2, JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2, Uri uri, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(c9500b, uuid, str, date, str2, jSONObject, jSONArray, jSONObject2, uri, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:108:0x0240  */
    /* JADX WARN: Code duplicated, block: B:109:0x0245 A[Catch: JSONException -> 0x03bf, TRY_LEAVE, TryCatch #5 {JSONException -> 0x03bf, blocks: (B:106:0x0206, B:109:0x0245), top: B:206:0x0206 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0255 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x025b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0266 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0270 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x027c A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0286 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0291 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x029b A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x02a6 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02b0 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02bb A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02c5 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02cb A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02d4 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02de A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02e4 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02ed A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x02f3 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:152:0x0301 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x030f A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0315  */
    /* JADX WARN: Code duplicated, block: B:159:0x031d A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0327 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0333 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x033d A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0348 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0352 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x035d A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0367 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0372 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x037c A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0382 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x038b A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0395 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x039b A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x03a4 A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x03aa A[Catch: JSONException -> 0x0263, TryCatch #0 {JSONException -> 0x0263, blocks: (B:149:0x02f5, B:188:0x03ac, B:152:0x0301, B:154:0x030f, B:157:0x0317, B:158:0x031c, B:159:0x031d, B:161:0x0327, B:162:0x0333, B:164:0x033d, B:165:0x0348, B:167:0x0352, B:168:0x035d, B:170:0x0367, B:171:0x0372, B:173:0x037c, B:175:0x0382, B:176:0x0385, B:177:0x038a, B:178:0x038b, B:180:0x0395, B:182:0x039b, B:183:0x039e, B:184:0x03a3, B:185:0x03a4, B:187:0x03aa, B:189:0x03b3, B:190:0x03b8, B:111:0x024b, B:113:0x0255, B:116:0x025d, B:117:0x0262, B:120:0x0266, B:122:0x0270, B:123:0x027c, B:125:0x0286, B:126:0x0291, B:128:0x029b, B:129:0x02a6, B:131:0x02b0, B:132:0x02bb, B:134:0x02c5, B:136:0x02cb, B:137:0x02ce, B:138:0x02d3, B:139:0x02d4, B:141:0x02de, B:143:0x02e4, B:144:0x02e7, B:145:0x02ec, B:146:0x02ed, B:148:0x02f3, B:191:0x03b9, B:192:0x03be), top: B:198:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0206 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x025d A[SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public static final List m11146j(C2853i c2853i) {
        Class cls;
        Class cls2;
        Class cls3;
        JSONArray jSONArray;
        int length;
        int i10;
        String str;
        JSONObject jSONObject;
        InterfaceC8064d interfaceC8064dM34599b;
        Object obj;
        String string;
        Object jSONObject2;
        Object jSONArray2;
        InterfaceC8064d interfaceC8064dM34599b2;
        Object obj2;
        String string2;
        Object jSONObject3;
        Object jSONArray3;
        String string3;
        String string4;
        C2853i c2853i2 = c2853i;
        String str2 = ImagesContract.URL;
        Class cls4 = Boolean.TYPE;
        Class cls5 = Long.TYPE;
        Class cls6 = Integer.TYPE;
        Class cls7 = Double.TYPE;
        ArrayList arrayList = new ArrayList();
        try {
            String string5 = c2853i2.f10230f.getString("key");
            cls = JSONObject.class;
            try {
                JSONObject jSONObject4 = c2853i2.f10230f;
                if (jSONObject4.has("fileExtension")) {
                    cls2 = JSONArray.class;
                    try {
                        InterfaceC8064d interfaceC8064dM34599b3 = C8010F.m34599b(String.class);
                        cls3 = cls4;
                        try {
                            if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(String.class))) {
                                string3 = jSONObject4.getString("fileExtension");
                                if (string3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls7))) {
                                string3 = (String) Double.valueOf(jSONObject4.getDouble("fileExtension"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls6))) {
                                string3 = (String) Integer.valueOf(jSONObject4.getInt("fileExtension"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls5))) {
                                string3 = (String) Long.valueOf(jSONObject4.getLong("fileExtension"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls3))) {
                                string3 = (String) Boolean.valueOf(jSONObject4.getBoolean("fileExtension"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls2))) {
                                Object jSONArray4 = jSONObject4.getJSONArray("fileExtension");
                                if (jSONArray4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string3 = (String) jSONArray4;
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls))) {
                                Object jSONObject5 = jSONObject4.getJSONObject("fileExtension");
                                if (jSONObject5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string3 = (String) jSONObject5;
                            } else {
                                Object obj3 = jSONObject4.get("fileExtension");
                                if (obj3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string3 = (String) obj3;
                            }
                        } catch (JSONException e10) {
                            e = e10;
                            Log.e(f10224p, "Could not read launch asset from manifest", e);
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        cls3 = cls4;
                        Log.e(f10224p, "Could not read launch asset from manifest", e);
                        jSONArray = c2853i2.f10231g;
                        if (jSONArray != null) {
                            length = c2853i2.f10231g.length();
                            i10 = 0;
                            while (i10 < length) {
                                try {
                                    jSONObject = c2853i2.f10231g.getJSONObject(i10);
                                    C2076a c2076a = new C2076a(jSONObject.getString("key"), jSONObject.getString("fileExtension"));
                                    c2076a.m8006K(Uri.parse(jSONObject.getString(str2)));
                                    c2076a.m8030x((JSONObject) c2853i.m11148l().get(jSONObject.getString("key")));
                                    Intrinsics.m34619d(jSONObject);
                                    if (jSONObject.has("embeddedAssetFilename")) {
                                        interfaceC8064dM34599b = C8010F.m34599b(String.class);
                                        str = str2;
                                        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                                            string = jSONObject.getString("embeddedAssetFilename");
                                            if (string == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls7))) {
                                            string = (String) Double.valueOf(jSONObject.getDouble("embeddedAssetFilename"));
                                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls6))) {
                                            string = (String) Integer.valueOf(jSONObject.getInt("embeddedAssetFilename"));
                                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls5))) {
                                            string = (String) Long.valueOf(jSONObject.getLong("embeddedAssetFilename"));
                                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                                            string = (String) Boolean.valueOf(jSONObject.getBoolean("embeddedAssetFilename"));
                                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                                            jSONArray2 = jSONObject.getJSONArray("embeddedAssetFilename");
                                            if (jSONArray2 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string = (String) jSONArray2;
                                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                                            jSONObject2 = jSONObject.getJSONObject("embeddedAssetFilename");
                                            if (jSONObject2 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string = (String) jSONObject2;
                                        } else {
                                            obj = jSONObject.get("embeddedAssetFilename");
                                            if (obj == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string = (String) obj;
                                        }
                                    } else {
                                        str = str2;
                                        string = null;
                                    }
                                    try {
                                        c2076a.m8028v(string);
                                        if (jSONObject.has("hash")) {
                                            interfaceC8064dM34599b2 = C8010F.m34599b(String.class);
                                            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                                                string2 = jSONObject.getString("hash");
                                                if (string2 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls7))) {
                                                string2 = (String) Double.valueOf(jSONObject.getDouble("hash"));
                                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls6))) {
                                                string2 = (String) Integer.valueOf(jSONObject.getInt("hash"));
                                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls5))) {
                                                string2 = (String) Long.valueOf(jSONObject.getLong("hash"));
                                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                                                string2 = (String) Boolean.valueOf(jSONObject.getBoolean("hash"));
                                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                                                jSONArray3 = jSONObject.getJSONArray("hash");
                                                if (jSONArray3 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string2 = (String) jSONArray3;
                                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                                                jSONObject3 = jSONObject.getJSONObject("hash");
                                                if (jSONObject3 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string2 = (String) jSONObject3;
                                            } else {
                                                obj2 = jSONObject.get("hash");
                                                if (obj2 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                                string2 = (String) obj2;
                                            }
                                        } else {
                                            string2 = null;
                                        }
                                        c2076a.m8029w(string2);
                                        arrayList.add(c2076a);
                                    } catch (JSONException e12) {
                                        e = e12;
                                        Log.e(f10224p, "Could not read asset from manifest", e);
                                    }
                                } catch (JSONException e13) {
                                    e = e13;
                                    str = str2;
                                }
                                i10++;
                                c2853i2 = c2853i;
                                str2 = str;
                            }
                        }
                        return arrayList;
                    }
                } else {
                    cls2 = JSONArray.class;
                    cls3 = cls4;
                    string3 = null;
                }
                C2076a c2076a2 = new C2076a(string5, string3);
                c2076a2.m8006K(Uri.parse(c2853i2.f10230f.getString(ImagesContract.URL)));
                c2076a2.m8030x((JSONObject) c2853i2.m11148l().get(c2853i2.f10230f.getString("key")));
                c2076a2.m7998C(true);
                c2076a2.m8028v("app.bundle");
                JSONObject jSONObject6 = c2853i2.f10230f;
                if (jSONObject6.has("hash")) {
                    InterfaceC8064d interfaceC8064dM34599b4 = C8010F.m34599b(String.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(String.class))) {
                        string4 = jSONObject6.getString("hash");
                        if (string4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls7))) {
                        string4 = (String) Double.valueOf(jSONObject6.getDouble("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls6))) {
                        string4 = (String) Integer.valueOf(jSONObject6.getInt("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls5))) {
                        string4 = (String) Long.valueOf(jSONObject6.getLong("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls3))) {
                        string4 = (String) Boolean.valueOf(jSONObject6.getBoolean("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls2))) {
                        Object jSONArray5 = jSONObject6.getJSONArray("hash");
                        if (jSONArray5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) jSONArray5;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls))) {
                        Object jSONObject7 = jSONObject6.getJSONObject("hash");
                        if (jSONObject7 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) jSONObject7;
                    } else {
                        Object obj4 = jSONObject6.get("hash");
                        if (obj4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) obj4;
                    }
                } else {
                    string4 = null;
                }
                c2076a2.m8029w(string4);
                arrayList.add(c2076a2);
            } catch (JSONException e14) {
                e = e14;
                cls2 = JSONArray.class;
                cls3 = cls4;
                Log.e(f10224p, "Could not read launch asset from manifest", e);
                jSONArray = c2853i2.f10231g;
                if (jSONArray != null) {
                    length = c2853i2.f10231g.length();
                    i10 = 0;
                    while (i10 < length) {
                        jSONObject = c2853i2.f10231g.getJSONObject(i10);
                        C2076a c2076a3 = new C2076a(jSONObject.getString("key"), jSONObject.getString("fileExtension"));
                        c2076a3.m8006K(Uri.parse(jSONObject.getString(str2)));
                        c2076a3.m8030x((JSONObject) c2853i.m11148l().get(jSONObject.getString("key")));
                        Intrinsics.m34619d(jSONObject);
                        if (jSONObject.has("embeddedAssetFilename")) {
                            str = str2;
                            string = null;
                        } else {
                            interfaceC8064dM34599b = C8010F.m34599b(String.class);
                            str = str2;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                                string = jSONObject.getString("embeddedAssetFilename");
                                if (string == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls7))) {
                                string = (String) Double.valueOf(jSONObject.getDouble("embeddedAssetFilename"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls6))) {
                                string = (String) Integer.valueOf(jSONObject.getInt("embeddedAssetFilename"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls5))) {
                                string = (String) Long.valueOf(jSONObject.getLong("embeddedAssetFilename"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                                string = (String) Boolean.valueOf(jSONObject.getBoolean("embeddedAssetFilename"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                                jSONArray2 = jSONObject.getJSONArray("embeddedAssetFilename");
                                if (jSONArray2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string = (String) jSONArray2;
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                                jSONObject2 = jSONObject.getJSONObject("embeddedAssetFilename");
                                if (jSONObject2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string = (String) jSONObject2;
                            } else {
                                obj = jSONObject.get("embeddedAssetFilename");
                                if (obj == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string = (String) obj;
                            }
                        }
                        c2076a3.m8028v(string);
                        if (jSONObject.has("hash")) {
                            string2 = null;
                        } else {
                            interfaceC8064dM34599b2 = C8010F.m34599b(String.class);
                            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                                string2 = jSONObject.getString("hash");
                                if (string2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls7))) {
                                string2 = (String) Double.valueOf(jSONObject.getDouble("hash"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls6))) {
                                string2 = (String) Integer.valueOf(jSONObject.getInt("hash"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls5))) {
                                string2 = (String) Long.valueOf(jSONObject.getLong("hash"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                                string2 = (String) Boolean.valueOf(jSONObject.getBoolean("hash"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                                jSONArray3 = jSONObject.getJSONArray("hash");
                                if (jSONArray3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string2 = (String) jSONArray3;
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                                jSONObject3 = jSONObject.getJSONObject("hash");
                                if (jSONObject3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string2 = (String) jSONObject3;
                            } else {
                                obj2 = jSONObject.get("hash");
                                if (obj2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string2 = (String) obj2;
                            }
                        }
                        c2076a3.m8029w(string2);
                        arrayList.add(c2076a3);
                        i10++;
                        c2853i2 = c2853i;
                        str2 = str;
                    }
                }
                return arrayList;
            }
        } catch (JSONException e15) {
            e = e15;
            cls = JSONObject.class;
        }
        jSONArray = c2853i2.f10231g;
        if (jSONArray != null && jSONArray.length() > 0) {
            length = c2853i2.f10231g.length();
            i10 = 0;
            while (i10 < length) {
                jSONObject = c2853i2.f10231g.getJSONObject(i10);
                C2076a c2076a4 = new C2076a(jSONObject.getString("key"), jSONObject.getString("fileExtension"));
                c2076a4.m8006K(Uri.parse(jSONObject.getString(str2)));
                c2076a4.m8030x((JSONObject) c2853i.m11148l().get(jSONObject.getString("key")));
                Intrinsics.m34619d(jSONObject);
                if (jSONObject.has("embeddedAssetFilename")) {
                    str = str2;
                    string = null;
                } else {
                    interfaceC8064dM34599b = C8010F.m34599b(String.class);
                    str = str2;
                    if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                        string = jSONObject.getString("embeddedAssetFilename");
                        if (string == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls7))) {
                        string = (String) Double.valueOf(jSONObject.getDouble("embeddedAssetFilename"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls6))) {
                        string = (String) Integer.valueOf(jSONObject.getInt("embeddedAssetFilename"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls5))) {
                        string = (String) Long.valueOf(jSONObject.getLong("embeddedAssetFilename"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                        string = (String) Boolean.valueOf(jSONObject.getBoolean("embeddedAssetFilename"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                        jSONArray2 = jSONObject.getJSONArray("embeddedAssetFilename");
                        if (jSONArray2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string = (String) jSONArray2;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                        jSONObject2 = jSONObject.getJSONObject("embeddedAssetFilename");
                        if (jSONObject2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string = (String) jSONObject2;
                    } else {
                        obj = jSONObject.get("embeddedAssetFilename");
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string = (String) obj;
                    }
                }
                c2076a4.m8028v(string);
                if (jSONObject.has("hash")) {
                    string2 = null;
                } else {
                    interfaceC8064dM34599b2 = C8010F.m34599b(String.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                        string2 = jSONObject.getString("hash");
                        if (string2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls7))) {
                        string2 = (String) Double.valueOf(jSONObject.getDouble("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls6))) {
                        string2 = (String) Integer.valueOf(jSONObject.getInt("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls5))) {
                        string2 = (String) Long.valueOf(jSONObject.getLong("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                        string2 = (String) Boolean.valueOf(jSONObject.getBoolean("hash"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                        jSONArray3 = jSONObject.getJSONArray("hash");
                        if (jSONArray3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string2 = (String) jSONArray3;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                        jSONObject3 = jSONObject.getJSONObject("hash");
                        if (jSONObject3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string2 = (String) jSONObject3;
                    } else {
                        obj2 = jSONObject.get("hash");
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string2 = (String) obj2;
                    }
                }
                c2076a4.m8029w(string2);
                arrayList.add(c2076a4);
                i10++;
                c2853i2 = c2853i;
                str2 = str;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Map m11147k(C2853i c2853i) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = c2853i.f10232h;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        boolean zHas = jSONObject3.has("assetRequestHeaders");
        Class cls = Boolean.TYPE;
        Class cls2 = Long.TYPE;
        Class cls3 = Integer.TYPE;
        Class cls4 = Double.TYPE;
        if (zHas) {
            InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                Object string = jSONObject3.getString("assetRequestHeaders");
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject = (JSONObject) string;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                jSONObject = (JSONObject) Double.valueOf(jSONObject3.getDouble("assetRequestHeaders"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                jSONObject = (JSONObject) Integer.valueOf(jSONObject3.getInt("assetRequestHeaders"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                jSONObject = (JSONObject) Long.valueOf(jSONObject3.getLong("assetRequestHeaders"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                jSONObject = (JSONObject) Boolean.valueOf(jSONObject3.getBoolean("assetRequestHeaders"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray = jSONObject3.getJSONArray("assetRequestHeaders");
                if (jSONArray == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject = (JSONObject) jSONArray;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                jSONObject = jSONObject3.getJSONObject("assetRequestHeaders");
                if (jSONObject == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            } else {
                Object obj = jSONObject3.get("assetRequestHeaders");
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject = (JSONObject) obj;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return AbstractC7944L.m34333i();
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceG = AbstractC8092j.m34774g(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : sequenceG) {
            String str = (String) obj2;
            InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(JSONObject.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                Object string2 = jSONObject.getString(str);
                if (string2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject2 = (JSONObject) string2;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
                jSONObject2 = (JSONObject) Double.valueOf(jSONObject.getDouble(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                jSONObject2 = (JSONObject) Integer.valueOf(jSONObject.getInt(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                jSONObject2 = (JSONObject) Long.valueOf(jSONObject.getLong(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                jSONObject2 = (JSONObject) Boolean.valueOf(jSONObject.getBoolean(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray2 = jSONObject.getJSONArray(str);
                if (jSONArray2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject2 = (JSONObject) jSONArray2;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
                jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            } else {
                Object obj3 = jSONObject.get(str);
                if (obj3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject2 = (JSONObject) obj3;
            }
            linkedHashMap.put(obj2, jSONObject2);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: l */
    private final Map m11148l() {
        return (Map) this.f10236l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m11149n(C2853i c2853i) {
        return c2853i.mo11135a().m40367h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final C2079d m11150o(C2853i c2853i) {
        C2079d c2079d = new C2079d(c2853i.f10226b, c2853i.f10228d, c2853i.f10229e, c2853i.f10227c, c2853i.mo11135a().m40366f(), c2853i.f10233i, c2853i.f10234j);
        if (c2853i.mo11137c()) {
            c2079d.m8062v(EnumC2168b.DEVELOPMENT);
        }
        return c2079d;
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: b */
    public List mo11136b() {
        return (List) this.f10237m.getValue();
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: c */
    public boolean mo11137c() {
        return ((Boolean) this.f10238n.getValue()).booleanValue();
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: d */
    public C2079d mo11138d() {
        return (C2079d) this.f10235k.getValue();
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C9500b mo11135a() {
        return this.f10225a;
    }

    private C2853i(C9500b c9500b, UUID uuid, String str, Date date, String str2, JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2, Uri uri, Map map) {
        this.f10225a = c9500b;
        this.f10226b = uuid;
        this.f10227c = str;
        this.f10228d = date;
        this.f10229e = str2;
        this.f10230f = jSONObject;
        this.f10231g = jSONArray;
        this.f10232h = jSONObject2;
        this.f10233i = uri;
        this.f10234j = map;
        this.f10235k = AbstractC8202g.m35228a(new Function0() { // from class: X7.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2853i.m11150o(this.f10219a);
            }
        });
        this.f10236l = AbstractC8202g.m35228a(new Function0() { // from class: X7.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2853i.m11147k(this.f10220a);
            }
        });
        this.f10237m = AbstractC8202g.m35228a(new Function0() { // from class: X7.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2853i.m11146j(this.f10221a);
            }
        });
        this.f10238n = AbstractC8202g.m35228a(new Function0() { // from class: X7.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C2853i.m11149n(this.f10222a));
            }
        });
    }
}
