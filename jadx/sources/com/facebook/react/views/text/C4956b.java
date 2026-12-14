package com.facebook.react.views.text;

import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.text.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4956b {

    /* JADX INFO: renamed from: a */
    public static final C4956b f19768a = new C4956b();

    private C4956b() {
    }

    /* JADX INFO: renamed from: a */
    public static final WritableArray m21668a(CharSequence text, Layout layout, DisplayMetrics dm) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(dm, "dm");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        TextPaint textPaint = new TextPaint(layout.getPaint());
        textPaint.setTextSize(textPaint.getTextSize() * 100.0f);
        Rect rect = new Rect();
        int i10 = 0;
        int i11 = 1;
        textPaint.getTextBounds("T", 0, 1, rect);
        float fHeight = (rect.height() / 100.0f) / dm.density;
        Rect rect2 = new Rect();
        String str = "x";
        textPaint.getTextBounds("x", 0, 1, rect2);
        float fHeight2 = (rect2.height() / 100.0f) / dm.density;
        int lineCount = layout.getLineCount();
        while (i10 < lineCount) {
            float lineWidth = (text.length() <= 0 || text.charAt(layout.getLineEnd(i10) - i11) != '\n') ? layout.getLineWidth(i10) : layout.getLineMax(i10);
            Rect rect3 = new Rect();
            layout.getLineBounds(i10, rect3);
            WritableMap writableMapCreateMap = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
            readableMapBuilder.put(str, layout.getLineLeft(i10) / dm.density);
            readableMapBuilder.put("y", rect3.top / dm.density);
            readableMapBuilder.put("width", lineWidth / dm.density);
            readableMapBuilder.put("height", rect3.height() / dm.density);
            readableMapBuilder.put("descender", layout.getLineDescent(i10) / dm.density);
            readableMapBuilder.put("ascender", (-layout.getLineAscent(i10)) / dm.density);
            readableMapBuilder.put("baseline", layout.getLineBaseline(i10) / dm.density);
            readableMapBuilder.put("capHeight", fHeight);
            readableMapBuilder.put("xHeight", fHeight2);
            readableMapBuilder.put("text", text.subSequence(layout.getLineStart(i10), layout.getLineEnd(i10)).toString());
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            i10++;
            str = str;
            lineCount = lineCount;
            i11 = 1;
        }
        return writableArrayCreateArray;
    }
}
