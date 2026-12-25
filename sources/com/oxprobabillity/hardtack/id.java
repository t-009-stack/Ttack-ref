package com.oxprobabillity.hardtack;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.maplibre.android.MapLibre;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.style.sources.GeoJsonSource;
import org.maplibre.geojson.Feature;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class id {

    /* renamed from: a, reason: collision with root package name */
    public final rd f1774a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1775b;

    /* renamed from: c, reason: collision with root package name */
    public org.maplibre.android.maps.v f1776c;

    /* renamed from: d, reason: collision with root package name */
    public org.maplibre.android.maps.j0 f1777d;
    public gd e;

    /* renamed from: f, reason: collision with root package name */
    public fd f1778f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1779g;

    /* renamed from: h, reason: collision with root package name */
    public final org.maplibre.android.maps.f0 f1780h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f1781i;

    /* renamed from: j, reason: collision with root package name */
    public Double f1782j;

    /* renamed from: k, reason: collision with root package name */
    public final hd f1783k;

    /* JADX WARN: Type inference failed for: r7v0, types: [org.maplibre.android.maps.w, java.lang.Object] */
    public id(Context context) {
        y7.u uVar;
        double d10;
        CameraPosition a10;
        s8.j.f("context", context);
        this.f1774a = rd.f2111a;
        this.f1775b = context.getResources().getDisplayMetrics().density;
        MapLibre.getInstance(context);
        wc wcVar = wc.f2330a;
        y7.u i10 = wc.i();
        fe feVar = fe.f1630a;
        y7.g gVar = (y7.g) d8.o.j0(fe.h());
        if (i10 != null) {
            a10 = a(fe.h().isEmpty() ? 5.0d : 12.0d, i10);
        } else {
            if (gVar != null) {
                uVar = gVar.f10012c.b();
                d10 = 9.0d;
            } else {
                uVar = new y7.u(40.0d, 12.0d);
                d10 = 1.6d;
            }
            a10 = a(d10, uVar);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, za.d.f10744c, 0, 0);
        ?? obj = new Object();
        obj.R = true;
        obj.S = true;
        obj.T = 8388661;
        obj.W = true;
        obj.X = 8388691;
        obj.Z = -1;
        obj.f7467a0 = true;
        obj.f7468b0 = 8388691;
        obj.f7470d0 = 0.0d;
        obj.f7471e0 = 25.5d;
        obj.f7472f0 = 0.0d;
        obj.f7473g0 = 60.0d;
        obj.f7474h0 = true;
        obj.f7475i0 = true;
        obj.f7476j0 = true;
        obj.f7477k0 = true;
        obj.f7478l0 = true;
        obj.f7479m0 = true;
        obj.f7480n0 = true;
        obj.f7481o0 = true;
        obj.f7482p0 = 4;
        obj.f7483q0 = false;
        obj.f7484r0 = true;
        obj.f7491z0 = true;
        obj.A0 = false;
        obj.B0 = BuildConfig.FLAVOR;
        obj.C0 = 1048576L;
        obj.D0 = 5L;
        obj.E0 = 60;
        obj.F0 = false;
        obj.G0 = false;
        obj.H0 = false;
        float f10 = context.getResources().getDisplayMetrics().density;
        obj.B0 = context.getFilesDir().getAbsolutePath();
        try {
            b8.a0 a0Var = new b8.a0(obtainStyledAttributes);
            obj.P = new CameraPosition((LatLng) a0Var.f865d, a0Var.f864c, a0Var.f863b, a0Var.f862a, null);
            obj.f7487u0 = obtainStyledAttributes.getString(5);
            String string = obtainStyledAttributes.getString(4);
            if (!TextUtils.isEmpty(string)) {
                obj.f7487u0 = string;
            }
            obj.f7478l0 = obtainStyledAttributes.getBoolean(59, true);
            obj.f7475i0 = obtainStyledAttributes.getBoolean(57, true);
            obj.f7476j0 = obtainStyledAttributes.getBoolean(48, true);
            obj.f7474h0 = obtainStyledAttributes.getBoolean(56, true);
            obj.f7477k0 = obtainStyledAttributes.getBoolean(58, true);
            obj.f7479m0 = obtainStyledAttributes.getBoolean(47, true);
            obj.f7480n0 = obtainStyledAttributes.getBoolean(55, true);
            obj.f7471e0 = obtainStyledAttributes.getFloat(17, 25.5f);
            obj.f7470d0 = obtainStyledAttributes.getFloat(18, 0.0f);
            obj.f7473g0 = obtainStyledAttributes.getFloat(10, 60.0f);
            obj.f7472f0 = obtainStyledAttributes.getFloat(11, 0.0f);
            obj.R = obtainStyledAttributes.getBoolean(39, true);
            obj.T = obtainStyledAttributes.getInt(42, 8388661);
            float f11 = f10 * 4.0f;
            obj.U = new int[]{(int) obtainStyledAttributes.getDimension(44, f11), (int) obtainStyledAttributes.getDimension(46, f11), (int) obtainStyledAttributes.getDimension(45, f11), (int) obtainStyledAttributes.getDimension(43, f11)};
            obj.S = obtainStyledAttributes.getBoolean(41, true);
            Drawable drawable = obtainStyledAttributes.getDrawable(40);
            if (drawable == null) {
                Resources resources = context.getResources();
                Object obj2 = d5.i.f2881a;
                drawable = resources.getDrawable(2131165287, null);
            }
            obj.V = drawable;
            obj.W = obtainStyledAttributes.getBoolean(49, true);
            obj.X = obtainStyledAttributes.getInt(50, 8388691);
            obj.Y = new int[]{(int) obtainStyledAttributes.getDimension(52, f11), (int) obtainStyledAttributes.getDimension(54, f11), (int) obtainStyledAttributes.getDimension(53, f11), (int) obtainStyledAttributes.getDimension(51, f11)};
            obj.Z = obtainStyledAttributes.getColor(38, -1);
            obj.f7467a0 = obtainStyledAttributes.getBoolean(32, true);
            obj.f7468b0 = obtainStyledAttributes.getInt(33, 8388691);
            obj.f7469c0 = new int[]{(int) obtainStyledAttributes.getDimension(35, 92.0f * f10), (int) obtainStyledAttributes.getDimension(37, f11), (int) obtainStyledAttributes.getDimension(36, f11), (int) obtainStyledAttributes.getDimension(34, f11)};
            obj.v0 = obtainStyledAttributes.getBoolean(30, false);
            obj.f7488w0 = obtainStyledAttributes.getBoolean(31, false);
            obj.f7481o0 = obtainStyledAttributes.getBoolean(20, true);
            obj.f7482p0 = obtainStyledAttributes.getInt(29, 4);
            obj.f7483q0 = obtainStyledAttributes.getBoolean(21, false);
            obj.f7484r0 = obtainStyledAttributes.getBoolean(25, true);
            int resourceId = obtainStyledAttributes.getResourceId(26, 0);
            if (resourceId != 0) {
                obj.f7485s0 = org.maplibre.android.utils.a.a(context.getResources().getStringArray(resourceId));
            } else {
                String string2 = obtainStyledAttributes.getString(27);
                obj.f7485s0 = org.maplibre.android.utils.a.a(string2 == null ? "sans-serif" : string2);
            }
            obj.f7490y0 = obtainStyledAttributes.getFloat(28, 0.0f);
            obj.f7489x0 = obtainStyledAttributes.getInt(24, -988703);
            obj.f7491z0 = obtainStyledAttributes.getBoolean(19, true);
            obj.A0 = obtainStyledAttributes.getBoolean(0, false);
            obj.C0 = obtainStyledAttributes.getInteger(2, 1048576);
            obj.D0 = obtainStyledAttributes.getInteger(1, 5);
            obj.E0 = obtainStyledAttributes.getInteger(3, 60);
            obj.F0 = obtainStyledAttributes.getBoolean(6, false);
            obj.G0 = obtainStyledAttributes.getBoolean(22, false);
            obj.H0 = obtainStyledAttributes.getBoolean(23, false);
            obtainStyledAttributes.recycle();
            obj.v0 = true;
            obj.W = false;
            obj.f7467a0 = false;
            obj.P = a10;
            obj.f7489x0 = f3.y.x(pn.b().f1923a);
            this.f1780h = new org.maplibre.android.maps.f0(context, obj);
            this.f1781i = new HashMap();
            this.f1783k = new hd(0, this);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static CameraPosition a(double d10, y7.u uVar) {
        return new CameraPosition(new LatLng(uVar.f10210a, uVar.f10211b), d10, -1.0d, -1.0d, null);
    }

    public static final Map b(id idVar, org.maplibre.android.maps.j0 j0Var, y7.u uVar, int i10, String str, String str2) {
        Object obj = idVar.f1781i.get(str);
        List list = df.f1562a;
        s8.j.f("s", str2);
        int i11 = 0;
        while (true) {
            if (i11 < str2.length()) {
                char charAt = str2.charAt(i11);
                if ((2304 <= charAt && charAt < 3584) || ((3840 <= charAt && charAt < 4256) || (6016 <= charAt && charAt < 6144))) {
                    break;
                }
                i11++;
            } else {
                obj = null;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            List list2 = df.f1562a;
            return df.c("Point", z.c.K(Double.valueOf(uVar.f10211b), Double.valueOf(uVar.f10210a)), d8.c0.I(new c8.j("i", Integer.valueOf(i10)), new c8.j("icon", str), new c8.j("name", str2)));
        }
        String j7 = e2.a.j(str, "|", str2);
        if (j0Var.g(j7) == null) {
            List list3 = df.f1562a;
            float f10 = h7.g().getResources().getDisplayMetrics().density;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(12 * f10);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            StaticLayout build = StaticLayout.Builder.obtain(str2, 0, str2.length(), textPaint, (int) (112 * f10)).setAlignment(Layout.Alignment.ALIGN_CENTER).setMaxLines(2).setEllipsize(TextUtils.TruncateAt.END).build();
            s8.j.e("build(...)", build);
            Bitmap createBitmap = Bitmap.createBitmap(build.getWidth(), ((build.getHeight() + ((int) f10)) * 2) + bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            s8.j.e("createBitmap(...)", createBitmap);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawBitmap(bitmap, (createBitmap.getWidth() - bitmap.getWidth()) / 2.0f, (createBitmap.getHeight() - bitmap.getHeight()) / 2.0f, (Paint) null);
            canvas.translate(0.0f, ((bitmap.getHeight() + createBitmap.getHeight()) / 2.0f) + f10);
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(f10 * 2.8f);
            textPaint.setColor(f3.y.x(pn.b().f1923a));
            build.draw(canvas);
            textPaint.setStyle(Paint.Style.FILL);
            textPaint.setColor(f3.y.x(pn.b().e));
            build.draw(canvas);
            j0Var.a(j7, createBitmap);
        }
        List list4 = df.f1562a;
        return df.c("Point", z.c.K(Double.valueOf(uVar.f10211b), Double.valueOf(uVar.f10210a)), d8.c0.I(new c8.j("i", Integer.valueOf(i10)), new c8.j("icon", j7), new c8.j("name", BuildConfig.FLAVOR)));
    }

    public static final void c(org.maplibre.android.maps.j0 j0Var, String str, List list) {
        GeoJsonSource geoJsonSource = (GeoJsonSource) j0Var.i(str);
        if (geoJsonSource != null) {
            geoJsonSource.a(e9.G1(df.a(list)).toString());
        }
    }

    public static void e(id idVar, y7.u uVar) {
        idVar.getClass();
        s8.j.f("p", uVar);
        org.maplibre.android.maps.v vVar = idVar.f1776c;
        if (vVar == null) {
            return;
        }
        idVar.g();
        cb.d dVar = new cb.d(new LatLng(uVar.f10210a, uVar.f10211b), -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, Math.max(vVar.b().zoom, 14.0d), null);
        vVar.f();
        vVar.f7459d.b(vVar, dVar, 700, null);
    }

    public static final Integer j(org.maplibre.android.maps.v vVar, RectF rectF, String str) {
        Number numberProperty;
        List i10 = vVar.i(rectF, str);
        s8.j.e("queryRenderedFeatures(...)", i10);
        Feature feature = (Feature) d8.o.j0(i10);
        if (feature != null && (numberProperty = feature.getNumberProperty("i")) != null) {
            return Integer.valueOf(numberProperty.intValue());
        }
        return null;
    }

    public static final String k(Feature feature, String str) {
        String asString;
        if (feature.hasNonNullValueForProperty(str)) {
            JsonElement property = feature.getProperty(str);
            if (!property.isJsonPrimitive()) {
                property = null;
            }
            if (property != null && (asString = property.getAsString()) != null && asString.length() != 0) {
                return asString;
            }
        }
        return null;
    }

    public final y7.u d() {
        CameraPosition b10;
        LatLng latLng;
        org.maplibre.android.maps.v vVar = this.f1776c;
        if (vVar != null && (b10 = vVar.b()) != null && (latLng = b10.target) != null) {
            return new y7.u(latLng.b(), latLng.c());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, org.maplibre.android.location.w] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, org.maplibre.android.location.w] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(org.maplibre.android.maps.v r38, org.maplibre.android.maps.j0 r39) {
        /*
            Method dump skipped, instructions count: 1695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.id.f(org.maplibre.android.maps.v, org.maplibre.android.maps.j0):void");
    }

    public final void g() {
        org.maplibre.android.location.u uVar;
        nd ndVar = nd.P;
        this.f1774a.getClass();
        rd.f2113c.setValue(ndVar);
        org.maplibre.android.maps.v vVar = this.f1776c;
        if (vVar != null && (uVar = vVar.f7464j) != null && this.f1779g) {
            uVar.b();
            if (uVar.f7211i.f7179a != 8) {
                uVar.b();
                uVar.f7211i.e(8, uVar.f7213k, 750L, null, null, new org.maplibre.android.location.r(uVar));
                uVar.i(true);
            }
        }
    }

    public final void h(ArrayList arrayList, float f10) {
        y7.u uVar;
        org.maplibre.android.maps.v vVar = this.f1776c;
        if (vVar == null || (uVar = (y7.u) d8.o.j0(arrayList)) == null) {
            return;
        }
        g();
        double d10 = uVar.f10211b;
        double d11 = uVar.f10210a;
        int size = arrayList.size();
        double d12 = d11;
        double d13 = d12;
        int i10 = 0;
        double d14 = d10;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            int i11 = i10 + 1;
            y7.u uVar2 = (y7.u) obj;
            double d15 = uVar2.f10211b;
            double d16 = uVar2.f10210a;
            d14 = Math.min(d14, d15);
            d10 = Math.max(d10, uVar2.f10211b);
            d13 = Math.min(d13, d16);
            double max = Math.max(d12, d16);
            i10 = i11;
            d12 = max;
        }
        float f11 = this.f1775b;
        int i12 = (int) (44 * f11);
        int min = Math.min((int) (f10 * f11), Math.max(0, (this.f1780h.getHeight() - ((int) (190 * f11))) - ((int) (120 * f11))));
        fb.a aVar = LatLngBounds.Companion;
        double min2 = Math.min(85.0d, d12 + 0.002d);
        double d17 = d10 + 0.002d;
        double max2 = Math.max(-85.0d, d13 - 0.002d);
        double d18 = d14 - 0.002d;
        aVar.getClass();
        fb.a.a(min2, d17, max2, d18);
        cb.c cVar = new cb.c(new LatLngBounds(min2, d17, max2, d18), i12, (int) (150 * f11), i12, min);
        vVar.f();
        vVar.f7459d.b(vVar, cVar, 700, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 y7.c2, still in use, count: 2, list:
          (r3v8 y7.c2) from 0x0bb9: IF  (wrap:y7.c2:0x0bb5: IGET (r10v9 com.oxprobabillity.hardtack.fd) A[WRAPPED] (LINE:286) com.oxprobabillity.hardtack.fd.d y7.c2) != (r3v8 y7.c2)  -> B:168:0x0bbe A[HIDDEN] (LINE:286)
          (r3v8 y7.c2) from 0x0bbe: PHI (r3v7 y7.c2) = (r3v6 y7.c2), (r3v8 y7.c2) binds: [B:189:0x0bbc, B:164:0x0bb9] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0a10  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0b48  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0b8a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0bb5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0bc0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0c12  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0c01  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0bbc  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0b9c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0bac  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0b98  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0b40  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x052e A[LOOP:3: B:71:0x052c->B:72:0x052e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07aa A[LOOP:5: B:89:0x07a4->B:91:0x07aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x08c2 A[LOOP:6: B:94:0x08b8->B:96:0x08c2, LOOP_END] */
    /* JADX WARN: Type inference failed for: r10v36, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 3149
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.id.i():void");
    }
}
