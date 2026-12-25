package y7;

import com.github.luben.zstd.BuildConfig;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 {

    /* renamed from: j, reason: collision with root package name */
    public static final byte[][] f10068j = j.n("pois", "place_labels", "street_labels", "public_transport", "mountain_peaks", "streets_polygons_labels");

    /* renamed from: k, reason: collision with root package name */
    public static final byte[][] f10069k = j.n("name", "name_en", "amenity", "emergency", "man_made", "tower:type", "highway", "shop", "tourism", "office", "leisure", "historic", "natural");

    /* renamed from: l, reason: collision with root package name */
    public static final byte[][] f10070l = j.n("name", "name_en", "kind", "iata");

    /* renamed from: m, reason: collision with root package name */
    public static final byte[][] f10071m = j.n("name", "name_en", "kind", "population");

    /* renamed from: n, reason: collision with root package name */
    public static final byte[][] f10072n = j.n("name", "name_en", "kind", "ele");

    /* renamed from: o, reason: collision with root package name */
    public static final byte[][] f10073o = j.n("name", "name_en", "kind", "ref");

    /* renamed from: p, reason: collision with root package name */
    public static final Set f10074p = d8.l.q0(new String[]{"artwork", "information", "vending_machine", "recycling", "bench", "bicycle_rental"});

    /* renamed from: q, reason: collision with root package name */
    public static final Set f10075q = d8.l.q0(new String[]{"rail", "narrow_gauge", "tram", "light_rail", "funicular", "subway", "monorail", "runway", "taxiway"});

    /* renamed from: d, reason: collision with root package name */
    public int f10079d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f10080f;

    /* renamed from: h, reason: collision with root package name */
    public int f10082h;

    /* renamed from: i, reason: collision with root package name */
    public int f10083i;

    /* renamed from: a, reason: collision with root package name */
    public final v2.h f10076a = new v2.h(3);

    /* renamed from: b, reason: collision with root package name */
    public final o0 f10077b = new o0();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f10078c = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f10081g = new ArrayList();

    public static final String d(String[] strArr, p0 p0Var, int i10) {
        String str = BuildConfig.FLAVOR;
        if (i10 < 0 || i10 >= strArr.length) {
            return BuildConfig.FLAVOR;
        }
        String str2 = strArr[i10];
        if (str2 == null) {
            String g5 = p0Var.g(i10);
            if (g5 != null) {
                str = g5;
            }
            strArr[i10] = str;
            return str;
        }
        return str2;
    }

    public final String a(String str, String str2, String str3) {
        String str4;
        r8.c cVar;
        String str5;
        String str6 = null;
        if (str2 != null && !str2.equals(str)) {
            str4 = str2;
        } else {
            str4 = null;
        }
        if (str2 == null && str != null) {
            HashMap hashMap = this.f10078c;
            if (hashMap.size() > 5000) {
                hashMap.clear();
            }
            if (hashMap.containsKey(str)) {
                str4 = (String) hashMap.get(str);
            } else {
                if (!r2.d(str) && (cVar = (r8.c) r2.f10165a.getValue()) != null && (str5 = (String) cVar.g(str)) != null) {
                    StringBuilder sb2 = new StringBuilder(str5.length());
                    String normalize = Normalizer.normalize(str5, Normalizer.Form.NFD);
                    s8.j.e("normalize(...)", normalize);
                    int i10 = 0;
                    while (i10 < normalize.length()) {
                        int codePointAt = normalize.codePointAt(i10);
                        if ((768 > codePointAt || codePointAt >= 847) && ((848 > codePointAt || codePointAt >= 856) && (861 > codePointAt || codePointAt >= 867))) {
                            sb2.appendCodePoint(codePointAt);
                        }
                        i10 += Character.charCount(codePointAt);
                    }
                    Normalizer.Form form = Normalizer.Form.NFC;
                    String normalize2 = Normalizer.normalize(sb2, form);
                    if (!s8.j.b(normalize2, Normalizer.normalize(str, form))) {
                        str6 = normalize2;
                    }
                }
                hashMap.put(str, str6);
                str4 = str6;
            }
        }
        if (str4 != null && str3 != null) {
            return e2.a.j(str4, " · ", str3);
        }
        if (str4 == null) {
            return str3;
        }
        return str4;
    }

    public final u b(int i10, int i11, p0 p0Var) {
        int i12;
        if (i10 >= 0 && i11 >= 0 && i10 < (i12 = p0Var.f10133b) && i11 < i12) {
            double d10 = i12;
            double d11 = ((i10 + 0.5d) / d10) + this.e;
            double d12 = ((i11 + 0.5d) / d10) + this.f10080f;
            double d13 = 1 << this.f10079d;
            double d14 = 180;
            return new u((Math.atan(Math.sinh((1 - ((2 * d12) / d13)) * 3.141592653589793d)) * d14) / 3.141592653589793d, ((d11 / d13) * 360) - d14);
        }
        return null;
    }

    public final u c(o0 o0Var, p0 p0Var) {
        if (o0Var.c()) {
            return b(o0Var.f10118h, o0Var.f10119i, p0Var);
        }
        return null;
    }
}
