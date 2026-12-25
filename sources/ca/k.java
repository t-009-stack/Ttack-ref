package ca;

import a1.p1;
import a8.h1;
import a8.o;
import a8.t0;
import a9.n;
import a9.u;
import com.oxprobabillity.hardtack.i1;
import f3.q0;
import i4.f0;
import i4.p0;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.regex.Pattern;
import k3.g0;
import k3.r;
import k3.t;
import k3.w;
import org.maplibre.android.camera.CameraPosition;
import x3.s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f1364a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f1365b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f1366c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f1367d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f1368f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f1369g;

    /* renamed from: h, reason: collision with root package name */
    public static k3.e f1370h;

    /* renamed from: i, reason: collision with root package name */
    public static k3.e f1371i;

    /* renamed from: j, reason: collision with root package name */
    public static k3.e f1372j;

    /* renamed from: k, reason: collision with root package name */
    public static k3.e f1373k;

    /* renamed from: l, reason: collision with root package name */
    public static k3.e f1374l;

    /* renamed from: m, reason: collision with root package name */
    public static k3.e f1375m;

    /* renamed from: n, reason: collision with root package name */
    public static k3.e f1376n;

    /* renamed from: o, reason: collision with root package name */
    public static k3.e f1377o;

    /* renamed from: p, reason: collision with root package name */
    public static k3.e f1378p;

    /* renamed from: q, reason: collision with root package name */
    public static k3.e f1379q;

    /* renamed from: r, reason: collision with root package name */
    public static k3.e f1380r;

    /* renamed from: s, reason: collision with root package name */
    public static k3.e f1381s;

    /* renamed from: t, reason: collision with root package name */
    public static k3.e f1382t;

    /* renamed from: u, reason: collision with root package name */
    public static k3.e f1383u;

    /* renamed from: v, reason: collision with root package name */
    public static k3.e f1384v;

    public static final cb.d A(CameraPosition cameraPosition) {
        s8.j.f("cameraPosition", cameraPosition);
        return new cb.d(cameraPosition.target, cameraPosition.bearing, cameraPosition.centerAltitude, cameraPosition.tilt, cameraPosition.roll, cameraPosition.fov, cameraPosition.zoom, cameraPosition.padding);
    }

    public static a8.c B(o oVar, String str, long j7) {
        s8.j.f("me", oVar);
        s8.j.f("name", str);
        p1 p1Var = new p1(1);
        String c10 = a8.e.c(str);
        byte[] p5 = f2.g.p(((ra.h) ((a8.l) oVar.f238b.get(0)).f233c.getValue()).L().V);
        byte[] a10 = oVar.a();
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) p1Var.Q;
        byteArrayOutputStream.write(a10, 0, a10.length);
        s8.j.c(p5);
        byteArrayOutputStream.write(p5, 0, p5.length);
        p1Var.Q(u8.b.F(j7));
        byte[] bytes = c10.getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        p1Var.E(bytes);
        byteArrayOutputStream.write(oVar.e(d8.l.l0(a8.c.f159g, p1Var.I())), 0, 64);
        return new a8.c(oVar.a(), p5, u8.b.F(j7) * 1000, c10, p1Var.I());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e7.b C(e7.b r22, int r23, int r24, e7.g r25) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.k.C(e7.b, int, int, e7.g):e7.b");
    }

    public static final String D(float f10) {
        if (Float.isNaN(f10)) {
            return "NaN";
        }
        if (Float.isInfinite(f10)) {
            if (f10 < 0.0f) {
                return "-Infinity";
            }
            return "Infinity";
        }
        int max = Math.max(1, 0);
        float pow = (float) Math.pow(10.0f, max);
        float f11 = f10 * pow;
        int i10 = (int) f11;
        if (f11 - i10 >= 0.5f) {
            i10++;
        }
        float f12 = i10 / pow;
        if (max > 0) {
            return String.valueOf(f12);
        }
        return String.valueOf((int) f12);
    }

    public static final boolean a(b3.f fVar, long j7) {
        if (fVar.P.f9666c0) {
            s sVar = x3.l.v(fVar).v0.f9444c;
            if (sVar.G0.f9666c0) {
                long N = sVar.N(0L);
                float intBitsToFloat = Float.intBitsToFloat((int) (N >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (N & 4294967295L));
                long j9 = fVar.f796f0;
                float f10 = ((int) (j9 >> 32)) + intBitsToFloat;
                float f11 = ((int) (j9 & 4294967295L)) + intBitsToFloat2;
                float intBitsToFloat3 = Float.intBitsToFloat((int) (j7 >> 32));
                if (intBitsToFloat <= intBitsToFloat3 && intBitsToFloat3 <= f10) {
                    float intBitsToFloat4 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                    if (intBitsToFloat2 <= intBitsToFloat4 && intBitsToFloat4 <= f11) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final void b(int i10, int i11) {
        String h6;
        if (i10 > 0 && i11 > 0) {
            return;
        }
        if (i10 != i11) {
            h6 = "Both size " + i10 + " and step " + i11 + " must be greater than zero.";
        } else {
            h6 = e2.a.h(i10, "size ", " must be greater than zero.");
        }
        throw new IllegalArgumentException(h6.toString());
    }

    public static c2.b c(c2.b bVar, u4.m mVar, p0 p0Var, u4.c cVar, m4.o oVar) {
        if (bVar != null && mVar == bVar.f1190a && f0.h(p0Var, mVar).equals(bVar.f1191b) && cVar.b() == bVar.f1192c.P && oVar == bVar.f1193d) {
            return bVar;
        }
        c2.b bVar2 = c2.b.f1189h;
        if (bVar2 != null && mVar == bVar2.f1190a && f0.h(p0Var, mVar).equals(bVar2.f1191b) && cVar.b() == bVar2.f1192c.P && oVar == bVar2.f1193d) {
            return bVar2;
        }
        c2.b bVar3 = new c2.b(mVar, f0.h(p0Var, mVar), new u4.d(cVar.b(), cVar.j()), oVar);
        c2.b.f1189h = bVar3;
        return bVar3;
    }

    public static a8.c d(byte[] bArr) {
        if (bArr.length < 400) {
            try {
                t0 t0Var = new t0(0, false, bArr);
                byte[] d10 = t0Var.d(32);
                byte[] d11 = t0Var.d(32);
                long f10 = t0Var.f();
                byte[] a10 = t0Var.a();
                byte[] d12 = t0Var.d(64);
                if (t0Var.c() == 0) {
                    SecureRandom secureRandom = a8.f.f189a;
                    byte[] bArr2 = a8.c.f159g;
                    byte[] copyOf = Arrays.copyOf(bArr, bArr.length - 64);
                    s8.j.e("copyOf(...)", copyOf);
                    if (a8.f.d(d10, d12, d8.l.l0(bArr2, copyOf))) {
                        long j7 = f10 * 1000;
                        Pattern pattern = a8.e.f188a;
                        String c10 = a8.e.c(new String(a10, a9.b.f263a));
                        byte[] copyOf2 = Arrays.copyOf(bArr, bArr.length);
                        s8.j.e("copyOf(...)", copyOf2);
                        return new a8.c(d10, d11, j7, c10, copyOf2);
                    }
                    return null;
                }
            } catch (h1 unused) {
                return null;
            }
        }
        return null;
    }

    public static a8.c e(String str) {
        s8.j.f("link", str);
        if (u.R(str, "hardtack:", true)) {
            String substring = str.substring(9);
            s8.j.e("substring(...)", substring);
            if (u.R(substring, "//card/", false)) {
                String substring2 = str.substring(16);
                s8.j.e("substring(...)", substring2);
                String B0 = n.B0(n.v0(n.v0(substring2, '?'), '#'), '/');
                try {
                    byte[] decode = Base64.getUrlDecoder().decode(u.O(n.B0(n.u0(B0, '/', B0), '='), '+', '-'));
                    s8.j.e("decode(...)", decode);
                    return d(decode);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static final k3.e f() {
        k3.e eVar = f1365b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.AcUnit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(21.0f, 11.0f);
        i1Var.m(-3.17f);
        i1Var.p(2.54f, -2.54f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.i(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        i1Var.o(15.0f, 11.0f);
        i1Var.m(-2.0f);
        i1Var.v(9.0f);
        i1Var.p(3.95f, -3.95f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        i1Var.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i1Var.o(13.0f, 6.17f);
        i1Var.v(3.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.s(-1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(3.17f);
        i1Var.o(8.46f, 3.63f);
        i1Var.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        i1Var.o(11.0f, 9.0f);
        i1Var.w(2.0f);
        i1Var.l(9.0f);
        i1Var.o(5.05f, 7.05f);
        i1Var.i(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i1Var.o(6.17f, 11.0f);
        i1Var.l(3.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.s(0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(3.17f);
        i1Var.p(-2.54f, 2.54f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i1Var.i(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        i1Var.o(9.0f, 13.0f);
        i1Var.m(2.0f);
        i1Var.w(2.0f);
        i1Var.p(-3.95f, 3.95f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        i1Var.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i1Var.o(11.0f, 17.83f);
        i1Var.v(21.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.s(1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-3.17f);
        i1Var.p(2.54f, 2.54f);
        i1Var.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        i1Var.o(13.0f, 15.0f);
        i1Var.w(-2.0f);
        i1Var.m(2.0f);
        i1Var.p(3.95f, 3.95f);
        i1Var.i(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.o(17.83f, 13.0f);
        i1Var.l(21.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.s(-0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f1365b = b10;
        return b10;
    }

    public static final k3.e g() {
        k3.e eVar = f1366c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Apartment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(17.0f, 11.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.l(9.0f);
        i1Var.h(7.9f, 3.0f, 7.0f, 3.9f, 7.0f, 5.0f);
        i1Var.w(2.0f);
        i1Var.l(5.0f);
        i1Var.h(3.9f, 7.0f, 3.0f, 7.9f, 3.0f, 9.0f);
        i1Var.w(10.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(5.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-3.0f);
        i1Var.m(2.0f);
        i1Var.w(3.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(5.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.w(-6.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.l(17.0f);
        i1Var.e();
        i1Var.q(7.0f, 19.0f);
        i1Var.l(5.0f);
        i1Var.w(-2.0f);
        i1Var.m(2.0f);
        i1Var.v(19.0f);
        i1Var.e();
        i1Var.q(7.0f, 15.0f);
        i1Var.l(5.0f);
        i1Var.w(-2.0f);
        i1Var.m(2.0f);
        i1Var.v(15.0f);
        i1Var.e();
        i1Var.q(7.0f, 11.0f);
        i1Var.l(5.0f);
        i1Var.v(9.0f);
        i1Var.m(2.0f);
        i1Var.v(11.0f);
        i1Var.e();
        i1Var.q(11.0f, 15.0f);
        i1Var.l(9.0f);
        i1Var.w(-2.0f);
        i1Var.m(2.0f);
        i1Var.v(15.0f);
        i1Var.e();
        i1Var.q(11.0f, 11.0f);
        i1Var.l(9.0f);
        i1Var.v(9.0f);
        i1Var.m(2.0f);
        i1Var.v(11.0f);
        i1Var.e();
        i1Var.q(11.0f, 7.0f);
        i1Var.l(9.0f);
        i1Var.v(5.0f);
        i1Var.m(2.0f);
        i1Var.v(7.0f);
        i1Var.e();
        i1Var.q(15.0f, 15.0f);
        i1Var.m(-2.0f);
        i1Var.w(-2.0f);
        i1Var.m(2.0f);
        i1Var.v(15.0f);
        i1Var.e();
        i1Var.q(15.0f, 11.0f);
        i1Var.m(-2.0f);
        i1Var.v(9.0f);
        i1Var.m(2.0f);
        i1Var.v(11.0f);
        i1Var.e();
        i1Var.q(15.0f, 7.0f);
        i1Var.m(-2.0f);
        i1Var.v(5.0f);
        i1Var.m(2.0f);
        i1Var.v(7.0f);
        i1Var.e();
        i1Var.q(19.0f, 19.0f);
        i1Var.m(-2.0f);
        i1Var.w(-2.0f);
        i1Var.m(2.0f);
        i1Var.v(19.0f);
        i1Var.e();
        i1Var.q(19.0f, 15.0f);
        i1Var.m(-2.0f);
        i1Var.w(-2.0f);
        i1Var.m(2.0f);
        i1Var.v(15.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f1366c = b10;
        return b10;
    }

    public static final k3.e h() {
        k3.e eVar = f1367d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.BarChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 i11 = a1.a.i(6.0f, 20.0f, 6.0f, 20.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.w(-7.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i11.m(0.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i11.w(7.0f);
        i11.h(4.0f, 19.1f, 4.9f, 20.0f, 6.0f, 20.0f);
        i11.e();
        q0 f10 = e2.a.f(dVar, i11.P, q0Var, j7);
        i1 i1Var = new i1(3);
        i1Var.q(16.0f, 15.0f);
        i1Var.w(3.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(0.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.w(-3.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.m(0.0f);
        i1Var.h(16.9f, 13.0f, 16.0f, 13.9f, 16.0f, 15.0f);
        i1Var.e();
        q0 f11 = e2.a.f(dVar, i1Var.P, f10, j7);
        i1 i12 = a1.a.i(12.0f, 20.0f, 12.0f, 20.0f);
        i12.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i12.v(6.0f);
        i12.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i12.m(0.0f);
        i12.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i12.w(12.0f);
        i12.h(10.0f, 19.1f, 10.9f, 20.0f, 12.0f, 20.0f);
        i12.e();
        k3.d.a(dVar, i12.P, f11);
        k3.e b10 = dVar.b();
        f1367d = b10;
        return b10;
    }

    public static final k3.e i() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.BookmarkBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(17.0f, 3.0f, 7.0f, 3.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i11.w(16.0f);
        i11.p(7.0f, -3.0f);
        i11.p(7.0f, 3.0f);
        i11.o(19.0f, 5.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.A(i11, 17.0f, 18.0f, -5.0f, -2.18f);
        i11.o(7.0f, 18.0f);
        i11.o(7.0f, 6.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(8.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(12.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e j() {
        k3.e eVar = f1368f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.CellTower", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 e10 = e2.a.e(7.9f, 14.1f, 0.09f, -0.09f);
        e10.i(0.27f, -0.27f, 0.32f, -0.71f, 0.08f, -1.01f);
        e10.h(7.36f, 12.09f, 7.0f, 11.01f, 7.0f, 10.0f);
        e10.i(0.0f, -1.08f, 0.35f, -2.16f, 1.04f, -3.01f);
        e10.i(0.25f, -0.3f, 0.21f, -0.75f, -0.07f, -1.02f);
        e10.o(7.9f, 5.9f);
        e10.h(7.56f, 5.56f, 7.0f, 5.6f, 6.7f, 5.98f);
        e10.h(5.79f, 7.16f, 5.3f, 8.58f, 5.3f, 10.0f);
        e10.i(0.0f, 1.42f, 0.49f, 2.84f, 1.4f, 4.02f);
        e10.h(7.0f, 14.4f, 7.56f, 14.44f, 7.9f, 14.1f);
        e10.e();
        q0 f10 = e2.a.f(dVar, e10.P, q0Var, j7);
        i1 e11 = e2.a.e(18.51f, 3.49f, -0.08f, 0.08f);
        e11.i(-0.3f, 0.3f, -0.29f, 0.76f, -0.03f, 1.08f);
        e11.i(1.26f, 1.53f, 1.9f, 3.48f, 1.9f, 5.35f);
        e11.i(0.0f, 1.87f, -0.63f, 3.81f, -1.9f, 5.35f);
        e11.i(-0.28f, 0.33f, -0.23f, 0.83f, 0.08f, 1.14f);
        e11.w(0.0f);
        e11.i(0.35f, 0.35f, 0.93f, 0.31f, 1.24f, -0.07f);
        e11.h(21.29f, 14.54f, 22.0f, 12.31f, 22.0f, 10.0f);
        e11.i(0.0f, -2.32f, -0.79f, -4.55f, -2.31f, -6.43f);
        e11.h(19.39f, 3.2f, 18.84f, 3.16f, 18.51f, 3.49f);
        e11.e();
        q0 f11 = e2.a.f(dVar, e11.P, f10, j7);
        i1 i11 = a1.a.i(5.57f, 3.57f, 5.49f, 3.49f);
        i11.h(5.16f, 3.16f, 4.61f, 3.2f, 4.31f, 3.57f);
        i11.h(2.79f, 5.45f, 2.0f, 7.68f, 2.0f, 10.0f);
        i11.i(0.0f, 2.32f, 0.79f, 4.55f, 2.31f, 6.43f);
        i11.i(0.3f, 0.37f, 0.85f, 0.42f, 1.18f, 0.08f);
        i11.p(0.08f, -0.08f);
        i11.i(0.3f, -0.3f, 0.29f, -0.76f, 0.03f, -1.08f);
        i11.h(4.33f, 13.81f, 3.7f, 11.87f, 3.7f, 10.0f);
        i11.i(0.0f, -1.87f, 0.63f, -3.81f, 1.9f, -5.35f);
        i11.h(5.86f, 4.33f, 5.87f, 3.87f, 5.57f, 3.57f);
        i11.e();
        q0 f12 = e2.a.f(dVar, i11.P, f11, j7);
        i1 h6 = a1.a.h(16.07f, 14.07f);
        h6.i(0.36f, 0.36f, 0.95f, 0.32f, 1.26f, -0.09f);
        h6.i(0.9f, -1.18f, 1.37f, -2.58f, 1.37f, -3.98f);
        h6.i(-0.08f, -1.41f, -0.51f, -2.83f, -1.4f, -4.01f);
        h6.i(-0.29f, -0.39f, -0.86f, -0.43f, -1.2f, -0.09f);
        h6.p(-0.08f, 0.08f);
        h6.i(-0.27f, 0.27f, -0.32f, 0.71f, -0.08f, 1.01f);
        h6.h(16.64f, 7.91f, 17.0f, 8.99f, 17.0f, 10.0f);
        h6.i(0.0f, 1.07f, -0.34f, 2.13f, -1.01f, 2.98f);
        h6.h(15.73f, 13.3f, 15.77f, 13.77f, 16.07f, 14.07f);
        h6.o(16.07f, 14.07f);
        h6.e();
        q0 f13 = e2.a.f(dVar, h6.P, f12, j7);
        i1 h10 = a1.a.h(14.5f, 10.0f);
        h10.i(0.0f, -1.6f, -1.51f, -2.85f, -3.18f, -2.41f);
        h10.i(-0.8f, 0.21f, -1.46f, 0.85f, -1.7f, 1.65f);
        h10.i(-0.32f, 1.06f, 0.06f, 2.04f, 0.76f, 2.64f);
        h10.p(-2.96f, 8.87f);
        h10.h(7.21f, 21.37f, 7.67f, 22.0f, 8.32f, 22.0f);
        h10.m(0.0f);
        h10.i(0.41f, 0.0f, 0.77f, -0.26f, 0.9f, -0.65f);
        h10.o(9.67f, 20.0f);
        h10.m(4.67f);
        h10.p(0.45f, 1.35f);
        h10.i(0.13f, 0.39f, 0.49f, 0.65f, 0.9f, 0.65f);
        h10.m(0.0f);
        h10.i(0.65f, 0.0f, 1.1f, -0.63f, 0.9f, -1.25f);
        h10.p(-2.96f, -8.87f);
        h10.h(14.16f, 11.42f, 14.5f, 10.76f, 14.5f, 10.0f);
        a1.a.u(h10, 10.33f, 18.0f, 12.0f, 13.0f);
        h10.p(1.67f, 5.0f);
        h10.l(10.33f);
        h10.e();
        k3.d.a(dVar, h10.P, f13);
        k3.e b10 = dVar.b();
        f1368f = b10;
        return b10;
    }

    public static final k3.e k() {
        k3.e eVar = f1369g;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Co2", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 d10 = e2.a.d(14.0f, 9.0f, -3.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.w(4.0f);
        d10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        d10.m(3.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        d10.w(-4.0f);
        d10.h(15.0f, 9.45f, 14.55f, 9.0f, 14.0f, 9.0f);
        a1.a.z(d10, 13.5f, 13.5f, -2.0f, -3.0f);
        d10.m(2.0f);
        d10.v(13.5f);
        d10.e();
        d10.q(20.5f, 15.5f);
        d10.m(-2.0f);
        d10.w(1.0f);
        d10.m(2.25f);
        d10.i(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        d10.p(0.0f, 0.0f);
        d10.i(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        d10.l(18.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.w(-1.5f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.m(2.0f);
        d10.w(-1.0f);
        d10.m(-2.25f);
        d10.i(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        d10.w(0.0f);
        d10.i(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        d10.m(2.75f);
        d10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(1.5f);
        d10.h(21.5f, 15.05f, 21.05f, 15.5f, 20.5f, 15.5f);
        d10.e();
        d10.q(8.0f, 14.0f);
        d10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        d10.l(4.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.w(-4.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.m(3.0f);
        d10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(0.25f);
        d10.h(8.0f, 10.66f, 7.66f, 11.0f, 7.25f, 11.0f);
        d10.i(-0.33f, 0.0f, -0.6f, -0.21f, -0.71f, -0.5f);
        d10.i(0.0f, 0.0f, -2.04f, 0.0f, -2.04f, 0.0f);
        d10.w(3.0f);
        d10.p(2.04f, 0.0f);
        d10.i(0.1f, -0.29f, 0.38f, -0.5f, 0.71f, -0.5f);
        d10.h(7.66f, 13.0f, 8.0f, 13.34f, 8.0f, 13.75f);
        d10.v(14.0f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f1369g = b10;
        return b10;
    }

    public static final k3.e l() {
        k3.e eVar = f1370h;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.DarkMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(11.01f, 3.05f);
        h6.h(6.51f, 3.54f, 3.0f, 7.36f, 3.0f, 12.0f);
        h6.i(0.0f, 4.97f, 4.03f, 9.0f, 9.0f, 9.0f);
        h6.i(4.63f, 0.0f, 8.45f, -3.5f, 8.95f, -8.0f);
        h6.i(0.09f, -0.79f, -0.78f, -1.42f, -1.54f, -0.95f);
        h6.i(-0.84f, 0.54f, -1.84f, 0.85f, -2.91f, 0.85f);
        h6.i(-2.98f, 0.0f, -5.4f, -2.42f, -5.4f, -5.4f);
        h6.i(0.0f, -1.06f, 0.31f, -2.06f, 0.84f, -2.89f);
        h6.h(12.39f, 3.94f, 11.9f, 2.98f, 11.01f, 3.05f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f1370h = b10;
        return b10;
    }

    public static final k3.e m() {
        k3.e eVar = f1371i;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Directions", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 e10 = e2.a.e(21.71f, 11.29f, -9.0f, -9.0f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.p(-9.0f, 9.0f);
        e10.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e10.p(9.0f, 9.0f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.p(9.0f, -9.0f);
        e10.i(0.39f, -0.38f, 0.39f, -1.01f, 0.0f, -1.41f);
        e10.e();
        e10.q(14.0f, 14.5f);
        e10.v(12.0f);
        e10.m(-4.0f);
        e10.w(2.0f);
        e10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        e10.s(-1.0f, -0.45f, -1.0f, -1.0f);
        e10.w(-3.0f);
        e10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        e10.m(5.0f);
        e10.v(7.5f);
        e10.p(3.15f, 3.15f);
        e10.i(0.2f, 0.2f, 0.2f, 0.51f, 0.0f, 0.71f);
        e10.o(14.0f, 14.5f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f1371i = b10;
        return b10;
    }

    public static final k3.e n() {
        k3.e eVar = f1372j;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.EmergencyShare", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(12.0f, 9.0f);
        h6.i(-3.15f, 0.0f, -6.0f, 2.41f, -6.0f, 6.15f);
        h6.i(0.0f, 2.35f, 1.78f, 5.11f, 5.34f, 8.27f);
        h6.i(0.37f, 0.33f, 0.95f, 0.33f, 1.33f, 0.0f);
        h6.h(16.22f, 20.25f, 18.0f, 17.5f, 18.0f, 15.15f);
        h6.h(18.0f, 11.41f, 15.15f, 9.0f, 12.0f, 9.0f);
        h6.e();
        h6.q(12.0f, 16.5f);
        h6.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        h6.s(0.67f, -1.5f, 1.5f, -1.5f);
        h6.s(1.5f, 0.67f, 1.5f, 1.5f);
        h6.r(12.83f, 16.5f, 12.0f, 16.5f);
        h6.e();
        h6.q(16.18f, 6.82f);
        h6.i(-0.35f, 0.35f, -0.89f, 0.38f, -1.3f, 0.09f);
        h6.h(14.07f, 6.34f, 13.07f, 6.0f, 12.0f, 6.0f);
        h6.r(9.93f, 6.34f, 9.12f, 6.91f);
        h6.i(-0.41f, 0.28f, -0.95f, 0.26f, -1.3f, -0.09f);
        h6.i(-0.43f, -0.43f, -0.39f, -1.15f, 0.09f, -1.5f);
        h6.h(9.06f, 4.49f, 10.48f, 4.0f, 12.0f, 4.0f);
        h6.s(2.94f, 0.49f, 4.09f, 1.32f);
        h6.h(16.58f, 5.67f, 16.61f, 6.39f, 16.18f, 6.82f);
        h6.e();
        h6.q(4.97f, 3.97f);
        h6.h(4.55f, 3.54f, 4.59f, 2.85f, 5.05f, 2.47f);
        h6.h(6.95f, 0.93f, 9.37f, 0.0f, 12.01f, 0.0f);
        h6.i(2.64f, 0.0f, 5.06f, 0.93f, 6.95f, 2.48f);
        h6.i(0.46f, 0.38f, 0.5f, 1.07f, 0.08f, 1.49f);
        h6.i(-0.36f, 0.36f, -0.93f, 0.39f, -1.32f, 0.07f);
        h6.h(16.16f, 2.77f, 14.17f, 2.0f, 12.01f, 2.0f);
        h6.h(9.83f, 2.0f, 7.84f, 2.77f, 6.29f, 4.04f);
        h6.h(5.9f, 4.36f, 5.33f, 4.32f, 4.97f, 3.97f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f1372j = b10;
        return b10;
    }

    public static final k3.e o() {
        k3.e eVar = f1373k;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.FindInPage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 19.59f);
        i1Var.v(8.83f);
        i1Var.i(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        i1Var.p(-4.83f, -4.83f);
        i1Var.i(-0.37f, -0.38f, -0.88f, -0.59f, -1.41f, -0.59f);
        i1Var.l(6.0f);
        i1Var.i(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        i1Var.o(4.0f, 20.0f);
        i1Var.i(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        i1Var.l(18.0f);
        i1Var.i(0.45f, 0.0f, 0.85f, -0.15f, 1.19f, -0.4f);
        i1Var.p(-4.43f, -4.43f);
        i1Var.i(-0.86f, 0.56f, -1.89f, 0.88f, -3.0f, 0.82f);
        i1Var.i(-2.37f, -0.11f, -4.4f, -1.96f, -4.72f, -4.31f);
        i1Var.i(-0.44f, -3.35f, 2.45f, -6.18f, 5.83f, -5.61f);
        i1Var.i(1.95f, 0.33f, 3.57f, 1.85f, 4.0f, 3.78f);
        i1Var.i(0.33f, 1.46f, 0.01f, 2.82f, -0.7f, 3.9f);
        a1.a.B(i1Var, 20.0f, 19.59f, 9.0f, 13.0f);
        i1Var.i(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        i1Var.s(3.0f, -1.34f, 3.0f, -3.0f);
        i1Var.s(-1.34f, -3.0f, -3.0f, -3.0f);
        i1Var.s(-3.0f, 1.34f, -3.0f, 3.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f1373k = b10;
        return b10;
    }

    public static final k3.e p() {
        k3.e eVar = f1374l;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Forum", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 6.0f);
        i1Var.m(-1.0f);
        i1Var.w(8.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.o(6.0f, 15.0f);
        i1Var.w(1.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(10.0f);
        i1Var.p(4.0f, 4.0f);
        i1Var.o(22.0f, 8.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.u(i1Var, 17.0f, 11.0f, 17.0f, 4.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.o(4.0f, 2.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(13.0f);
        i1Var.p(4.0f, -4.0f);
        i1Var.m(9.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f1374l = b10;
        return b10;
    }

    public static final k3.e q() {
        k3.e eVar = f1375m;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Healing", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 e10 = e2.a.e(17.73f, 12.02f, 3.98f, -3.98f);
        e10.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e10.p(-4.34f, -4.34f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.p(-3.98f, 3.98f);
        e10.o(8.0f, 2.29f);
        e10.h(7.8f, 2.1f, 7.55f, 2.0f, 7.29f, 2.0f);
        e10.i(-0.25f, 0.0f, -0.51f, 0.1f, -0.7f, 0.29f);
        e10.o(2.25f, 6.63f);
        e10.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e10.p(3.98f, 3.98f);
        e10.o(2.25f, 16.0f);
        e10.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e10.p(4.34f, 4.34f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.p(3.98f, -3.98f);
        e10.p(3.98f, 3.98f);
        e10.i(0.2f, 0.2f, 0.45f, 0.29f, 0.71f, 0.29f);
        e10.i(0.26f, 0.0f, 0.51f, -0.1f, 0.71f, -0.29f);
        e10.p(4.34f, -4.34f);
        e10.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e10.p(-3.99f, -3.98f);
        e10.e();
        e10.q(12.0f, 9.0f);
        e10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        e10.s(-0.45f, 1.0f, -1.0f, 1.0f);
        e10.s(-1.0f, -0.45f, -1.0f, -1.0f);
        e10.s(0.45f, -1.0f, 1.0f, -1.0f);
        a1.a.u(e10, 7.29f, 10.96f, 3.66f, 7.34f);
        e10.p(3.63f, -3.63f);
        e10.p(3.62f, 3.62f);
        e10.p(-3.62f, 3.63f);
        e10.e();
        e10.q(10.0f, 13.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.s(0.45f, -1.0f, 1.0f, -1.0f);
        e10.s(1.0f, 0.45f, 1.0f, 1.0f);
        e10.s(-0.45f, 1.0f, -1.0f, 1.0f);
        e10.e();
        e10.q(12.0f, 15.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.s(0.45f, -1.0f, 1.0f, -1.0f);
        e10.s(1.0f, 0.45f, 1.0f, 1.0f);
        e10.s(-0.45f, 1.0f, -1.0f, 1.0f);
        e10.e();
        e10.q(14.0f, 11.0f);
        e10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        e10.s(-0.45f, 1.0f, -1.0f, 1.0f);
        e10.s(-1.0f, -0.45f, -1.0f, -1.0f);
        e10.s(0.45f, -1.0f, 1.0f, -1.0f);
        a1.a.A(e10, 16.66f, 20.34f, -3.63f, -3.62f);
        e10.p(3.63f, -3.63f);
        e10.p(3.62f, 3.62f);
        e10.p(-3.62f, 3.63f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f1375m = b10;
        return b10;
    }

    public static final k3.e r() {
        k3.e eVar = f1376n;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.KeyOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 e10 = e2.a.e(12.83f, 10.0f, 4.09f, 4.09f);
        e10.o(17.0f, 14.0f);
        e10.p(1.29f, 1.29f);
        e10.i(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        e10.p(2.59f, -2.61f);
        e10.i(0.39f, -0.39f, 0.39f, -1.03f, -0.01f, -1.42f);
        e10.p(-0.99f, -0.97f);
        e10.h(21.1f, 10.1f, 20.85f, 10.0f, 20.59f, 10.0f);
        e10.l(12.83f);
        e10.e();
        e10.q(19.07f, 21.9f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.s(0.39f, -1.02f, 0.0f, -1.41f);
        e10.o(3.51f, 3.51f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e10.p(1.88f, 1.88f);
        e10.h(2.2f, 7.85f, 1.0f, 9.79f, 1.0f, 12.0f);
        e10.i(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        e10.i(2.21f, 0.0f, 4.15f, -1.2f, 5.18f, -2.99f);
        a1.a.B(e10, 19.07f, 21.9f, 9.91f, 12.74f);
        e10.h(9.58f, 14.03f, 8.4f, 15.0f, 7.0f, 15.0f);
        e10.i(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        e10.i(0.0f, -1.4f, 0.97f, -2.58f, 2.26f, -2.91f);
        e10.o(9.91f, 12.74f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f1376n = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f1364a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(9.29f, 15.88f, 13.17f, 12.0f);
        i11.o(9.29f, 8.12f);
        i11.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        i11.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        i11.p(4.59f, 4.59f);
        i11.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        i11.o(10.7f, 17.3f);
        i11.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        i11.i(-0.38f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f1364a = b10;
        return b10;
    }

    public static final k3.e t() {
        k3.e eVar = f1377o;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.LocalFireDepartment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(12.0f, 12.9f));
        arrayList.add(new t(-2.03f, 2.0f));
        arrayList.add(new r(-0.46f, 0.46f, -0.82f, 1.03f, -0.93f, 1.67f));
        arrayList.add(new k3.j(8.74f, 18.41f, 10.18f, 20.0f, 12.0f, 20.0f));
        arrayList.add(new w(3.26f, -1.59f, 2.96f, -3.42f));
        arrayList.add(new r(-0.11f, -0.64f, -0.46f, -1.22f, -0.93f, -1.67f));
        arrayList.add(new k3.l(12.0f, 12.9f));
        arrayList.add(k3.i.f5820c);
        k3.d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        i1 i11 = a1.a.i(15.56f, 6.55f, 15.56f, 6.55f);
        i11.h(14.38f, 8.02f, 12.0f, 7.19f, 12.0f, 5.3f);
        i11.v(3.77f);
        i11.i(0.0f, -0.8f, -0.89f, -1.28f, -1.55f, -0.84f);
        i11.h(8.12f, 4.49f, 4.0f, 7.97f, 4.0f, 13.0f);
        i11.i(0.0f, 2.92f, 1.56f, 5.47f, 3.89f, 6.86f);
        i11.i(-0.71f, -1.02f, -1.06f, -2.31f, -0.81f, -3.68f);
        i11.i(0.19f, -1.04f, 0.75f, -1.98f, 1.51f, -2.72f);
        i11.p(2.71f, -2.67f);
        i11.i(0.39f, -0.38f, 1.01f, -0.38f, 1.4f, 0.0f);
        i11.p(2.73f, 2.69f);
        i11.i(0.74f, 0.73f, 1.3f, 1.65f, 1.48f, 2.68f);
        i11.i(0.25f, 1.36f, -0.07f, 2.64f, -0.77f, 3.66f);
        i11.i(1.89f, -1.15f, 3.29f, -3.06f, 3.71f, -5.3f);
        i11.i(0.61f, -3.27f, -0.81f, -6.37f, -3.22f, -8.1f);
        i11.h(16.3f, 6.17f, 15.83f, 6.22f, 15.56f, 6.55f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var2);
        k3.e b10 = dVar.b();
        f1377o = b10;
        return b10;
    }

    public static final k3.e u() {
        k3.e eVar = f1378p;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Mail", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(20.0f, 4.0f, 4.0f, 4.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i11.w(12.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(16.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.o(22.0f, 6.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.A(i11, 19.6f, 8.25f, -6.54f, 4.09f);
        i11.i(-0.65f, 0.41f, -1.47f, 0.41f, -2.12f, 0.0f);
        i11.o(4.4f, 8.25f);
        i11.i(-0.25f, -0.16f, -0.4f, -0.43f, -0.4f, -0.72f);
        i11.i(0.0f, -0.67f, 0.73f, -1.07f, 1.3f, -0.72f);
        i11.o(12.0f, 11.0f);
        i11.p(6.7f, -4.19f);
        i11.i(0.57f, -0.35f, 1.3f, 0.05f, 1.3f, 0.72f);
        i11.i(0.0f, 0.29f, -0.15f, 0.56f, -0.4f, 0.72f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f1378p = b10;
        return b10;
    }

    public static final k3.e v() {
        k3.e eVar = f1380r;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.OpenInFull", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(21.0f, 8.59f);
        i1Var.v(4.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(-4.59f);
        i1Var.i(-0.89f, 0.0f, -1.34f, 1.08f, -0.71f, 1.71f);
        i1Var.p(1.59f, 1.59f);
        i1Var.p(-10.0f, 10.0f);
        i1Var.p(-1.59f, -1.59f);
        i1Var.h(4.08f, 14.08f, 3.0f, 14.52f, 3.0f, 15.41f);
        i1Var.v(20.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(4.59f);
        i1Var.i(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
        i1Var.p(-1.59f, -1.59f);
        i1Var.p(10.0f, -10.0f);
        i1Var.p(1.59f, 1.59f);
        i1Var.h(19.92f, 9.92f, 21.0f, 9.48f, 21.0f, 8.59f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f1380r = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = f1381s;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.PhonelinkRing", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(14.0f, 1.0f, 4.0f, 1.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i11.w(18.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(10.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.o(16.0f, 3.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.u(i11, 14.0f, 20.0f, 4.0f, 20.0f);
        i11.o(4.0f, 4.0f);
        i11.m(10.0f);
        i11.w(16.0f);
        i11.e();
        i11.q(20.63f, 8.26f);
        i11.i(-0.26f, -0.32f, -0.74f, -0.36f, -1.04f, -0.06f);
        i11.p(-0.03f, 0.03f);
        i11.i(-0.25f, 0.25f, -0.26f, 0.65f, -0.05f, 0.93f);
        i11.i(1.26f, 1.64f, 1.25f, 3.87f, -0.02f, 5.57f);
        i11.i(-0.21f, 0.28f, -0.19f, 0.67f, 0.05f, 0.92f);
        i11.p(0.05f, 0.05f);
        i11.i(0.29f, 0.29f, 0.76f, 0.26f, 1.03f, -0.05f);
        i11.i(1.8f, -2.13f, 1.8f, -5.19f, 0.01f, -7.39f);
        a1.a.A(i11, 17.42f, 10.37f, -0.06f, 0.06f);
        i11.i(-0.2f, 0.2f, -0.26f, 0.5f, -0.15f, 0.76f);
        i11.i(0.21f, 0.49f, 0.21f, 1.03f, 0.0f, 1.52f);
        i11.i(-0.11f, 0.26f, -0.05f, 0.56f, 0.15f, 0.76f);
        i11.p(0.08f, 0.08f);
        i11.i(0.32f, 0.32f, 0.87f, 0.25f, 1.09f, -0.15f);
        i11.i(0.49f, -0.89f, 0.49f, -1.94f, -0.01f, -2.86f);
        i11.i(-0.22f, -0.42f, -0.77f, -0.5f, -1.1f, -0.17f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f1381s = b10;
        return b10;
    }

    public static final k3.e x() {
        k3.e eVar = f1382t;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.QrCode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 d10 = e2.a.d(5.0f, 11.0f, 4.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.v(5.0f);
        d10.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        d10.l(5.0f);
        d10.h(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        d10.w(4.0f);
        d10.h(3.0f, 10.1f, 3.9f, 11.0f, 5.0f, 11.0f);
        a1.a.z(d10, 5.0f, 5.0f, 4.0f, 4.0f);
        d10.l(5.0f);
        d10.v(5.0f);
        d10.e();
        q0 f10 = e2.a.f(dVar, d10.P, q0Var, j7);
        i1 d11 = e2.a.d(5.0f, 21.0f, 4.0f);
        d11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d11.w(-4.0f);
        d11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        d11.l(5.0f);
        d11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d11.w(4.0f);
        d11.h(3.0f, 20.1f, 3.9f, 21.0f, 5.0f, 21.0f);
        a1.a.z(d11, 5.0f, 15.0f, 4.0f, 4.0f);
        d11.l(5.0f);
        d11.v(15.0f);
        d11.e();
        q0 f11 = e2.a.f(dVar, d11.P, f10, j7);
        i1 i1Var = new i1(3);
        i1Var.q(13.0f, 5.0f);
        i1Var.w(4.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(4.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.m(-4.0f);
        i1Var.h(13.9f, 3.0f, 13.0f, 3.9f, 13.0f, 5.0f);
        i1Var.e();
        i1Var.q(19.0f, 9.0f);
        i1Var.m(-4.0f);
        i1Var.v(5.0f);
        i1Var.m(4.0f);
        i1Var.v(9.0f);
        i1Var.e();
        q0 f12 = e2.a.f(dVar, i1Var.P, f11, j7);
        i1 i1Var2 = new i1(3);
        i1Var2.q(21.0f, 20.5f);
        i1Var2.w(-1.0f);
        i1Var2.i(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        i1Var2.m(-1.0f);
        i1Var2.i(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        i1Var2.w(1.0f);
        i1Var2.i(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        i1Var2.m(1.0f);
        i1Var2.h(20.78f, 21.0f, 21.0f, 20.78f, 21.0f, 20.5f);
        i1Var2.e();
        q0 f13 = e2.a.f(dVar, i1Var2.P, f12, j7);
        i1 i1Var3 = new i1(3);
        i1Var3.q(13.0f, 13.5f);
        i1Var3.w(1.0f);
        i1Var3.i(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        i1Var3.m(1.0f);
        i1Var3.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        i1Var3.w(-1.0f);
        i1Var3.i(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        i1Var3.m(-1.0f);
        i1Var3.h(13.22f, 13.0f, 13.0f, 13.22f, 13.0f, 13.5f);
        i1Var3.e();
        q0 f14 = e2.a.f(dVar, i1Var3.P, f13, j7);
        i1 d12 = e2.a.d(16.5f, 15.0f, -1.0f);
        d12.i(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        d12.w(1.0f);
        d12.i(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        d12.m(1.0f);
        d12.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        d12.w(-1.0f);
        d12.h(17.0f, 15.22f, 16.78f, 15.0f, 16.5f, 15.0f);
        d12.e();
        q0 f15 = e2.a.f(dVar, d12.P, f14, j7);
        i1 i1Var4 = new i1(3);
        i1Var4.q(13.0f, 17.5f);
        i1Var4.w(1.0f);
        i1Var4.i(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        i1Var4.m(1.0f);
        i1Var4.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        i1Var4.w(-1.0f);
        i1Var4.i(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        i1Var4.m(-1.0f);
        i1Var4.h(13.22f, 17.0f, 13.0f, 17.22f, 13.0f, 17.5f);
        i1Var4.e();
        q0 f16 = e2.a.f(dVar, i1Var4.P, f15, j7);
        i1 d13 = e2.a.d(15.5f, 21.0f, 1.0f);
        d13.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        d13.w(-1.0f);
        d13.i(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        d13.m(-1.0f);
        d13.i(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        d13.w(1.0f);
        d13.h(15.0f, 20.78f, 15.22f, 21.0f, 15.5f, 21.0f);
        d13.e();
        q0 f17 = e2.a.f(dVar, d13.P, f16, j7);
        i1 d14 = e2.a.d(17.5f, 19.0f, 1.0f);
        d14.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        d14.w(-1.0f);
        d14.i(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        d14.m(-1.0f);
        d14.i(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        d14.w(1.0f);
        d14.h(17.0f, 18.78f, 17.22f, 19.0f, 17.5f, 19.0f);
        d14.e();
        q0 f18 = e2.a.f(dVar, d14.P, f17, j7);
        i1 d15 = e2.a.d(18.5f, 13.0f, -1.0f);
        d15.i(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        d15.w(1.0f);
        d15.i(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        d15.m(1.0f);
        d15.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        d15.w(-1.0f);
        d15.h(19.0f, 13.22f, 18.78f, 13.0f, 18.5f, 13.0f);
        d15.e();
        q0 f19 = e2.a.f(dVar, d15.P, f18, j7);
        i1 d16 = e2.a.d(19.5f, 17.0f, 1.0f);
        d16.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        d16.w(-1.0f);
        d16.i(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        d16.m(-1.0f);
        d16.i(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        d16.w(1.0f);
        d16.h(19.0f, 16.78f, 19.22f, 17.0f, 19.5f, 17.0f);
        d16.e();
        k3.d.a(dVar, d16.P, f19);
        k3.e b10 = dVar.b();
        f1382t = b10;
        return b10;
    }

    public static final k3.e y() {
        k3.e eVar = f1383u;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Report", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(15.32f, 3.0f, 8.68f, 3.0f);
        i11.i(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
        i11.o(3.29f, 7.98f);
        i11.i(-0.18f, 0.18f, -0.29f, 0.44f, -0.29f, 0.7f);
        i11.w(6.63f);
        i11.i(0.0f, 0.27f, 0.11f, 0.52f, 0.29f, 0.71f);
        i11.p(4.68f, 4.68f);
        i11.i(0.19f, 0.19f, 0.45f, 0.3f, 0.71f, 0.3f);
        i11.m(6.63f);
        i11.i(0.27f, 0.0f, 0.52f, -0.11f, 0.71f, -0.29f);
        i11.p(4.68f, -4.68f);
        i11.i(0.19f, -0.19f, 0.29f, -0.44f, 0.29f, -0.71f);
        i11.o(20.99f, 8.68f);
        i11.i(0.0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f);
        i11.p(-4.68f, -4.68f);
        i11.i(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f);
        i11.e();
        i11.q(12.0f, 17.3f);
        i11.i(-0.72f, 0.0f, -1.3f, -0.58f, -1.3f, -1.3f);
        i11.s(0.58f, -1.3f, 1.3f, -1.3f);
        i11.s(1.3f, 0.58f, 1.3f, 1.3f);
        i11.s(-0.58f, 1.3f, -1.3f, 1.3f);
        i11.e();
        i11.q(12.0f, 13.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.o(11.0f, 8.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.s(1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(4.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f1383u = b10;
        return b10;
    }

    public static final k3.e z() {
        k3.e eVar = f1384v;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SdCard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 d10 = e2.a.d(18.0f, 2.0f, -7.17f);
        d10.i(-0.53f, 0.0f, -1.04f, 0.21f, -1.42f, 0.59f);
        d10.o(4.6f, 7.42f);
        d10.i(-0.37f, 0.37f, -0.6f, 0.88f, -0.6f, 1.4f);
        d10.o(4.0f, 20.0f);
        d10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        d10.m(12.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.o(20.0f, 4.0f);
        d10.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        d10.e();
        d10.q(11.0f, 8.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.o(10.0f, 5.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.s(1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(2.0f);
        d10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        d10.e();
        d10.q(14.0f, 8.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.o(13.0f, 5.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.s(1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(2.0f);
        d10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        d10.e();
        d10.q(17.0f, 8.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.o(16.0f, 5.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.s(1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(2.0f);
        d10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f1384v = b10;
        return b10;
    }
}
