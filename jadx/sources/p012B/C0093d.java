package p012B;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: B.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0093d {

    /* JADX INFO: renamed from: a */
    private final Shader f410a;

    /* JADX INFO: renamed from: b */
    private final ColorStateList f411b;

    /* JADX INFO: renamed from: c */
    private int f412c;

    private C0093d(Shader shader, ColorStateList colorStateList, int i10) {
        this.f410a = shader;
        this.f411b = colorStateList;
        this.f412c = i10;
    }

    /* JADX INFO: renamed from: a */
    private static C0093d m389a(Resources resources, int i10, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return m392d(AbstractC0098i.m425b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m391c(AbstractC0092c.m382b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* JADX INFO: renamed from: b */
    static C0093d m390b(int i10) {
        return new C0093d(null, null, i10);
    }

    /* JADX INFO: renamed from: c */
    static C0093d m391c(ColorStateList colorStateList) {
        return new C0093d(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: d */
    static C0093d m392d(Shader shader) {
        return new C0093d(shader, null, 0);
    }

    /* JADX INFO: renamed from: g */
    public static C0093d m393g(Resources resources, int i10, Resources.Theme theme) {
        try {
            return m389a(resources, i10, theme);
        } catch (Exception e10) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m394e() {
        return this.f412c;
    }

    /* JADX INFO: renamed from: f */
    public Shader m395f() {
        return this.f410a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m396h() {
        return this.f410a != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m397i() {
        ColorStateList colorStateList;
        return this.f410a == null && (colorStateList = this.f411b) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public boolean m398j(int[] iArr) {
        if (!m397i()) {
            return false;
        }
        ColorStateList colorStateList = this.f411b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f412c) {
            return false;
        }
        this.f412c = colorForState;
        return true;
    }

    /* JADX INFO: renamed from: k */
    public void m399k(int i10) {
        this.f412c = i10;
    }

    /* JADX INFO: renamed from: l */
    public boolean m400l() {
        return m396h() || this.f412c != 0;
    }
}
