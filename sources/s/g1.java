package s;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import d2.s1;
import f0.b2;
import f0.f2;
import f0.g2;
import f0.j2;
import f0.k2;
import f0.l2;
import f0.m2;
import f0.n2;
import f0.o2;
import f0.u2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 {
    public final s1 B;
    public final x0 C;
    public final b0.b D;

    /* renamed from: k, reason: collision with root package name */
    public final String f8129k;

    /* renamed from: l, reason: collision with root package name */
    public final e0.g f8130l;

    /* renamed from: m, reason: collision with root package name */
    public final t.b f8131m;

    /* renamed from: n, reason: collision with root package name */
    public final r0 f8132n;

    /* renamed from: o, reason: collision with root package name */
    public final int f8133o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f8134p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f8135q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f8136r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f8137s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f8138t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f8139u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f8140v;

    /* renamed from: w, reason: collision with root package name */
    public f0.m f8141w;

    /* renamed from: y, reason: collision with root package name */
    public final u0 f8143y;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f8120a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f8121b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f8122c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f8123d = new ArrayList();
    public final ArrayList e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f8124f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f8125g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f8126h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f8127i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f8128j = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f8142x = new ArrayList();

    /* renamed from: z, reason: collision with root package name */
    public final t6.e f8144z = new t6.e(16);
    public final w.b A = new w.b(1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x054e  */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g1(android.content.Context r17, java.lang.String r18, t.d r19, e0.g r20, b0.b r21) {
        /*
            Method dump skipped, instructions count: 1485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.g1.<init>(android.content.Context, java.lang.String, t.d, e0.g, b0.b):void");
    }

    public static Range d(Range range, int i10, Range[] rangeArr) {
        Range range2 = f0.l.f3224h;
        if (range2.equals(range) || rangeArr == null) {
            return range2;
        }
        Range range3 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
        int length = rangeArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            Range range4 = rangeArr[i12];
            Objects.requireNonNull(range4);
            if (i10 >= ((Integer) range4.getLower()).intValue()) {
                if (range2.equals(f0.l.f3224h)) {
                    range2 = range4;
                }
                if (range4.equals(range3)) {
                    return range4;
                }
                try {
                    int i13 = i(range4.intersect(range3));
                    if (i11 == 0) {
                        i11 = i13;
                    } else {
                        if (i13 >= i11) {
                            double i14 = i(range2.intersect(range3));
                            double i15 = i(range4.intersect(range3));
                            double i16 = i15 / i(range4);
                            double i17 = i14 / i(range2);
                            i11 = i15 <= i14 ? i(range3.intersect(range2)) : i(range3.intersect(range2));
                        }
                        range4 = range2;
                    }
                } catch (IllegalArgumentException unused) {
                    if (i11 == 0) {
                        if (h(range4, range3) >= h(range2, range3)) {
                            if (h(range4, range3) == h(range2, range3)) {
                                if (((Integer) range4.getLower()).intValue() <= ((Integer) range2.getUpper()).intValue() && i(range4) >= i(range2)) {
                                }
                            }
                        }
                    }
                }
                range2 = range4;
            }
        }
        return range2;
    }

    public static Size f(StreamConfigurationMap streamConfigurationMap, int i10, boolean z3, Rational rational) {
        Size[] sizeArr;
        Size[] highResolutionOutputSizes;
        try {
            if (i10 == 34) {
                sizeArr = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            } else {
                sizeArr = streamConfigurationMap.getOutputSizes(i10);
            }
        } catch (Throwable unused) {
            sizeArr = null;
        }
        if (sizeArr != null && sizeArr.length != 0) {
            if (rational != null) {
                ArrayList arrayList = new ArrayList();
                for (Size size : sizeArr) {
                    if (g0.b.a(rational, size)) {
                        arrayList.add(size);
                    }
                }
                if (!arrayList.isEmpty()) {
                    sizeArr = (Size[]) arrayList.toArray(new Size[0]);
                }
            }
            if (sizeArr != null || sizeArr.length == 0) {
                return null;
            }
            g0.c cVar = new g0.c(false);
            Size size2 = (Size) Collections.max(Arrays.asList(sizeArr), cVar);
            Size size3 = m0.a.f6457a;
            if (z3 && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i10)) != null && highResolutionOutputSizes.length > 0) {
                size3 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), cVar);
            }
            return (Size) Collections.max(Arrays.asList(size2, size3), cVar);
        }
        sizeArr = null;
        if (sizeArr != null) {
        }
        return null;
    }

    public static int h(Range range, Range range2) {
        boolean z3;
        if (!range.contains((Range) range2.getUpper()) && !range.contains((Range) range2.getLower())) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m("Ranges must not intersect", z3);
        if (((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue()) {
            return ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue();
        }
        return ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int i(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public static Range m(Range range, Range range2, boolean z3) {
        boolean z10;
        Range range3 = f0.l.f3224h;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (range3.equals(range)) {
            return range2;
        }
        if (z3) {
            if (range == range2) {
                z10 = true;
            } else {
                z10 = false;
            }
            f2.c.m("All targetFrameRate should be the same if strict fps is required", z10);
            return range;
        }
        try {
            return range2.intersect(range);
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    public final boolean a(d dVar, List list, Map map, List list2, List list3) {
        List list4;
        Size size;
        boolean z3;
        b0.d dVar2;
        Range range;
        String sb2;
        boolean z10 = dVar.f8102d;
        boolean z11 = dVar.f8105h;
        HashMap hashMap = this.f8125g;
        if (hashMap.containsKey(dVar)) {
            list4 = (List) hashMap.get(dVar);
        } else {
            ArrayList arrayList = new ArrayList();
            int i10 = dVar.f8099a;
            if (z11) {
                ArrayList arrayList2 = this.f8124f;
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    n2 n2Var = n2.P;
                    l2 l2Var = l2.W;
                    arrayList3.add(new k2(o2.a(n2Var, l2Var)));
                    l2 l2Var2 = l2.T;
                    arrayList3.add(new k2(o2.a(n2Var, l2Var2)));
                    l2 l2Var3 = l2.f3241d0;
                    arrayList3.addAll(f2.d.l(l2Var, l2Var3));
                    l2 l2Var4 = l2.Z;
                    arrayList3.addAll(f2.d.l(l2Var, l2Var4));
                    arrayList3.addAll(f2.d.l(l2Var, l2.Y));
                    arrayList3.addAll(f2.d.l(l2Var, l2Var));
                    arrayList3.addAll(f2.d.l(l2Var2, l2Var3));
                    arrayList3.addAll(f2.d.l(l2Var2, l2Var4));
                    arrayList3.addAll(f2.d.l(l2Var2, l2Var));
                    l2 l2Var5 = l2.S;
                    l2 l2Var6 = l2.f3240c0;
                    arrayList3.addAll(f2.d.l(l2Var5, l2Var6));
                    arrayList3.addAll(f2.d.l(l2.V, l2Var6));
                    arrayList2.addAll(arrayList3);
                }
                arrayList.addAll(arrayList2);
            } else if (dVar.e) {
                ArrayList arrayList4 = this.f8127i;
                if (arrayList4.isEmpty()) {
                    ArrayList arrayList5 = new ArrayList();
                    k2 k2Var = new k2();
                    n2 n2Var2 = n2.S;
                    l2 l2Var7 = l2.f3239b0;
                    k2 a10 = y.a(n2Var2, l2Var7, k2Var, arrayList5, k2Var);
                    y.f(n2.P, l2.U, a10, n2Var2, l2Var7);
                    arrayList5.add(a10);
                    arrayList4.addAll(arrayList5);
                }
                if (i10 == 0) {
                    arrayList.addAll(arrayList4);
                }
            } else if (dVar.f8103f) {
                ArrayList arrayList6 = this.e;
                if (arrayList6.isEmpty()) {
                    x0 x0Var = this.C;
                    if (((Boolean) x0Var.f8275b.getValue()).booleanValue()) {
                        arrayList6.clear();
                        Size size2 = (Size) x0Var.f8276c.getValue();
                        if (size2 != null) {
                            f0.m l10 = l(34);
                            ArrayList arrayList7 = new ArrayList();
                            j2 j2Var = o2.e;
                            s8.j.f("surfaceSizeDefinition", l10);
                            o2 B = a.a.B(34, size2, l10, 0, m2.Q, o2.e);
                            k2 k2Var2 = new k2();
                            k2Var2.a(B);
                            arrayList7.add(k2Var2);
                            k2 k2Var3 = new k2();
                            k2Var3.a(B);
                            k2Var3.a(B);
                            arrayList7.add(k2Var3);
                            arrayList6.addAll(arrayList7);
                        }
                    }
                }
                arrayList.addAll(arrayList6);
            } else {
                int i11 = dVar.f8101c;
                if (i11 == 8) {
                    if (i10 != 1) {
                        ArrayList arrayList8 = this.f8120a;
                        if (i10 != 2) {
                            if (z10) {
                                arrayList8 = this.f8123d;
                            }
                            arrayList.addAll(arrayList8);
                        } else {
                            arrayList.addAll(this.f8121b);
                            arrayList.addAll(arrayList8);
                        }
                    } else {
                        arrayList = this.f8122c;
                    }
                } else if (i11 == 10 && i10 == 0) {
                    arrayList.addAll(this.f8126h);
                }
            }
            hashMap.put(dVar, arrayList);
            list4 = arrayList;
        }
        Iterator it = list4.iterator();
        int i12 = 0;
        boolean z12 = false;
        while (it.hasNext()) {
            if (((k2) it.next()).c(list) != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                break;
            }
        }
        if (z12 && z11) {
            Range range2 = dVar.f8106i;
            f2 f2Var = new f2();
            while (i12 < list.size()) {
                o2 o2Var = (o2) list.get(i12);
                f0.m l11 = l(o2Var.f3261d);
                int i13 = o2Var.f3261d;
                s8.j.f("definition", l11);
                HashMap hashMap2 = l11.f3249f;
                l2 l2Var8 = o2Var.f3259b;
                int ordinal = l2Var8.ordinal();
                if (ordinal != 3) {
                    switch (ordinal) {
                        case j1.d.f4947d /* 9 */:
                            size = l11.e;
                            break;
                        case j1.d.f4948f /* 10 */:
                            size = (Size) hashMap2.get(Integer.valueOf(i13));
                            break;
                        case 11:
                            size = (Size) hashMap2.get(Integer.valueOf(i13));
                            break;
                        case 12:
                            size = (Size) hashMap2.get(Integer.valueOf(i13));
                            break;
                        case 13:
                            size = (Size) l11.f3252i.get(Integer.valueOf(i13));
                            break;
                        case 14:
                            throw new IllegalStateException("Not supported config size");
                        default:
                            size = l2Var8.Q;
                            break;
                    }
                } else {
                    size = l11.f3247c;
                }
                s8.j.c(size);
                u2 u2Var = (u2) list2.get(((Integer) list3.get(i12)).intValue());
                z.w wVar = (z.w) map.get(o2Var);
                Objects.requireNonNull(wVar);
                s8.j.f("<this>", u2Var);
                f0.w0 w0Var = new f0.w0(size, u2Var.u());
                b0.d.Q.getClass();
                int ordinal2 = u2Var.n().ordinal();
                if (ordinal2 != 0) {
                    z3 = z10;
                    if (ordinal2 != 1) {
                        if (ordinal2 != 3) {
                            if (ordinal2 != 4) {
                                dVar2 = b0.d.V;
                            } else {
                                dVar2 = b0.d.U;
                            }
                        } else {
                            dVar2 = b0.d.T;
                        }
                    } else {
                        dVar2 = b0.d.R;
                    }
                } else {
                    z3 = z10;
                    dVar2 = b0.d.S;
                }
                Class cls = dVar2.P;
                if (cls != null) {
                    w0Var.f3307j = cls;
                }
                b2 d10 = b2.d(u2Var, size);
                f0.q0 q0Var = d10.f3126b;
                d10.b(w0Var, wVar, -1);
                if (f0.l.f3224h.equals(range2)) {
                    range = c0.c.f1177d;
                } else {
                    range = range2;
                }
                q0Var.getClass();
                ((f0.o1) q0Var.S).t(f0.r0.f3270j, range);
                if (z3) {
                    q0Var.getClass();
                    ((f0.o1) q0Var.S).t(u2.E, 2);
                }
                f2Var.a(d10.c());
                boolean c10 = f2Var.c();
                StringBuilder sb3 = new StringBuilder("Cannot create a combined SessionConfig for feature combo after adding ");
                sb3.append(u2Var);
                sb3.append(" with ");
                sb3.append(o2Var);
                sb3.append(" due to [");
                if (!f2Var.f3180m) {
                    sb2 = "Template is not set";
                } else {
                    sb2 = f2Var.f3179l.toString();
                }
                sb3.append(sb2);
                sb3.append("]; surfaceConfigList = ");
                sb3.append(list);
                sb3.append(", featureSettings = ");
                sb3.append(dVar);
                sb3.append(", newUseCaseConfigs = ");
                sb3.append(list2);
                f2.c.m(sb3.toString(), c10);
                i12++;
                z10 = z3;
            }
            g2 b10 = f2Var.b();
            boolean b11 = this.D.b(b10);
            Iterator it2 = b10.b().iterator();
            while (it2.hasNext()) {
                ((f0.w0) it2.next()).a();
            }
            return b11;
        }
        return z12;
    }

    public final d b(int i10, boolean z3, HashMap hashMap, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Range range, boolean z15) {
        int i11;
        Range range2;
        Range range3;
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (it.hasNext()) {
                if (((z.w) it.next()).f10571b == 10) {
                    i11 = 10;
                    break;
                }
            } else {
                i11 = 8;
                break;
            }
        }
        String str = "CONCURRENT_CAMERA";
        String str2 = this.f8129k;
        if (i10 != 0 && z11) {
            if (i10 != 1) {
                if (i10 == 2) {
                    str = "ULTRA_HIGH_RESOLUTION_CAMERA";
                } else {
                    str = "DEFAULT";
                }
            }
            throw new IllegalArgumentException(y.d("Camera device id is ", str2, ". Ultra HDR is not currently supported in ", str, " camera mode."));
        }
        if (i10 != 0 && i11 == 10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    str = "ULTRA_HIGH_RESOLUTION_CAMERA";
                } else {
                    str = "DEFAULT";
                }
            }
            throw new IllegalArgumentException(y.d("Camera device id is ", str2, ". 10 bit dynamic range is not currently supported in ", str, " camera mode."));
        }
        if (i10 != 0 && z13) {
            if (i10 != 1) {
                if (i10 == 2) {
                    str = "ULTRA_HIGH_RESOLUTION_CAMERA";
                } else {
                    str = "DEFAULT";
                }
            }
            throw new IllegalArgumentException(y.d("Camera device id is ", str2, ". Feature combination query is not currently supported in ", str, " camera mode."));
        }
        if (z12 && z13) {
            throw new IllegalArgumentException("High-speed session is not supported with feature combination");
        }
        if (z12 && !((Boolean) this.C.f8275b.getValue()).booleanValue()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
        if (z13) {
            range2 = range;
            if (range2 == f0.l.f3224h && z14) {
                range3 = c0.c.f1177d;
                return new d(i10, z3, i11, z10, z11, z12, z13, z14, range3, z15);
            }
        } else {
            range2 = range;
        }
        range3 = range2;
        return new d(i10, z3, i11, z10, z11, z12, z13, z14, range3, z15);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (r2 != null) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r11 = this;
            s.u0 r0 = r11.f8143y
            android.util.Size r4 = r0.e()
            r0 = 0
            r1 = 0
            java.lang.String r2 = r11.f8129k     // Catch: java.lang.NumberFormatException -> L4e
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L4e
            e0.g r3 = r11.f8130l     // Catch: java.lang.NumberFormatException -> L4e
            r5 = 8
            int[] r6 = new int[r5]     // Catch: java.lang.NumberFormatException -> L4e
            r6 = {x00cc: FILL_ARRAY_DATA , data: [1, 13, 10, 8, 12, 6, 5, 4} // fill-array     // Catch: java.lang.NumberFormatException -> L4e
            r7 = r1
        L18:
            if (r7 >= r5) goto L49
            r8 = r6[r7]     // Catch: java.lang.NumberFormatException -> L4e
            int r9 = r3.P     // Catch: java.lang.NumberFormatException -> L4e
            switch(r9) {
                case 27: goto L26;
                default: goto L21;
            }     // Catch: java.lang.NumberFormatException -> L4e
        L21:
            boolean r9 = android.media.CamcorderProfile.hasProfile(r2, r8)     // Catch: java.lang.NumberFormatException -> L4e
            goto L2a
        L26:
            boolean r9 = android.media.CamcorderProfile.hasProfile(r2, r8)     // Catch: java.lang.NumberFormatException -> L4e
        L2a:
            if (r9 == 0) goto L46
            int r9 = r3.P     // Catch: java.lang.NumberFormatException -> L4e
            switch(r9) {
                case 27: goto L36;
                default: goto L31;
            }     // Catch: java.lang.NumberFormatException -> L4e
        L31:
            android.media.CamcorderProfile r8 = android.media.CamcorderProfile.get(r2, r8)     // Catch: java.lang.NumberFormatException -> L4e
            goto L3a
        L36:
            android.media.CamcorderProfile r8 = android.media.CamcorderProfile.get(r2, r8)     // Catch: java.lang.NumberFormatException -> L4e
        L3a:
            if (r8 == 0) goto L46
            android.util.Size r2 = new android.util.Size     // Catch: java.lang.NumberFormatException -> L4e
            int r3 = r8.videoFrameWidth     // Catch: java.lang.NumberFormatException -> L4e
            int r5 = r8.videoFrameHeight     // Catch: java.lang.NumberFormatException -> L4e
            r2.<init>(r3, r5)     // Catch: java.lang.NumberFormatException -> L4e
            goto L4a
        L46:
            int r7 = r7 + 1
            goto L18
        L49:
            r2 = r0
        L4a:
            if (r2 == 0) goto L4e
        L4c:
            r6 = r2
            goto L97
        L4e:
            t.b r2 = r11.f8131m
            a8.u0 r2 = r2.c()
            java.lang.Object r2 = r2.R     // Catch: java.lang.Throwable -> L63
            s.r0 r2 = (s.r0) r2     // Catch: java.lang.Throwable -> L63
            java.lang.Object r2 = r2.Q     // Catch: java.lang.Throwable -> L63
            android.hardware.camera2.params.StreamConfigurationMap r2 = (android.hardware.camera2.params.StreamConfigurationMap) r2     // Catch: java.lang.Throwable -> L63
            java.lang.Class<android.media.MediaRecorder> r3 = android.media.MediaRecorder.class
            android.util.Size[] r2 = r2.getOutputSizes(r3)     // Catch: java.lang.Throwable -> L63
            goto L64
        L63:
            r2 = r0
        L64:
            if (r2 != 0) goto L67
            goto L90
        L67:
            g0.c r3 = new g0.c
            r5 = 1
            r3.<init>(r5)
            java.util.Arrays.sort(r2, r3)
            int r3 = r2.length
        L71:
            if (r1 >= r3) goto L90
            r5 = r2[r1]
            int r6 = r5.getWidth()
            android.util.Size r7 = m0.a.e
            int r8 = r7.getWidth()
            if (r6 > r8) goto L8d
            int r6 = r5.getHeight()
            int r7 = r7.getHeight()
            if (r6 > r7) goto L8d
            r0 = r5
            goto L90
        L8d:
            int r1 = r1 + 1
            goto L71
        L90:
            if (r0 == 0) goto L94
            r6 = r0
            goto L97
        L94:
            android.util.Size r2 = m0.a.f6459c
            goto L4c
        L97:
            android.util.Size r2 = m0.a.f6458b
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            f0.m r1 = new f0.m
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f8141w = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.g1.c():void");
    }

    public final int e(int i10, Size size, boolean z3) {
        boolean z10;
        long j7;
        if (z3 && i10 != 34) {
            z10 = false;
        } else {
            z10 = true;
        }
        List list = null;
        f2.c.m(null, z10);
        if (z3) {
            x0 x0Var = this.C;
            x0Var.getClass();
            s8.j.f("size", size);
            List c10 = x0Var.c(size);
            if (!c10.isEmpty()) {
                list = c10;
            }
            if (list == null) {
                f2.c.T("HighSpeedResolver", "No supported high speed  fps for " + size);
                return 0;
            }
            Iterator it = list.iterator();
            if (it.hasNext()) {
                Integer num = (Integer) ((Range) it.next()).getUpper();
                while (it.hasNext()) {
                    Integer num2 = (Integer) ((Range) it.next()).getUpper();
                    if (num.compareTo(num2) < 0) {
                        num = num2;
                    }
                }
                s8.j.e("maxOf(...)", num);
                return num.intValue();
            }
            throw new NoSuchElementException();
        }
        a8.u0 c11 = this.f8131m.c();
        Objects.requireNonNull(c11);
        try {
            j7 = ((StreamConfigurationMap) ((r0) c11.R).Q).getOutputMinFrameDuration(i10, size);
        } catch (RuntimeException e) {
            f2.c.U("StreamConfigurationMapCompat", "Failed to get min frame duration for format = " + i10 + " and size = " + size, e);
            j7 = 0L;
        }
        if (j7 <= 0) {
            if (this.f8139u) {
                f2.c.T("SupportedSurfaceCombination", "minFrameDuration: " + j7 + " is invalid for imageFormat = " + i10 + ", size = " + size);
                return 0;
            }
            return Integer.MAX_VALUE;
        }
        return (int) (1.0E9d / j7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        r11 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List g(s.d r17, java.util.List r18, java.util.HashMap r19, java.util.HashMap r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            f0.g r4 = s.f1.f8113a
            int r4 = r1.f8099a
            if (r4 != 0) goto Le8
            int r4 = r1.f8101c
            r5 = 8
            if (r4 != r5) goto Le8
            boolean r1 = r1.f8103f
            if (r1 != 0) goto Le8
            java.util.ArrayList r1 = r0.f8128j
            int r4 = r1.size()
            r5 = 0
            r6 = r5
        L20:
            if (r6 >= r4) goto Le8
            java.lang.Object r7 = r1.get(r6)
            int r6 = r6 + 1
            f0.k2 r7 = (f0.k2) r7
            r8 = r18
            java.util.List r7 = r7.c(r8)
            if (r7 == 0) goto Le2
            f0.g r9 = s.f1.f8113a
            int r9 = r7.size()
            r10 = r5
        L39:
            r11 = 1
            if (r10 >= r9) goto Lca
            java.lang.Object r12 = r7.get(r10)
            f0.o2 r12 = (f0.o2) r12
            f0.j2 r12 = r12.f3260c
            long r12 = r12.P
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            boolean r14 = r2.containsKey(r14)
            f0.w2 r15 = f0.w2.T
            if (r14 == 0) goto L7b
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            java.lang.Object r14 = r2.get(r14)
            f0.e r14 = (f0.e) r14
            s8.j.c(r14)
            java.util.List r14 = r14.e
            r17 = r1
            int r1 = r14.size()
            if (r1 != r11) goto L70
            java.lang.Object r1 = r14.get(r5)
            r15 = r1
            f0.w2 r15 = (f0.w2) r15
        L70:
            s8.j.c(r15)
            boolean r1 = s.f1.b(r15, r12, r14)
            if (r1 != 0) goto Lbc
        L79:
            r11 = r5
            goto Lcc
        L7b:
            r17 = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            boolean r1 = r3.containsKey(r1)
            if (r1 == 0) goto Lc2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            java.lang.Object r1 = r3.get(r1)
            s8.j.c(r1)
            f0.u2 r1 = (f0.u2) r1
            f0.w2 r11 = r1.n()
            java.lang.String r14 = "getCaptureType(...)"
            s8.j.e(r14, r11)
            f0.w2 r14 = r1.n()
            if (r14 != r15) goto Lb3
            r0.e r1 = (r0.e) r1
            f0.g r14 = r0.e.Q
            java.lang.Object r1 = r1.b(r14)
            java.util.List r1 = (java.util.List) r1
            java.lang.String r14 = "getCaptureTypes(...)"
            s8.j.e(r14, r1)
            goto Lb5
        Lb3:
            d8.v r1 = d8.v.P
        Lb5:
            boolean r1 = s.f1.b(r11, r12, r1)
            if (r1 != 0) goto Lbc
            goto L79
        Lbc:
            int r10 = r10 + 1
            r1 = r17
            goto L39
        Lc2:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "SurfaceConfig does not map to any use case"
            r0.<init>(r1)
            throw r0
        Lca:
            r17 = r1
        Lcc:
            com.oxprobabillity.hardtack.zl r1 = new com.oxprobabillity.hardtack.zl
            r9 = 19
            r1.<init>(r9, r0, r7)
            if (r11 == 0) goto Le4
            java.lang.Object r1 = r1.a()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Le4
            return r7
        Le2:
            r17 = r1
        Le4:
            r1 = r17
            goto L20
        Le8:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.g1.g(s.d, java.util.List, java.util.HashMap, java.util.HashMap):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x04e4, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.p2 j(int r32, java.util.ArrayList r33, java.util.HashMap r34, boolean r35, boolean r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 1739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.g1.j(int, java.util.ArrayList, java.util.HashMap, boolean, boolean, boolean):f0.p2");
    }

    public final Pair k(d dVar, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i10, HashMap hashMap, HashMap hashMap2) {
        m2 m2Var;
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            f0.e eVar = (f0.e) obj;
            arrayList4.add(eVar.f3143a);
            hashMap.put(Integer.valueOf(arrayList4.size() - 1), eVar);
        }
        int i12 = i10;
        for (int i13 = 0; i13 < list.size(); i13++) {
            Size size2 = (Size) list.get(i13);
            u2 u2Var = (u2) arrayList2.get(((Integer) arrayList3.get(i13)).intValue());
            int u10 = u2Var.u();
            j2 j7 = u2Var.j();
            if (dVar.f8105h) {
                m2Var = m2.P;
            } else {
                m2Var = m2.Q;
            }
            m2 m2Var2 = m2Var;
            f0.m l10 = l(u10);
            int i14 = dVar.f8099a;
            j2 j2Var = o2.e;
            arrayList4.add(a.a.B(u10, size2, l10, i14, m2Var2, j7));
            hashMap2.put(Integer.valueOf(arrayList4.size() - 1), u2Var);
            i12 = Math.min(i12, e(u2Var.u(), size2, dVar.f8103f));
        }
        return new Pair(arrayList4, Integer.valueOf(i12));
    }

    public final f0.m l(int i10) {
        CameraCharacteristics.Key key;
        Integer valueOf = Integer.valueOf(i10);
        ArrayList arrayList = this.f8142x;
        if (!arrayList.contains(valueOf)) {
            p(this.f8141w.f3246b, m0.a.f6460d, i10);
            p(this.f8141w.f3248d, m0.a.f6461f, i10);
            o(this.f8141w.f3249f, i10, null);
            o(this.f8141w.f3250g, i10, g0.b.f3745a);
            o(this.f8141w.f3251h, i10, g0.b.f3747c);
            HashMap hashMap = this.f8141w.f3252i;
            if (Build.VERSION.SDK_INT >= 31 && this.f8138t) {
                t.b bVar = this.f8131m;
                key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION;
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) bVar.a(key);
                if (streamConfigurationMap != null) {
                    hashMap.put(Integer.valueOf(i10), f(streamConfigurationMap, i10, true, null));
                }
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return this.f8141w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a9  */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [d8.v] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.p2 n(s.d r43, java.util.ArrayList r44, java.util.Map r45, java.util.ArrayList r46, java.util.ArrayList r47, java.util.HashMap r48) {
        /*
            Method dump skipped, instructions count: 2639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.g1.n(s.d, java.util.ArrayList, java.util.Map, java.util.ArrayList, java.util.ArrayList, java.util.HashMap):f0.p2");
    }

    public final void o(HashMap hashMap, int i10, Rational rational) {
        Size f10 = f((StreamConfigurationMap) ((r0) this.f8131m.c().R).Q, i10, true, rational);
        if (f10 != null) {
            hashMap.put(Integer.valueOf(i10), f10);
        }
    }

    public final void p(HashMap hashMap, Size size, int i10) {
        if (!this.f8136r) {
            return;
        }
        Size f10 = f((StreamConfigurationMap) ((r0) this.f8131m.c().R).Q, i10, false, null);
        Integer valueOf = Integer.valueOf(i10);
        if (f10 != null) {
            size = (Size) Collections.min(Arrays.asList(size, f10), new g0.c(false));
        }
        hashMap.put(valueOf, size);
    }
}
