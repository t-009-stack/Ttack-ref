package g0;

import a1.p1;
import a8.i;
import a8.t0;
import android.os.Handler;
import android.os.Looper;
import android.view.DragEvent;
import c8.r;
import com.oxprobabillity.hardtack.i1;
import d8.l;
import f3.q0;
import f3.s;
import i4.g;
import i4.h;
import i4.n;
import java.util.ArrayList;
import java.util.List;
import k3.g0;
import k3.m;
import k3.q;
import k3.u;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Handler f3749a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3750b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3751c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3752d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3753f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f3754g;

    /* renamed from: h, reason: collision with root package name */
    public static k3.e f3755h;

    /* renamed from: i, reason: collision with root package name */
    public static k3.e f3756i;

    /* renamed from: j, reason: collision with root package name */
    public static k3.e f3757j;

    /* renamed from: k, reason: collision with root package name */
    public static k3.e f3758k;

    /* renamed from: l, reason: collision with root package name */
    public static k3.e f3759l;

    /* renamed from: m, reason: collision with root package name */
    public static k3.e f3760m;

    /* renamed from: n, reason: collision with root package name */
    public static k3.e f3761n;

    /* renamed from: o, reason: collision with root package name */
    public static k3.e f3762o;

    /* renamed from: p, reason: collision with root package name */
    public static k3.e f3763p;

    /* renamed from: q, reason: collision with root package name */
    public static k3.e f3764q;

    /* renamed from: r, reason: collision with root package name */
    public static k3.e f3765r;

    /* renamed from: s, reason: collision with root package name */
    public static k3.e f3766s;

    /* renamed from: t, reason: collision with root package name */
    public static k3.e f3767t;

    /* renamed from: u, reason: collision with root package name */
    public static k3.e f3768u;

    /* renamed from: v, reason: collision with root package name */
    public static k3.e f3769v;

    /* renamed from: w, reason: collision with root package name */
    public static k3.e f3770w;

    /* renamed from: x, reason: collision with root package name */
    public static k3.e f3771x;

    public static final k3.e A() {
        k3.e eVar = f3770w;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Restaurant", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(16.0f, 6.0f);
        i1Var.w(6.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(1.0f);
        i1Var.w(7.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.s(1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.o(21.0f, 3.13f);
        i1Var.i(0.0f, -0.65f, -0.61f, -1.13f, -1.24f, -0.98f);
        i1Var.h(17.6f, 2.68f, 16.0f, 4.51f, 16.0f, 6.0f);
        a1.a.u(i1Var, 11.0f, 9.0f, 9.0f, 9.0f);
        i1Var.o(9.0f, 3.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.s(-1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(6.0f);
        i1Var.o(5.0f, 9.0f);
        i1Var.o(5.0f, 3.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.s(-1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(6.0f);
        i1Var.i(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        i1Var.w(8.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.s(1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-8.0f);
        i1Var.i(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        i1Var.o(13.0f, 3.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.s(-1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(6.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3770w = b10;
        return b10;
    }

    public static final k3.e B() {
        k3.e eVar = f3771x;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(15.5f, 14.0f);
        i1Var.m(-0.79f);
        i1Var.p(-0.28f, -0.27f);
        i1Var.i(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
        i1Var.i(-0.47f, -2.78f, -2.79f, -5.0f, -5.59f, -5.34f);
        i1Var.i(-4.23f, -0.52f, -7.79f, 3.04f, -7.27f, 7.27f);
        i1Var.i(0.34f, 2.8f, 2.56f, 5.12f, 5.34f, 5.59f);
        i1Var.i(2.03f, 0.34f, 3.94f, -0.28f, 5.34f, -1.48f);
        i1Var.p(0.27f, 0.28f);
        i1Var.w(0.79f);
        i1Var.p(4.25f, 4.25f);
        i1Var.i(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
        i1Var.i(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
        a1.a.B(i1Var, 15.5f, 14.0f, 9.5f, 14.0f);
        i1Var.h(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        i1Var.r(7.01f, 5.0f, 9.5f, 5.0f);
        i1Var.r(14.0f, 7.01f, 14.0f, 9.5f);
        i1Var.r(11.99f, 14.0f, 9.5f, 14.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3771x = b10;
        return b10;
    }

    public static final boolean C(g gVar) {
        int length = gVar.Q.length();
        List list = gVar.P;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                i4.e eVar = (i4.e) list.get(i10);
                if ((eVar.f4692a instanceof n) && h.b(0, length, eVar.f4693b, eVar.f4694c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final j3.b D(int r45, k2.r r46) {
        /*
            Method dump skipped, instructions count: 1574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.d.D(int, k2.r):j3.b");
    }

    public static final void E(Object[] objArr, int i10, int i11) {
        j.f("<this>", objArr);
        while (i10 < i11) {
            objArr[i10] = null;
            i10++;
        }
    }

    public static final e3.c a(long j7, long j9) {
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        return new e3.c(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j9 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j9 & 4294967295L)) + Float.intBitsToFloat(i11));
    }

    public static final String b(Object[] objArr, int i10, int i11, d8.g gVar) {
        StringBuilder sb2 = new StringBuilder((i11 * 3) + 2);
        sb2.append("[");
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i10 + i12];
            if (obj == gVar) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String sb3 = sb2.toString();
        j.e("toString(...)", sb3);
        return sb3;
    }

    public static a8.j c(byte[] bArr) {
        Object obj;
        j.f("d", bArr);
        if (bArr.length <= 12000 && bArr.length >= 6) {
            t0 t0Var = new t0(0, false, bArr);
            if (t0Var.g() == 1) {
                int g5 = t0Var.g();
                k8.b bVar = i.U;
                bVar.getClass();
                r rVar = new r(4, bVar);
                while (true) {
                    if (rVar.hasNext()) {
                        obj = rVar.next();
                        if (((i) obj).P == g5) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                i iVar = (i) obj;
                if (iVar != null) {
                    long f10 = t0Var.f();
                    int i10 = t0Var.f252b;
                    byte[] bArr2 = t0Var.f251a;
                    return new a8.j(iVar, l.Z(bArr2, i10, bArr2.length), f10);
                }
            }
        }
        return null;
    }

    public static final k3.e d() {
        k3.e eVar = f3752d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Accessible", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(12.0f, 4.0f));
        arrayList.add(new u(-2.0f, 0.0f));
        arrayList.add(new q(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f));
        arrayList.add(new q(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f));
        k3.d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        i1 h6 = a1.a.h(19.0f, 11.9f);
        h6.i(0.0f, -0.49f, -0.36f, -0.89f, -0.84f, -0.97f);
        h6.i(-1.25f, -0.21f, -2.43f, -0.88f, -3.23f, -1.76f);
        h6.p(-1.29f, -1.43f);
        h6.i(-0.17f, -0.19f, -0.38f, -0.34f, -0.61f, -0.45f);
        h6.i(-0.01f, 0.0f, -0.01f, -0.01f, -0.02f, -0.01f);
        h6.l(13.0f);
        h6.i(-0.37f, -0.21f, -0.78f, -0.31f, -1.25f, -0.25f);
        h6.h(10.73f, 7.15f, 10.0f, 8.07f, 10.0f, 9.1f);
        h6.v(15.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(5.0f);
        h6.w(4.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-4.5f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.m(-3.0f);
        h6.w(-3.45f);
        h6.i(1.0f, 0.83f, 2.4f, 1.54f, 3.8f, 1.82f);
        h6.i(0.62f, 0.13f, 1.2f, -0.34f, 1.2f, -0.97f);
        h6.e();
        h6.q(12.83f, 18.0f);
        h6.i(-0.41f, 1.16f, -1.52f, 2.0f, -2.83f, 2.0f);
        h6.i(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        h6.i(0.0f, -1.31f, 0.84f, -2.41f, 2.0f, -2.83f);
        h6.v(12.1f);
        h6.i(-2.28f, 0.46f, -4.0f, 2.48f, -4.0f, 4.9f);
        h6.i(0.0f, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        h6.i(2.42f, 0.0f, 4.44f, -1.72f, 4.9f, -4.0f);
        h6.m(-2.07f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var2);
        k3.e b10 = dVar.b();
        f3752d = b10;
        return b10;
    }

    public static final k3.e e() {
        k3.e eVar = f3750b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(19.0f, 11.0f);
        i1Var.l(7.83f);
        i1Var.p(4.88f, -4.88f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        i1Var.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i1Var.p(-6.59f, 6.59f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i1Var.p(6.59f, 6.59f);
        i1Var.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.o(7.83f, 13.0f);
        i1Var.l(19.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.s(-0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3750b = b10;
        return b10;
    }

    public static final k3.e f() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.ArrowCircleUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 20.0f);
        h6.i(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        h6.s(3.59f, -8.0f, 8.0f, -8.0f);
        h6.s(8.0f, 3.59f, 8.0f, 8.0f);
        h6.r(16.41f, 20.0f, 12.0f, 20.0f);
        h6.q(12.0f, 22.0f);
        h6.i(5.52f, 0.0f, 10.0f, -4.48f, 10.0f, -10.0f);
        h6.i(0.0f, -5.52f, -4.48f, -10.0f, -10.0f, -10.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.h(2.0f, 17.52f, 6.48f, 22.0f, 12.0f, 22.0f);
        a1.a.B(h6, 12.0f, 22.0f, 11.0f, 12.0f);
        h6.p(0.0f, 3.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(0.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.p(0.0f, -3.0f);
        h6.m(1.79f);
        h6.i(0.45f, 0.0f, 0.67f, -0.54f, 0.35f, -0.85f);
        h6.p(-2.79f, -2.79f);
        h6.i(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0.0f);
        h6.p(-2.79f, 2.79f);
        h6.h(8.54f, 11.46f, 8.76f, 12.0f, 9.21f, 12.0f);
        h6.l(11.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e g() {
        k3.e eVar = f3753f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Battery2Bar", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(17.0f, 5.0f);
        i1Var.w(16.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.l(8.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(2.0f);
        i1Var.v(3.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(2.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(1.0f);
        i1Var.m(2.0f);
        i1Var.h(16.55f, 4.0f, 17.0f, 4.45f, 17.0f, 5.0f);
        i1Var.e();
        i1Var.q(15.0f, 6.0f);
        i1Var.l(9.0f);
        i1Var.w(10.0f);
        i1Var.m(6.0f);
        i1Var.v(6.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3753f = b10;
        return b10;
    }

    public static final k3.e h() {
        k3.e eVar = f3754g;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Bookmark", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(17.0f, 3.0f);
        i1Var.l(7.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(16.0f);
        i1Var.p(7.0f, -3.0f);
        i1Var.p(7.0f, 3.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3754g = b10;
        return b10;
    }

    public static final k3.e i() {
        k3.e eVar = f3755h;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 2.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.48f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        a1.a.u(h6, 9.29f, 16.29f, 5.7f, 12.7f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.o(10.0f, 14.17f);
        h6.p(6.88f, -6.88f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(-7.59f, 7.59f);
        h6.i(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3755h = b10;
        return b10;
    }

    public static final k3.e j() {
        k3.e eVar = f3756i;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Code", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(8.7f, 15.9f, 4.8f, 12.0f);
        i11.p(3.9f, -3.9f);
        i11.i(0.39f, -0.39f, 0.39f, -1.01f, 0.0f, -1.4f);
        i11.i(-0.39f, -0.39f, -1.01f, -0.39f, -1.4f, 0.0f);
        i11.p(-4.59f, 4.59f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.p(4.59f, 4.6f);
        i11.i(0.39f, 0.39f, 1.01f, 0.39f, 1.4f, 0.0f);
        i11.i(0.39f, -0.39f, 0.39f, -1.01f, 0.0f, -1.4f);
        a1.a.A(i11, 15.3f, 15.9f, 3.9f, -3.9f);
        i11.p(-3.9f, -3.9f);
        i11.i(-0.39f, -0.39f, -0.39f, -1.01f, 0.0f, -1.4f);
        i11.i(0.39f, -0.39f, 1.01f, -0.39f, 1.4f, 0.0f);
        i11.p(4.59f, 4.59f);
        i11.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        i11.p(-4.59f, 4.6f);
        i11.i(-0.39f, 0.39f, -1.01f, 0.39f, -1.4f, 0.0f);
        i11.i(-0.39f, -0.39f, -0.39f, -1.01f, 0.0f, -1.4f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3756i = b10;
        return b10;
    }

    public static final k3.e k() {
        k3.e eVar = f3757j;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.DataObject", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 i1Var = new i1(3);
        i1Var.q(4.0f, 7.0f);
        i1Var.w(2.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.i(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        i1Var.m(2.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(7.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.w(-2.0f);
        i1Var.i(0.0f, -1.3f, -0.84f, -2.42f, -2.0f, -2.83f);
        i1Var.w(-0.34f);
        i1Var.h(5.16f, 11.42f, 6.0f, 10.3f, 6.0f, 9.0f);
        i1Var.v(7.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(2.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(7.0f);
        i1Var.h(5.34f, 4.0f, 4.0f, 5.34f, 4.0f, 7.0f);
        i1Var.e();
        q0 f10 = e2.a.f(dVar, i1Var.P, q0Var, j7);
        i1 h6 = a1.a.h(21.0f, 10.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.v(7.0f);
        h6.i(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        h6.m(-2.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(0.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(2.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(2.0f);
        h6.i(0.0f, 1.3f, 0.84f, 2.42f, 2.0f, 2.83f);
        h6.w(0.34f);
        h6.i(-1.16f, 0.41f, -2.0f, 1.52f, -2.0f, 2.83f);
        h6.w(2.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.m(-2.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(0.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(2.0f);
        h6.i(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        h6.w(-2.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(0.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-2.0f);
        h6.h(22.0f, 10.45f, 21.55f, 10.0f, 21.0f, 10.0f);
        h6.o(21.0f, 10.0f);
        h6.e();
        k3.d.a(dVar, h6.P, f10);
        k3.e b10 = dVar.b();
        f3757j = b10;
        return b10;
    }

    public static final k3.e l() {
        k3.e eVar = f3758k;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Dns", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(19.0f, 13.0f);
        i1Var.l(5.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(4.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(14.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.w(-4.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.e();
        i1Var.q(7.0f, 19.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        i1Var.s(0.9f, -2.0f, 2.0f, -2.0f);
        i1Var.s(2.0f, 0.9f, 2.0f, 2.0f);
        i1Var.s(-0.9f, 2.0f, -2.0f, 2.0f);
        i1Var.e();
        i1Var.q(19.0f, 3.0f);
        i1Var.l(5.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(4.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(14.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.e();
        i1Var.q(7.0f, 9.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        i1Var.s(0.9f, -2.0f, 2.0f, -2.0f);
        i1Var.s(2.0f, 0.9f, 2.0f, 2.0f);
        i1Var.s(-0.9f, 2.0f, -2.0f, 2.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3758k = b10;
        return b10;
    }

    public static final k3.e m() {
        k3.e eVar = f3759l;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.EmojiEvents", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(19.0f, 5.0f);
        i1Var.m(-2.0f);
        i1Var.v(4.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(8.0f);
        i1Var.h(7.45f, 3.0f, 7.0f, 3.45f, 7.0f, 4.0f);
        i1Var.w(1.0f);
        i1Var.l(5.0f);
        i1Var.h(3.9f, 5.0f, 3.0f, 5.9f, 3.0f, 7.0f);
        i1Var.w(1.0f);
        i1Var.i(0.0f, 2.55f, 1.92f, 4.63f, 4.39f, 4.94f);
        i1Var.i(0.63f, 1.5f, 1.98f, 2.63f, 3.61f, 2.96f);
        i1Var.v(19.0f);
        i1Var.l(8.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(8.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(-3.0f);
        i1Var.w(-3.1f);
        i1Var.i(1.63f, -0.33f, 2.98f, -1.46f, 3.61f, -2.96f);
        i1Var.h(19.08f, 12.63f, 21.0f, 10.55f, 21.0f, 8.0f);
        i1Var.v(7.0f);
        i1Var.h(21.0f, 5.9f, 20.1f, 5.0f, 19.0f, 5.0f);
        i1Var.e();
        i1Var.q(5.0f, 8.0f);
        i1Var.v(7.0f);
        i1Var.m(2.0f);
        i1Var.w(3.82f);
        i1Var.h(5.84f, 10.4f, 5.0f, 9.3f, 5.0f, 8.0f);
        i1Var.e();
        i1Var.q(19.0f, 8.0f);
        i1Var.i(0.0f, 1.3f, -0.84f, 2.4f, -2.0f, 2.82f);
        i1Var.v(7.0f);
        i1Var.m(2.0f);
        i1Var.v(8.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3759l = b10;
        return b10;
    }

    public static final k3.e n() {
        k3.e eVar = f3760m;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Flag", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(14.4f, 6.0f, -0.24f, -1.2f);
        e10.i(-0.09f, -0.46f, -0.5f, -0.8f, -0.98f, -0.8f);
        e10.l(6.0f);
        e10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        e10.w(15.0f);
        e10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e10.s(1.0f, -0.45f, 1.0f, -1.0f);
        e10.w(-6.0f);
        e10.m(5.6f);
        e10.p(0.24f, 1.2f);
        e10.i(0.09f, 0.47f, 0.5f, 0.8f, 0.98f, 0.8f);
        e10.l(19.0f);
        e10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e10.v(7.0f);
        e10.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        e10.m(-4.6f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3760m = b10;
        return b10;
    }

    public static final k3.e o() {
        k3.e eVar = f3761n;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Functions", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(16.5f, 4.0f);
        i1Var.l(7.56f);
        i1Var.h(6.7f, 4.0f, 6.0f, 4.7f, 6.0f, 5.56f);
        i1Var.i(0.0f, 0.28f, 0.12f, 0.55f, 0.32f, 0.74f);
        i1Var.o(12.5f, 12.0f);
        i1Var.p(-6.18f, 5.7f);
        i1Var.i(-0.2f, 0.19f, -0.32f, 0.46f, -0.32f, 0.74f);
        i1Var.h(6.0f, 19.3f, 6.7f, 20.0f, 7.56f, 20.0f);
        i1Var.m(8.94f);
        i1Var.i(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        i1Var.s(-0.67f, -1.5f, -1.5f, -1.5f);
        i1Var.l(11.0f);
        i1Var.p(3.59f, -3.59f);
        i1Var.i(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        i1Var.o(11.0f, 7.0f);
        i1Var.m(5.5f);
        i1Var.i(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        i1Var.r(17.33f, 4.0f, 16.5f, 4.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3761n = b10;
        return b10;
    }

    public static final k3.e p() {
        k3.e eVar = f3762o;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.HealthAndSafety", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 d10 = e2.a.d(10.5f, 13.0f, -1.0f);
        d10.h(8.67f, 13.0f, 8.0f, 12.33f, 8.0f, 11.5f);
        d10.w(0.0f);
        d10.h(8.0f, 10.67f, 8.67f, 10.0f, 9.5f, 10.0f);
        d10.m(1.0f);
        d10.v(9.0f);
        d10.i(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        d10.m(0.0f);
        d10.i(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        d10.w(1.0f);
        d10.m(1.0f);
        d10.i(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        d10.w(0.0f);
        d10.i(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        d10.m(-1.0f);
        d10.w(1.0f);
        d10.i(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        d10.m(0.0f);
        d10.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        d10.v(13.0f);
        d10.e();
        d10.q(11.3f, 2.26f);
        d10.p(-6.0f, 2.25f);
        d10.h(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        d10.w(4.7f);
        d10.i(0.0f, 5.05f, 3.41f, 9.76f, 8.0f, 10.91f);
        d10.i(4.59f, -1.15f, 8.0f, -5.86f, 8.0f, -10.91f);
        d10.w(-4.7f);
        d10.i(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        d10.p(-6.0f, -2.25f);
        d10.h(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f3762o = b10;
        return b10;
    }

    public static Handler q() {
        if (f3749a != null) {
            return f3749a;
        }
        synchronized (d.class) {
            try {
                if (f3749a == null) {
                    f3749a = Handler.createAsync(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f3749a;
    }

    public static final k3.e r() {
        k3.e eVar = f3763p;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(8.12f, 9.29f, 12.0f, 13.17f);
        i11.p(3.88f, -3.88f);
        i11.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        i11.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        i11.p(-4.59f, 4.59f);
        i11.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        i11.o(6.7f, 10.7f);
        i11.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        i11.i(0.39f, -0.38f, 1.03f, -0.39f, 1.42f, 0.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3763p = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f3751c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.LibraryBooks", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(3.0f, 6.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(13.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(13.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.o(5.0f, 20.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.o(4.0f, 7.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        a1.a.u(h6, 20.0f, 2.0f, 8.0f, 2.0f);
        h6.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        h6.w(12.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(12.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.o(22.0f, 4.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.t(h6, 18.0f, 11.0f, -8.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(8.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.s(-0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.t(h6, 14.0f, 15.0f, -4.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(4.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.s(-0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.t(h6, 18.0f, 7.0f, -8.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(8.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.s(-0.45f, 1.0f, -1.0f, 1.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3751c = b10;
        return b10;
    }

    public static final k3.e t() {
        k3.e eVar = f3764q;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.LocalGasStation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(19.77f, 7.23f, 0.01f, -0.01f);
        e10.p(-3.19f, -3.19f);
        e10.i(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0.0f);
        e10.i(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        e10.p(1.58f, 1.58f);
        e10.i(-1.05f, 0.4f, -1.76f, 1.47f, -1.58f, 2.71f);
        e10.i(0.16f, 1.1f, 1.1f, 1.99f, 2.2f, 2.11f);
        e10.i(0.47f, 0.05f, 0.88f, -0.03f, 1.27f, -0.2f);
        e10.w(7.21f);
        e10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        e10.s(-1.0f, -0.45f, -1.0f, -1.0f);
        e10.o(17.0f, 14.0f);
        e10.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        e10.m(-1.0f);
        e10.o(14.0f, 5.0f);
        e10.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        e10.o(6.0f, 3.0f);
        e10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        e10.w(15.0f);
        e10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e10.m(8.0f);
        e10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e10.w(-6.5f);
        e10.m(1.5f);
        e10.w(4.86f);
        e10.i(0.0f, 1.31f, 0.94f, 2.5f, 2.24f, 2.63f);
        e10.i(1.5f, 0.15f, 2.76f, -1.02f, 2.76f, -2.49f);
        e10.o(20.5f, 9.0f);
        e10.i(0.0f, -0.69f, -0.28f, -1.32f, -0.73f, -1.77f);
        a1.a.u(e10, 12.0f, 10.0f, 6.0f, 10.0f);
        e10.o(6.0f, 6.0f);
        e10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        e10.m(4.0f);
        e10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        e10.w(4.0f);
        e10.e();
        e10.q(18.0f, 10.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.s(0.45f, -1.0f, 1.0f, -1.0f);
        e10.s(1.0f, 0.45f, 1.0f, 1.0f);
        e10.s(-0.45f, 1.0f, -1.0f, 1.0f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3764q = b10;
        return b10;
    }

    public static final k3.e u() {
        k3.e eVar = f3765r;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Map", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(14.65f, 4.98f, -5.0f, -1.75f);
        e10.i(-0.42f, -0.15f, -0.88f, -0.15f, -1.3f, -0.01f);
        e10.o(4.36f, 4.56f);
        e10.h(3.55f, 4.84f, 3.0f, 5.6f, 3.0f, 6.46f);
        e10.w(11.85f);
        e10.i(0.0f, 1.41f, 1.41f, 2.37f, 2.72f, 1.86f);
        e10.p(2.93f, -1.14f);
        e10.i(0.22f, -0.09f, 0.47f, -0.09f, 0.69f, -0.01f);
        e10.p(5.0f, 1.75f);
        e10.i(0.42f, 0.15f, 0.88f, 0.15f, 1.3f, 0.01f);
        e10.p(3.99f, -1.34f);
        e10.i(0.81f, -0.27f, 1.36f, -1.04f, 1.36f, -1.9f);
        e10.v(5.69f);
        e10.i(0.0f, -1.41f, -1.41f, -2.37f, -2.72f, -1.86f);
        e10.p(-2.93f, 1.14f);
        e10.i(-0.22f, 0.08f, -0.46f, 0.09f, -0.69f, 0.01f);
        a1.a.A(e10, 15.0f, 18.89f, -6.0f, -2.11f);
        e10.v(5.11f);
        e10.p(6.0f, 2.11f);
        e10.w(11.67f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3765r = b10;
        return b10;
    }

    public static final k3.e v() {
        k3.e eVar = f3766s;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 8.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.s(-0.9f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.9f, -2.0f, 2.0f);
        h6.s(0.9f, 2.0f, 2.0f, 2.0f);
        h6.e();
        h6.q(12.0f, 10.0f);
        h6.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        h6.s(0.9f, 2.0f, 2.0f, 2.0f);
        h6.s(2.0f, -0.9f, 2.0f, -2.0f);
        h6.s(-0.9f, -2.0f, -2.0f, -2.0f);
        h6.e();
        h6.q(12.0f, 16.0f);
        h6.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        h6.s(0.9f, 2.0f, 2.0f, 2.0f);
        h6.s(2.0f, -0.9f, 2.0f, -2.0f);
        h6.s(-0.9f, -2.0f, -2.0f, -2.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3766s = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = f3767t;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.OutdoorGrill", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(17.0f, 22.0f);
        h6.i(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        h6.s(-1.34f, -3.0f, -3.0f, -3.0f);
        h6.i(-1.3f, 0.0f, -2.4f, 0.84f, -2.82f, 2.0f);
        h6.l(9.14f);
        h6.p(1.99f, -3.06f);
        h6.h(11.42f, 14.98f, 11.71f, 15.0f, 12.0f, 15.0f);
        h6.s(0.58f, -0.02f, 0.87f, -0.06f);
        h6.p(1.02f, 1.57f);
        h6.i(0.42f, -0.53f, 0.96f, -0.95f, 1.6f, -1.21f);
        h6.p(-0.6f, -0.93f);
        h6.i(2.1f, -0.95f, 3.64f, -2.9f, 4.02f, -5.24f);
        h6.h(19.01f, 8.54f, 18.52f, 8.0f, 17.92f, 8.0f);
        h6.h(15.31f, 8.0f, 8.69f, 8.0f, 6.08f, 8.0f);
        h6.h(5.48f, 8.0f, 4.99f, 8.54f, 5.09f, 9.14f);
        h6.i(0.38f, 2.34f, 1.93f, 4.29f, 4.02f, 5.24f);
        h6.p(-3.95f, 6.08f);
        h6.i(-0.3f, 0.46f, -0.17f, 1.08f, 0.29f, 1.38f);
        h6.m(0.0f);
        h6.i(0.46f, 0.3f, 1.08f, 0.17f, 1.38f, -0.29f);
        h6.p(1.0f, -1.55f);
        h6.m(6.34f);
        h6.h(14.6f, 21.16f, 15.7f, 22.0f, 17.0f, 22.0f);
        h6.e();
        h6.q(17.0f, 18.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.s(-1.0f, -0.45f, -1.0f, -1.0f);
        h6.h(16.0f, 18.45f, 16.45f, 18.0f, 17.0f, 18.0f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        i1 h10 = a1.a.h(9.5f, 6.47f);
        h10.h(9.48f, 6.75f, 9.68f, 7.0f, 9.96f, 7.0f);
        h10.l(10.0f);
        h10.i(0.24f, 0.0f, 0.44f, -0.18f, 0.46f, -0.42f);
        h10.i(0.1f, -0.87f, 0.04f, -1.39f, -0.94f, -2.54f);
        h10.h(9.16f, 3.61f, 8.92f, 3.35f, 8.99f, 2.49f);
        h10.h(9.02f, 2.23f, 8.8f, 2.0f, 8.53f, 2.0f);
        h10.l(8.48f);
        h10.h(8.24f, 2.0f, 8.03f, 2.19f, 8.01f, 2.43f);
        h10.i(-0.08f, 0.93f, 0.2f, 1.74f, 0.95f, 2.53f);
        h10.h(9.15f, 5.17f, 9.6f, 5.52f, 9.5f, 6.47f);
        h10.e();
        q0 f11 = e2.a.f(dVar, h10.P, f10, j7);
        i1 h11 = a1.a.h(11.99f, 6.47f);
        h11.h(11.96f, 6.75f, 12.17f, 7.0f, 12.45f, 7.0f);
        h11.m(0.03f);
        h11.i(0.24f, 0.0f, 0.44f, -0.18f, 0.46f, -0.42f);
        h11.i(0.1f, -0.87f, 0.04f, -1.39f, -0.94f, -2.54f);
        h11.i(-0.36f, -0.43f, -0.61f, -0.69f, -0.53f, -1.55f);
        h11.h(11.5f, 2.23f, 11.28f, 2.0f, 11.01f, 2.0f);
        h11.m(-0.05f);
        h11.i(-0.24f, 0.0f, -0.45f, 0.19f, -0.47f, 0.43f);
        h11.i(-0.08f, 0.93f, 0.2f, 1.74f, 0.95f, 2.53f);
        h11.h(11.63f, 5.17f, 12.08f, 5.52f, 11.99f, 6.47f);
        h11.e();
        q0 f12 = e2.a.f(dVar, h11.P, f11, j7);
        i1 h12 = a1.a.h(14.5f, 6.47f);
        h12.h(14.48f, 6.75f, 14.68f, 7.0f, 14.96f, 7.0f);
        h12.l(15.0f);
        h12.i(0.24f, 0.0f, 0.44f, -0.18f, 0.46f, -0.42f);
        h12.i(0.1f, -0.87f, 0.04f, -1.39f, -0.94f, -2.54f);
        h12.i(-0.36f, -0.43f, -0.61f, -0.69f, -0.53f, -1.55f);
        h12.h(14.02f, 2.23f, 13.8f, 2.0f, 13.53f, 2.0f);
        h12.m(-0.05f);
        h12.i(-0.24f, 0.0f, -0.45f, 0.19f, -0.47f, 0.43f);
        h12.i(-0.08f, 0.93f, 0.2f, 1.74f, 0.95f, 2.53f);
        h12.h(14.15f, 5.17f, 14.6f, 5.52f, 14.5f, 6.47f);
        h12.e();
        k3.d.a(dVar, h12.P, f12);
        k3.e b10 = dVar.b();
        f3767t = b10;
        return b10;
    }

    public static final k3.e x() {
        k3.e eVar = f3768u;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.PinDrop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 d10 = e2.a.d(6.0f, 20.0f, 12.0f);
        d10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        d10.s(-0.45f, 1.0f, -1.0f, 1.0f);
        d10.l(6.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.r(5.45f, 20.0f, 6.0f, 20.0f);
        d10.e();
        d10.q(12.0f, 7.0f);
        d10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d10.s(0.9f, 2.0f, 2.0f, 2.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.r(13.1f, 7.0f, 12.0f, 7.0f);
        d10.e();
        d10.q(12.0f, 2.0f);
        d10.i(3.27f, 0.0f, 7.0f, 2.46f, 7.0f, 7.15f);
        d10.i(0.0f, 2.98f, -2.13f, 6.12f, -6.39f, 9.39f);
        d10.i(-0.36f, 0.28f, -0.86f, 0.28f, -1.22f, 0.0f);
        d10.h(7.13f, 15.26f, 5.0f, 12.13f, 5.0f, 9.15f);
        d10.h(5.0f, 4.46f, 8.73f, 2.0f, 12.0f, 2.0f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f3768u = b10;
        return b10;
    }

    public static final long y(p1 p1Var) {
        DragEvent dragEvent = (DragEvent) p1Var.Q;
        float x10 = dragEvent.getX();
        float y5 = dragEvent.getY();
        return (Float.floatToRawIntBits(x10) << 32) | (Float.floatToRawIntBits(y5) & 4294967295L);
    }

    public static final k3.e z() {
        k3.e eVar = f3769v;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.QrCodeScanner", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(9.5f, 6.5f);
        i1Var.w(3.0f);
        i1Var.m(-3.0f);
        i1Var.w(-3.0f);
        i1Var.l(9.5f);
        i1Var.q(11.0f, 5.0f);
        i1Var.l(5.0f);
        i1Var.w(6.0f);
        i1Var.m(6.0f);
        i1Var.v(5.0f);
        a1.a.B(i1Var, 11.0f, 5.0f, 9.5f, 14.5f);
        i1Var.w(3.0f);
        i1Var.m(-3.0f);
        i1Var.w(-3.0f);
        i1Var.l(9.5f);
        i1Var.q(11.0f, 13.0f);
        i1Var.l(5.0f);
        i1Var.w(6.0f);
        i1Var.m(6.0f);
        i1Var.v(13.0f);
        i1Var.o(11.0f, 13.0f);
        i1Var.e();
        i1Var.q(17.5f, 6.5f);
        i1Var.w(3.0f);
        i1Var.m(-3.0f);
        i1Var.w(-3.0f);
        i1Var.l(17.5f);
        i1Var.q(19.0f, 5.0f);
        i1Var.m(-6.0f);
        i1Var.w(6.0f);
        i1Var.m(6.0f);
        i1Var.v(5.0f);
        a1.a.B(i1Var, 19.0f, 5.0f, 13.0f, 13.0f);
        i1Var.m(1.5f);
        i1Var.w(1.5f);
        i1Var.l(13.0f);
        i1Var.v(13.0f);
        i1Var.e();
        i1Var.q(14.5f, 14.5f);
        i1Var.l(16.0f);
        i1Var.v(16.0f);
        i1Var.m(-1.5f);
        i1Var.v(14.5f);
        i1Var.e();
        i1Var.q(16.0f, 13.0f);
        i1Var.m(1.5f);
        i1Var.w(1.5f);
        i1Var.l(16.0f);
        i1Var.v(13.0f);
        i1Var.e();
        i1Var.q(13.0f, 16.0f);
        i1Var.m(1.5f);
        i1Var.w(1.5f);
        i1Var.l(13.0f);
        i1Var.v(16.0f);
        i1Var.e();
        i1Var.q(14.5f, 17.5f);
        i1Var.l(16.0f);
        i1Var.v(19.0f);
        i1Var.m(-1.5f);
        i1Var.v(17.5f);
        i1Var.e();
        i1Var.q(16.0f, 16.0f);
        i1Var.m(1.5f);
        i1Var.w(1.5f);
        i1Var.l(16.0f);
        i1Var.v(16.0f);
        i1Var.e();
        i1Var.q(17.5f, 14.5f);
        i1Var.l(19.0f);
        i1Var.v(16.0f);
        i1Var.m(-1.5f);
        i1Var.v(14.5f);
        i1Var.e();
        i1Var.q(17.5f, 17.5f);
        i1Var.l(19.0f);
        i1Var.v(19.0f);
        i1Var.m(-1.5f);
        i1Var.v(17.5f);
        i1Var.e();
        i1Var.q(21.0f, 7.0f);
        i1Var.o(21.0f, 7.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.v(4.0f);
        i1Var.m(-2.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(3.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(3.0f);
        i1Var.h(22.0f, 6.55f, 21.55f, 7.0f, 21.0f, 7.0f);
        i1Var.e();
        i1Var.q(22.0f, 21.0f);
        i1Var.w(-3.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(0.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.m(-2.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(3.0f);
        i1Var.h(21.55f, 22.0f, 22.0f, 21.55f, 22.0f, 21.0f);
        a1.a.t(i1Var, 3.0f, 22.0f, 3.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(4.0f);
        i1Var.w(-2.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(0.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(3.0f);
        i1Var.h(2.0f, 21.55f, 2.45f, 22.0f, 3.0f, 22.0f);
        i1Var.e();
        i1Var.q(2.0f, 3.0f);
        i1Var.w(3.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.v(4.0f);
        i1Var.m(2.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(3.0f);
        i1Var.h(2.45f, 2.0f, 2.0f, 2.45f, 2.0f, 3.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3769v = b10;
        return b10;
    }
}
