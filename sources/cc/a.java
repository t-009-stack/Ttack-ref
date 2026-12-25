package cc;

import a8.e1;
import a9.n;
import a9.u;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.Layout;
import android.util.Size;
import b.f;
import c8.o;
import com.github.luben.zstd.BuildConfig;
import com.google.gson.JsonArray;
import com.oxprobabillity.hardtack.i1;
import com.oxprobabillity.hardtack.j9;
import com.oxprobabillity.hardtack.jb;
import com.oxprobabillity.hardtack.n9;
import com.oxprobabillity.hardtack.q9;
import com.oxprobabillity.hardtack.r9;
import com.oxprobabillity.hardtack.u9;
import com.oxprobabillity.hardtack.xi;
import com.oxprobabillity.hardtack.y9;
import d2.h;
import d8.c0;
import d8.v;
import f0.i;
import f0.w0;
import g9.d0;
import g9.p;
import h2.z;
import i4.p0;
import i4.s;
import i4.t;
import java.lang.reflect.Array;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import k2.g;
import k2.t0;
import k2.z0;
import org.maplibre.android.maps.j0;
import org.maplibre.android.style.layers.CircleLayer;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.layers.SymbolLayer;
import org.maplibre.android.style.sources.GeoJsonSource;
import org.maplibre.geojson.Feature;
import s.b1;
import s8.j;
import sb.e;
import u9.k;
import u9.l;
import u9.m;
import y8.d;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    public Object f1400a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1401b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1402c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1403d;
    public Object e;

    public a(Map map) {
        j.f("initialState", map);
        this.f1400a = c0.P(map);
        this.f1401b = new LinkedHashMap();
        this.f1402c = new LinkedHashMap();
        this.f1403d = new LinkedHashMap();
        this.e = new f(2, this);
    }

    public void A() {
        short[][] sArr = (short[][]) this.f1402c;
        dc.a.f((short[]) this.f1400a);
        for (short[] sArr2 : sArr) {
            dc.a.f(sArr2);
        }
        for (int i10 = 0; i10 < sArr.length; i10++) {
            dc.a.f(((short[][]) this.f1403d)[i10]);
        }
        dc.a.f((short[]) this.f1401b);
    }

    public void B(String str, Object obj) {
        j.f("key", str);
        ((LinkedHashMap) this.f1400a).put(str, obj);
        p pVar = (p) ((LinkedHashMap) this.f1402c).get(str);
        if (pVar != null) {
            ((d0) pVar).g(obj);
        }
        p pVar2 = (p) ((LinkedHashMap) this.f1403d).get(str);
        if (pVar2 != null) {
            ((d0) pVar2).g(obj);
        }
    }

    public void C(Float f10) {
        f10.floatValue();
        ((Feature) this.f1403d).addNumberProperty("mapbox-property-gps-bearing", f10);
        z();
    }

    public void D(String str, boolean z3) {
        Layer h6;
        Object obj;
        j0 j0Var = (j0) this.f1400a;
        if (j0Var.f7392f && (h6 = j0Var.h(str)) != null) {
            String str2 = "none";
            if (!z3) {
                obj = "none";
            } else {
                obj = "visible";
            }
            Layer.a();
            if (!((String) h6.nativeGetVisibility()).equals(obj)) {
                if (z3) {
                    str2 = "visible";
                }
                h6.d(new tb.c("visibility", str2));
            }
        }
    }

    public void E(d dVar, Object obj) {
        j.f("property", dVar);
        ((z0) ((o) this.e).getValue()).setValue(obj);
        SharedPreferences.Editor edit = xi.b().edit();
        j.f("$this$edit", edit);
        ((r8.f) this.f1403d).c(edit, (String) this.f1400a, obj);
        edit.apply();
    }

    public void F(String str) {
        j.f("url", str);
        if (u.R(str, "ws:", true)) {
            String substring = str.substring(3);
            j.e("this as java.lang.String).substring(startIndex)", substring);
            str = "http:".concat(substring);
        } else if (u.R(str, "wss:", true)) {
            String substring2 = str.substring(4);
            j.e("this as java.lang.String).substring(startIndex)", substring2);
            str = "https:".concat(substring2);
        }
        j.f("<this>", str);
        l lVar = new l();
        lVar.c(null, str);
        this.f1400a = lVar.a();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c8.g, java.lang.Object] */
    @Override // i4.t
    public float a() {
        return ((Number) this.f1402c.getValue()).floatValue();
    }

    @Override // i4.t
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((s) arrayList.get(i10)).f4798a.b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c8.g, java.lang.Object] */
    @Override // i4.t
    public float c() {
        return ((Number) this.f1403d.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, s8.s] */
    public g d(s2.b bVar, r8.a aVar) {
        int i10;
        int i11;
        boolean z3;
        int i12;
        ?? obj = new Object();
        obj.P = -1;
        synchronized (this.f1400a) {
            Throwable th = (Throwable) this.f1401b;
            if (th != null) {
                bVar.b(th);
                return k2.f.Q;
            }
            s2.a aVar2 = (s2.a) this.f1402c;
            do {
                i10 = aVar2.get();
                i11 = i10 + 1;
            } while (!aVar2.compareAndSet(i10, i11));
            if ((134217727 & i11) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj.P = (i11 >>> 27) & 15;
            ((y0.d0) this.f1403d).a(bVar);
            if (z3 && aVar != null) {
                try {
                    aVar.a();
                } catch (Throwable th2) {
                    synchronized (this.f1400a) {
                        try {
                            if (((Throwable) this.f1401b) == null) {
                                this.f1401b = th2;
                                y0.d0 d0Var = (y0.d0) this.f1403d;
                                Object[] objArr = d0Var.f9559a;
                                int i13 = d0Var.f9560b;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ((s2.b) objArr[i14]).b(th2);
                                }
                                ((y0.d0) this.f1403d).d();
                                s2.a aVar3 = (s2.a) this.f1402c;
                                do {
                                    i12 = aVar3.get();
                                } while (!aVar3.compareAndSet(i12, ((((i12 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new b2.s(new e1(bVar, this, (Object) obj, 21));
        }
    }

    public void e(String str, String str2) {
        j.f("value", str2);
        i1 i1Var = (i1) this.f1402c;
        i1Var.getClass();
        f2.f.g(str);
        f2.f.h(str2, str);
        i1Var.a(str, str2);
    }

    public void f(t0 t0Var) {
        HashSet hashSet = (HashSet) this.f1402c;
        if (t0Var.f5672a) {
            SymbolLayer i10 = e0.g.i("mapbox-location-bearing-layer");
            t0Var.c(i10);
            hashSet.add(i10.b());
            g("mapbox-location-foreground-layer", "mapbox-location-bearing-layer");
            g("mapbox-location-background-layer", "mapbox-location-foreground-layer");
            g("mapbox-location-shadow-layer", "mapbox-location-background-layer");
        } else {
            SymbolLayer i11 = e0.g.i("mapbox-location-foreground-layer");
            t0Var.c(i11);
            hashSet.add(i11.b());
            g("mapbox-location-background-layer", "mapbox-location-foreground-layer");
            g("mapbox-location-bearing-layer", "mapbox-location-background-layer");
            g("mapbox-location-shadow-layer", "mapbox-location-bearing-layer");
        }
        CircleLayer circleLayer = new CircleLayer("mapbox-location-accuracy-layer");
        circleLayer.d(new tb.c("circle-radius", e.a("mapbox-property-accuracy-radius")), new tb.c("circle-color", e.a("mapbox-property-accuracy-color")), new tb.c("circle-opacity", e.a("mapbox-property-accuracy-alpha")), new tb.c("circle-stroke-color", e.a("mapbox-property-accuracy-color")), new tb.c("circle-pitch-alignment", "map"));
        ((j0) this.f1400a).d(circleLayer, "mapbox-location-background-layer");
        hashSet.add(circleLayer.b());
        CircleLayer circleLayer2 = new CircleLayer("mapbox-location-pulsing-circle-layer");
        circleLayer2.d(new tb.c("circle-pitch-alignment", "map"));
        ((j0) this.f1400a).d(circleLayer2, "mapbox-location-accuracy-layer");
        hashSet.add(circleLayer2.b());
    }

    public void g(String str, String str2) {
        SymbolLayer i10 = e0.g.i(str);
        ((j0) this.f1400a).d(i10, str2);
        ((HashSet) this.f1402c).add(i10.b());
    }

    public void h(boolean z3) {
        D("mapbox-location-pulsing-circle-layer", z3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        if (r6.getRunCount() == 1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.text.Bidi i(int r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f1400a
            android.text.Layout r0 = (android.text.Layout) r0
            java.lang.Object r1 = r14.f1401b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r2 = r14.f1402c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r3 = r14.f1403d
            boolean[] r3 = (boolean[]) r3
            boolean r4 = r3[r15]
            if (r4 == 0) goto L1b
            java.lang.Object r14 = r2.get(r15)
            java.text.Bidi r14 = (java.text.Bidi) r14
            return r14
        L1b:
            r4 = 0
            if (r15 != 0) goto L20
            r5 = r4
            goto L2c
        L20:
            int r5 = r15 + (-1)
            java.lang.Object r5 = r1.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
        L2c:
            java.lang.Object r1 = r1.get(r15)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r11 = r1 - r5
            java.lang.Object r6 = r14.e
            char[] r6 = (char[]) r6
            if (r6 == 0) goto L44
            int r7 = r6.length
            if (r7 >= r11) goto L42
            goto L44
        L42:
            r7 = r6
            goto L47
        L44:
            char[] r6 = new char[r11]
            goto L42
        L47:
            java.lang.CharSequence r6 = r0.getText()
            android.text.TextUtils.getChars(r6, r5, r1, r7, r4)
            boolean r1 = java.text.Bidi.requiresBidi(r7, r4, r11)
            r5 = 0
            r13 = 1
            if (r1 == 0) goto L76
            int r1 = r14.t(r15)
            int r1 = r0.getLineForOffset(r1)
            int r0 = r0.getParagraphDirection(r1)
            r1 = -1
            if (r0 != r1) goto L67
            r12 = r13
            goto L68
        L67:
            r12 = r4
        L68:
            java.text.Bidi r6 = new java.text.Bidi
            r9 = 0
            r10 = 0
            r8 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            int r0 = r6.getRunCount()
            if (r0 != r13) goto L77
        L76:
            r6 = r5
        L77:
            r2.set(r15, r6)
            r3[r15] = r13
            if (r6 == 0) goto L87
            java.lang.Object r15 = r14.e
            char[] r15 = (char[]) r15
            if (r7 != r15) goto L86
            r7 = r5
            goto L87
        L86:
            r7 = r15
        L87:
            r14.e = r7
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.a.i(int):java.text.Bidi");
    }

    public i j() {
        String str;
        if (((w0) this.f1400a) == null) {
            str = " surface";
        } else {
            str = BuildConfig.FLAVOR;
        }
        if (((List) this.f1401b) == null) {
            str = str.concat(" sharedSurfaces");
        }
        if (((Integer) this.f1402c) == null) {
            str = e2.a.i(str, " mirrorMode");
        }
        if (((Integer) this.f1403d) == null) {
            str = e2.a.i(str, " surfaceGroupId");
        }
        if (((w) this.e) == null) {
            str = e2.a.i(str, " dynamicRange");
        }
        if (str.isEmpty()) {
            return new i((w0) this.f1400a, (List) this.f1401b, ((Integer) this.f1402c).intValue(), ((Integer) this.f1403d).intValue(), (w) this.e);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public b1 k() {
        Map unmodifiableMap;
        m mVar = (m) this.f1400a;
        if (mVar != null) {
            String str = (String) this.f1401b;
            k d10 = ((i1) this.f1402c).d();
            h hVar = (h) this.f1403d;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.e;
            byte[] bArr = v9.b.f9108a;
            j.f("<this>", linkedHashMap);
            if (linkedHashMap.isEmpty()) {
                unmodifiableMap = d8.w.P;
            } else {
                unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                j.e("{\n    Collections.unmodi…(LinkedHashMap(this))\n  }", unmodifiableMap);
            }
            return new b1(mVar, str, d10, hVar, unmodifiableMap);
        }
        throw new IllegalStateException("url == null");
    }

    public void l(double d10) {
        ((Feature) this.f1403d).addNumberProperty("mapbox-property-gps-bearing", Float.valueOf((float) d10));
        z();
    }

    public void m(double d10) {
        JsonArray jsonArray = new JsonArray();
        Float valueOf = Float.valueOf(0.0f);
        jsonArray.add(valueOf);
        jsonArray.add(Float.valueOf((float) ((-0.05d) * d10)));
        ((Feature) this.f1403d).addProperty("mapbox-property-foreground-icon-offset", jsonArray);
        JsonArray jsonArray2 = new JsonArray();
        jsonArray2.add(valueOf);
        jsonArray2.add(Float.valueOf((float) (d10 * 0.05d)));
        ((Feature) this.f1403d).addProperty("mapbox-property-shadow-icon-offset", jsonArray2);
        z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(f0.c0 c0Var, f0.c0 c0Var2, n0.k kVar, n0.k kVar2, Map.Entry entry) {
        f0.c0 c0Var3;
        f0.c0 c0Var4;
        n0.k kVar3 = (n0.k) entry.getValue();
        f2.c.q("DualSurfaceProcessorNode", "     -> outputEdge = " + kVar3);
        Size size = kVar.f6698g.f3225a;
        Rect rect = ((o0.a) entry.getKey()).f6923a.f7513d;
        if (kVar.f6695c) {
            c0Var3 = c0Var;
        } else {
            c0Var3 = null;
        }
        z.g gVar = new z.g(size, rect, c0Var3, ((o0.a) entry.getKey()).f6923a.f7514f, ((o0.a) entry.getKey()).f6923a.f7515g);
        Size size2 = kVar2.f6698g.f3225a;
        Rect rect2 = ((o0.a) entry.getKey()).f6924b.f7513d;
        if (kVar2.f6695c) {
            c0Var4 = c0Var2;
        } else {
            c0Var4 = null;
        }
        z.g gVar2 = new z.g(size2, rect2, c0Var4, ((o0.a) entry.getKey()).f6924b.f7514f, ((o0.a) entry.getKey()).f6924b.f7515g);
        int i10 = ((o0.a) entry.getKey()).f6923a.f7512c;
        kVar3.getClass();
        f2.a.e();
        kVar3.a();
        f2.c.m("Consumer can only be linked once.", !kVar3.f6701j);
        kVar3.f6701j = true;
        n0.j jVar = kVar3.f6703l;
        i0.b g5 = i0.i.g(jVar.c(), new n0.h(kVar3, jVar, i10, gVar, gVar2), f2.g.N());
        g5.a(new i0.h(0 == true ? 1 : 0, g5, new l0.a(9, this, kVar3, false)), f2.g.N());
    }

    public int o(int i10) {
        b bVar = (b) this.e;
        dc.a aVar = bVar.f1416n;
        short[] sArr = (short[]) this.f1400a;
        if (aVar.a(sArr, 0) == 0) {
            return bVar.f1416n.b(((short[][]) this.f1402c)[i10]) + 2;
        }
        if (bVar.f1416n.a(sArr, 1) == 0) {
            return bVar.f1416n.b(((short[][]) this.f1403d)[i10]) + 10;
        }
        return bVar.f1416n.b((short[]) this.f1401b) + 18;
    }

    public void p(r8.c cVar) {
        int i10;
        synchronized (this.f1400a) {
            try {
                y0.d0 d0Var = (y0.d0) this.f1403d;
                this.f1403d = (y0.d0) this.e;
                this.e = d0Var;
                s2.a aVar = (s2.a) this.f1402c;
                do {
                    i10 = aVar.get();
                } while (!aVar.compareAndSet(i10, ((((i10 >>> 27) & 15) + 1) & 15) << 27));
                int i11 = d0Var.f9560b;
                for (int i12 = 0; i12 < i11; i12++) {
                    cVar.g(d0Var.f(i12));
                }
                d0Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float q(int i10, boolean z3) {
        Layout layout = (Layout) this.f1400a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i10));
        if (i10 > lineEnd) {
            i10 = lineEnd;
        }
        if (z3) {
            return layout.getPrimaryHorizontal(i10);
        }
        return layout.getSecondaryHorizontal(i10);
    }

    public float r(int i10, boolean z3, boolean z10) {
        boolean z11;
        Bidi bidi;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        boolean z15;
        Layout layout = (Layout) this.f1400a;
        if (!z10) {
            return q(i10, z3);
        }
        int d10 = j4.g.d(layout, i10, z10);
        int lineStart = layout.getLineStart(d10);
        int lineEnd = layout.getLineEnd(d10);
        if (i10 != lineStart && i10 != lineEnd) {
            return q(i10, z3);
        }
        if (i10 != 0 && i10 != layout.getText().length()) {
            int s10 = s(i10, z10);
            if (layout.getParagraphDirection(layout.getLineForOffset(t(s10))) == -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            int x10 = x(lineEnd, lineStart);
            int t3 = t(s10);
            int i14 = lineStart - t3;
            int i15 = x10 - t3;
            Bidi i16 = i(s10);
            if (i16 != null) {
                bidi = i16.createLineBidi(i14, i15);
            } else {
                bidi = null;
            }
            if (bidi != null && bidi.getRunCount() != 1) {
                int runCount = bidi.getRunCount();
                j4.d[] dVarArr = new j4.d[runCount];
                for (int i17 = 0; i17 < runCount; i17++) {
                    int runStart = bidi.getRunStart(i17) + lineStart;
                    int runLimit = bidi.getRunLimit(i17) + lineStart;
                    if (bidi.getRunLevel(i17) % 2 == 1) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    dVarArr[i17] = new j4.d(runStart, runLimit, z15);
                }
                int runCount2 = bidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i18 = 0; i18 < runCount2; i18++) {
                    bArr[i18] = (byte) bidi.getRunLevel(i18);
                }
                Bidi.reorderVisually(bArr, 0, dVarArr, 0, runCount);
                if (i10 == lineStart) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < runCount) {
                            if (dVarArr[i19].f5456a == i10) {
                                i13 = i19;
                                break;
                            }
                            i19++;
                        } else {
                            i13 = -1;
                            break;
                        }
                    }
                    j4.d dVar = dVarArr[i13];
                    if (!z3 && z11 != dVar.f5458c) {
                        z14 = z11;
                    } else if (!z11) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (i13 == 0 && z14) {
                        return layout.getLineLeft(d10);
                    }
                    if (i13 == runCount - 1 && !z14) {
                        return layout.getLineRight(d10);
                    }
                    if (z14) {
                        return layout.getPrimaryHorizontal(dVarArr[i13 - 1].f5456a);
                    }
                    return layout.getPrimaryHorizontal(dVarArr[i13 + 1].f5456a);
                }
                if (i10 > x10) {
                    i11 = x(i10, lineStart);
                } else {
                    i11 = i10;
                }
                int i20 = 0;
                while (true) {
                    if (i20 < runCount) {
                        if (dVarArr[i20].f5457b == i11) {
                            i12 = i20;
                            break;
                        }
                        i20++;
                    } else {
                        i12 = -1;
                        break;
                    }
                }
                j4.d dVar2 = dVarArr[i12];
                if (!z3 && z11 != dVar2.f5458c) {
                    if (!z11) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else {
                    z13 = z11;
                }
                if (i12 == 0 && z13) {
                    return layout.getLineLeft(d10);
                }
                if (i12 == runCount - 1 && !z13) {
                    return layout.getLineRight(d10);
                }
                if (z13) {
                    return layout.getPrimaryHorizontal(dVarArr[i12 - 1].f5457b);
                }
                return layout.getPrimaryHorizontal(dVarArr[i12 + 1].f5457b);
            }
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z3 || z11 == isRtlCharAt) {
                if (!z11) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            if (i10 == lineStart) {
                z12 = z11;
            } else if (!z11) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                return layout.getLineLeft(d10);
            }
            return layout.getLineRight(d10);
        }
        return q(i10, z3);
    }

    public int s(int i10, boolean z3) {
        int i11;
        ArrayList arrayList = (ArrayList) this.f1401b;
        int b10 = z.c.b(arrayList, Integer.valueOf(i10));
        if (b10 < 0) {
            i11 = -(b10 + 1);
        } else {
            i11 = b10 + 1;
        }
        if (z3 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == ((Number) arrayList.get(i12)).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    public int t(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f1401b).get(i10 - 1)).intValue();
    }

    public Object u(d dVar) {
        j.f("property", dVar);
        return ((z0) ((o) this.e).getValue()).getValue();
    }

    public void v(String str, String str2) {
        j.f("value", str2);
        i1 i1Var = (i1) this.f1402c;
        i1Var.getClass();
        f2.f.g(str);
        f2.f.h(str2, str);
        i1Var.t(str);
        i1Var.a(str, str2);
    }

    public void w() {
        Iterator it = ((HashSet) this.f1402c).iterator();
        while (it.hasNext()) {
            D((String) it.next(), false);
        }
    }

    public int x(int i10, int i11) {
        while (i10 > i11) {
            char charAt = ((Layout) this.f1400a).getText().charAt(i10 - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((j.g(charAt, 8192) < 0 || j.g(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                return i10;
            }
            i10--;
        }
        return i10;
    }

    public void y(String str, h hVar) {
        j.f("method", str);
        if (str.length() > 0) {
            if (hVar == null) {
                if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                    throw new IllegalArgumentException(e2.a.t("method ", str, " must have a request body.").toString());
                }
            } else if (!f2.c.M(str)) {
                throw new IllegalArgumentException(e2.a.t("method ", str, " must not have a request body.").toString());
            }
            this.f1401b = str;
            this.f1403d = hVar;
            return;
        }
        throw new IllegalArgumentException("method.isEmpty() == true");
    }

    public void z() {
        j0 j0Var = (j0) this.f1400a;
        if (j0Var.f7392f && ((GeoJsonSource) j0Var.i("mapbox-location-source")) != null) {
            ((GeoJsonSource) this.e).b((Feature) this.f1403d);
        }
    }

    public a(int i10) {
        switch (i10) {
            case j1.d.f4948f /* 10 */:
                this.e = new LinkedHashMap();
                this.f1401b = "GET";
                this.f1402c = new i1(4);
                return;
            case 11:
                this.f1400a = new int[10];
                this.f1401b = new int[10];
                this.f1402c = new int[10];
                this.f1403d = new int[10];
                this.e = new int[10];
                return;
            default:
                this.f1400a = new Object();
                this.f1402c = new AtomicInteger(0);
                this.f1403d = new y0.d0();
                this.e = new y0.d0();
                return;
        }
    }

    public a(List list, boolean z3) {
        List list2;
        j.f("packs", list);
        int i10 = 10;
        int G = c0.G(d8.p.T(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(G < 16 ? 16 : G);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y9 y9Var = (y9) it.next();
            u9 u9Var = y9Var.f2398a;
            List list3 = y9Var.f2399b;
            String str = u9Var.f2232a;
            if (z3) {
                ArrayList arrayList = new ArrayList(d8.p.T(list3, i10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    r9 r9Var = (r9) it2.next();
                    String a10 = r9.a(r9Var.f2097b);
                    String a11 = r9.a(r9Var.f2098c);
                    List list4 = jb.f1817a;
                    if (jb.f().f1657a.equals("en")) {
                        list2 = r9Var.f2101g;
                    } else {
                        List q02 = n.q0(r9.a(d8.o.n0(r9Var.f2101g, ", ", null, null, null, 62)), new char[]{',', 1548, 12289, 65292}, 6);
                        ArrayList arrayList2 = new ArrayList(d8.p.T(q02, i10));
                        Iterator it3 = q02.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(n.y0((String) it3.next()).toString());
                        }
                        list2 = arrayList2;
                    }
                    List<q9> list5 = r9Var.f2104j;
                    ArrayList arrayList3 = new ArrayList(d8.p.T(list5, i10));
                    for (q9 q9Var : list5) {
                        arrayList3.add(new q9(r9.a(q9Var.f2061a), q9Var.f2062b));
                    }
                    List list6 = r9Var.f2102h;
                    ArrayList arrayList4 = new ArrayList(d8.p.T(list6, 10));
                    Iterator it4 = list6.iterator();
                    while (it4.hasNext()) {
                        j9 j9Var = (j9) it4.next();
                        String str2 = j9Var.f1813b;
                        String a12 = str2 != null ? r9.a(str2) : null;
                        String str3 = j9Var.f1814c;
                        String a13 = str3 != null ? r9.a(str3) : null;
                        List list7 = j9Var.e;
                        Iterator it5 = it4;
                        Iterator it6 = it;
                        Iterator it7 = it2;
                        ArrayList arrayList5 = new ArrayList(d8.p.T(list7, 10));
                        Iterator it8 = list7.iterator();
                        while (it8.hasNext()) {
                            arrayList5.add(r9.a((String) it8.next()));
                        }
                        List list8 = j9Var.f1816f;
                        int i11 = 10;
                        ArrayList arrayList6 = new ArrayList(d8.p.T(list8, 10));
                        Iterator it9 = list8.iterator();
                        while (it9.hasNext()) {
                            List list9 = (List) it9.next();
                            Iterator it10 = it9;
                            ArrayList arrayList7 = arrayList3;
                            ArrayList arrayList8 = new ArrayList(d8.p.T(list9, i11));
                            Iterator it11 = list9.iterator();
                            while (it11.hasNext()) {
                                arrayList8.add(r9.a((String) it11.next()));
                            }
                            arrayList6.add(arrayList8);
                            it9 = it10;
                            arrayList3 = arrayList7;
                            i11 = 10;
                        }
                        ArrayList arrayList9 = arrayList3;
                        List list10 = j9Var.f1815d;
                        ArrayList arrayList10 = new ArrayList(d8.p.T(list10, 10));
                        Iterator it12 = list10.iterator();
                        while (it12.hasNext()) {
                            n9 n9Var = (n9) it12.next();
                            String a14 = r9.a(n9Var.f1946a);
                            String str4 = n9Var.f1947b;
                            Iterator it13 = it12;
                            arrayList10.add(new n9(a14, str4 != null ? r9.a(str4) : null));
                            it12 = it13;
                        }
                        String str5 = j9Var.f1812a;
                        j.f("type", str5);
                        arrayList4.add(new j9(str5, a12, a13, arrayList10, arrayList5, arrayList6));
                        it4 = it5;
                        arrayList3 = arrayList9;
                        it = it6;
                        it2 = it7;
                    }
                    Iterator it14 = it;
                    Iterator it15 = it2;
                    ArrayList arrayList11 = arrayList3;
                    String str6 = r9Var.f2096a;
                    String str7 = r9Var.f2099d;
                    boolean z10 = r9Var.e;
                    String str8 = r9Var.f2100f;
                    List list11 = r9Var.f2103i;
                    j.f("id", str6);
                    j.f("title", a10);
                    j.f("summary", a11);
                    j.f("symbol", str7);
                    j.f("keywords", list2);
                    j.f("related", list11);
                    arrayList.add(new r9(str6, a10, a11, str7, z10, str8, list2, arrayList4, list11, arrayList11));
                    it = it14;
                    it2 = it15;
                    i10 = 10;
                }
                list3 = arrayList;
            }
            linkedHashMap.put(str, list3);
            it = it;
            i10 = 10;
        }
        this.f1400a = linkedHashMap;
        ArrayList arrayList12 = new ArrayList();
        Iterator it16 = list.iterator();
        while (it16.hasNext()) {
            Iterable iterable = (List) ((LinkedHashMap) this.f1400a).get(((y9) it16.next()).f2398a.f2232a);
            if (iterable == null) {
                iterable = v.P;
            }
            d8.t.W(iterable, arrayList12);
        }
        this.f1401b = arrayList12;
        int G2 = c0.G(d8.p.T(arrayList12, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(G2 < 16 ? 16 : G2);
        int size = arrayList12.size();
        int i12 = 0;
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList12.get(i13);
            i13++;
            linkedHashMap2.put(((r9) obj).f2096a, obj);
        }
        this.f1402c = linkedHashMap2;
        ArrayList arrayList13 = new ArrayList();
        Iterator it17 = list.iterator();
        while (it17.hasNext()) {
            d8.t.W(((y9) it17.next()).f2399b, arrayList13);
        }
        int G3 = c0.G(d8.p.T(arrayList13, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(G3 < 16 ? 16 : G3);
        int size2 = arrayList13.size();
        while (i12 < size2) {
            Object obj2 = arrayList13.get(i12);
            i12++;
            linkedHashMap3.put(((r9) obj2).f2096a, obj2);
        }
        this.f1403d = linkedHashMap3;
        this.e = z.c.I(new a8.v(this, z3, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.List] */
    public a(i4.g gVar, p0 p0Var, List list, u4.c cVar, m4.o oVar) {
        int i10;
        String str;
        ArrayList arrayList;
        String str2;
        List list2;
        i4.g gVar2 = gVar;
        p0 p0Var2 = p0Var;
        this.f1400a = gVar2;
        this.f1401b = list;
        c8.h hVar = c8.h.Q;
        final int i11 = 0;
        this.f1402c = z.c.H(hVar, new r8.a(this) { // from class: i4.q
            public final /* synthetic */ cc.a Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                Object obj;
                float f10;
                Object obj2;
                float f11;
                switch (i11) {
                    case 0:
                        ArrayList arrayList2 = (ArrayList) this.Q.e;
                        if (arrayList2.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList2.get(0);
                            float a10 = ((s) obj3).f4798a.a();
                            int v10 = z.c.v(arrayList2);
                            int i12 = 1;
                            if (1 <= v10) {
                                while (true) {
                                    Object obj4 = arrayList2.get(i12);
                                    float a11 = ((s) obj4).f4798a.a();
                                    if (Float.compare(a10, a11) < 0) {
                                        obj3 = obj4;
                                        a10 = a11;
                                    }
                                    if (i12 != v10) {
                                        i12++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        s sVar = (s) obj;
                        if (sVar != null) {
                            f10 = sVar.f4798a.a();
                        } else {
                            f10 = 0.0f;
                        }
                        return Float.valueOf(f10);
                    default:
                        ArrayList arrayList3 = (ArrayList) this.Q.e;
                        if (arrayList3.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList3.get(0);
                            float c10 = ((s) obj5).f4798a.f7665i.c();
                            int v11 = z.c.v(arrayList3);
                            int i13 = 1;
                            if (1 <= v11) {
                                while (true) {
                                    Object obj6 = arrayList3.get(i13);
                                    float c11 = ((s) obj6).f4798a.f7665i.c();
                                    if (Float.compare(c10, c11) < 0) {
                                        obj5 = obj6;
                                        c10 = c11;
                                    }
                                    if (i13 != v11) {
                                        i13++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        s sVar2 = (s) obj2;
                        if (sVar2 != null) {
                            f11 = sVar2.f4798a.f7665i.c();
                        } else {
                            f11 = 0.0f;
                        }
                        return Float.valueOf(f11);
                }
            }
        });
        final int i12 = 1;
        this.f1403d = z.c.H(hVar, new r8.a(this) { // from class: i4.q
            public final /* synthetic */ cc.a Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                Object obj;
                float f10;
                Object obj2;
                float f11;
                switch (i12) {
                    case 0:
                        ArrayList arrayList2 = (ArrayList) this.Q.e;
                        if (arrayList2.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList2.get(0);
                            float a10 = ((s) obj3).f4798a.a();
                            int v10 = z.c.v(arrayList2);
                            int i122 = 1;
                            if (1 <= v10) {
                                while (true) {
                                    Object obj4 = arrayList2.get(i122);
                                    float a11 = ((s) obj4).f4798a.a();
                                    if (Float.compare(a10, a11) < 0) {
                                        obj3 = obj4;
                                        a10 = a11;
                                    }
                                    if (i122 != v10) {
                                        i122++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        s sVar = (s) obj;
                        if (sVar != null) {
                            f10 = sVar.f4798a.a();
                        } else {
                            f10 = 0.0f;
                        }
                        return Float.valueOf(f10);
                    default:
                        ArrayList arrayList3 = (ArrayList) this.Q.e;
                        if (arrayList3.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList3.get(0);
                            float c10 = ((s) obj5).f4798a.f7665i.c();
                            int v11 = z.c.v(arrayList3);
                            int i13 = 1;
                            if (1 <= v11) {
                                while (true) {
                                    Object obj6 = arrayList3.get(i13);
                                    float c11 = ((s) obj6).f4798a.f7665i.c();
                                    if (Float.compare(c10, c11) < 0) {
                                        obj5 = obj6;
                                        c10 = c11;
                                    }
                                    if (i13 != v11) {
                                        i13++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        s sVar2 = (s) obj2;
                        if (sVar2 != null) {
                            f11 = sVar2.f4798a.f7665i.c();
                        } else {
                            f11 = 0.0f;
                        }
                        return Float.valueOf(f11);
                }
            }
        });
        i4.u uVar = p0Var2.f4788b;
        i4.g gVar3 = i4.h.f4740a;
        ArrayList arrayList2 = gVar2.S;
        String str3 = gVar2.Q;
        v vVar = v.P;
        List A0 = arrayList2 != null ? d8.o.A0(arrayList2, new i4.f(i12)) : vVar;
        ArrayList arrayList3 = new ArrayList();
        d8.k kVar = new d8.k();
        int size = A0.size();
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            i4.e eVar = (i4.e) A0.get(i13);
            i4.e a10 = i4.e.a(eVar, uVar.a((i4.u) eVar.f4692a), i11, 14);
            Object obj = a10.f4692a;
            int i15 = a10.f4694c;
            int i16 = a10.f4693b;
            while (i14 < i16 && !kVar.isEmpty()) {
                i4.e eVar2 = (i4.e) kVar.last();
                List list3 = A0;
                int i17 = eVar2.f4694c;
                v vVar2 = vVar;
                Object obj2 = eVar2.f4692a;
                if (i16 < i17) {
                    arrayList3.add(new i4.e(obj2, i14, i16));
                    i14 = i16;
                    A0 = list3;
                    vVar = vVar2;
                } else {
                    int i18 = size;
                    arrayList3.add(new i4.e(obj2, i14, i17));
                    i14 = eVar2.f4694c;
                    while (!kVar.isEmpty() && i14 == ((i4.e) kVar.last()).f4694c) {
                        kVar.removeLast();
                    }
                    A0 = list3;
                    vVar = vVar2;
                    size = i18;
                }
            }
            List list4 = A0;
            v vVar3 = vVar;
            int i19 = size;
            if (i14 < i16) {
                arrayList3.add(new i4.e(uVar, i14, i16));
                i14 = i16;
            }
            i4.e eVar3 = (i4.e) kVar.f();
            if (eVar3 != null) {
                int i20 = eVar3.f4694c;
                Object obj3 = eVar3.f4692a;
                int i21 = eVar3.f4693b;
                if (i21 == i16 && i20 == i15) {
                    kVar.removeLast();
                    kVar.addLast(new i4.e(((i4.u) obj3).a((i4.u) obj), i16, i15));
                } else if (i21 == i20) {
                    arrayList3.add(new i4.e(obj3, i21, i20));
                    kVar.removeLast();
                    kVar.addLast(new i4.e(obj, i16, i15));
                } else if (i20 >= i15) {
                    kVar.addLast(new i4.e(((i4.u) obj3).a((i4.u) obj), i16, i15));
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                kVar.addLast(new i4.e(obj, i16, i15));
            }
            i13++;
            A0 = list4;
            vVar = vVar3;
            size = i19;
            i11 = 0;
        }
        v vVar4 = vVar;
        while (i14 <= str3.length() && !kVar.isEmpty()) {
            i4.e eVar4 = (i4.e) kVar.last();
            Object obj4 = eVar4.f4692a;
            int i22 = eVar4.f4694c;
            arrayList3.add(new i4.e(obj4, i14, i22));
            while (!kVar.isEmpty() && i22 == ((i4.e) kVar.last()).f4694c) {
                kVar.removeLast();
            }
            i14 = i22;
        }
        if (i14 < str3.length()) {
            arrayList3.add(new i4.e(uVar, i14, str3.length()));
        }
        if (arrayList3.isEmpty()) {
            i10 = 0;
            arrayList3.add(new i4.e(uVar, 0, 0));
        } else {
            i10 = 0;
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        int i23 = i10;
        while (i23 < size2) {
            i4.e eVar5 = (i4.e) arrayList3.get(i23);
            int i24 = eVar5.f4693b;
            int i25 = eVar5.f4694c;
            if (i24 != i25) {
                str = str3.substring(i24, i25);
                j.e("substring(...)", str);
            } else {
                str = BuildConfig.FLAVOR;
            }
            List a11 = i4.h.a(gVar2, i24, i25, new z(19));
            i4.g gVar4 = new i4.g(str, a11 == null ? vVar4 : a11);
            i4.u uVar2 = (i4.u) eVar5.f4692a;
            if (uVar2.f4802b == 0) {
                arrayList = arrayList3;
                str2 = str3;
                uVar2 = new i4.u(uVar2.f4801a, uVar.f4802b, uVar2.f4803c, uVar2.f4804d, uVar2.e, uVar2.f4805f, uVar2.f4806g, uVar2.f4807h, uVar2.f4808i);
            } else {
                arrayList = arrayList3;
                str2 = str3;
            }
            p0 p0Var3 = new p0(p0Var2.f4787a, uVar.a(uVar2));
            ?? r52 = gVar4.P;
            v vVar5 = r52 == 0 ? vVar4 : r52;
            List list5 = (List) this.f1401b;
            ArrayList arrayList5 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i26 = 0;
            while (i26 < size3) {
                i4.e eVar6 = (i4.e) list5.get(i26);
                int i27 = eVar6.f4693b;
                i4.u uVar3 = uVar;
                int i28 = eVar6.f4694c;
                if (i4.h.b(i24, i25, i27, i28)) {
                    if (i24 > i27 || i28 > i25) {
                        o4.a.a("placeholder can not overlap with paragraph.");
                    }
                    list2 = list5;
                    arrayList5.add(new i4.e(eVar6.f4692a, i27 - i24, i28 - i24));
                } else {
                    list2 = list5;
                }
                i26++;
                list5 = list2;
                uVar = uVar3;
            }
            arrayList4.add(new s(new q4.c(str, p0Var3, vVar5, arrayList5, oVar, cVar), i24, i25));
            i23++;
            gVar2 = gVar;
            p0Var2 = p0Var;
            str3 = str2;
            arrayList3 = arrayList;
        }
        this.e = arrayList4;
    }

    public a(String str, r8.a aVar, r8.f fVar, r8.f fVar2) {
        this.f1400a = str;
        this.f1401b = aVar;
        this.f1402c = fVar;
        this.f1403d = fVar2;
        this.e = z.c.I(new a0.a(27, this));
    }

    public a(b bVar) {
        this.e = bVar;
        this.f1400a = new short[2];
        Class cls = Short.TYPE;
        this.f1402c = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.f1403d = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.f1401b = new short[256];
    }
}
