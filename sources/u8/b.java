package u8;

import com.oxprobabillity.hardtack.i1;
import f0.n;
import f0.o;
import f3.q0;
import f3.s;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import k3.d;
import k3.e;
import k3.g0;
import k3.i;
import k3.k;
import k3.m;
import k3.q;
import k3.r;
import k3.u;
import k3.y;
import k3.z;
import s8.j;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static e f8799a;

    /* renamed from: b, reason: collision with root package name */
    public static e f8800b;

    /* renamed from: c, reason: collision with root package name */
    public static e f8801c;

    /* renamed from: d, reason: collision with root package name */
    public static e f8802d;
    public static e e;

    /* renamed from: f, reason: collision with root package name */
    public static e f8803f;

    /* renamed from: g, reason: collision with root package name */
    public static e f8804g;

    /* renamed from: h, reason: collision with root package name */
    public static e f8805h;

    /* renamed from: i, reason: collision with root package name */
    public static e f8806i;

    /* renamed from: j, reason: collision with root package name */
    public static e f8807j;

    /* renamed from: k, reason: collision with root package name */
    public static e f8808k;

    /* renamed from: l, reason: collision with root package name */
    public static e f8809l;

    /* renamed from: m, reason: collision with root package name */
    public static e f8810m;

    /* renamed from: n, reason: collision with root package name */
    public static e f8811n;

    /* renamed from: o, reason: collision with root package name */
    public static e f8812o;

    /* renamed from: p, reason: collision with root package name */
    public static e f8813p;

    /* renamed from: q, reason: collision with root package name */
    public static e f8814q;

    /* renamed from: r, reason: collision with root package name */
    public static e f8815r;

    /* renamed from: s, reason: collision with root package name */
    public static e f8816s;

    /* renamed from: t, reason: collision with root package name */
    public static e f8817t;

    /* renamed from: u, reason: collision with root package name */
    public static e f8818u;

    /* renamed from: v, reason: collision with root package name */
    public static e f8819v;

    /* renamed from: w, reason: collision with root package name */
    public static e f8820w;

    public static final e A() {
        e eVar = f8817t;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Pool", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(6.11f, 5.56f);
        h6.h(7.3f, 5.7f, 8.14f, 6.14f, 9.0f, 7.0f);
        h6.p(1.0f, 1.0f);
        h6.p(-3.25f, 3.25f);
        h6.i(0.31f, 0.12f, 0.56f, 0.27f, 0.77f, 0.39f);
        h6.i(0.37f, 0.23f, 0.59f, 0.36f, 1.15f, 0.36f);
        h6.s(0.78f, -0.13f, 1.15f, -0.36f);
        h6.i(0.46f, -0.27f, 1.08f, -0.64f, 2.19f, -0.64f);
        h6.s(1.73f, 0.37f, 2.18f, 0.64f);
        h6.i(0.37f, 0.22f, 0.6f, 0.36f, 1.15f, 0.36f);
        h6.i(0.55f, 0.0f, 0.78f, -0.13f, 1.15f, -0.36f);
        h6.i(0.12f, -0.07f, 0.26f, -0.15f, 0.41f, -0.23f);
        h6.o(10.48f, 5.0f);
        h6.h(9.22f, 3.74f, 8.04f, 3.2f, 6.3f, 3.05f);
        h6.h(5.6f, 2.99f, 5.0f, 3.56f, 5.0f, 4.26f);
        h6.w(0.09f);
        h6.i(0.0f, 0.63f, 0.49f, 1.13f, 1.11f, 1.21f);
        h6.e();
        h6.q(21.35f, 18.91f);
        h6.i(-0.17f, -0.06f, -0.32f, -0.15f, -0.5f, -0.27f);
        h6.i(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        h6.s(-1.73f, 0.37f, -2.18f, 0.64f);
        h6.i(-0.37f, 0.23f, -0.6f, 0.36f, -1.15f, 0.36f);
        h6.i(-0.55f, 0.0f, -0.78f, -0.14f, -1.15f, -0.36f);
        h6.i(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        h6.s(-1.73f, 0.37f, -2.19f, 0.64f);
        h6.i(-0.37f, 0.23f, -0.59f, 0.36f, -1.15f, 0.36f);
        h6.s(-0.78f, -0.13f, -1.15f, -0.36f);
        h6.i(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        h6.s(-1.73f, 0.37f, -2.19f, 0.64f);
        h6.i(-0.18f, 0.11f, -0.33f, 0.2f, -0.5f, 0.27f);
        h6.i(-0.38f, 0.13f, -0.65f, 0.45f, -0.65f, 0.85f);
        h6.w(0.12f);
        h6.i(0.0f, 0.67f, 0.66f, 1.13f, 1.3f, 0.91f);
        h6.i(0.37f, -0.13f, 0.65f, -0.3f, 0.89f, -0.44f);
        h6.i(0.37f, -0.22f, 0.6f, -0.35f, 1.15f, -0.35f);
        h6.i(0.55f, 0.0f, 0.78f, 0.13f, 1.15f, 0.36f);
        h6.i(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        h6.s(1.73f, -0.37f, 2.19f, -0.64f);
        h6.i(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        h6.i(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        h6.i(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        h6.s(1.72f, -0.37f, 2.18f, -0.64f);
        h6.i(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        h6.i(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        h6.i(0.23f, 0.14f, 0.51f, 0.31f, 0.88f, 0.44f);
        h6.i(0.63f, 0.22f, 1.3f, -0.24f, 1.3f, -0.91f);
        h6.w(-0.12f);
        h6.i(0.0f, -0.41f, -0.27f, -0.73f, -0.65f, -0.86f);
        h6.e();
        h6.q(3.11f, 16.35f);
        h6.i(0.47f, -0.13f, 0.81f, -0.33f, 1.09f, -0.49f);
        h6.i(0.37f, -0.23f, 0.6f, -0.36f, 1.15f, -0.36f);
        h6.i(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        h6.i(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        h6.s(1.73f, -0.37f, 2.18f, -0.64f);
        h6.i(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        h6.i(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        h6.i(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        h6.s(1.73f, -0.37f, 2.18f, -0.64f);
        h6.i(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        h6.i(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        h6.i(0.23f, 0.14f, 0.5f, 0.3f, 0.85f, 0.43f);
        h6.i(0.63f, 0.23f, 1.31f, -0.24f, 1.31f, -0.91f);
        h6.w(-0.12f);
        h6.i(0.0f, -0.4f, -0.27f, -0.72f, -0.64f, -0.86f);
        h6.i(-0.17f, -0.06f, -0.32f, -0.15f, -0.51f, -0.26f);
        h6.i(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        h6.s(-1.73f, 0.37f, -2.18f, 0.64f);
        h6.i(-0.37f, 0.23f, -0.6f, 0.36f, -1.15f, 0.36f);
        h6.s(-0.78f, -0.14f, -1.15f, -0.36f);
        h6.i(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        h6.s(-1.73f, 0.37f, -2.18f, 0.64f);
        h6.i(-0.37f, 0.23f, -0.59f, 0.36f, -1.15f, 0.36f);
        h6.i(-0.55f, 0.0f, -0.78f, -0.14f, -1.15f, -0.36f);
        h6.i(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        h6.s(-1.73f, 0.37f, -2.18f, 0.64f);
        h6.i(-0.18f, 0.11f, -0.33f, 0.2f, -0.5f, 0.27f);
        h6.i(-0.38f, 0.13f, -0.65f, 0.45f, -0.65f, 0.85f);
        h6.w(0.23f);
        h6.i(0.0f, 0.58f, 0.55f, 1.02f, 1.11f, 0.86f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(16.5f, 5.5f));
        arrayList.add(new u(-2.5f, 0.0f));
        arrayList.add(new q(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f));
        arrayList.add(new q(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f));
        d.a(dVar, arrayList, f10);
        e b10 = dVar.b();
        f8817t = b10;
        return b10;
    }

    public static final e B() {
        e eVar = f8818u;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Radio", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(3.24f, 6.15f);
        h6.h(2.51f, 6.43f, 2.0f, 7.17f, 2.0f, 8.0f);
        h6.w(12.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(16.0f);
        h6.i(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.o(22.0f, 8.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.o(8.3f, 6.0f);
        h6.p(7.43f, -3.0f);
        h6.i(0.46f, -0.19f, 0.68f, -0.71f, 0.49f, -1.17f);
        h6.i(-0.19f, -0.46f, -0.71f, -0.68f, -1.17f, -0.49f);
        a1.a.B(h6, 3.24f, 6.15f, 7.0f, 20.0f);
        h6.i(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        h6.s(1.34f, -3.0f, 3.0f, -3.0f);
        h6.s(3.0f, 1.34f, 3.0f, 3.0f);
        h6.s(-1.34f, 3.0f, -3.0f, 3.0f);
        a1.a.z(h6, 20.0f, 12.0f, -2.0f, -1.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.s(-1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(1.0f);
        h6.o(4.0f, 12.0f);
        h6.o(4.0f, 9.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(14.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(3.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8818u = b10;
        return b10;
    }

    public static final e C() {
        e eVar = f8819v;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.RoundaboutRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(8.0f, 21.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.p(0.0f, -5.09f);
        h6.i(0.0f, -0.98f, -0.71f, -1.8f, -1.67f, -1.97f);
        h6.h(5.44f, 12.63f, 4.0f, 10.98f, 4.0f, 9.0f);
        h6.i(0.0f, -2.21f, 1.79f, -4.0f, 4.0f, -4.0f);
        h6.i(1.98f, 0.0f, 3.63f, 1.44f, 3.94f, 3.33f);
        h6.h(12.11f, 9.29f, 12.93f, 10.0f, 13.91f, 10.0f);
        h6.p(4.26f, 0.0f);
        h6.p(-0.88f, 0.88f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.p(2.59f, -2.59f);
        h6.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        h6.p(-2.59f, -2.59f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(18.17f, 8.0f);
        h6.p(-4.25f, 0.0f);
        h6.h(13.44f, 5.16f, 10.97f, 3.0f, 8.0f, 3.0f);
        h6.h(4.69f, 3.0f, 2.0f, 5.69f, 2.0f, 9.0f);
        h6.i(0.0f, 2.97f, 2.16f, 5.44f, 5.0f, 5.92f);
        h6.o(7.0f, 20.0f);
        h6.h(7.0f, 20.55f, 7.45f, 21.0f, 8.0f, 21.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8819v = b10;
        return b10;
    }

    public static final e D() {
        e eVar = f8800b;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("AutoMirrored.Rounded.Send", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(3.4f, 20.4f, 17.45f, -7.48f);
        e10.i(0.81f, -0.35f, 0.81f, -1.49f, 0.0f, -1.84f);
        e10.o(3.4f, 3.6f);
        e10.i(-0.66f, -0.29f, -1.39f, 0.2f, -1.39f, 0.91f);
        e10.o(2.0f, 9.12f);
        e10.i(0.0f, 0.5f, 0.37f, 0.93f, 0.87f, 0.99f);
        e10.o(17.0f, 12.0f);
        e10.o(2.87f, 13.88f);
        e10.i(-0.5f, 0.07f, -0.87f, 0.5f, -0.87f, 1.0f);
        e10.p(0.01f, 4.61f);
        e10.i(0.0f, 0.71f, 0.73f, 1.2f, 1.39f, 0.91f);
        e10.e();
        d.a(dVar, e10.P, q0Var);
        e b10 = dVar.b();
        f8800b = b10;
        return b10;
    }

    public static final e E() {
        e eVar = f8820w;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.SetMeal", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(20.3f, 17.6f, 3.83f, 18.46f);
        i11.i(-0.41f, 0.02f, -0.77f, -0.3f, -0.79f, -0.71f);
        i11.p(0.0f, 0.0f);
        i11.i(-0.02f, -0.41f, 0.3f, -0.77f, 0.71f, -0.79f);
        i11.p(16.48f, -0.86f);
        i11.i(0.41f, -0.02f, 0.77f, 0.3f, 0.79f, 0.71f);
        i11.w(0.0f);
        i11.h(21.04f, 17.22f, 20.72f, 17.58f, 20.3f, 17.6f);
        i11.e();
        i11.q(20.25f, 19.48f);
        i11.l(3.75f);
        i11.h(3.34f, 19.48f, 3.0f, 19.82f, 3.0f, 20.23f);
        i11.p(0.0f, 0.0f);
        i11.i(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        i11.m(16.5f);
        i11.i(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        i11.p(0.0f, 0.0f);
        i11.h(21.0f, 19.82f, 20.66f, 19.48f, 20.25f, 19.48f);
        i11.e();
        i11.q(22.0f, 5.0f);
        i11.w(7.0f);
        i11.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        i11.l(4.0f);
        i11.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        i11.v(5.0f);
        i11.i(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        i11.m(16.0f);
        i11.h(21.1f, 3.0f, 22.0f, 3.9f, 22.0f, 5.0f);
        i11.e();
        i11.q(19.12f, 6.09f);
        i11.i(-1.25f, 0.27f, -2.19f, 1.11f, -2.33f, 2.14f);
        i11.h(16.15f, 7.5f, 14.06f, 5.5f, 10.25f, 5.5f);
        i11.i(-3.44f, 0.0f, -5.48f, 1.63f, -6.31f, 2.49f);
        i11.i(-0.28f, 0.29f, -0.28f, 0.74f, 0.0f, 1.03f);
        i11.i(0.83f, 0.86f, 2.87f, 2.49f, 6.31f, 2.49f);
        i11.i(3.81f, 0.0f, 5.9f, -2.0f, 6.54f, -2.73f);
        i11.i(0.14f, 1.02f, 1.08f, 1.86f, 2.33f, 2.14f);
        i11.i(0.46f, 0.1f, 0.88f, -0.28f, 0.88f, -0.74f);
        i11.v(6.84f);
        i11.h(20.0f, 6.37f, 19.57f, 5.99f, 19.12f, 6.09f);
        i11.e();
        d.a(dVar, i11.P, q0Var);
        e b10 = dVar.b();
        f8820w = b10;
        return b10;
    }

    public static final long F(long j7) {
        return f2.e.m(j7 / 1000, 0L, 4294967295L);
    }

    public static final String G(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            sb2.append("0123456789abcdef".charAt((b10 >> 4) & 15));
            sb2.append("0123456789abcdef".charAt(b10 & 15));
        }
        return sb2.toString();
    }

    public static int H(double d10) {
        if (!Double.isNaN(d10)) {
            if (d10 > 2.147483647E9d) {
                return Integer.MAX_VALUE;
            }
            if (d10 < -2.147483648E9d) {
                return Integer.MIN_VALUE;
            }
            return (int) Math.round(d10);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static int I(float f10) {
        if (!Float.isNaN(f10)) {
            return Math.round(f10);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static long J(double d10) {
        if (!Double.isNaN(d10)) {
            return Math.round(d10);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static final byte[] K(String str) {
        j.f("s", str);
        if (str.length() % 2 != 0) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            int f10 = f(str.charAt(i11));
            int f11 = f(str.charAt(i11 + 1));
            if (f10 < 0 || f11 < 0) {
                return null;
            }
            bArr[i10] = (byte) (f11 | (f10 << 4));
        }
        return bArr;
    }

    public static final UUID L(byte[] bArr) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        return new UUID(wrap.getLong(), wrap.getLong());
    }

    public static void a(Throwable th, Throwable th2) {
        boolean z3;
        j.f("<this>", th);
        j.f("exception", th2);
        if (th != th2) {
            Integer num = m8.a.f6661a;
            if (num != null && num.intValue() < 19) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                th.addSuppressed(th2);
                return;
            }
            Method method = l8.a.f6250a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static double b(double d10) {
        double d11 = a.f8797c;
        if (d10 >= d11) {
            if (d10 > a.e) {
                if (d10 > a.f8798d) {
                    return Math.log(d10) + a.f8795a;
                }
                double d12 = d10 * 2;
                return Math.log((1 / d12) + d12);
            }
            return Math.log(Math.sqrt((d10 * d10) + 1) + d10);
        }
        if (d10 <= (-d11)) {
            return -b(-d10);
        }
        if (Math.abs(d10) >= a.f8796b) {
            return d10 - (((d10 * d10) * d10) / 6);
        }
        return d10;
    }

    public static double c(double d10) {
        if (Math.abs(d10) < a.f8797c) {
            if (Math.abs(d10) > a.f8796b) {
                return (((d10 * d10) * d10) / 3) + d10;
            }
            return d10;
        }
        double d11 = 1;
        return Math.log((d11 + d10) / (d11 - d10)) / 2;
    }

    public static final void d(int i10, int i11) {
        if (i10 <= i11) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is greater than size (" + i11 + ").");
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [f0.n, java.lang.Object] */
    public static n e(n... nVarArr) {
        List asList = Arrays.asList(nVarArr);
        if (asList.isEmpty()) {
            return new Object();
        }
        if (asList.size() == 1) {
            return (n) asList.get(0);
        }
        return new o(asList);
    }

    public static final int f(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' <= c10 && c10 < 'G') {
            return c10 - '7';
        }
        return -1;
    }

    public static final e g() {
        e eVar = f8801c;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.AccountTree", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 d10 = e2.a.d(17.0f, 11.0f, 3.0f);
        d10.i(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.v(5.0f);
        d10.i(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        d10.m(-3.0f);
        d10.i(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d10.w(1.0f);
        d10.l(9.01f);
        d10.v(5.0f);
        d10.i(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        d10.l(4.0f);
        d10.h(2.9f, 3.0f, 2.0f, 3.9f, 2.0f, 5.0f);
        d10.w(4.0f);
        d10.i(0.0f, 1.11f, 0.9f, 2.0f, 2.0f, 2.0f);
        d10.m(3.0f);
        d10.i(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.v(8.0f);
        d10.l(11.0f);
        d10.w(7.01f);
        d10.i(0.0f, 1.65f, 1.34f, 2.99f, 2.99f, 2.99f);
        d10.l(15.0f);
        d10.w(1.0f);
        d10.i(0.0f, 1.11f, 0.9f, 2.0f, 2.0f, 2.0f);
        d10.m(3.0f);
        d10.i(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.w(-4.0f);
        d10.i(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        d10.m(-3.0f);
        d10.i(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d10.w(1.0f);
        d10.m(-1.01f);
        d10.h(13.45f, 16.0f, 13.0f, 15.55f, 13.0f, 15.01f);
        d10.v(8.0f);
        d10.m(2.0f);
        d10.w(1.0f);
        d10.h(15.0f, 10.1f, 15.9f, 11.0f, 17.0f, 11.0f);
        d10.e();
        d.a(dVar, d10.P, q0Var);
        e b10 = dVar.b();
        f8801c = b10;
        return b10;
    }

    public static final e h() {
        e eVar = f8802d;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(13.0f, 19.0f);
        i1Var.v(7.83f);
        i1Var.p(4.88f, 4.88f);
        i1Var.i(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.p(-6.59f, -6.59f);
        i1Var.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i1Var.p(-6.6f, 6.58f);
        i1Var.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i1Var.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i1Var.o(11.0f, 7.83f);
        i1Var.v(19.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.s(1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f8802d = b10;
        return b10;
    }

    public static final e i() {
        e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Bed", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(21.0f, 10.78f);
        i1Var.v(8.0f);
        i1Var.i(0.0f, -1.65f, -1.35f, -3.0f, -3.0f, -3.0f);
        i1Var.m(-4.0f);
        i1Var.i(-0.77f, 0.0f, -1.47f, 0.3f, -2.0f, 0.78f);
        i1Var.h(11.47f, 5.3f, 10.77f, 5.0f, 10.0f, 5.0f);
        i1Var.l(6.0f);
        i1Var.h(4.35f, 5.0f, 3.0f, 6.35f, 3.0f, 8.0f);
        i1Var.w(2.78f);
        i1Var.h(2.39f, 11.33f, 2.0f, 12.12f, 2.0f, 13.0f);
        i1Var.w(5.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-1.0f);
        i1Var.m(16.0f);
        i1Var.w(1.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-5.0f);
        i1Var.h(22.0f, 12.12f, 21.61f, 11.33f, 21.0f, 10.78f);
        a1.a.t(i1Var, 14.0f, 7.0f, 4.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.m(-6.0f);
        i1Var.v(8.0f);
        i1Var.h(13.0f, 7.45f, 13.45f, 7.0f, 14.0f, 7.0f);
        i1Var.e();
        i1Var.q(5.0f, 8.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(4.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.l(5.0f);
        i1Var.v(8.0f);
        i1Var.e();
        i1Var.q(4.0f, 15.0f);
        i1Var.w(-2.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(14.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.l(4.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final e j() {
        e eVar = f8803f;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.BrightnessLow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(20.0f, 15.31f, 1.9f, -1.9f);
        e10.i(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        e10.o(20.0f, 8.69f);
        e10.v(6.0f);
        e10.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        e10.m(-2.69f);
        e10.p(-1.9f, -1.9f);
        e10.i(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        e10.o(8.69f, 4.0f);
        e10.l(6.0f);
        e10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        e10.w(2.69f);
        e10.p(-1.9f, 1.9f);
        e10.i(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        e10.p(1.9f, 1.9f);
        e10.v(18.0f);
        e10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        e10.m(2.69f);
        e10.p(1.9f, 1.9f);
        e10.i(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0.0f);
        e10.p(1.9f, -1.9f);
        e10.l(18.0f);
        e10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        e10.w(-2.69f);
        e10.e();
        e10.q(12.0f, 18.0f);
        e10.i(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        e10.s(2.69f, -6.0f, 6.0f, -6.0f);
        e10.s(6.0f, 2.69f, 6.0f, 6.0f);
        e10.s(-2.69f, 6.0f, -6.0f, 6.0f);
        e10.e();
        d.a(dVar, e10.P, q0Var);
        e b10 = dVar.b();
        f8803f = b10;
        return b10;
    }

    public static final byte[] k(UUID uuid) {
        j.f("<this>", uuid);
        byte[] array = ByteBuffer.allocate(16).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
        j.e("array(...)", array);
        return array;
    }

    public static final long l(long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final e m() {
        e eVar = f8799a;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("AutoMirrored.Rounded.Chat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(20.0f, 2.0f, 4.0f, 2.0f);
        i11.i(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        i11.o(2.0f, 22.0f);
        i11.p(4.0f, -4.0f);
        i11.m(14.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.o(22.0f, 4.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.t(i11, 7.0f, 9.0f, 10.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.s(-0.45f, 1.0f, -1.0f, 1.0f);
        i11.o(7.0f, 11.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.s(0.45f, -1.0f, 1.0f, -1.0f);
        a1.a.u(i11, 13.0f, 14.0f, 7.0f, 14.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.s(0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(6.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.s(-0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.u(i11, 17.0f, 8.0f, 7.0f, 8.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.s(0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(10.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.s(-0.45f, 1.0f, -1.0f, 1.0f);
        i11.e();
        d.a(dVar, i11.P, q0Var);
        e b10 = dVar.b();
        f8799a = b10;
        return b10;
    }

    public static final e n() {
        e eVar = f8804g;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Checklist", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(22.0f, 8.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-7.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.s(0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(7.0f);
        h6.h(21.55f, 9.0f, 22.0f, 8.55f, 22.0f, 8.0f);
        h6.e();
        h6.q(13.0f, 16.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(7.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-7.0f);
        h6.h(13.45f, 15.0f, 13.0f, 15.45f, 13.0f, 16.0f);
        h6.e();
        h6.q(10.47f, 4.63f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(-4.23f, 4.25f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.42f, 0.0f);
        h6.o(2.7f, 8.16f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.p(1.42f, 1.42f);
        h6.p(3.54f, -3.54f);
        h6.h(9.45f, 4.25f, 10.09f, 4.25f, 10.47f, 4.63f);
        h6.e();
        h6.q(10.48f, 12.64f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(-4.23f, 4.25f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.42f, 0.0f);
        h6.o(2.7f, 16.16f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.s(1.02f, -0.39f, 1.41f, 0.0f);
        h6.p(1.42f, 1.42f);
        h6.p(3.54f, -3.54f);
        h6.h(9.45f, 12.25f, 10.09f, 12.25f, 10.48f, 12.64f);
        h6.o(10.48f, 12.64f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8804g = b10;
        return b10;
    }

    public static final e o() {
        e eVar = f8805h;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Contrast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 22.0f);
        h6.i(5.52f, 0.0f, 10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        h6.r(2.0f, 6.48f, 2.0f, 12.0f);
        h6.r(6.48f, 22.0f, 12.0f, 22.0f);
        h6.e();
        h6.q(13.0f, 4.07f);
        h6.i(3.94f, 0.49f, 7.0f, 3.85f, 7.0f, 7.93f);
        h6.s(-3.05f, 7.44f, -7.0f, 7.93f);
        h6.v(4.07f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8805h = b10;
        return b10;
    }

    public static final e p() {
        e eVar = f8806i;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(6.0f, 19.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(8.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.v(9.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.l(8.0f);
        h6.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        h6.w(10.0f);
        h6.e();
        h6.q(18.0f, 4.0f);
        h6.m(-2.5f);
        h6.p(-0.71f, -0.71f);
        h6.i(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f);
        h6.l(9.91f);
        h6.i(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
        h6.o(8.5f, 4.0f);
        h6.l(6.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.s(0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(12.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8806i = b10;
        return b10;
    }

    public static final e q() {
        e eVar = f8807j;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.DownloadForOffline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 2.0f);
        h6.h(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
        h6.s(4.49f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.49f, 10.0f, -10.0f);
        h6.r(17.51f, 2.0f, 12.0f, 2.0f);
        h6.e();
        h6.q(11.0f, 10.0f);
        h6.v(7.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(0.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(3.0f);
        h6.m(1.79f);
        h6.i(0.45f, 0.0f, 0.67f, 0.54f, 0.35f, 0.85f);
        h6.p(-2.79f, 2.79f);
        h6.i(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0.0f);
        h6.p(-2.79f, -2.79f);
        h6.h(8.54f, 10.54f, 8.76f, 10.0f, 9.21f, 10.0f);
        h6.l(11.0f);
        h6.e();
        h6.q(16.0f, 17.0f);
        h6.l(8.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.w(0.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(8.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(0.0f);
        h6.h(17.0f, 16.55f, 16.55f, 17.0f, 16.0f, 17.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8807j = b10;
        return b10;
    }

    public static final e r() {
        e eVar = f8808k;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.FamilyRestroom", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(16.0f, 4.0f);
        h6.i(0.0f, -1.11f, 0.89f, -2.0f, 2.0f, -2.0f);
        h6.s(2.0f, 0.89f, 2.0f, 2.0f);
        h6.s(-0.89f, 2.0f, -2.0f, 2.0f);
        h6.r(16.0f, 5.11f, 16.0f, 4.0f);
        h6.e();
        h6.q(20.0f, 21.0f);
        h6.w(-5.0f);
        h6.m(1.11f);
        h6.i(0.68f, 0.0f, 1.16f, -0.67f, 0.95f, -1.32f);
        h6.p(-2.1f, -6.31f);
        h6.h(19.68f, 7.55f, 18.92f, 7.0f, 18.06f, 7.0f);
        h6.m(-0.12f);
        h6.i(-0.86f, 0.0f, -1.63f, 0.55f, -1.9f, 1.37f);
        h6.p(-0.86f, 2.58f);
        h6.h(16.26f, 11.55f, 17.0f, 12.68f, 17.0f, 14.0f);
        h6.w(8.0f);
        h6.m(2.0f);
        h6.h(19.55f, 22.0f, 20.0f, 21.55f, 20.0f, 21.0f);
        h6.e();
        h6.q(12.5f, 11.5f);
        h6.i(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        h6.s(-0.67f, -1.5f, -1.5f, -1.5f);
        h6.r(11.0f, 9.17f, 11.0f, 10.0f);
        h6.r(11.67f, 11.5f, 12.5f, 11.5f);
        h6.e();
        h6.q(5.5f, 6.0f);
        h6.i(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        h6.s(-0.89f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.89f, -2.0f, 2.0f);
        h6.r(4.39f, 6.0f, 5.5f, 6.0f);
        h6.e();
        h6.q(7.5f, 21.0f);
        h6.w(-6.0f);
        h6.l(8.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.v(9.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.l(4.0f);
        h6.h(2.9f, 7.0f, 2.0f, 7.9f, 2.0f, 9.0f);
        h6.w(5.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(0.5f);
        h6.w(6.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(2.0f);
        h6.h(7.05f, 22.0f, 7.5f, 21.55f, 7.5f, 21.0f);
        h6.e();
        h6.q(10.0f, 14.0f);
        h6.w(3.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(0.0f);
        h6.w(3.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(1.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-3.0f);
        h6.m(0.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-3.0f);
        h6.i(0.0f, -0.82f, -0.68f, -1.5f, -1.5f, -1.5f);
        h6.m(-2.0f);
        h6.h(10.68f, 12.5f, 10.0f, 13.18f, 10.0f, 14.0f);
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8808k = b10;
        return b10;
    }

    public static final e s() {
        e eVar = f8809l;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.FlashlightOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(6.0f, 4.0f));
        arrayList.add(new y(1.0f));
        arrayList.add(new k3.s(12.0f));
        arrayList.add(new z(4.0f));
        arrayList.add(new r(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f));
        arrayList.add(new k(8.0f));
        arrayList.add(new k3.j(6.9f, 2.0f, 6.0f, 2.9f, 6.0f, 4.0f));
        arrayList.add(i.f5820c);
        d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        i1 i1Var = new i1(3);
        i1Var.q(6.0f, 7.0f);
        i1Var.w(1.0f);
        i1Var.p(2.0f, 3.0f);
        i1Var.w(9.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(4.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.w(-9.0f);
        i1Var.p(2.0f, -3.0f);
        i1Var.v(7.0f);
        i1Var.l(6.0f);
        i1Var.e();
        i1Var.q(12.0f, 15.5f);
        i1Var.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        i1Var.s(0.67f, -1.5f, 1.5f, -1.5f);
        i1Var.s(1.5f, 0.67f, 1.5f, 1.5f);
        i1Var.r(12.83f, 15.5f, 12.0f, 15.5f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var2);
        e b10 = dVar.b();
        f8809l = b10;
        return b10;
    }

    public static final e t() {
        e eVar = f8810m;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Grass", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(15.64f, 11.02f);
        h6.i(0.55f, -1.47f, 1.43f, -2.78f, 2.56f, -3.83f);
        h6.i(0.38f, -0.36f, 0.04f, -1.0f, -0.46f, -0.85f);
        h6.i(-3.32f, 0.98f, -5.75f, 4.05f, -5.74f, 7.69f);
        h6.i(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        h6.h(12.95f, 12.75f, 14.2f, 11.72f, 15.64f, 11.02f);
        h6.e();
        h6.q(11.42f, 8.85f);
        h6.i(-0.6f, -1.56f, -1.63f, -2.91f, -2.96f, -3.87f);
        h6.h(8.04f, 4.68f, 7.5f, 5.17f, 7.74f, 5.63f);
        h6.h(8.54f, 7.15f, 9.0f, 8.88f, 9.0f, 10.71f);
        h6.i(0.0f, 0.21f, -0.03f, 0.41f, -0.04f, 0.61f);
        h6.i(0.43f, 0.24f, 0.83f, 0.52f, 1.22f, 0.82f);
        h6.h(10.39f, 10.96f, 10.83f, 9.85f, 11.42f, 8.85f);
        h6.e();
        h6.q(12.0f, 20.0f);
        h6.l(3.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(4.75f);
        h6.i(-0.57f, -2.19f, -2.04f, -4.02f, -4.0f, -5.06f);
        h6.p(0.0f, 0.0f);
        h6.i(-0.16f, -0.08f, -0.26f, -0.25f, -0.26f, -0.44f);
        h6.i(0.0f, -0.27f, 0.22f, -0.49f, 0.49f, -0.5f);
        h6.i(0.01f, 0.0f, 0.02f, 0.0f, 0.02f, 0.0f);
        h6.h(8.42f, 12.0f, 12.0f, 15.58f, 12.0f, 20.0f);
        a1.a.u(h6, 20.26f, 12.94f, 20.26f, 12.94f);
        h6.i(-1.96f, 1.04f, -3.44f, 2.87f, -4.0f, 5.06f);
        h6.l(21.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.s(-0.45f, 1.0f, -1.0f, 1.0f);
        h6.m(-5.0f);
        h6.m(-2.0f);
        h6.i(0.0f, -0.68f, -0.07f, -1.35f, -0.2f, -2.0f);
        h6.i(-0.15f, -0.72f, -0.38f, -1.42f, -0.67f, -2.07f);
        h6.h(14.52f, 13.58f, 17.07f, 12.0f, 20.0f, 12.0f);
        h6.i(0.01f, 0.0f, 0.02f, 0.0f, 0.02f, 0.0f);
        h6.i(0.27f, 0.0f, 0.49f, 0.23f, 0.49f, 0.5f);
        h6.h(20.52f, 12.69f, 20.41f, 12.85f, 20.26f, 12.94f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8810m = b10;
        return b10;
    }

    public static final e u() {
        e eVar = f8811n;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.HistoryEdu", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(9.0f, 5.0f);
        i1Var.w(0.38f);
        i1Var.i(-0.83f, -0.33f, -1.72f, -0.5f, -2.61f, -0.5f);
        i1Var.i(-1.42f, 0.0f, -2.84f, 0.43f, -4.05f, 1.29f);
        i1Var.h(1.83f, 6.53f, 1.77f, 7.26f, 2.21f, 7.7f);
        i1Var.p(2.57f, 2.57f);
        i1Var.m(1.11f);
        i1Var.w(1.11f);
        i1Var.i(0.86f, 0.86f, 1.98f, 1.31f, 3.11f, 1.36f);
        i1Var.v(15.0f);
        i1Var.l(7.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(10.0f);
        i1Var.i(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(10.0f);
        i1Var.h(9.45f, 4.0f, 9.0f, 4.45f, 9.0f, 5.0f);
        i1Var.e();
        i1Var.q(7.89f, 10.41f);
        i1Var.v(8.26f);
        i1Var.l(5.61f);
        i1Var.o(4.57f, 7.22f);
        i1Var.h(5.14f, 7.0f, 5.76f, 6.88f, 6.39f, 6.88f);
        i1Var.i(1.34f, 0.0f, 2.59f, 0.52f, 3.54f, 1.46f);
        i1Var.p(1.41f, 1.41f);
        i1Var.p(-0.2f, 0.2f);
        i1Var.i(-0.51f, 0.51f, -1.19f, 0.8f, -1.92f, 0.8f);
        i1Var.h(8.75f, 10.75f, 8.29f, 10.63f, 7.89f, 10.41f);
        i1Var.e();
        i1Var.q(19.0f, 17.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.s(-1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.w(-1.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(-5.0f);
        i1Var.w(-2.59f);
        i1Var.i(0.57f, -0.23f, 1.1f, -0.57f, 1.56f, -1.03f);
        i1Var.p(0.2f, -0.2f);
        i1Var.o(15.59f, 14.0f);
        i1Var.l(17.0f);
        i1Var.w(-1.41f);
        i1Var.p(-6.0f, -5.97f);
        i1Var.v(6.0f);
        i1Var.m(8.0f);
        i1Var.v(17.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f8811n = b10;
        return b10;
    }

    public static final e v() {
        e eVar = f8812o;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Landscape", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(13.2f, 7.07f, 10.25f, 11.0f);
        i11.p(2.25f, 3.0f);
        i11.i(0.33f, 0.44f, 0.24f, 1.07f, -0.2f, 1.4f);
        i11.i(-0.44f, 0.33f, -1.07f, 0.25f, -1.4f, -0.2f);
        i11.i(-1.05f, -1.4f, -2.31f, -3.07f, -3.1f, -4.14f);
        i11.i(-0.4f, -0.53f, -1.2f, -0.53f, -1.6f, 0.0f);
        i11.p(-4.0f, 5.33f);
        i11.i(-0.49f, 0.67f, -0.02f, 1.61f, 0.8f, 1.61f);
        i11.m(18.0f);
        i11.i(0.82f, 0.0f, 1.29f, -0.94f, 0.8f, -1.6f);
        i11.p(-7.0f, -9.33f);
        i11.i(-0.4f, -0.54f, -1.2f, -0.54f, -1.6f, 0.0f);
        i11.e();
        d.a(dVar, i11.P, q0Var);
        e b10 = dVar.b();
        f8812o = b10;
        return b10;
    }

    public static final e w() {
        e eVar = f8813p;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.LocationOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(2.71f, 3.56f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(2.47f, 2.47f);
        h6.h(5.07f, 7.95f, 5.0f, 8.47f, 5.0f, 9.0f);
        h6.i(0.0f, 4.17f, 4.42f, 9.92f, 6.23f, 12.11f);
        h6.i(0.4f, 0.48f, 1.13f, 0.48f, 1.53f, 0.0f);
        h6.i(0.65f, -0.78f, 1.62f, -2.01f, 2.61f, -3.46f);
        h6.p(2.65f, 2.65f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        h6.o(4.12f, 3.56f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.e();
        h6.q(12.0f, 2.0f);
        h6.i(-1.84f, 0.0f, -3.5f, 0.71f, -4.75f, 1.86f);
        h6.p(3.19f, 3.19f);
        h6.i(0.43f, -0.34f, 0.97f, -0.55f, 1.56f, -0.55f);
        h6.i(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        h6.i(0.0f, 0.59f, -0.21f, 1.13f, -0.56f, 1.56f);
        h6.p(3.55f, 3.55f);
        h6.h(18.37f, 12.36f, 19.0f, 10.57f, 19.0f, 9.0f);
        h6.i(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8813p = b10;
        return b10;
    }

    public static final e x() {
        e eVar = f8814q;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.MedicalInformation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 7.0f);
        i1Var.m(-5.0f);
        i1Var.v(4.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.m(-2.0f);
        i1Var.h(9.9f, 2.0f, 9.0f, 2.9f, 9.0f, 4.0f);
        i1Var.w(3.0f);
        i1Var.l(4.0f);
        i1Var.h(2.9f, 7.0f, 2.0f, 7.9f, 2.0f, 9.0f);
        i1Var.w(11.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(16.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(9.0f);
        i1Var.h(22.0f, 7.9f, 21.1f, 7.0f, 20.0f, 7.0f);
        a1.a.z(i1Var, 11.0f, 4.0f, 2.0f, 5.0f);
        i1Var.m(-2.0f);
        i1Var.v(4.0f);
        i1Var.e();
        i1Var.q(7.0f, 16.0f);
        i1Var.l(6.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.s(0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(1.0f);
        i1Var.w(-1.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.s(1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(1.0f);
        i1Var.m(1.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.s(-0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.l(9.0f);
        i1Var.w(1.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.s(-1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.v(16.0f);
        i1Var.e();
        i1Var.q(13.75f, 14.5f);
        i1Var.i(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        i1Var.r(13.34f, 13.0f, 13.75f, 13.0f);
        i1Var.m(4.5f);
        i1Var.i(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        i1Var.s(-0.34f, 0.75f, -0.75f, 0.75f);
        i1Var.l(13.75f);
        i1Var.e();
        i1Var.q(13.75f, 17.5f);
        i1Var.i(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        i1Var.r(13.34f, 16.0f, 13.75f, 16.0f);
        i1Var.m(2.5f);
        i1Var.i(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        i1Var.s(-0.34f, 0.75f, -0.75f, 0.75f);
        i1Var.l(13.75f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f8814q = b10;
        return b10;
    }

    public static final e y() {
        e eVar = f8815r;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Navigation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(12.93f, 4.26f, 6.15f, 14.99f);
        e10.i(0.34f, 0.83f, -0.51f, 1.66f, -1.33f, 1.29f);
        e10.p(-5.34f, -2.36f);
        e10.i(-0.26f, -0.11f, -0.55f, -0.11f, -0.81f, 0.0f);
        e10.p(-5.34f, 2.36f);
        e10.i(-0.82f, 0.36f, -1.67f, -0.46f, -1.33f, -1.29f);
        e10.p(6.15f, -14.99f);
        e10.i(0.33f, -0.83f, 1.51f, -0.83f, 1.85f, 0.0f);
        e10.e();
        d.a(dVar, e10.P, q0Var);
        e b10 = dVar.b();
        f8815r = b10;
        return b10;
    }

    public static final e z() {
        e eVar = f8816s;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(8.0f, 19.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.o(10.0f, 7.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.9f, -2.0f, 2.0f);
        h6.w(10.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.e();
        h6.q(14.0f, 7.0f);
        h6.w(10.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.s(2.0f, -0.9f, 2.0f, -2.0f);
        h6.o(18.0f, 7.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.9f, -2.0f, 2.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8816s = b10;
        return b10;
    }
}
