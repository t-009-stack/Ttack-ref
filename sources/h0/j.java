package h0;

import a8.o0;
import a8.s0;
import a8.t0;
import android.app.Notification;
import android.app.Service;
import android.os.Build;
import c8.a0;
import com.oxprobabillity.hardtack.i1;
import f3.q0;
import f3.s;
import java.util.ArrayList;
import java.util.UUID;
import k3.g0;
import k3.m;
import k3.r;
import k3.t;
import k3.y;
import k3.z;
import x3.c1;
import x3.f0;
import x3.l;
import x3.z0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static volatile e f4013a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f4014b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f4015c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f4016d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f4017f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f4018g;

    /* renamed from: h, reason: collision with root package name */
    public static k3.e f4019h;

    /* renamed from: i, reason: collision with root package name */
    public static k3.e f4020i;

    /* renamed from: j, reason: collision with root package name */
    public static k3.e f4021j;

    /* renamed from: k, reason: collision with root package name */
    public static k3.e f4022k;

    /* renamed from: l, reason: collision with root package name */
    public static k3.e f4023l;

    /* renamed from: m, reason: collision with root package name */
    public static k3.e f4024m;

    /* renamed from: n, reason: collision with root package name */
    public static k3.e f4025n;

    /* renamed from: o, reason: collision with root package name */
    public static k3.e f4026o;

    /* renamed from: p, reason: collision with root package name */
    public static k3.e f4027p;

    /* renamed from: q, reason: collision with root package name */
    public static k3.e f4028q;

    /* renamed from: r, reason: collision with root package name */
    public static k3.e f4029r;

    /* renamed from: s, reason: collision with root package name */
    public static k3.e f4030s;

    /* renamed from: t, reason: collision with root package name */
    public static k3.e f4031t;

    /* renamed from: u, reason: collision with root package name */
    public static k3.e f4032u;

    /* renamed from: v, reason: collision with root package name */
    public static k3.e f4033v;

    /* renamed from: w, reason: collision with root package name */
    public static k3.e f4034w;

    /* renamed from: x, reason: collision with root package name */
    public static k3.e f4035x;

    public static final boolean A(e3.d dVar) {
        long j7 = dVar.e;
        if ((j7 >>> 32) == (4294967295L & j7) && j7 == dVar.f3050f && j7 == dVar.f3051g && j7 == dVar.f3052h) {
            return true;
        }
        return false;
    }

    public static o0 B(t0 t0Var) {
        s0 s0Var;
        UUID L = u8.b.L(t0Var.d(16));
        long f10 = t0Var.f();
        String str = new String(t0Var.a(), a9.b.f263a);
        if (t0Var.g() == 1) {
            double f11 = ((int) t0Var.f()) / 1000000.0d;
            double f12 = ((int) t0Var.f()) / 1000000.0d;
            s0Var = new s0(f11, f12);
            if (Math.abs(f11) > 90.0d || Math.abs(f12) > 180.0d) {
                throw new Exception("place");
            }
        } else {
            s0Var = null;
        }
        s0 s0Var2 = s0Var;
        o0 o0Var = new o0(L, f10 * 1000, str, s0Var2);
        if (((String) o0Var.f244d).length() == 0 && s0Var2 == null) {
            throw new Exception("empty");
        }
        return o0Var;
    }

    public static void C(Service service, int i10, Notification notification, int i11) {
        if (Build.VERSION.SDK_INT >= 34) {
            if (i11 != 0 && i11 != -1) {
                service.startForeground(i10, notification, i11 & 1073745919);
                return;
            } else {
                service.startForeground(i10, notification, i11);
                return;
            }
        }
        if (i11 != 0 && i11 != -1) {
            service.startForeground(i10, notification, i11 & 255);
        } else {
            service.startForeground(i10, notification, i11);
        }
    }

    public static final e3.d a(float f10, float f11, float f12, float f13, long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat2));
        return new e3.d(f10, f11, f12, f13, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits);
    }

    public static final Object b(x3.j jVar, r8.a aVar, j8.c cVar) {
        Object obj;
        c1 u10;
        Object q8;
        z0 z0Var;
        q qVar = (q) jVar;
        boolean z3 = qVar.P.f9666c0;
        if (z3) {
            if (!z3) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            q qVar2 = qVar.P.T;
            f0 v10 = l.v(jVar);
            loop0: while (true) {
                obj = null;
                if (v10 == null) {
                    break;
                }
                if ((v10.v0.f9446f.S & 524288) != 0) {
                    while (qVar2 != null) {
                        if ((qVar2.R & 524288) != 0) {
                            q qVar3 = qVar2;
                            m2.e eVar = null;
                            while (qVar3 != null) {
                                if (qVar3 instanceof c4.a) {
                                    obj = qVar3;
                                    break loop0;
                                }
                                if ((qVar3.R & 524288) != 0 && (qVar3 instanceof x3.k)) {
                                    int i10 = 0;
                                    for (q qVar4 = ((x3.k) qVar3).f9352e0; qVar4 != null; qVar4 = qVar4.U) {
                                        if ((qVar4.R & 524288) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                qVar3 = qVar4;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new m2.e(new q[16]);
                                                }
                                                if (qVar3 != null) {
                                                    eVar.b(qVar3);
                                                    qVar3 = null;
                                                }
                                                eVar.b(qVar4);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                qVar3 = l.e(eVar);
                            }
                        }
                        qVar2 = qVar2.T;
                    }
                }
                v10 = v10.u();
                if (v10 != null && (z0Var = v10.v0) != null) {
                    qVar2 = z0Var.e;
                } else {
                    qVar2 = null;
                }
            }
            c4.a aVar2 = (c4.a) obj;
            if (aVar2 != null && (q8 = aVar2.q((u10 = l.u(jVar)), new c3.b(1, aVar, u10), cVar)) == i8.a.P) {
                return q8;
            }
        }
        return a0.f1343a;
    }

    public static void c(int i10, int i11, int i12) {
        if (i10 >= 0 && i11 <= i12) {
            if (i10 <= i11) {
                return;
            } else {
                throw new IllegalArgumentException(e2.a.g(i10, i11, "fromIndex: ", " > toIndex: "));
            }
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i10 + ", toIndex: " + i11 + ", size: " + i12);
    }

    public static final k3.e d() {
        k3.e eVar = f4016d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.AccountBalance", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(4.0f, 11.5f);
        i1Var.w(4.0f);
        i1Var.i(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        i1Var.r(7.0f, 16.33f, 7.0f, 15.5f);
        i1Var.w(-4.0f);
        i1Var.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        i1Var.r(4.0f, 10.67f, 4.0f, 11.5f);
        i1Var.e();
        i1Var.q(10.0f, 11.5f);
        i1Var.w(4.0f);
        i1Var.i(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        i1Var.s(1.5f, -0.67f, 1.5f, -1.5f);
        i1Var.w(-4.0f);
        i1Var.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        i1Var.s(-1.5f, 0.67f, -1.5f, 1.5f);
        a1.a.t(i1Var, 3.5f, 22.0f, 16.0f);
        i1Var.i(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        i1Var.s(-0.67f, -1.5f, -1.5f, -1.5f);
        i1Var.m(-16.0f);
        i1Var.i(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        i1Var.r(2.67f, 22.0f, 3.5f, 22.0f);
        i1Var.e();
        i1Var.q(16.0f, 11.5f);
        i1Var.w(4.0f);
        i1Var.i(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        i1Var.s(1.5f, -0.67f, 1.5f, -1.5f);
        i1Var.w(-4.0f);
        i1Var.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        i1Var.s(-1.5f, 0.67f, -1.5f, 1.5f);
        a1.a.A(i1Var, 10.57f, 1.49f, -7.9f, 4.16f);
        i1Var.i(-0.41f, 0.21f, -0.67f, 0.64f, -0.67f, 1.1f);
        i1Var.h(2.0f, 7.44f, 2.56f, 8.0f, 3.25f, 8.0f);
        i1Var.m(16.51f);
        i1Var.h(20.44f, 8.0f, 21.0f, 7.44f, 21.0f, 6.75f);
        i1Var.i(0.0f, -0.46f, -0.26f, -0.89f, -0.67f, -1.1f);
        i1Var.p(-7.9f, -4.16f);
        i1Var.i(-0.58f, -0.31f, -1.28f, -0.31f, -1.86f, 0.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f4016d = b10;
        return b10;
    }

    public static final k3.e e() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(11.0f, 5.0f);
        i1Var.w(11.17f);
        i1Var.p(-4.88f, -4.88f);
        i1Var.i(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i1Var.p(6.59f, 6.59f);
        i1Var.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i1Var.p(6.59f, -6.59f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i1Var.o(13.0f, 16.17f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.s(-1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e f() {
        k3.e eVar = f4014b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(5.0f, 13.0f);
        i1Var.m(11.17f);
        i1Var.p(-4.88f, 4.88f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        i1Var.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i1Var.p(6.59f, -6.59f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.p(-6.58f, -6.6f);
        i1Var.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i1Var.o(16.17f, 11.0f);
        i1Var.l(5.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.s(0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f4014b = b10;
        return b10;
    }

    public static final k3.e g() {
        k3.e eVar = f4017f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.BatteryChargingFull", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(15.67f, 4.0f, 14.0f, 4.0f);
        i11.o(14.0f, 3.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.m(-2.0f);
        i11.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i11.w(1.0f);
        i11.o(8.33f, 4.0f);
        i11.h(7.6f, 4.0f, 7.0f, 4.6f, 7.0f, 5.33f);
        i11.w(15.33f);
        i11.h(7.0f, 21.4f, 7.6f, 22.0f, 8.34f, 22.0f);
        i11.m(7.32f);
        i11.i(0.74f, 0.0f, 1.34f, -0.6f, 1.34f, -1.33f);
        i11.o(17.0f, 5.33f);
        i11.h(17.0f, 4.6f, 16.4f, 4.0f, 15.67f, 4.0f);
        a1.a.A(i11, 14.61f, 13.24f, -2.67f, 5.0f);
        i11.i(-0.24f, 0.45f, -0.94f, 0.28f, -0.94f, -0.24f);
        i11.w(-3.5f);
        i11.o(9.83f, 14.5f);
        i11.i(-0.38f, 0.0f, -0.62f, -0.4f, -0.44f, -0.74f);
        i11.p(2.67f, -5.0f);
        i11.i(0.24f, -0.45f, 0.94f, -0.28f, 0.94f, 0.24f);
        i11.w(3.5f);
        i11.m(1.17f);
        i11.i(0.37f, 0.0f, 0.62f, 0.4f, 0.44f, 0.74f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f4017f = b10;
        return b10;
    }

    public static final k3.e h() {
        k3.e eVar = f4018g;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.BookmarkRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(21.0f, 6.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.m(-4.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(4.0f);
        h6.h(20.55f, 5.0f, 21.0f, 5.45f, 21.0f, 6.0f);
        h6.e();
        h6.q(19.0f, 10.9f);
        h6.i(-0.32f, 0.07f, -0.66f, 0.1f, -1.0f, 0.1f);
        h6.i(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        h6.i(0.0f, -1.13f, 0.37f, -2.16f, 1.0f, -3.0f);
        h6.o(7.0f, 3.0f);
        h6.h(5.9f, 3.0f, 5.0f, 3.9f, 5.0f, 5.0f);
        h6.w(14.48f);
        h6.i(0.0f, 0.72f, 0.73f, 1.2f, 1.39f, 0.92f);
        h6.o(12.0f, 18.0f);
        h6.p(5.61f, 2.4f);
        h6.i(0.66f, 0.28f, 1.39f, -0.2f, 1.39f, -0.92f);
        h6.v(10.9f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4018g = b10;
        return b10;
    }

    public static final k3.e i() {
        k3.e eVar = f4019h;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(9.0f, 16.17f, 5.53f, 12.7f);
        i11.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.p(4.18f, 4.18f);
        i11.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i11.o(20.29f, 7.71f);
        i11.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i11.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i11.o(9.0f, 16.17f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f4019h = b10;
        return b10;
    }

    public static final k3.e j() {
        k3.e eVar = f4020i;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(15.0f, 20.0f);
        i1Var.l(5.0f);
        i1Var.v(7.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(0.0f);
        i1Var.h(3.45f, 6.0f, 3.0f, 6.45f, 3.0f, 7.0f);
        i1Var.w(13.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(10.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.h(16.0f, 20.45f, 15.55f, 20.0f, 15.0f, 20.0f);
        i1Var.e();
        i1Var.q(20.0f, 16.0f);
        i1Var.v(4.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.l(9.0f);
        i1Var.h(7.9f, 2.0f, 7.0f, 2.9f, 7.0f, 4.0f);
        i1Var.w(12.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(9.0f);
        i1Var.h(19.1f, 18.0f, 20.0f, 17.1f, 20.0f, 16.0f);
        i1Var.e();
        i1Var.q(18.0f, 16.0f);
        i1Var.l(9.0f);
        i1Var.v(4.0f);
        i1Var.m(9.0f);
        i1Var.v(16.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f4020i = b10;
        return b10;
    }

    public static final k3.e k() {
        k3.e eVar = f4021j;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.DeleteForever", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(6.0f, 19.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(8.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.v(7.0f);
        h6.l(6.0f);
        h6.v(19.0f);
        h6.e();
        h6.q(9.17f, 12.59f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.o(12.0f, 12.59f);
        h6.p(1.41f, -1.41f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.s(0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(13.41f, 14.0f);
        h6.p(1.41f, 1.41f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.s(-1.02f, 0.39f, -1.41f, 0.0f);
        h6.o(12.0f, 15.41f);
        h6.p(-1.41f, 1.41f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.o(10.59f, 14.0f);
        h6.o(9.17f, 12.59f);
        h6.e();
        h6.q(18.0f, 4.0f);
        h6.m(-2.5f);
        h6.p(-0.71f, -0.71f);
        h6.h(14.61f, 3.11f, 14.35f, 3.0f, 14.09f, 3.0f);
        h6.l(9.91f);
        h6.i(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
        h6.o(8.5f, 4.0f);
        h6.l(6.0f);
        h6.h(5.45f, 4.0f, 5.0f, 4.45f, 5.0f, 5.0f);
        h6.s(0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(12.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.r(18.55f, 4.0f, 18.0f, 4.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4021j = b10;
        return b10;
    }

    public static final k3.e l() {
        k3.e eVar = f4022k;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.DoorFront", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 19.0f);
        i1Var.m(-1.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.l(7.0f);
        i1Var.h(5.9f, 3.0f, 5.0f, 3.9f, 5.0f, 5.0f);
        i1Var.w(14.0f);
        i1Var.l(4.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(16.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.h(21.0f, 19.45f, 20.55f, 19.0f, 20.0f, 19.0f);
        i1Var.e();
        i1Var.q(14.0f, 13.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.s(1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.h(15.0f, 12.55f, 14.55f, 13.0f, 14.0f, 13.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f4022k = b10;
        return b10;
    }

    public static final k3.e m() {
        k3.e eVar = f4023l;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Explore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 10.9f);
        h6.i(-0.61f, 0.0f, -1.1f, 0.49f, -1.1f, 1.1f);
        h6.s(0.49f, 1.1f, 1.1f, 1.1f);
        h6.i(0.61f, 0.0f, 1.1f, -0.49f, 1.1f, -1.1f);
        h6.s(-0.49f, -1.1f, -1.1f, -1.1f);
        h6.e();
        h6.q(12.0f, 2.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.48f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        a1.a.u(h6, 14.19f, 14.19f, 6.0f, 18.0f);
        h6.p(3.81f, -8.19f);
        h6.o(18.0f, 6.0f);
        h6.p(-3.81f, 8.19f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4023l = b10;
        return b10;
    }

    public static final k3.e n() {
        k3.e eVar = f4024m;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.FlashOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(16.12f, 11.5f);
        h6.i(0.39f, -0.67f, -0.09f, -1.5f, -0.86f, -1.5f);
        h6.m(-1.87f);
        h6.p(2.28f, 2.28f);
        h6.p(0.45f, -0.78f);
        h6.e();
        h6.q(16.28f, 3.45f);
        h6.i(0.33f, -0.67f, -0.15f, -1.45f, -0.9f, -1.45f);
        h6.o(8.0f, 2.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(0.61f);
        h6.p(6.13f, 6.13f);
        h6.p(3.15f, -6.29f);
        h6.e();
        h6.q(18.44f, 17.88f);
        h6.o(4.12f, 3.56f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(7.0f, 9.27f);
        h6.o(7.0f, 12.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(2.0f);
        h6.w(7.15f);
        h6.i(0.0f, 0.51f, 0.67f, 0.69f, 0.93f, 0.25f);
        h6.p(2.65f, -4.55f);
        h6.p(3.44f, 3.44f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.i(0.4f, -0.39f, 0.4f, -1.02f, 0.01f, -1.41f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4024m = b10;
        return b10;
    }

    public static final k3.e o() {
        k3.e eVar = f4025n;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.GppMaybe", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(11.3f, 2.26f, -6.0f, 2.25f);
        e10.h(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        e10.w(4.7f);
        e10.i(0.0f, 5.05f, 3.41f, 9.76f, 8.0f, 10.91f);
        e10.i(4.59f, -1.15f, 8.0f, -5.86f, 8.0f, -10.91f);
        e10.w(-4.7f);
        e10.i(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        e10.p(-6.0f, -2.25f);
        e10.h(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        a1.a.u(e10, 12.0f, 16.0f, 12.0f, 16.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.w(0.0f);
        e10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        e10.m(0.0f);
        e10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        e10.w(0.0f);
        e10.h(13.0f, 15.55f, 12.55f, 16.0f, 12.0f, 16.0f);
        a1.a.u(e10, 12.0f, 12.0f, 12.0f, 12.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.v(8.0f);
        e10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        e10.m(0.0f);
        e10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        e10.w(3.0f);
        e10.h(13.0f, 11.55f, 12.55f, 12.0f, 12.0f, 12.0f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f4025n = b10;
        return b10;
    }

    public static final k3.e p() {
        k3.e eVar = f4026o;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.HideImage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(19.0f, 3.0f));
        arrayList.add(new k3.k(5.83f));
        arrayList.add(new k3.l(21.0f, 18.17f));
        arrayList.add(new z(5.0f));
        arrayList.add(new k3.j(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f));
        arrayList.add(k3.i.f5820c);
        k3.d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        i1 h6 = a1.a.h(3.51f, 3.51f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(3.0f, 5.83f);
        h6.v(19.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(13.17f);
        h6.p(0.9f, 0.9f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        a1.a.B(h6, 3.51f, 3.51f, 7.0f, 17.0f);
        h6.i(-0.41f, 0.0f, -0.65f, -0.47f, -0.4f, -0.8f);
        h6.p(2.0f, -2.67f);
        h6.i(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0.0f);
        h6.o(11.25f, 16.0f);
        h6.p(0.82f, -1.1f);
        h6.p(2.1f, 2.1f);
        h6.l(7.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var2);
        k3.e b10 = dVar.b();
        f4026o = b10;
        return b10;
    }

    public static final k3.e q() {
        k3.e eVar = f4027p;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Kitchen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(18.0f, 2.01f, 6.0f, 2.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
        i11.w(16.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(12.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.o(20.0f, 4.0f);
        i11.i(0.0f, -1.11f, -0.9f, -1.99f, -2.0f, -1.99f);
        a1.a.u(i11, 17.0f, 20.0f, 7.0f, 20.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.w(-7.02f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(10.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.o(18.0f, 19.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.u(i11, 17.0f, 9.0f, 7.0f, 9.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.o(6.0f, 5.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(10.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.e();
        i11.q(9.0f, 5.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(1.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.s(-1.0f, -0.45f, -1.0f, -1.0f);
        i11.o(8.0f, 6.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.e();
        i11.q(9.0f, 12.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.s(-1.0f, -0.45f, -1.0f, -1.0f);
        i11.w(-3.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f4027p = b10;
        return b10;
    }

    public static final k3.e r() {
        k3.e eVar = f4028q;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.LocalHospital", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(19.0f, 3.0f, 5.0f, 3.0f);
        i11.i(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        i11.o(3.0f, 19.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(14.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.o(21.0f, 5.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.z(i11, 17.0f, 14.0f, -3.0f, 3.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.m(-2.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.w(-3.0f);
        i11.o(7.0f, 14.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.w(-2.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(3.0f);
        i11.o(10.0f, 7.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(2.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(3.0f);
        i11.m(3.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(2.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f4028q = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f4029r;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Masks", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(19.5f, 6.0f);
        h6.i(-1.31f, 0.0f, -2.37f, 1.01f, -2.48f, 2.3f);
        h6.h(15.14f, 7.8f, 14.18f, 6.5f, 12.0f, 6.5f);
        h6.i(-2.19f, 0.0f, -3.14f, 1.3f, -5.02f, 1.8f);
        h6.h(6.87f, 7.02f, 5.81f, 6.0f, 4.5f, 6.0f);
        h6.h(3.12f, 6.0f, 2.0f, 7.12f, 2.0f, 8.5f);
        h6.v(9.0f);
        h6.i(0.0f, 6.0f, 3.6f, 7.81f, 6.52f, 7.98f);
        h6.h(9.53f, 17.62f, 10.72f, 18.0f, 12.0f, 18.0f);
        h6.s(2.47f, -0.38f, 3.48f, -1.02f);
        h6.h(18.4f, 16.81f, 22.0f, 15.0f, 22.0f, 9.0f);
        h6.v(8.5f);
        h6.h(22.0f, 7.12f, 20.88f, 6.0f, 19.5f, 6.0f);
        h6.e();
        h6.q(3.5f, 9.0f);
        h6.v(8.5f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(3.0f);
        h6.i(0.0f, 1.28f, 0.38f, 2.47f, 1.01f, 3.48f);
        h6.h(4.99f, 14.27f, 3.5f, 12.65f, 3.5f, 9.0f);
        h6.e();
        h6.q(14.3f, 11.01f);
        h6.i(-0.4f, -0.17f, -0.72f, -0.36f, -1.01f, -0.53f);
        h6.h(12.83f, 10.2f, 12.49f, 10.0f, 12.0f, 10.0f);
        h6.i(-0.49f, 0.0f, -0.84f, 0.2f, -1.31f, 0.48f);
        h6.i(-0.28f, 0.17f, -0.6f, 0.35f, -0.98f, 0.51f);
        h6.h(9.37f, 11.14f, 9.0f, 10.91f, 9.0f, 10.54f);
        h6.w(0.0f);
        h6.i(0.0f, -0.2f, 0.11f, -0.38f, 0.29f, -0.45f);
        h6.i(0.34f, -0.14f, 0.62f, -0.31f, 0.88f, -0.46f);
        h6.h(10.72f, 9.3f, 11.23f, 9.0f, 12.0f, 9.0f);
        h6.s(1.27f, 0.3f, 1.8f, 0.62f);
        h6.i(0.27f, 0.16f, 0.55f, 0.33f, 0.9f, 0.48f);
        h6.i(0.18f, 0.08f, 0.29f, 0.26f, 0.29f, 0.45f);
        h6.h(15.0f, 10.91f, 14.63f, 11.15f, 14.3f, 11.01f);
        h6.e();
        h6.q(20.5f, 9.0f);
        h6.i(0.0f, 3.65f, -1.49f, 5.27f, -3.01f, 5.98f);
        h6.i(0.64f, -1.01f, 1.01f, -2.2f, 1.01f, -3.48f);
        h6.w(-3.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.v(9.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4029r = b10;
        return b10;
    }

    public static final k3.e t() {
        k3.e eVar = f4015c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.MenuBook", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(17.5f, 4.5f);
        h6.i(-1.95f, 0.0f, -4.05f, 0.4f, -5.5f, 1.5f);
        h6.i(-1.45f, -1.1f, -3.55f, -1.5f, -5.5f, -1.5f);
        h6.i(-1.45f, 0.0f, -2.99f, 0.22f, -4.28f, 0.79f);
        h6.h(1.49f, 5.62f, 1.0f, 6.33f, 1.0f, 7.14f);
        h6.p(0.0f, 11.28f);
        h6.i(0.0f, 1.3f, 1.22f, 2.26f, 2.48f, 1.94f);
        h6.h(4.46f, 20.11f, 5.5f, 20.0f, 6.5f, 20.0f);
        h6.i(1.56f, 0.0f, 3.22f, 0.26f, 4.56f, 0.92f);
        h6.i(0.6f, 0.3f, 1.28f, 0.3f, 1.87f, 0.0f);
        h6.i(1.34f, -0.67f, 3.0f, -0.92f, 4.56f, -0.92f);
        h6.i(1.0f, 0.0f, 2.04f, 0.11f, 3.02f, 0.36f);
        h6.i(1.26f, 0.33f, 2.48f, -0.63f, 2.48f, -1.94f);
        h6.p(0.0f, -11.28f);
        h6.i(0.0f, -0.81f, -0.49f, -1.52f, -1.22f, -1.85f);
        h6.h(20.49f, 4.72f, 18.95f, 4.5f, 17.5f, 4.5f);
        h6.e();
        h6.q(21.0f, 17.23f);
        h6.i(0.0f, 0.63f, -0.58f, 1.09f, -1.2f, 0.98f);
        h6.i(-0.75f, -0.14f, -1.53f, -0.2f, -2.3f, -0.2f);
        h6.i(-1.7f, 0.0f, -4.15f, 0.65f, -5.5f, 1.5f);
        h6.v(8.0f);
        h6.i(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
        h6.i(0.92f, 0.0f, 1.83f, 0.09f, 2.7f, 0.28f);
        h6.i(0.46f, 0.1f, 0.8f, 0.51f, 0.8f, 0.98f);
        h6.v(17.23f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        i1 h10 = a1.a.h(13.98f, 11.01f);
        h10.i(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        h10.i(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        h10.i(1.54f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        h10.i(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        h10.i(-0.05f, 0.41f, -0.42f, 0.71f, -0.83f, 0.66f);
        h10.i(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        h10.h(14.13f, 10.99f, 14.05f, 11.01f, 13.98f, 11.01f);
        h10.e();
        q0 f11 = e2.a.f(dVar, h10.P, f10, j7);
        i1 h11 = a1.a.h(13.98f, 13.67f);
        h11.i(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        h11.i(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        h11.i(1.53f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        h11.i(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        h11.i(-0.05f, 0.41f, -0.42f, 0.71f, -0.83f, 0.66f);
        h11.i(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        h11.h(14.13f, 13.66f, 14.05f, 13.67f, 13.98f, 13.67f);
        h11.e();
        q0 f12 = e2.a.f(dVar, h11.P, f11, j7);
        i1 h12 = a1.a.h(13.98f, 16.33f);
        h12.i(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        h12.i(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        h12.i(1.53f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        h12.i(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        h12.i(-0.05f, 0.41f, -0.42f, 0.7f, -0.83f, 0.66f);
        h12.i(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        h12.h(14.13f, 16.32f, 14.05f, 16.33f, 13.98f, 16.33f);
        h12.e();
        k3.d.a(dVar, h12.P, f12);
        k3.e b10 = dVar.b();
        f4015c = b10;
        return b10;
    }

    public static final k3.e u() {
        k3.e eVar = f4030s;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.MyLocation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 8.0f);
        h6.i(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        h6.s(1.79f, 4.0f, 4.0f, 4.0f);
        h6.s(4.0f, -1.79f, 4.0f, -4.0f);
        h6.s(-1.79f, -4.0f, -4.0f, -4.0f);
        h6.e();
        h6.q(20.94f, 11.0f);
        h6.i(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
        h6.o(13.0f, 2.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.s(-1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(1.06f);
        h6.h(6.83f, 3.52f, 3.52f, 6.83f, 3.06f, 11.0f);
        h6.o(2.0f, 11.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.s(0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(1.06f);
        h6.i(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
        h6.o(11.0f, 22.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-1.06f);
        h6.i(4.17f, -0.46f, 7.48f, -3.77f, 7.94f, -7.94f);
        h6.o(22.0f, 13.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-1.06f);
        h6.e();
        h6.q(12.0f, 19.0f);
        h6.i(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        h6.s(3.13f, -7.0f, 7.0f, -7.0f);
        h6.s(7.0f, 3.13f, 7.0f, 7.0f);
        h6.s(-3.13f, 7.0f, -7.0f, 7.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4030s = b10;
        return b10;
    }

    public static final k3.e v() {
        k3.e eVar = f4031t;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.PanTool", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(21.5f, 4.0f);
        h6.i(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        h6.w(5.0f);
        h6.i(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        h6.s(-0.5f, -0.22f, -0.5f, -0.5f);
        h6.w(-8.0f);
        h6.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        h6.r(16.0f, 1.67f, 16.0f, 2.5f);
        h6.w(8.0f);
        h6.i(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        h6.s(-0.5f, -0.22f, -0.5f, -0.5f);
        h6.w(-9.0f);
        h6.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        h6.r(12.0f, 0.67f, 12.0f, 1.5f);
        h6.w(8.99f);
        h6.i(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        h6.s(-0.5f, -0.22f, -0.5f, -0.5f);
        h6.v(4.5f);
        h6.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        h6.r(8.0f, 3.67f, 8.0f, 4.5f);
        h6.w(11.41f);
        h6.p(-4.12f, -2.35f);
        h6.i(-0.58f, -0.33f, -1.3f, -0.24f, -1.78f, 0.22f);
        h6.i(-0.6f, 0.58f, -0.62f, 1.54f, -0.03f, 2.13f);
        h6.p(6.78f, 6.89f);
        h6.i(0.75f, 0.77f, 1.77f, 1.2f, 2.85f, 1.2f);
        h6.l(19.0f);
        h6.i(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        h6.v(5.5f);
        h6.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4031t = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = f4032u;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(8.0f, 6.82f));
        arrayList.add(new y(10.36f));
        arrayList.add(new r(0.0f, 0.79f, 0.87f, 1.27f, 1.54f, 0.84f));
        arrayList.add(new t(8.14f, -5.18f));
        arrayList.add(new r(0.62f, -0.39f, 0.62f, -1.29f, 0.0f, -1.69f));
        arrayList.add(new k3.l(9.54f, 5.98f));
        arrayList.add(new k3.j(8.87f, 5.55f, 8.0f, 6.03f, 8.0f, 6.82f));
        arrayList.add(k3.i.f5820c);
        k3.d.a(dVar, arrayList, q0Var);
        k3.e b10 = dVar.b();
        f4032u = b10;
        return b10;
    }

    public static final k3.e x() {
        k3.e eVar = f4033v;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.RadioButtonUnchecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 2.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.48f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        h6.e();
        h6.q(12.0f, 20.0f);
        h6.i(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        h6.s(3.58f, -8.0f, 8.0f, -8.0f);
        h6.s(8.0f, 3.58f, 8.0f, 8.0f);
        h6.s(-3.58f, 8.0f, -8.0f, 8.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4033v = b10;
        return b10;
    }

    public static final k3.e y() {
        k3.e eVar = f4034w;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.RoundaboutLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(16.0f, 21.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.p(0.0f, -5.09f);
        h6.i(0.0f, -0.98f, 0.71f, -1.8f, 1.67f, -1.97f);
        h6.h(18.56f, 12.63f, 20.0f, 10.98f, 20.0f, 9.0f);
        h6.i(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        h6.i(-1.98f, 0.0f, -3.63f, 1.44f, -3.94f, 3.33f);
        h6.h(11.89f, 9.29f, 11.07f, 10.0f, 10.09f, 10.0f);
        h6.p(-4.26f, 0.0f);
        h6.p(0.88f, 0.88f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        h6.o(2.71f, 9.71f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.p(2.59f, -2.59f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(5.83f, 8.0f);
        h6.p(4.25f, 0.0f);
        h6.i(0.48f, -2.84f, 2.94f, -5.0f, 5.92f, -5.0f);
        h6.i(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        h6.i(0.0f, 2.97f, -2.16f, 5.44f, -5.0f, 5.92f);
        h6.o(17.0f, 20.0f);
        h6.h(17.0f, 20.55f, 16.55f, 21.0f, 16.0f, 21.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f4034w = b10;
        return b10;
    }

    public static final k3.e z() {
        k3.e eVar = f4035x;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SentimentVerySatisfied", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(8.88f, 9.94f, 0.53f, 0.53f);
        e10.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        e10.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        e10.p(-0.88f, -0.88f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.p(-0.89f, 0.88f);
        e10.i(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        e10.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        e10.p(0.53f, -0.53f);
        e10.e();
        e10.q(12.0f, 17.5f);
        e10.i(2.03f, 0.0f, 3.8f, -1.11f, 4.75f, -2.75f);
        e10.i(0.19f, -0.33f, -0.05f, -0.75f, -0.44f, -0.75f);
        e10.o(7.69f, 14.0f);
        e10.i(-0.38f, 0.0f, -0.63f, 0.42f, -0.44f, 0.75f);
        e10.i(0.95f, 1.64f, 2.72f, 2.75f, 4.75f, 2.75f);
        e10.e();
        e10.q(13.53f, 10.47f);
        e10.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        e10.p(0.53f, -0.53f);
        e10.p(0.53f, 0.53f);
        e10.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        e10.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        e10.p(-0.88f, -0.88f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.p(-0.88f, 0.88f);
        e10.i(-0.3f, 0.29f, -0.3f, 0.77f, -0.01f, 1.06f);
        e10.e();
        e10.q(11.99f, 2.0f);
        e10.h(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
        e10.s(4.47f, 10.0f, 9.99f, 10.0f);
        e10.r(22.0f, 17.53f, 22.0f, 12.0f);
        e10.r(17.52f, 2.0f, 11.99f, 2.0f);
        e10.e();
        e10.q(12.0f, 20.0f);
        e10.i(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        e10.s(3.58f, -8.0f, 8.0f, -8.0f);
        e10.s(8.0f, 3.58f, 8.0f, 8.0f);
        e10.s(-3.58f, 8.0f, -8.0f, 8.0f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f4035x = b10;
        return b10;
    }
}
