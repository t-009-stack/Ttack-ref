package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import android.graphics.Paint;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class df {

    /* renamed from: a, reason: collision with root package name */
    public static final List f1562a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f1563b;

    static {
        List K = z.c.K(new bf("hospital", "cross.fill", "amenity", z.c.K("hospital", "clinic", "doctors"), true), new bf("pharmacy", "pills.fill", "amenity", z.c.J("pharmacy"), true), new bf("water", "drop.fill", "amenity", z.c.K("drinking_water", "water_point"), true), new bf("shelter", "house.lodge.fill", "amenity", z.c.J("shelter"), true), new bf("police", "shield.fill", "amenity", z.c.J("police"), true), new bf("fire", "flame.fill", "amenity", z.c.J("fire_station"), true), new bf("fuel", "fuelpump.fill", "amenity", z.c.J("fuel"), false), new bf("toilets", "toilet.fill", "amenity", z.c.J("toilets"), false), new bf("aed", "bolt.heart.fill", "emergency", z.c.J("defibrillator"), true), new bf("food", "cart.fill", "shop", z.c.K("supermarket", "convenience"), false), new bf("tools", "hammer.fill", "shop", z.c.K("hardware", "doityourself"), false), new bf("camp", "tent.fill", "tourism", z.c.K("camp_site", "alpine_hut", "wilderness_hut"), false));
        f1562a = K;
        ArrayList arrayList = new ArrayList(d8.p.T(K, 10));
        Iterator it = K.iterator();
        while (it.hasNext()) {
            arrayList.add("poi-".concat(((bf) it.next()).f1486a));
        }
        f1563b = (String[]) d8.o.v0(arrayList, z.c.K("atlas-city", "atlas-town", "atlas-village", "world-city", "world-town")).toArray(new String[0]);
    }

    public static Map a(List list) {
        return d8.c0.I(new c8.j("type", "FeatureCollection"), new c8.j("features", list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(f3.a aVar, f3.g gVar, k3.h0 h0Var) {
        if (h0Var instanceof k3.f0) {
            Iterator it = ((Iterable) h0Var).iterator();
            while (it.hasNext()) {
                b(aVar, gVar, (k3.h0) it.next());
            }
        } else {
            if (h0Var instanceof k3.j0) {
                k3.j0 j0Var = (k3.j0) h0Var;
                if (j0Var.S != null) {
                    List list = j0Var.Q;
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    f3.i e = k3.a.e(arrayList, f3.l.a());
                    e.j(j0Var.R);
                    aVar.k(e, gVar);
                    return;
                }
                return;
            }
            throw new RuntimeException();
        }
    }

    public static Map c(String str, List list, Map map) {
        s8.j.f("properties", map);
        return d8.c0.I(new c8.j("type", "Feature"), new c8.j("properties", map), new c8.j("geometry", d8.c0.I(new c8.j("type", str), new c8.j("coordinates", list))));
    }

    public static ArrayList d(String str, cf cfVar) {
        Iterable iterable;
        e8.g j7 = j("built", "fill", str, "land", d8.c0.H(new c8.j("fill-color", cfVar.e)), f("residential", "industrial", "commercial", "retail", "garages", "railway"), null, null, 192);
        e8.g j9 = j("wood", "fill", str, "land", d8.c0.H(new c8.j("fill-color", cfVar.f1520c)), f("forest", "scrub", "swamp", "bog", "marsh", "wetland"), null, null, 192);
        e8.g j10 = j("green", "fill", str, "land", d8.c0.I(new c8.j("fill-color", cfVar.f1521d), new c8.j("fill-opacity", Double.valueOf(0.8d))), f("grass", "grassland", "meadow", "park", "garden", "village_green", "recreation_ground", "golf_course", "cemetery", "allotments", "orchard", "vineyard", "farmland", "heath"), null, null, 192);
        String str2 = cfVar.f1519b;
        List K = z.c.K(j7, j9, j10, j("ocean", "fill", str, "ocean", d8.c0.H(new c8.j("fill-color", str2)), null, null, null, 224), j("lakes", "fill", str, "water_polygons", d8.c0.H(new c8.j("fill-color", str2)), null, null, null, 224), j("rivers", "line", str, "water_lines", d8.c0.I(new c8.j("line-color", str2), new c8.j("line-width", n(new c8.j(Double.valueOf(6.0d), Double.valueOf(0.6d)), new c8.j(Double.valueOf(12.0d), Double.valueOf(1.6d)), new c8.j(Double.valueOf(16.0d), Double.valueOf(5.0d))))), null, null, d8.c0.I(new c8.j("line-cap", "round"), new c8.j("line-join", "round")), 96));
        if (str.equals("atlas")) {
            iterable = z.c.J(j("buildings", "fill", str, "buildings", d8.c0.H(new c8.j("fill-color", cfVar.f1522f)), null, Double.valueOf(14.0d), null, 160));
        } else {
            iterable = d8.v.P;
        }
        return d8.o.v0(K, iterable);
    }

    public static Bitmap e(String str, long j7, long j9, float f10) {
        s8.j.f("name", str);
        float f11 = h7.g().getResources().getDisplayMetrics().density * f10;
        int i10 = (int) f11;
        Bitmap createBitmap = Bitmap.createBitmap(i10, i10, Bitmap.Config.ARGB_8888);
        s8.j.e("createBitmap(...)", createBitmap);
        f3.a a10 = f3.y.a(new f3.f(createBitmap));
        float f12 = 2;
        long floatToRawIntBits = (Float.floatToRawIntBits(r4) << 32) | (Float.floatToRawIntBits(r4) & 4294967295L);
        f3.g g5 = f3.y.g();
        g5.B(j7);
        ((Paint) g5.f3530c).setAntiAlias(true);
        a10.n((f11 / f12) - (f11 / f10), floatToRawIntBits, g5);
        float f13 = 0.62f * f11;
        float f14 = (f11 - f13) / f12;
        a10.i(f14, f14);
        k3.e D1 = e9.D1(str);
        a10.m();
        a10.c(f13 / D1.f5788d, f13 / D1.e);
        f3.g g10 = f3.y.g();
        g10.B(j9);
        ((Paint) g10.f3530c).setAntiAlias(true);
        b(a10, g10, D1.f5789f);
        a10.j();
        return createBitmap;
    }

    public static List f(String... strArr) {
        return z.c.K("in", z.c.K("get", "kind"), z.c.K("literal", d8.l.p0(strArr)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList g(String str, cf cfVar) {
        List list;
        List list2;
        Double valueOf = Double.valueOf(8.0d);
        Double valueOf2 = Double.valueOf(14.0d);
        Double valueOf3 = Double.valueOf(13.0d);
        Double valueOf4 = Double.valueOf(15.0d);
        Double valueOf5 = Double.valueOf(11.0d);
        List m10 = m(true);
        List m11 = m(false);
        c8.j jVar = new c8.j("text-color", cfVar.f1530n);
        String str2 = cfVar.f1531o;
        c8.j jVar2 = new c8.j("text-halo-color", str2);
        Double valueOf6 = Double.valueOf(1.4d);
        Map I = d8.c0.I(jVar, jVar2, new c8.j("text-halo-width", valueOf6));
        ArrayList arrayList = new ArrayList();
        if (str.equals("atlas")) {
            arrayList.add(j("street-names", "symbol", str, "street_labels", I, null, Double.valueOf(13.5d), d8.c0.I(new c8.j("symbol-placement", "line"), new c8.j("text-field", m11), new c8.j("text-font", z.c.J("regular")), new c8.j("text-size", n(new c8.j(valueOf3, Double.valueOf(10.0d)), new c8.j(Double.valueOf(17.0d), valueOf2)))), 32));
            arrayList.add(h(str, I, m10, "village", z.c.K("village", "hamlet", "suburb", "quarter", "neighbourhood", "isolated_dwelling", "farm"), "regular", 11.0d, new c8.j(valueOf5, valueOf5), new c8.j(valueOf4, valueOf4)));
            list = m10;
        } else {
            list = m10;
            Map I2 = d8.c0.I(new c8.j("text-color", cfVar.f1529m), new c8.j("text-halo-color", str2), new c8.j("text-halo-width", valueOf6));
            List K = z.c.K("==", z.c.K("get", "admin_level"), 2);
            List K2 = z.c.K("coalesce", z.c.K("get", "name_en"), z.c.K("get", "name"), BuildConfig.FLAVOR);
            List list3 = jb.f1817a;
            if (!jb.f().f1657a.equals("en") && !jb.f().f1657a.equals("hi")) {
                Map I3 = d8.c0.I(new c8.j("United States", "United States of America"), new c8.j("Türkiye", "Turkey"), new c8.j("Congo - Kinshasa", "Democratic Republic of the Congo"), new c8.j("Congo - Brazzaville", "Republic of the Congo"), new c8.j("Myanmar (Burma)", "Myanmar"), new c8.j("Bosnia & Herzegovina", "Bosnia and Herzegovina"), new c8.j("Côte d’Ivoire", "Côte d'Ivoire"), new c8.j("Trinidad & Tobago", "Trinidad and Tobago"), new c8.j("Palestinian Territories", "Palestine"));
                ArrayList a10 = z.c.a("match", K2);
                HashSet hashSet = new HashSet();
                String[] iSOCountries = Locale.getISOCountries();
                s8.j.e("getISOCountries(...)", iSOCountries);
                int length = iSOCountries.length;
                int i10 = 0;
                while (i10 < length) {
                    List list4 = K2;
                    String[] strArr = iSOCountries;
                    Locale build = new Locale.Builder().setRegion(iSOCountries[i10]).build();
                    String displayCountry = build.getDisplayCountry(Locale.ENGLISH);
                    List list5 = jb.f1817a;
                    int i11 = length;
                    String displayCountry2 = build.getDisplayCountry(jb.f().f1658b);
                    int i12 = i10;
                    ArrayList f02 = d8.l.f0(new String[]{displayCountry, I3.get(displayCountry)});
                    int size = f02.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Object obj = f02.get(i13);
                        i13++;
                        Map map = I3;
                        String str3 = (String) obj;
                        if (hashSet.add(str3)) {
                            a10.add(str3);
                            a10.add(displayCountry2);
                        }
                        I3 = map;
                    }
                    i10 = i12 + 1;
                    K2 = list4;
                    iSOCountries = strArr;
                    length = i11;
                }
                list2 = d8.o.v0(a10, z.c.J(K2));
            } else {
                list2 = K2;
            }
            arrayList.add(j("countries", "symbol", str, "boundary_labels", I2, K, null, d8.c0.I(new c8.j("text-field", list2), new c8.j("text-font", z.c.J("medium")), new c8.j("text-size", n(new c8.j(Double.valueOf(2.0d), valueOf5), new c8.j(Double.valueOf(6.0d), Double.valueOf(19.0d)))), new c8.j("text-max-width", 7)), 64));
        }
        List list6 = list;
        arrayList.add(h(str, I, list6, "town", z.c.J("town"), "regular", 8.0d, new c8.j(valueOf, valueOf5), new c8.j(valueOf2, Double.valueOf(18.0d))));
        arrayList.add(h(str, I, list6, "city", z.c.K("city", "state_capital", "capital"), "medium", 3.0d, new c8.j(Double.valueOf(4.0d), valueOf5), new c8.j(valueOf, valueOf4), new c8.j(valueOf3, Double.valueOf(23.0d))));
        return arrayList;
    }

    public static final e8.g h(String str, Map map, List list, String str2, List list2, String str3, double d10, c8.j... jVarArr) {
        String[] strArr = (String[]) list2.toArray(new String[0]);
        return i(str2, "symbol", str, "place_labels", map, f((String[]) Arrays.copyOf(strArr, strArr.length)), Double.valueOf(d10), d8.c0.I(new c8.j("text-field", list), new c8.j("text-font", z.c.J(str3)), new c8.j("text-size", n((c8.j[]) Arrays.copyOf(jVarArr, jVarArr.length))), new c8.j("text-max-width", 8), new c8.j("symbol-sort-key", z.c.K("-", 0, z.c.K("coalesce", z.c.K("get", "population"), 0)))));
    }

    public static e8.g i(String str, String str2, String str3, String str4, Map map, List list, Double d10, Map map2) {
        e8.g gVar = new e8.g(8);
        gVar.put("id", str3 + "-" + str);
        gVar.put("type", str2);
        gVar.put("source", str3);
        gVar.put("source-layer", str4);
        gVar.put("paint", map);
        if (list != null) {
            gVar.put("filter", list);
        }
        if (d10 != null) {
            gVar.put("minzoom", Double.valueOf(d10.doubleValue()));
        }
        if (map2 != null) {
            gVar.put("layout", map2);
        }
        return d8.c0.D(gVar);
    }

    public static /* synthetic */ e8.g j(String str, String str2, String str3, String str4, Map map, List list, Double d10, Map map2, int i10) {
        if ((i10 & 32) != 0) {
            list = null;
        }
        if ((i10 & 64) != 0) {
            d10 = null;
        }
        if ((i10 & 128) != 0) {
            map2 = null;
        }
        return i(str, str2, str3, str4, map, list, d10, map2);
    }

    public static ArrayList k(String str, cf cfVar) {
        String str2 = cfVar.f1523g;
        Double valueOf = Double.valueOf(5.0d);
        Double valueOf2 = Double.valueOf(9.0d);
        Double valueOf3 = Double.valueOf(17.0d);
        Double valueOf4 = Double.valueOf(13.0d);
        Double valueOf5 = Double.valueOf(18.0d);
        Double valueOf6 = Double.valueOf(15.0d);
        Double valueOf7 = Double.valueOf(12.0d);
        List K = z.c.K("get", "maritime");
        Boolean bool = Boolean.TRUE;
        List K2 = z.c.K("!=", K, bool);
        String str3 = cfVar.f1529m;
        c8.j jVar = new c8.j("line-color", str3);
        Double valueOf8 = Double.valueOf(2.0d);
        Double valueOf9 = Double.valueOf(0.6d);
        c8.j jVar2 = new c8.j(valueOf8, valueOf9);
        Double valueOf10 = Double.valueOf(8.0d);
        Double valueOf11 = Double.valueOf(1.6d);
        e8.g j7 = j("borders", "line", str, "boundaries", d8.c0.I(jVar, new c8.j("line-width", n(jVar2, new c8.j(valueOf10, valueOf11)))), z.c.K("all", z.c.K("<=", z.c.K("get", "admin_level"), 2), K2), null, null, 192);
        c8.j jVar3 = new c8.j("line-color", str3);
        Double valueOf12 = Double.valueOf(0.7d);
        ArrayList a10 = z.c.a(j7, j("states", "line", str, "boundaries", d8.c0.I(jVar3, new c8.j("line-width", valueOf12), new c8.j("line-opacity", valueOf9), new c8.j("line-dasharray", z.c.K(3, 2))), z.c.K("all", z.c.K(">", z.c.K("get", "admin_level"), 2), K2), Double.valueOf(4.0d), null, 128));
        if (!str.equals("atlas")) {
            return a10;
        }
        Map I = d8.c0.I(new c8.j("line-cap", "round"), new c8.j("line-join", "round"));
        List K3 = z.c.K("!=", z.c.K("get", "rail"), bool);
        a10.add(i("paths", "line", str, "streets", d8.c0.I(new c8.j("line-color", cfVar.f1527k), new c8.j("line-width", n(new c8.j(valueOf4, valueOf9), new c8.j(valueOf3, Double.valueOf(2.4d)))), new c8.j("line-dasharray", z.c.K(2, valueOf11))), z.c.K("all", f("path", "footway", "steps", "track", "bridleway", "cycleway", "pedestrian"), K3), valueOf4, I));
        a10.add(j("rail", "line", str, "streets", d8.c0.I(new c8.j("line-color", cfVar.f1528l), new c8.j("line-width", n(new c8.j(valueOf2, valueOf9), new c8.j(Double.valueOf(16.0d), Double.valueOf(2.5d))))), z.c.K("==", z.c.K("get", "rail"), bool), valueOf2, null, 128));
        l(K3, a10, str, cfVar, I, "minor", z.c.K("residential", "living_street", "unclassified", "service"), str2, 11.0d, new c8.j(valueOf7, valueOf12), new c8.j(valueOf6, Double.valueOf(3.0d)), new c8.j(valueOf5, valueOf4));
        l(K3, a10, str, cfVar, I, "middle", z.c.K("tertiary", "secondary"), str2, 8.0d, new c8.j(valueOf10, valueOf9), new c8.j(valueOf7, Double.valueOf(1.8d)), new c8.j(valueOf6, valueOf), new c8.j(valueOf5, valueOf3));
        l(K3, a10, str, cfVar, I, "main", z.c.K("primary", "trunk"), cfVar.f1524h, 5.0d, new c8.j(Double.valueOf(6.0d), valueOf12), new c8.j(valueOf7, Double.valueOf(2.6d)), new c8.j(valueOf6, Double.valueOf(6.5d)), new c8.j(valueOf5, Double.valueOf(20.0d)));
        l(K3, a10, str, cfVar, I, "motorway", z.c.J("motorway"), cfVar.f1525i, 4.0d, new c8.j(valueOf, Double.valueOf(0.8d)), new c8.j(valueOf7, Double.valueOf(3.2d)), new c8.j(valueOf6, Double.valueOf(7.5d)), new c8.j(valueOf5, Double.valueOf(22.0d)));
        return a10;
    }

    public static final void l(List list, ArrayList arrayList, String str, cf cfVar, Map map, String str2, List list2, String str3, double d10, c8.j... jVarArr) {
        String[] strArr = (String[]) list2.toArray(new String[0]);
        List K = z.c.K("all", f((String[]) Arrays.copyOf(strArr, strArr.length)), list);
        String concat = str2.concat("-case");
        c8.j jVar = new c8.j("line-color", cfVar.f1526j);
        ArrayList arrayList2 = new ArrayList(jVarArr.length);
        for (c8.j jVar2 : jVarArr) {
            arrayList2.add(new c8.j(jVar2.P, Double.valueOf(((Number) jVar2.Q).doubleValue() + 1.6d)));
        }
        c8.j[] jVarArr2 = (c8.j[]) arrayList2.toArray(new c8.j[0]);
        arrayList.add(i(concat, "line", str, "streets", d8.c0.I(jVar, new c8.j("line-width", n((c8.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length)))), K, Double.valueOf(Math.max(d10, 11.0d)), map));
        arrayList.add(i(str2, "line", str, "streets", d8.c0.I(new c8.j("line-color", str3), new c8.j("line-width", n((c8.j[]) Arrays.copyOf(jVarArr, jVarArr.length)))), K, Double.valueOf(d10), map));
    }

    public static List m(boolean z3) {
        Double valueOf = Double.valueOf(1.0d);
        List K = z.c.K("get", "name");
        List K2 = z.c.K("get", "name_en");
        List list = jb.f1817a;
        if (!jb.f().f1657a.equals("en") && !jb.f().f1657a.equals("hi")) {
            List K3 = z.c.K("case", z.c.K("is-supported-script", z.c.K("to-string", K)), z.c.K("coalesce", K, K2, BuildConfig.FLAVOR), z.c.K("coalesce", K2, K, BuildConfig.FLAVOR));
            if (jb.f().f1657a.equals("de")) {
                K3 = z.c.K("coalesce", z.c.K("get", "name_de"), K3);
            }
            List list2 = K3;
            if (!z3) {
                return list2;
            }
            return z.c.K("case", z.c.K("any", z.c.K("!", z.c.K("has", "name_en")), z.c.K("==", list2, K2)), z.c.K("format", list2, d8.c0.H(new c8.j("font-scale", valueOf))), z.c.K("format", list2, d8.c0.H(new c8.j("font-scale", valueOf)), "\n", d8.w.P, K2, d8.c0.H(new c8.j("font-scale", Double.valueOf(0.75d)))));
        }
        return z.c.K("coalesce", K2, K, BuildConfig.FLAVOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList n(c8.j... jVarArr) {
        List K = z.c.K("interpolate", z.c.K("exponential", Double.valueOf(1.5d)), z.c.J("zoom"));
        ArrayList arrayList = new ArrayList();
        for (c8.j jVar : jVarArr) {
            d8.t.W(z.c.K(jVar.P, jVar.Q), arrayList);
        }
        return d8.o.v0(K, arrayList);
    }
}
