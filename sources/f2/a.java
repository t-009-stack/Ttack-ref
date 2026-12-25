package f2;

import a9.n;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.EdgeEffect;
import com.oxprobabillity.hardtack.i1;
import d8.v;
import d9.g0;
import d9.r;
import d9.u1;
import d9.z;
import f3.q0;
import ha.m;
import ha.t;
import i4.o0;
import i9.q;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import k2.b2;
import k2.f1;
import k2.f2;
import k2.g1;
import k2.j2;
import k2.o;
import k2.s;
import k2.u;
import k2.z0;
import o1.a0;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.h0;
import org.maplibre.geojson.Geometry;
import org.maplibre.geojson.GeometryCollection;
import org.maplibre.geojson.LineString;
import org.maplibre.geojson.MultiLineString;
import org.maplibre.geojson.MultiPoint;
import org.maplibre.geojson.MultiPolygon;
import org.maplibre.geojson.Point;
import org.maplibre.geojson.Polygon;
import s8.j;
import s8.w;
import u4.k;
import y0.d0;
import z4.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f3472a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3473b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3474c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3475d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3476f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f3477g;

    public static boolean A(h0 h0Var, LatLng latLng, LatLng latLng2) {
        if (latLng.a(latLng2) / h0Var.c((latLng2.b() + latLng.b()) / 2.0d) > 50000.0d) {
            return true;
        }
        return false;
    }

    public static final boolean B(AssertionError assertionError) {
        boolean z3;
        Logger logger = m.f4513a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null) {
                z3 = n.V(message, "getsockname failed", false);
            } else {
                z3 = false;
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public static boolean C(String str, t.d dVar) {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) dVar.a(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (t.a e10) {
            throw new Exception(new Exception(e10));
        }
    }

    public static boolean D(byte[] bArr, int i10, int i11, int i12) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, i10, i11);
        long value = crc32.getValue();
        for (int i13 = 0; i13 < 4; i13++) {
            if (((byte) (value >>> (i13 * 8))) != bArr[i12 + i13]) {
                return false;
            }
        }
        return true;
    }

    public static boolean E() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public static float F(EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return q5.c.c(edgeEffect, f10, f11);
        }
        q5.b.a(edgeEffect, f10, f11);
        return f10;
    }

    public static final void G(j2 j2Var, k2.c cVar, int i10) {
        while (true) {
            int i11 = j2Var.f5588v;
            if (i10 <= i11 || i10 >= j2Var.f5587u) {
                if (i11 == 0 && i10 == 0) {
                    return;
                }
                j2Var.M();
                if (j2Var.y(j2Var.f5588v)) {
                    cVar.m();
                }
                j2Var.j();
            } else {
                return;
            }
        }
    }

    public static final k H(e3.c cVar) {
        return new k(Math.round(cVar.f3042a), Math.round(cVar.f3043b), Math.round(cVar.f3044c), Math.round(cVar.f3045d));
    }

    public static void I(Runnable runnable) {
        if (E()) {
            runnable.run();
        } else {
            c.m("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }

    public static float J(float f10, float f11) {
        double d10 = f11 - f10;
        if (d10 > 180.0d) {
            return f10 + 360.0f;
        }
        if (d10 < -180.0d) {
            return f10 - 360.0f;
        }
        return f10;
    }

    public static final ha.c K(Socket socket) {
        Logger logger = m.f4513a;
        t tVar = new t(socket);
        OutputStream outputStream = socket.getOutputStream();
        j.e("getOutputStream(...)", outputStream);
        return new ha.c(tVar, new ha.c(outputStream, tVar));
    }

    public static final ha.d L(Socket socket) {
        Logger logger = m.f4513a;
        t tVar = new t(socket);
        InputStream inputStream = socket.getInputStream();
        j.e("getInputStream(...)", inputStream);
        return new ha.d(0, tVar, new ha.d(1, inputStream, tVar));
    }

    public static final Object M(q qVar, boolean z3, q qVar2, r8.e eVar) {
        Object rVar;
        Object X;
        try {
            if (!(eVar instanceof j8.a)) {
                rVar = f.K(eVar, qVar2, qVar);
            } else {
                w.b(2, eVar);
                rVar = eVar.e(qVar2, qVar);
            }
        } catch (g0 e10) {
            Throwable th = e10.P;
            qVar.W(new r(th, false));
            throw th;
        } catch (Throwable th2) {
            rVar = new r(th2, false);
        }
        i8.a aVar = i8.a.P;
        if (rVar == aVar || (X = qVar.X(rVar)) == z.e) {
            return aVar;
        }
        qVar.m0();
        if (X instanceof r) {
            if (!z3) {
                Throwable th3 = ((r) X).f2968a;
                if ((th3 instanceof u1) && ((u1) th3).P == qVar) {
                    if (rVar instanceof r) {
                        throw ((r) rVar).f2968a;
                    }
                    return rVar;
                }
            }
            throw ((r) X).f2968a;
        }
        return z.x(X);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object N(int r4, java.lang.Object r5, m4.n r6, m4.z r7, int r8) {
        /*
            boolean r0 = r5 instanceof android.graphics.Typeface
            if (r0 != 0) goto L5
            return r5
        L5:
            r0 = r4 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2d
            m4.z r0 = r6.c()
            boolean r0 = s8.j.b(r0, r7)
            if (r0 != 0) goto L2d
            m4.z r0 = m4.z.S
            int r3 = r7.compareTo(r0)
            if (r3 < 0) goto L2d
            m4.z r3 = r6.c()
            int r3 = r3.P
            int r0 = r0.P
            int r0 = s8.j.g(r3, r0)
            if (r0 >= 0) goto L2d
            r0 = r2
            goto L2e
        L2d:
            r0 = r1
        L2e:
            r4 = r4 & 2
            if (r4 == 0) goto L3b
            int r4 = r6.a()
            if (r8 != r4) goto L39
            goto L3b
        L39:
            r4 = r2
            goto L3c
        L3b:
            r4 = r1
        L3c:
            if (r4 != 0) goto L41
            if (r0 != 0) goto L41
            return r5
        L41:
            if (r0 == 0) goto L46
            int r7 = r7.P
            goto L4c
        L46:
            m4.z r7 = r6.c()
            int r7 = r7.P
        L4c:
            if (r4 == 0) goto L52
            if (r8 != r2) goto L59
        L50:
            r1 = r2
            goto L59
        L52:
            int r4 = r6.a()
            if (r4 != r2) goto L59
            goto L50
        L59:
            android.graphics.Typeface r5 = (android.graphics.Typeface) r5
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r5, r7, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.a.N(int, java.lang.Object, m4.n, m4.z, int):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [x2.j, n1.h0] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList O(f2 f2Var, int i10, Integer num) {
        Object obj;
        ?? jVar = new x2.j(f2Var);
        int q8 = f2Var.q(i10);
        k2.a a10 = f2Var.a(i10);
        while (i10 >= 0) {
            if (f2Var.k(i10)) {
                obj = f2Var.p(i10, f2Var.f5555b);
            } else {
                obj = k2.m.f5607a;
            }
            jVar.d(f2Var.i(i10), obj, f2Var.f5554a.f(i10), num);
            if (q8 >= 0) {
                k2.a aVar = a10;
                a10 = f2Var.a(q8);
                i10 = q8;
                q8 = f2Var.q(q8);
                num = aVar;
            } else {
                i10 = q8;
                num = a10;
            }
        }
        return (ArrayList) jVar.f6743a;
    }

    public static final k a(long j7, long j9) {
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        return new k(i10, i11, ((int) (j9 >> 32)) + i10, ((int) (j9 & 4294967295L)) + i11);
    }

    public static double[] b(Geometry geometry) {
        if (geometry instanceof Point) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Point) geometry);
            return c(arrayList);
        }
        if (geometry instanceof MultiPoint) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(((MultiPoint) geometry).coordinates());
            return c(arrayList2);
        }
        if (geometry instanceof LineString) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(((LineString) geometry).coordinates());
            return c(arrayList3);
        }
        if (geometry instanceof MultiLineString) {
            MultiLineString multiLineString = (MultiLineString) geometry;
            ArrayList arrayList4 = new ArrayList();
            for (int i10 = 0; i10 < multiLineString.coordinates().size(); i10++) {
                arrayList4.addAll(multiLineString.coordinates().get(i10));
            }
            return c(arrayList4);
        }
        if (geometry instanceof Polygon) {
            Polygon polygon = (Polygon) geometry;
            ArrayList arrayList5 = new ArrayList();
            for (int i11 = 0; i11 < polygon.coordinates().size(); i11++) {
                for (int i12 = 0; i12 < polygon.coordinates().get(i11).size(); i12++) {
                    arrayList5.add(polygon.coordinates().get(i11).get(i12));
                }
            }
            return c(arrayList5);
        }
        if (geometry instanceof MultiPolygon) {
            MultiPolygon multiPolygon = (MultiPolygon) geometry;
            ArrayList arrayList6 = new ArrayList();
            for (int i13 = 0; i13 < multiPolygon.coordinates().size(); i13++) {
                for (int i14 = 0; i14 < multiPolygon.coordinates().get(i13).size(); i14++) {
                    for (int i15 = 0; i15 < multiPolygon.coordinates().get(i13).get(i14).size(); i15++) {
                        arrayList6.add(multiPolygon.coordinates().get(i13).get(i14).get(i15));
                    }
                }
            }
            return c(arrayList6);
        }
        if (geometry instanceof GeometryCollection) {
            ArrayList arrayList7 = new ArrayList();
            Iterator<Geometry> it = ((GeometryCollection) geometry).geometries().iterator();
            while (it.hasNext()) {
                double[] b10 = b(it.next());
                arrayList7.add(Point.fromLngLat(b10[0], b10[1]));
                arrayList7.add(Point.fromLngLat(b10[2], b10[1]));
                arrayList7.add(Point.fromLngLat(b10[2], b10[3]));
                arrayList7.add(Point.fromLngLat(b10[0], b10[3]));
            }
            MultiPoint fromLngLats = MultiPoint.fromLngLats(arrayList7);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.addAll(fromLngLats.coordinates());
            return c(arrayList8);
        }
        throw new RuntimeException("Unknown geometry class: " + geometry.getClass());
    }

    public static double[] c(ArrayList arrayList) {
        double[] dArr = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Point point = (Point) obj;
            if (dArr[0] > point.longitude()) {
                dArr[0] = point.longitude();
            }
            if (dArr[1] > point.latitude()) {
                dArr[1] = point.latitude();
            }
            if (dArr[2] < point.longitude()) {
                dArr[2] = point.longitude();
            }
            if (dArr[3] < point.latitude()) {
                dArr[3] = point.latitude();
            }
        }
        return dArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [x2.j, n1.h0] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [k2.a] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List d(j2 j2Var, Integer num, int i10, Integer num2) {
        int i11;
        int i12;
        int s10;
        Object obj;
        int i13;
        d0 d0Var;
        if (!j2Var.f5589w && j2Var.p() != 0) {
            ?? jVar = new x2.j(j2Var);
            if (num2 != null) {
                i11 = num2.intValue();
            } else {
                i11 = j2Var.f5588v;
                if (i11 < 0) {
                    i11 = j2Var.E(i10, j2Var.f5569b);
                }
            }
            if (num == 0) {
                int N = j2Var.f5575i - j2Var.N(j2Var.r(i10), j2Var.f5569b);
                y0.w wVar = j2Var.f5585s;
                if (wVar != null && (d0Var = (d0) wVar.b(i10)) != null) {
                    i13 = d0Var.f9560b;
                } else {
                    i13 = 0;
                }
                num = Integer.valueOf(N + i13);
            }
            int r4 = j2Var.r(i10) * 5;
            int[] iArr = j2Var.f5569b;
            if (r4 < iArr.length) {
                s10 = j2Var.s(i10);
            } else {
                if (i11 >= 0) {
                    i12 = j2Var.E(i11, iArr);
                } else {
                    i12 = i11;
                }
                s10 = j2Var.s(i11);
                int i14 = i11;
                i11 = i12;
                i10 = i14;
            }
            while (i10 >= 0) {
                if ((j2Var.f5569b[(j2Var.r(i10) * 5) + 1] & 536870912) != 0) {
                    obj = j2Var.t(i10);
                } else {
                    obj = k2.m.f5607a;
                }
                jVar.d(s10, obj, j2Var.O(i10), num);
                num = j2Var.b(i10);
                if (i11 >= 0) {
                    int E = j2Var.E(i11, j2Var.f5569b);
                    s10 = j2Var.s(i11);
                    int i15 = i11;
                    i11 = E;
                    i10 = i15;
                } else {
                    i10 = i11;
                }
            }
            return (ArrayList) jVar.f6743a;
        }
        return v.P;
    }

    public static void e() {
        c.m("Not in application's main thread", E());
    }

    public static final z0 f(h1.k kVar, k2.r rVar) {
        Object Q = rVar.Q();
        k2.f fVar = k2.m.f5607a;
        if (Q == fVar) {
            Q = s.x(Boolean.FALSE);
            rVar.m0(Q);
        }
        z0 z0Var = (z0) Q;
        Object Q2 = rVar.Q();
        if (Q2 == fVar) {
            Q2 = new h1.g(kVar, z0Var, null, 1);
            rVar.m0(Q2);
        }
        s.h(kVar, rVar, (r8.e) Q2);
        return z0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1, types: [byte[], java.lang.Object, java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d2.h g(java.lang.String r10, u9.o r11) {
        /*
            java.nio.charset.Charset r0 = a9.b.f263a
            java.util.regex.Pattern r0 = u9.o.f8905c
            java.lang.String[] r0 = r11.f8908b
            int r1 = r0.length
            int r1 = r1 + (-1)
            r2 = 2
            r3 = 0
            int r1 = f2.h.Q(r3, r1, r2)
            r2 = 0
            if (r1 < 0) goto L27
            r4 = r3
        L13:
            r5 = r0[r4]
            java.lang.String r6 = "charset"
            boolean r5 = a9.u.K(r5, r6)
            if (r5 == 0) goto L22
            int r4 = r4 + 1
            r0 = r0[r4]
            goto L28
        L22:
            if (r4 == r1) goto L27
            int r4 = r4 + 2
            goto L13
        L27:
            r0 = r2
        L28:
            if (r0 != 0) goto L2c
        L2a:
            r0 = r2
            goto L30
        L2c:
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)     // Catch: java.lang.IllegalArgumentException -> L2a
        L30:
            if (r0 != 0) goto L52
            java.nio.charset.Charset r0 = a9.b.f263a
            java.util.regex.Pattern r1 = u9.o.f8905c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r11)
            java.lang.String r11 = "; charset=utf-8"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r1 = "<this>"
            s8.j.f(r1, r11)
            u9.o r11 = f2.g.z(r11)     // Catch: java.lang.IllegalArgumentException -> L51
            goto L52
        L51:
            r11 = r2
        L52:
            byte[] r10 = r10.getBytes(r0)
            java.lang.String r0 = "this as java.lang.String).getBytes(charset)"
            s8.j.e(r0, r10)
            int r0 = r10.length
            int r1 = r10.length
            long r4 = (long) r1
            long r6 = (long) r3
            long r8 = (long) r0
            v9.b.c(r4, r6, r8)
            d2.h r1 = new d2.h
            r2 = 7
            r1.<init>(r11, r0, r10, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.a.g(java.lang.String, u9.o):d2.h");
    }

    public static final long h(a0 a0Var) {
        return u8.b.J(((f1) a0Var.f6947d.f7036d).h() * a0Var.o()) + (((g1) a0Var.f6947d.f7035c).h() * a0Var.o());
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, b9.h] */
    public static b9.h i(int i10, byte[] bArr) {
        if (bArr[i10] == 0) {
            byte b10 = bArr[i10 + 1];
            if ((b10 & 255) < 16) {
                ?? obj = new Object();
                obj.P = -1L;
                obj.Q = b10;
                return obj;
            }
        }
        throw new IOException();
    }

    public static long j(InputStream inputStream) {
        int read = inputStream.read();
        if (read != -1) {
            long j7 = read & 127;
            int i10 = 0;
            while ((read & 128) != 0) {
                i10++;
                if (i10 < 9) {
                    read = inputStream.read();
                    if (read != -1) {
                        if (read != 0) {
                            j7 |= (read & 127) << (i10 * 7);
                        } else {
                            throw new wb.f();
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    throw new wb.f();
                }
            }
            return j7;
        }
        throw new EOFException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:247:0x0611, code lost:
    
        if (r3 != false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x06d7, code lost:
    
        if (r7 == false) goto L342;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0543 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x075d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02cc A[LOOP:2: B:57:0x02ca->B:58:0x02cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e7.b k(java.lang.String r31, java.util.Map r32) {
        /*
            Method dump skipped, instructions count: 2209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.a.k(java.lang.String, java.util.Map):e7.b");
    }

    public static final Integer l(f2 f2Var, k2.w wVar, int i10, int i11) {
        Integer l10;
        b2 b2Var;
        Object obj;
        int[] iArr = f2Var.f5555b;
        while (true) {
            o oVar = null;
            if (i10 >= i11) {
                return null;
            }
            int i12 = iArr[(i10 * 5) + 3] + i10;
            if (f2Var.j(i10) && f2Var.i(i10) == 206 && j.b(f2Var.p(i10, iArr), u.e)) {
                Object h6 = f2Var.h(i10, 0);
                if (h6 instanceof b2) {
                    b2Var = (b2) h6;
                } else {
                    b2Var = null;
                }
                if (b2Var != null) {
                    obj = b2Var.f5540a;
                } else {
                    obj = null;
                }
                if (obj instanceof o) {
                    oVar = (o) obj;
                }
                if (oVar != null && oVar.P.equals(wVar)) {
                    return Integer.valueOf(i10);
                }
            }
            if (f2Var.d(i10) && (l10 = l(f2Var, wVar, i10 + 1, i12)) != null) {
                return Integer.valueOf(l10.intValue());
            }
            i10 = i12;
        }
    }

    public static e0.g m(ja.h hVar) {
        hVar.c();
        return new e0.g(hVar.b());
    }

    public static float n(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return q5.c.b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, z4.i] */
    /* JADX WARN: Type inference failed for: r1v0, types: [z4.m, java.lang.Object] */
    public static l o(z4.j jVar) {
        ?? obj = new Object();
        obj.f10612c = new Object();
        l lVar = new l(obj);
        obj.f10611b = lVar;
        obj.f10610a = jVar.getClass();
        try {
            Object b10 = jVar.b(obj);
            if (b10 != null) {
                obj.f10610a = b10;
                return lVar;
            }
            return lVar;
        } catch (Exception e10) {
            lVar.Q.i(e10);
            return lVar;
        }
    }

    public static final i4.g p(n4.v vVar) {
        i4.g gVar = vVar.f6871a;
        long j7 = vVar.f6872b;
        gVar.getClass();
        return gVar.subSequence(o0.f(j7), o0.e(j7));
    }

    public static final k3.e q() {
        k3.e eVar = f3472a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(18.0f, 16.08f);
        h6.i(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
        h6.o(8.91f, 12.7f);
        h6.i(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        h6.s(-0.04f, -0.47f, -0.09f, -0.7f);
        h6.p(7.05f, -4.11f);
        h6.i(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        h6.i(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        h6.s(-1.34f, -3.0f, -3.0f, -3.0f);
        h6.s(-3.0f, 1.34f, -3.0f, 3.0f);
        h6.i(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        h6.o(8.04f, 9.81f);
        h6.h(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        h6.i(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        h6.s(1.34f, 3.0f, 3.0f, 3.0f);
        h6.i(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
        h6.p(7.12f, 4.16f);
        h6.i(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        h6.i(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        h6.s(2.92f, -1.31f, 2.92f, -2.92f);
        h6.s(-1.31f, -2.92f, -2.92f, -2.92f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3472a = b10;
        return b10;
    }

    public static final k3.e r() {
        k3.e eVar = f3473b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Sos", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 d10 = e2.a.d(13.5f, 7.0f, -3.0f);
        d10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d10.w(6.0f);
        d10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        d10.m(3.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.v(9.0f);
        d10.h(15.5f, 7.9f, 14.6f, 7.0f, 13.5f, 7.0f);
        d10.e();
        d10.q(13.5f, 15.0f);
        d10.m(-3.0f);
        d10.v(9.0f);
        d10.m(3.0f);
        d10.v(15.0f);
        d10.e();
        d10.q(3.0f, 9.0f);
        d10.w(2.0f);
        d10.m(2.0f);
        d10.i(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        d10.w(2.0f);
        d10.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        d10.l(2.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.m(3.0f);
        d10.w(-2.0f);
        d10.l(3.0f);
        d10.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        d10.v(9.0f);
        d10.i(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        d10.m(3.0f);
        d10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        d10.r(6.55f, 9.0f, 6.0f, 9.0f);
        d10.l(3.0f);
        d10.e();
        d10.q(19.0f, 9.0f);
        d10.w(2.0f);
        d10.m(2.0f);
        d10.i(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        d10.w(2.0f);
        d10.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        d10.m(-3.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.m(3.0f);
        d10.w(-2.0f);
        d10.m(-2.0f);
        d10.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        d10.v(9.0f);
        d10.i(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        d10.m(3.0f);
        d10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        d10.s(-0.45f, 1.0f, -1.0f, 1.0f);
        d10.l(19.0f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f3473b = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f3474c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Storage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 d10 = e2.a.d(4.0f, 20.0f, 16.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.s(-0.9f, -2.0f, -2.0f, -2.0f);
        d10.o(4.0f, 16.0f);
        d10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d10.s(0.9f, 2.0f, 2.0f, 2.0f);
        a1.a.z(d10, 4.0f, 17.0f, 2.0f, 2.0f);
        d10.o(4.0f, 19.0f);
        d10.w(-2.0f);
        d10.e();
        d10.q(2.0f, 6.0f);
        d10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        d10.m(16.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.s(-0.9f, -2.0f, -2.0f, -2.0f);
        d10.o(4.0f, 4.0f);
        d10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        a1.a.u(d10, 6.0f, 7.0f, 4.0f, 7.0f);
        d10.o(4.0f, 5.0f);
        d10.m(2.0f);
        d10.w(2.0f);
        d10.e();
        d10.q(4.0f, 14.0f);
        d10.m(16.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.s(-0.9f, -2.0f, -2.0f, -2.0f);
        d10.o(4.0f, 10.0f);
        d10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d10.s(0.9f, 2.0f, 2.0f, 2.0f);
        a1.a.z(d10, 4.0f, 11.0f, 2.0f, 2.0f);
        d10.o(4.0f, 13.0f);
        d10.w(-2.0f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f3474c = b10;
        return b10;
    }

    public static final i4.g t(n4.v vVar, int i10) {
        i4.g gVar = vVar.f6871a;
        i4.g gVar2 = vVar.f6871a;
        long j7 = vVar.f6872b;
        int e10 = o0.e(j7);
        int e11 = o0.e(j7);
        int i11 = e11 + i10;
        if (((i10 ^ i11) & (e11 ^ i11)) < 0) {
            i11 = gVar2.Q.length();
        }
        return gVar.subSequence(e10, Math.min(i11, gVar2.Q.length()));
    }

    public static final i4.g u(n4.v vVar, int i10) {
        i4.g gVar = vVar.f6871a;
        long j7 = vVar.f6872b;
        int f10 = o0.f(j7);
        int i11 = f10 - i10;
        if (((f10 ^ i11) & (i10 ^ f10)) < 0) {
            i11 = 0;
        }
        return gVar.subSequence(Math.max(0, i11), o0.f(j7));
    }

    public static final k3.e v() {
        k3.e eVar = f3475d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TextDecrease", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(2.61f, 19.0f, 2.61f, 19.0f);
        i11.i(0.48f, 0.0f, 0.91f, -0.3f, 1.06f, -0.75f);
        i11.p(1.01f, -2.83f);
        i11.m(5.65f);
        i11.p(0.99f, 2.82f);
        i11.h(11.48f, 18.7f, 11.91f, 19.0f, 12.39f, 19.0f);
        i11.i(0.79f, 0.0f, 1.33f, -0.79f, 1.05f, -1.52f);
        i11.o(9.19f, 6.17f);
        i11.h(8.93f, 5.47f, 8.25f, 5.0f, 7.5f, 5.0f);
        i11.r(6.07f, 5.47f, 5.81f, 6.17f);
        i11.o(1.56f, 17.48f);
        i11.h(1.28f, 18.21f, 1.83f, 19.0f, 2.61f, 19.0f);
        a1.a.t(i11, 7.44f, 7.6f, 0.12f);
        i11.p(2.03f, 5.79f);
        i11.l(5.41f);
        i11.o(7.44f, 7.6f);
        i11.e();
        i11.q(15.0f, 12.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(6.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.s(-0.45f, 1.0f, -1.0f, 1.0f);
        i11.m(-6.0f);
        i11.h(15.45f, 13.0f, 15.0f, 12.55f, 15.0f, 12.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3475d = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TurnLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(7.71f, 13.29f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        h6.p(-2.59f, -2.59f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.p(2.59f, -2.59f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(6.83f, 9.0f);
        h6.o(15.0f, 9.0f);
        h6.i(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        h6.w(8.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.w(-8.0f);
        h6.p(-8.17f, 0.0f);
        h6.p(0.88f, 0.88f);
        h6.h(8.1f, 12.27f, 8.1f, 12.9f, 7.71f, 13.29f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static int x(long j7) {
        int i10 = 0;
        do {
            i10++;
            j7 >>= 7;
        } while (j7 != 0);
        return i10;
    }

    public static final k3.e y() {
        k3.e eVar = f3476f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Vaccines", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(7.0f, 22.5f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.v(17.0f);
        h6.m(1.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.v(7.5f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.l(8.0f);
        h6.v(4.0f);
        h6.m(0.5f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-3.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.l(6.0f);
        h6.w(1.5f);
        h6.l(3.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.v(15.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(1.0f);
        h6.w(4.5f);
        h6.h(6.0f, 22.05f, 6.45f, 22.5f, 7.0f, 22.5f);
        h6.e();
        h6.q(9.0f, 9.0f);
        h6.l(7.25f);
        h6.h(6.84f, 9.0f, 6.5f, 9.34f, 6.5f, 9.75f);
        h6.i(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        h6.l(9.0f);
        h6.v(12.0f);
        h6.l(7.25f);
        h6.i(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        h6.i(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        h6.l(9.0f);
        h6.o(9.0f, 15.0f);
        h6.l(5.0f);
        h6.v(7.5f);
        h6.m(4.0f);
        h6.v(9.0f);
        h6.e();
        h6.q(19.5f, 10.5f);
        h6.v(10.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-5.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.w(0.5f);
        h6.i(0.0f, 0.5f, -1.5f, 1.16f, -1.5f, 3.0f);
        h6.v(20.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(4.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.w(-6.5f);
        h6.h(21.0f, 11.66f, 19.5f, 11.0f, 19.5f, 10.5f);
        h6.e();
        h6.q(16.5f, 10.5f);
        h6.v(10.0f);
        h6.m(1.0f);
        h6.w(0.5f);
        h6.i(0.0f, 1.6f, 1.5f, 2.0f, 1.5f, 3.0f);
        h6.v(14.0f);
        h6.m(-4.0f);
        h6.i(0.0f, -0.21f, 0.0f, -0.39f, 0.0f, -0.5f);
        h6.h(15.0f, 12.5f, 16.5f, 12.1f, 16.5f, 10.5f);
        h6.e();
        h6.q(15.0f, 20.0f);
        h6.i(0.0f, 0.0f, 0.0f, -0.63f, 0.0f, -1.5f);
        h6.m(4.0f);
        h6.v(20.0f);
        h6.l(15.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3476f = b10;
        return b10;
    }

    public static final k3.e z() {
        k3.e eVar = f3477g;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Wifi", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(2.06f, 10.06f);
        h6.i(0.51f, 0.51f, 1.32f, 0.56f, 1.87f, 0.1f);
        h6.i(4.67f, -3.84f, 11.45f, -3.84f, 16.13f, -0.01f);
        h6.i(0.56f, 0.46f, 1.38f, 0.42f, 1.89f, -0.09f);
        h6.i(0.59f, -0.59f, 0.55f, -1.57f, -0.1f, -2.1f);
        h6.i(-5.71f, -4.67f, -13.97f, -4.67f, -19.69f, 0.0f);
        h6.i(-0.65f, 0.52f, -0.7f, 1.5f, -0.1f, 2.1f);
        a1.a.A(h6, 9.82f, 17.82f, 1.47f, 1.47f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.p(1.47f, -1.47f);
        h6.i(0.47f, -0.47f, 0.37f, -1.28f, -0.23f, -1.59f);
        h6.i(-1.22f, -0.63f, -2.68f, -0.63f, -3.91f, 0.0f);
        h6.i(-0.57f, 0.31f, -0.68f, 1.12f, -0.21f, 1.59f);
        h6.e();
        h6.q(6.09f, 14.09f);
        h6.i(0.49f, 0.49f, 1.26f, 0.54f, 1.83f, 0.13f);
        h6.i(2.44f, -1.73f, 5.72f, -1.73f, 8.16f, 0.0f);
        h6.i(0.57f, 0.4f, 1.34f, 0.36f, 1.83f, -0.13f);
        h6.p(0.01f, -0.01f);
        h6.i(0.6f, -0.6f, 0.56f, -1.62f, -0.13f, -2.11f);
        h6.i(-3.44f, -2.49f, -8.13f, -2.49f, -11.58f, 0.0f);
        h6.i(-0.69f, 0.5f, -0.73f, 1.51f, -0.12f, 2.12f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3477g = b10;
        return b10;
    }
}
