package d8;

import android.util.Range;
import android.view.View;
import androidx.lifecycle.s0;
import b1.e2;
import com.oxprobabillity.hardtack.i1;
import f0.j0;
import f0.x2;
import f3.q0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import s1.m0;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f2928a;

    /* renamed from: b, reason: collision with root package name */
    public static e2 f2929b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f2930c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f2931d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f2932f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f2933g;

    /* renamed from: h, reason: collision with root package name */
    public static k3.e f2934h;

    /* renamed from: i, reason: collision with root package name */
    public static k3.e f2935i;

    /* renamed from: j, reason: collision with root package name */
    public static k3.e f2936j;

    /* renamed from: k, reason: collision with root package name */
    public static k3.e f2937k;

    /* renamed from: l, reason: collision with root package name */
    public static k3.e f2938l;

    /* renamed from: m, reason: collision with root package name */
    public static k3.e f2939m;

    /* renamed from: n, reason: collision with root package name */
    public static k3.e f2940n;

    /* renamed from: o, reason: collision with root package name */
    public static k3.e f2941o;

    /* renamed from: p, reason: collision with root package name */
    public static k3.e f2942p;

    /* renamed from: q, reason: collision with root package name */
    public static k3.e f2943q;

    /* renamed from: r, reason: collision with root package name */
    public static k3.e f2944r;

    /* renamed from: s, reason: collision with root package name */
    public static k3.e f2945s;

    /* renamed from: t, reason: collision with root package name */
    public static k3.e f2946t;

    /* renamed from: u, reason: collision with root package name */
    public static k3.e f2947u;

    /* renamed from: v, reason: collision with root package name */
    public static k3.e f2948v;

    public static LinkedHashSet A(Set set, Object obj) {
        s8.j.f("<this>", set);
        LinkedHashSet linkedHashSet = new LinkedHashSet(c0.G(set.size()));
        boolean z3 = false;
        for (Object obj2 : set) {
            boolean z10 = true;
            if (!z3 && s8.j.b(obj2, obj)) {
                z3 = true;
                z10 = false;
            }
            if (z10) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set B(Set set, Iterable iterable) {
        s8.j.f("<this>", set);
        Collection<?> X = t.X(iterable);
        if (X.isEmpty()) {
            return o.K0(set);
        }
        if (X instanceof Set) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj : set) {
                if (!((Set) X).contains(obj)) {
                    linkedHashSet.add(obj);
                }
            }
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(set);
        linkedHashSet2.removeAll(X);
        return linkedHashSet2;
    }

    public static LinkedHashSet C(Set set, Iterable iterable) {
        Integer num;
        int size;
        s8.j.f("<this>", set);
        s8.j.f("elements", iterable);
        if (iterable instanceof Collection) {
            num = Integer.valueOf(((Collection) iterable).size());
        } else {
            num = null;
        }
        if (num != null) {
            size = set.size() + num.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(c0.G(size));
        linkedHashSet.addAll(set);
        t.W(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet D(Set set, Object obj) {
        s8.j.f("<this>", set);
        LinkedHashSet linkedHashSet = new LinkedHashSet(c0.G(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static Set E(Object obj) {
        Set singleton = Collections.singleton(obj);
        s8.j.e("singleton(...)", singleton);
        return singleton;
    }

    public static final void F(f0.a0 a0Var, d6.a aVar, b0.c cVar) {
        boolean z3;
        j0.b s10;
        e2 e2Var = f2929b;
        if (e2Var != null) {
            String g5 = a0Var.g();
            s8.j.e("getCameraId(...)", g5);
            f0.c0 b10 = ((j0) e2Var.P).b(g5);
            f0.c cVar2 = new f0.c(b10.o(), f0.x.f3311a);
            z.v vVar = z.v.S;
            j0.g gVar = new j0.g(b10, null, cVar2, null, vVar, vVar, (x.a) e2Var.Q, (b2.s) e2Var.S, (x2) e2Var.R);
            synchronized (gVar.Z) {
            }
            List list = (List) aVar.Q;
            synchronized (gVar.Z) {
                gVar.W = list;
            }
            synchronized (gVar.Z) {
            }
            Range range = (Range) aVar.R;
            synchronized (gVar.Z) {
                gVar.X = range;
            }
            List list2 = (List) aVar.U;
            f2.c.q("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + list2 + ", featureGroup = " + cVar);
            synchronized (gVar.Z) {
                f0.d dVar = gVar.P;
                f0.u uVar = gVar.Y;
                dVar.d(uVar);
                f0.d dVar2 = gVar.Q;
                if (dVar2 != null) {
                    dVar2.d(uVar);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(gVar.T);
                linkedHashSet.addAll(list2);
                HashMap m10 = j0.g.m(linkedHashSet, cVar);
                try {
                    try {
                        if (gVar.Q != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        s10 = gVar.s(linkedHashSet, z3);
                        j0.g.D(m10);
                    } catch (IllegalArgumentException e10) {
                        throw new Exception(e10);
                    }
                } catch (Throwable th) {
                    j0.g.D(m10);
                    throw th;
                }
            }
            s8.j.e("simulateAddUseCases(...)", s10);
            return;
        }
        throw new IllegalStateException("mCameraUseCaseAdapterProvider must be initialized first!");
    }

    public static String G(long j7) {
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            return "CornerRadius.circular(" + ca.k.D(Float.intBitsToFloat(i10)) + ')';
        }
        return "CornerRadius.elliptical(" + ca.k.D(Float.intBitsToFloat(i10)) + ", " + ca.k.D(Float.intBitsToFloat(i11)) + ')';
    }

    public static final c8.t H(String str) {
        int i10;
        z.c.d(10);
        int length = str.length();
        if (length != 0) {
            int i11 = 0;
            char charAt = str.charAt(0);
            if (s8.j.g(charAt, 48) < 0) {
                i10 = 1;
                if (length == 1 || charAt != '+') {
                    return null;
                }
            } else {
                i10 = 0;
            }
            int i12 = 119304647;
            while (i10 < length) {
                int digit = Character.digit((int) str.charAt(i10), 10);
                if (digit >= 0) {
                    if (Integer.compareUnsigned(i11, i12) > 0) {
                        if (i12 == 119304647) {
                            i12 = Integer.divideUnsigned(-1, 10);
                            if (Integer.compareUnsigned(i11, i12) > 0) {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                    int i13 = i11 * 10;
                    int i14 = digit + i13;
                    if (Integer.compareUnsigned(i14, i13) < 0) {
                        return null;
                    }
                    i10++;
                    i11 = i14;
                } else {
                    return null;
                }
            }
            return new c8.t(i11);
        }
        return null;
    }

    public static final c8.v I(String str) {
        s8.j.f("<this>", str);
        z.c.d(10);
        int length = str.length();
        if (length != 0) {
            int i10 = 0;
            char charAt = str.charAt(0);
            if (s8.j.g(charAt, 48) < 0) {
                i10 = 1;
                if (length == 1 || charAt != '+') {
                    return null;
                }
            }
            long j7 = 10;
            long j9 = 0;
            long j10 = 512409557603043100L;
            while (i10 < length) {
                int digit = Character.digit((int) str.charAt(i10), 10);
                if (digit >= 0) {
                    if (Long.compareUnsigned(j9, j10) > 0) {
                        if (j10 == 512409557603043100L) {
                            j10 = Long.divideUnsigned(-1L, j7);
                            if (Long.compareUnsigned(j9, j10) > 0) {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                    long j11 = j9 * j7;
                    long j12 = (digit & 4294967295L) + j11;
                    if (Long.compareUnsigned(j12, j11) < 0) {
                        return null;
                    }
                    i10++;
                    j9 = j12;
                } else {
                    return null;
                }
            }
            return new c8.v(j9);
        }
        return null;
    }

    public static final void J(int i10, String str, String str2) {
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i10 + ", but was '" + str.charAt(i10) + '\'');
    }

    public static s0 a(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (Modifier.isPublic(declaredConstructor.getModifiers())) {
                try {
                    Object newInstance = declaredConstructor.newInstance(null);
                    s8.j.c(newInstance);
                    return (s0) newInstance;
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e10);
                } catch (InstantiationException e11) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e11);
                }
            }
            throw new RuntimeException("Cannot create an instance of " + cls);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        }
    }

    public static final boolean b(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final long c(long j7, boolean z3, int i10, float f10) {
        int h6;
        if ((z3 || i10 == 2 || i10 == 4 || i10 == 5) && u4.a.d(j7)) {
            h6 = u4.a.h(j7);
        } else {
            h6 = Integer.MAX_VALUE;
        }
        if (u4.a.j(j7) != h6) {
            h6 = f2.e.l(m0.o(f10), u4.a.j(j7), h6);
        }
        return f2.e.w(0, h6, 0, u4.a.g(j7));
    }

    public static final void d(long j7, byte[] bArr, int i10, int i11, int i12) {
        int i13 = 7 - i11;
        int i14 = 8 - i12;
        if (i14 > i13) {
            return;
        }
        while (true) {
            int i15 = a9.e.f268a[(int) ((j7 >> (i13 << 3)) & 255)];
            int i16 = i10 + 1;
            bArr[i10] = (byte) (i15 >> 8);
            i10 += 2;
            bArr[i16] = (byte) i15;
            if (i13 != i14) {
                i13--;
            } else {
                return;
            }
        }
    }

    public static final e6.e e(View view) {
        e6.e eVar;
        s8.j.f("<this>", view);
        while (view != null) {
            Object tag = view.getTag(2131296491);
            if (tag instanceof e6.e) {
                eVar = (e6.e) tag;
            } else {
                eVar = null;
            }
            if (eVar != null) {
                return eVar;
            }
            Object q8 = f2.f.q(view);
            if (q8 instanceof View) {
                view = (View) q8;
            } else {
                view = null;
            }
        }
        return null;
    }

    public static final k3.e f() {
        k3.e eVar = f2930c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.AllInclusive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(20.22f, 6.86f);
        h6.i(-2.0f, -0.6f, -4.06f, -0.04f, -5.39f, 1.29f);
        h6.o(12.0f, 10.66f);
        h6.o(10.48f, 12.0f);
        h6.m(0.01f);
        h6.o(7.8f, 14.39f);
        h6.i(-0.81f, 0.81f, -1.95f, 1.15f, -3.12f, 0.92f);
        h6.i(-1.25f, -0.25f, -2.28f, -1.25f, -2.57f, -2.49f);
        h6.i(-0.52f, -2.23f, 1.16f, -4.2f, 3.29f, -4.2f);
        h6.i(0.91f, 0.0f, 1.76f, 0.35f, 2.44f, 1.03f);
        h6.p(0.47f, 0.41f);
        h6.i(0.38f, 0.34f, 0.95f, 0.34f, 1.33f, 0.0f);
        h6.i(0.45f, -0.4f, 0.45f, -1.1f, 0.0f, -1.5f);
        h6.p(-0.42f, -0.36f);
        h6.h(8.2f, 7.18f, 6.84f, 6.62f, 5.4f, 6.62f);
        h6.h(2.42f, 6.62f, 0.0f, 9.04f, 0.0f, 12.0f);
        h6.s(2.42f, 5.38f, 5.4f, 5.38f);
        h6.i(1.44f, 0.0f, 2.8f, -0.56f, 3.77f, -1.53f);
        h6.p(2.83f, -2.5f);
        h6.p(0.01f, 0.01f);
        h6.o(13.52f, 12.0f);
        h6.m(-0.01f);
        h6.p(2.69f, -2.39f);
        h6.i(0.81f, -0.81f, 1.95f, -1.15f, 3.12f, -0.92f);
        h6.i(1.25f, 0.25f, 2.28f, 1.25f, 2.57f, 2.49f);
        h6.i(0.52f, 2.23f, -1.16f, 4.2f, -3.29f, 4.2f);
        h6.i(-0.9f, 0.0f, -1.76f, -0.35f, -2.44f, -1.03f);
        h6.p(-0.48f, -0.42f);
        h6.i(-0.38f, -0.34f, -0.95f, -0.34f, -1.33f, 0.0f);
        h6.i(-0.45f, 0.4f, -0.45f, 1.1f, 0.0f, 1.5f);
        h6.p(0.42f, 0.37f);
        h6.i(1.02f, 1.01f, 2.37f, 1.57f, 3.82f, 1.57f);
        h6.i(3.27f, 0.0f, 5.86f, -2.9f, 5.33f, -6.25f);
        h6.i(-0.3f, -1.99f, -1.77f, -3.69f, -3.7f, -4.26f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2930c = b10;
        return b10;
    }

    public static final k3.e g() {
        k3.e eVar = f2931d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Balance", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(13.0f, 19.0f);
        i1Var.v(7.83f);
        i1Var.i(0.85f, -0.3f, 1.53f, -0.98f, 1.83f, -1.83f);
        i1Var.l(18.0f);
        i1Var.p(-2.78f, 6.49f);
        i1Var.i(-0.17f, 0.39f, -0.23f, 0.84f, -0.11f, 1.25f);
        i1Var.i(0.39f, 1.3f, 1.76f, 2.26f, 3.39f, 2.26f);
        i1Var.s(3.01f, -0.96f, 3.39f, -2.26f);
        i1Var.i(0.12f, -0.41f, 0.06f, -0.86f, -0.11f, -1.25f);
        i1Var.o(19.0f, 6.0f);
        i1Var.m(1.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.s(-0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(-5.17f);
        i1Var.h(14.42f, 2.83f, 13.31f, 2.0f, 12.0f, 2.0f);
        i1Var.r(9.58f, 2.83f, 9.17f, 4.0f);
        i1Var.o(4.0f, 4.0f);
        i1Var.h(3.45f, 4.0f, 3.0f, 4.45f, 3.0f, 5.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(1.0f);
        i1Var.p(-2.78f, 6.49f);
        i1Var.i(-0.17f, 0.39f, -0.23f, 0.84f, -0.11f, 1.25f);
        i1Var.h(2.49f, 15.04f, 3.87f, 16.0f, 5.5f, 16.0f);
        i1Var.s(3.01f, -0.96f, 3.39f, -2.26f);
        i1Var.i(0.12f, -0.41f, 0.06f, -0.86f, -0.11f, -1.25f);
        i1Var.o(6.0f, 6.0f);
        i1Var.m(3.17f);
        i1Var.i(0.3f, 0.85f, 0.98f, 1.53f, 1.83f, 1.83f);
        i1Var.v(19.0f);
        i1Var.q(11.0f, 19.0f);
        i1Var.l(3.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.s(0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(18.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.s(-0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(-8.0f);
        i1Var.q(20.37f, 13.0f);
        i1Var.m(-3.74f);
        i1Var.p(1.87f, -4.36f);
        i1Var.o(20.37f, 13.0f);
        i1Var.e();
        i1Var.q(7.37f, 13.0f);
        i1Var.l(3.63f);
        i1Var.o(5.5f, 8.64f);
        i1Var.o(7.37f, 13.0f);
        i1Var.e();
        i1Var.q(12.0f, 6.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.s(1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.h(13.0f, 5.55f, 12.55f, 6.0f, 12.0f, 6.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f2931d = b10;
        return b10;
    }

    public static final k3.e h() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Book", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(18.0f, 2.0f);
        i1Var.l(6.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(16.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(12.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(4.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.z(i1Var, 6.0f, 4.0f, 5.0f, 8.0f);
        i1Var.p(-2.5f, -1.5f);
        i1Var.o(6.0f, 12.0f);
        i1Var.v(4.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e i() {
        k3.e eVar = f2932f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Cancel", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(12.0f, 2.0f);
        h6.h(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
        h6.s(4.47f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.47f, 10.0f, -10.0f);
        h6.r(17.53f, 2.0f, 12.0f, 2.0f);
        h6.e();
        h6.q(16.3f, 16.3f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        h6.o(12.0f, 13.41f);
        h6.o(9.11f, 16.3f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.o(10.59f, 12.0f);
        h6.o(7.7f, 9.11f);
        h6.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.o(12.0f, 10.59f);
        h6.p(2.89f, -2.89f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(13.41f, 12.0f);
        h6.p(2.89f, 2.89f);
        h6.i(0.38f, 0.38f, 0.38f, 1.02f, 0.0f, 1.41f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2932f = b10;
        return b10;
    }

    public static final k3.e j() {
        k3.e eVar = f2933g;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(18.3f, 5.71f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.o(12.0f, 10.59f);
        h6.o(7.11f, 5.7f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(10.59f, 12.0f);
        h6.o(5.7f, 16.89f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.o(12.0f, 13.41f);
        h6.p(4.89f, 4.89f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        h6.o(13.41f, 12.0f);
        h6.p(4.89f, -4.89f);
        h6.i(0.38f, -0.38f, 0.38f, -1.02f, 0.0f, -1.4f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2933g = b10;
        return b10;
    }

    public static final k3.e k() {
        k3.e eVar = f2934h;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Cyclone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(12.0f, 8.0f);
        h6.i(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        h6.i(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        h6.i(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        h6.h(16.0f, 9.79f, 14.21f, 8.0f, 12.0f, 8.0f);
        h6.e();
        h6.q(12.0f, 14.0f);
        h6.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        h6.i(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        h6.s(2.0f, 0.9f, 2.0f, 2.0f);
        h6.h(14.0f, 13.1f, 13.1f, 14.0f, 12.0f, 14.0f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        i1 i11 = a1.a.i(22.0f, 6.11f, 22.0f, 6.11f);
        i11.i(0.0f, -0.46f, -0.3f, -0.86f, -0.74f, -0.97f);
        i11.h(19.23f, 4.6f, 16.03f, 4.0f, 12.0f, 4.0f);
        i11.h(9.85f, 4.0f, 7.89f, 4.86f, 6.46f, 6.24f);
        i11.i(0.1f, -0.65f, 0.28f, -1.69f, 0.62f, -2.96f);
        i11.h(7.25f, 2.64f, 6.78f, 2.0f, 6.11f, 2.0f);
        i11.m(0.0f);
        i11.h(5.66f, 2.0f, 5.26f, 2.3f, 5.14f, 2.74f);
        i11.h(4.6f, 4.77f, 4.0f, 7.97f, 4.0f, 12.0f);
        i11.i(0.0f, 2.15f, 0.86f, 4.11f, 2.24f, 5.54f);
        i11.i(-0.65f, -0.1f, -1.69f, -0.28f, -2.96f, -0.62f);
        i11.h(2.64f, 16.75f, 2.0f, 17.22f, 2.0f, 17.89f);
        i11.w(0.0f);
        i11.i(0.0f, 0.46f, 0.3f, 0.86f, 0.74f, 0.97f);
        i11.h(4.77f, 19.4f, 7.97f, 20.0f, 12.0f, 20.0f);
        i11.i(2.15f, 0.0f, 4.11f, -0.86f, 5.54f, -2.24f);
        i11.i(-0.1f, 0.65f, -0.28f, 1.69f, -0.62f, 2.96f);
        i11.i(-0.17f, 0.64f, 0.3f, 1.28f, 0.97f, 1.28f);
        i11.m(0.0f);
        i11.i(0.46f, 0.0f, 0.86f, -0.3f, 0.97f, -0.74f);
        i11.h(19.4f, 19.23f, 20.0f, 16.03f, 20.0f, 12.0f);
        i11.i(0.0f, -2.15f, -0.86f, -4.11f, -2.24f, -5.54f);
        i11.i(0.65f, 0.1f, 1.69f, 0.28f, 2.96f, 0.62f);
        i11.h(21.36f, 7.25f, 22.0f, 6.78f, 22.0f, 6.11f);
        i11.e();
        i11.q(12.0f, 18.0f);
        i11.i(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        i11.s(2.69f, -6.0f, 6.0f, -6.0f);
        i11.s(6.0f, 2.69f, 6.0f, 6.0f);
        i11.r(15.31f, 18.0f, 12.0f, 18.0f);
        i11.e();
        k3.d.a(dVar, i11.P, f10);
        k3.e b10 = dVar.b();
        f2934h = b10;
        return b10;
    }

    public static final k3.e l() {
        k3.e eVar = f2935i;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.DirectionsCar", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(18.92f, 6.01f);
        h6.h(18.72f, 5.42f, 18.16f, 5.0f, 17.5f, 5.0f);
        h6.m(-11.0f);
        h6.i(-0.66f, 0.0f, -1.21f, 0.42f, -1.42f, 1.01f);
        h6.p(-1.97f, 5.67f);
        h6.i(-0.07f, 0.21f, -0.11f, 0.43f, -0.11f, 0.66f);
        h6.w(7.16f);
        h6.i(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        h6.r(6.0f, 20.33f, 6.0f, 19.5f);
        h6.o(6.0f, 19.0f);
        h6.m(12.0f);
        h6.w(0.5f);
        h6.i(0.0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f);
        h6.i(0.82f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        h6.w(-7.16f);
        h6.i(0.0f, -0.22f, -0.04f, -0.45f, -0.11f, -0.66f);
        h6.p(-1.97f, -5.67f);
        h6.e();
        h6.q(6.5f, 16.0f);
        h6.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        h6.r(5.67f, 13.0f, 6.5f, 13.0f);
        h6.s(1.5f, 0.67f, 1.5f, 1.5f);
        h6.r(7.33f, 16.0f, 6.5f, 16.0f);
        h6.e();
        h6.q(17.5f, 16.0f);
        h6.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        h6.s(0.67f, -1.5f, 1.5f, -1.5f);
        h6.s(1.5f, 0.67f, 1.5f, 1.5f);
        h6.s(-0.67f, 1.5f, -1.5f, 1.5f);
        a1.a.A(h6, 5.0f, 11.0f, 1.27f, -3.82f);
        h6.i(0.14f, -0.4f, 0.52f, -0.68f, 0.95f, -0.68f);
        h6.m(9.56f);
        h6.i(0.43f, 0.0f, 0.81f, 0.28f, 0.95f, 0.68f);
        h6.o(19.0f, 11.0f);
        h6.o(5.0f, 11.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2935i = b10;
        return b10;
    }

    public static final k3.e m() {
        k3.e eVar = f2936j;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Emergency", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 e10 = e2.a.e(20.29f, 8.37f, -1.0f, -1.73f);
        e10.i(-0.28f, -0.48f, -0.89f, -0.64f, -1.37f, -0.37f);
        e10.o(14.0f, 8.54f);
        e10.v(4.0f);
        e10.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        e10.m(-2.0f);
        e10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        e10.w(4.54f);
        e10.o(6.07f, 6.27f);
        e10.h(5.59f, 5.99f, 4.98f, 6.16f, 4.71f, 6.63f);
        e10.p(-1.0f, 1.73f);
        e10.h(3.43f, 8.84f, 3.59f, 9.46f, 4.07f, 9.73f);
        e10.o(8.0f, 12.0f);
        e10.p(-3.93f, 2.27f);
        e10.i(-0.48f, 0.28f, -0.64f, 0.89f, -0.37f, 1.37f);
        e10.p(1.0f, 1.73f);
        e10.i(0.28f, 0.48f, 0.89f, 0.64f, 1.37f, 0.37f);
        e10.o(10.0f, 15.46f);
        e10.v(20.0f);
        e10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e10.m(2.0f);
        e10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e10.w(-4.54f);
        e10.p(3.93f, 2.27f);
        e10.i(0.48f, 0.28f, 1.09f, 0.11f, 1.37f, -0.37f);
        e10.p(1.0f, -1.73f);
        e10.i(0.28f, -0.48f, 0.11f, -1.09f, -0.37f, -1.37f);
        e10.o(16.0f, 12.0f);
        e10.p(3.93f, -2.27f);
        e10.h(20.41f, 9.46f, 20.57f, 8.84f, 20.29f, 8.37f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f2936j = b10;
        return b10;
    }

    public static final k3.e n() {
        k3.e eVar = f2937k;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.FileDownload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(16.59f, 9.0f);
        i1Var.l(15.0f);
        i1Var.v(4.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(-4.0f);
        i1Var.h(9.45f, 3.0f, 9.0f, 3.45f, 9.0f, 4.0f);
        i1Var.w(5.0f);
        i1Var.l(7.41f);
        i1Var.i(-0.89f, 0.0f, -1.34f, 1.08f, -0.71f, 1.71f);
        i1Var.p(4.59f, 4.59f);
        i1Var.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i1Var.p(4.59f, -4.59f);
        i1Var.h(17.92f, 10.08f, 17.48f, 9.0f, 16.59f, 9.0f);
        i1Var.e();
        i1Var.q(5.0f, 19.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(12.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.s(-0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(6.0f);
        i1Var.h(5.45f, 18.0f, 5.0f, 18.45f, 5.0f, 19.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f2937k = b10;
        return b10;
    }

    public static final k3.e o() {
        k3.e eVar = f2938l;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.FormatSize", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(9.0f, 5.5f);
        h6.i(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        h6.l(14.0f);
        h6.w(10.5f);
        h6.i(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        h6.s(1.5f, -0.67f, 1.5f, -1.5f);
        h6.v(7.0f);
        h6.m(3.5f);
        h6.i(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        h6.r(21.33f, 4.0f, 20.5f, 4.0f);
        h6.m(-10.0f);
        h6.h(9.67f, 4.0f, 9.0f, 4.67f, 9.0f, 5.5f);
        h6.e();
        h6.q(4.5f, 12.0f);
        h6.l(6.0f);
        h6.w(5.5f);
        h6.i(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        h6.r(9.0f, 18.33f, 9.0f, 17.5f);
        h6.v(12.0f);
        h6.m(1.5f);
        h6.i(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        h6.r(11.33f, 9.0f, 10.5f, 9.0f);
        h6.m(-6.0f);
        h6.h(3.67f, 9.0f, 3.0f, 9.67f, 3.0f, 10.5f);
        h6.r(3.67f, 12.0f, 4.5f, 12.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2938l = b10;
        return b10;
    }

    public static final k3.e p() {
        k3.e eVar = f2939m;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Hardware", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 i1Var = new i1(3);
        i1Var.q(17.59f, 3.41f);
        i1Var.o(15.0f, 6.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.l(9.0f);
        i1Var.h(6.24f, 3.0f, 4.0f, 5.24f, 4.0f, 8.0f);
        i1Var.m(5.0f);
        i1Var.w(3.0f);
        i1Var.m(6.0f);
        i1Var.v(8.0f);
        i1Var.p(2.59f, 2.59f);
        i1Var.i(0.26f, 0.26f, 0.62f, 0.41f, 1.0f, 0.41f);
        i1Var.m(0.01f);
        i1Var.h(19.37f, 11.0f, 20.0f, 10.37f, 20.0f, 9.59f);
        i1Var.v(4.41f);
        i1Var.h(20.0f, 3.63f, 19.37f, 3.0f, 18.59f, 3.0f);
        i1Var.m(-0.01f);
        i1Var.h(18.21f, 3.0f, 17.85f, 3.15f, 17.59f, 3.41f);
        i1Var.e();
        q0 f10 = e2.a.f(dVar, i1Var.P, q0Var, j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(9.0f, 13.0f));
        arrayList.add(new k3.y(7.0f));
        arrayList.add(new k3.r(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f));
        arrayList.add(new k3.s(4.0f));
        arrayList.add(new k3.r(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f));
        arrayList.add(new k3.y(-7.0f));
        arrayList.add(new k3.k(9.0f));
        arrayList.add(k3.i.f5820c);
        k3.d.a(dVar, arrayList, f10);
        k3.e b10 = dVar.b();
        f2939m = b10;
        return b10;
    }

    public static final k3.e q() {
        k3.e eVar = f2940n;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Inventory2", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 2.0f);
        i1Var.l(4.0f);
        i1Var.h(3.0f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        i1Var.w(3.01f);
        i1Var.h(2.0f, 7.73f, 2.43f, 8.35f, 3.0f, 8.7f);
        i1Var.v(20.0f);
        i1Var.i(0.0f, 1.1f, 1.1f, 2.0f, 2.0f, 2.0f);
        i1Var.m(14.0f);
        i1Var.i(0.9f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(8.7f);
        i1Var.i(0.57f, -0.35f, 1.0f, -0.97f, 1.0f, -1.69f);
        i1Var.v(4.0f);
        i1Var.h(22.0f, 2.9f, 21.0f, 2.0f, 20.0f, 2.0f);
        a1.a.t(i1Var, 14.0f, 14.0f, -4.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(4.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(0.0f);
        i1Var.h(15.0f, 13.55f, 14.55f, 14.0f, 14.0f, 14.0f);
        i1Var.e();
        i1Var.q(20.0f, 7.0f);
        i1Var.l(4.0f);
        i1Var.v(4.0f);
        i1Var.m(16.0f);
        i1Var.v(7.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f2940n = b10;
        return b10;
    }

    public static final k3.e r() {
        k3.e eVar = f2928a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.KeyboardArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(14.71f, 15.88f, 10.83f, 12.0f);
        i11.p(3.88f, -3.88f);
        i11.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i11.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i11.o(8.71f, 11.3f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.p(4.59f, 4.59f);
        i11.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i11.i(0.38f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f2928a = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f2941o;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.LocalDrink", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(5.23f, 2.0f);
        h6.h(4.04f, 2.0f, 3.11f, 3.04f, 3.24f, 4.22f);
        h6.p(1.77f, 16.01f);
        h6.h(5.13f, 21.23f, 5.97f, 22.0f, 7.0f, 22.0f);
        h6.m(10.0f);
        h6.i(1.03f, 0.0f, 1.87f, -0.77f, 1.99f, -1.77f);
        h6.p(1.77f, -16.01f);
        h6.i(0.13f, -1.18f, -0.8f, -2.22f, -1.99f, -2.22f);
        a1.a.B(h6, 5.23f, 2.0f, 12.0f, 19.0f);
        h6.i(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        h6.i(0.0f, -1.55f, 1.81f, -3.95f, 2.62f, -4.94f);
        h6.i(0.2f, -0.25f, 0.57f, -0.25f, 0.77f, 0.0f);
        h6.i(0.81f, 1.0f, 2.62f, 3.39f, 2.62f, 4.94f);
        h6.i(-0.01f, 1.66f, -1.35f, 3.0f, -3.01f, 3.0f);
        a1.a.u(h6, 18.33f, 8.0f, 5.67f, 8.0f);
        h6.p(-0.32f, -2.89f);
        h6.i(-0.06f, -0.59f, 0.4f, -1.11f, 1.0f, -1.11f);
        h6.m(11.3f);
        h6.i(0.59f, 0.0f, 1.06f, 0.52f, 0.99f, 1.11f);
        h6.o(18.33f, 8.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2941o = b10;
        return b10;
    }

    public static final k3.e t() {
        k3.e eVar = f2942p;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Luggage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(17.0f, 6.0f);
        i1Var.m(-2.0f);
        i1Var.v(3.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(-4.0f);
        i1Var.h(9.45f, 2.0f, 9.0f, 2.45f, 9.0f, 3.0f);
        i1Var.w(3.0f);
        i1Var.l(7.0f);
        i1Var.h(5.9f, 6.0f, 5.0f, 6.9f, 5.0f, 8.0f);
        i1Var.w(11.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.m(6.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(8.0f);
        i1Var.h(19.0f, 6.9f, 18.1f, 6.0f, 17.0f, 6.0f);
        a1.a.u(i1Var, 8.75f, 18.0f, 8.75f, 18.0f);
        i1Var.h(8.34f, 18.0f, 8.0f, 17.66f, 8.0f, 17.25f);
        i1Var.w(-7.5f);
        i1Var.h(8.0f, 9.34f, 8.34f, 9.0f, 8.75f, 9.0f);
        i1Var.m(0.0f);
        i1Var.h(9.16f, 9.0f, 9.5f, 9.34f, 9.5f, 9.75f);
        i1Var.w(7.5f);
        i1Var.h(9.5f, 17.66f, 9.16f, 18.0f, 8.75f, 18.0f);
        a1.a.u(i1Var, 12.0f, 18.0f, 12.0f, 18.0f);
        i1Var.i(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        i1Var.w(-7.5f);
        i1Var.h(11.25f, 9.34f, 11.59f, 9.0f, 12.0f, 9.0f);
        i1Var.m(0.0f);
        i1Var.i(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        i1Var.w(7.5f);
        i1Var.h(12.75f, 17.66f, 12.41f, 18.0f, 12.0f, 18.0f);
        i1Var.e();
        i1Var.q(13.5f, 6.0f);
        i1Var.m(-3.0f);
        i1Var.v(3.5f);
        i1Var.m(3.0f);
        i1Var.v(6.0f);
        i1Var.e();
        i1Var.q(15.25f, 18.0f);
        i1Var.o(15.25f, 18.0f);
        i1Var.i(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        i1Var.w(-7.5f);
        i1Var.h(14.5f, 9.34f, 14.84f, 9.0f, 15.25f, 9.0f);
        i1Var.m(0.0f);
        i1Var.h(15.66f, 9.0f, 16.0f, 9.34f, 16.0f, 9.75f);
        i1Var.w(7.5f);
        i1Var.h(16.0f, 17.66f, 15.66f, 18.0f, 15.25f, 18.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f2942p = b10;
        return b10;
    }

    public static final k3.e u() {
        k3.e eVar = f2943q;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.MonitorHeart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 i11 = a1.a.i(15.11f, 12.45f, 14.0f, 10.24f);
        i11.p(-3.11f, 6.21f);
        i11.h(10.73f, 16.79f, 10.38f, 17.0f, 10.0f, 17.0f);
        i11.s(-0.73f, -0.21f, -0.89f, -0.55f);
        i11.o(7.38f, 13.0f);
        i11.l(2.0f);
        i11.w(5.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(16.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.w(-5.0f);
        i11.m(-6.0f);
        i11.h(15.62f, 13.0f, 15.27f, 12.79f, 15.11f, 12.45f);
        i11.e();
        q0 f10 = e2.a.f(dVar, i11.P, q0Var, j7);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 4.0f);
        i1Var.l(4.0f);
        i1Var.h(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        i1Var.w(5.0f);
        i1Var.m(6.0f);
        i1Var.i(0.38f, 0.0f, 0.73f, 0.21f, 0.89f, 0.55f);
        i1Var.o(10.0f, 13.76f);
        i1Var.p(3.11f, -6.21f);
        i1Var.i(0.34f, -0.68f, 1.45f, -0.68f, 1.79f, 0.0f);
        i1Var.o(16.62f, 11.0f);
        i1Var.l(22.0f);
        i1Var.v(6.0f);
        i1Var.h(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, f10);
        k3.e b10 = dVar.b();
        f2943q = b10;
        return b10;
    }

    public static final k3.e v() {
        k3.e eVar = f2944r;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(12.0f, 22.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.m(-4.0f);
        h6.i(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        h6.e();
        h6.q(18.0f, 16.0f);
        h6.w(-5.0f);
        h6.i(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
        h6.o(13.5f, 4.0f);
        h6.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        h6.s(-1.5f, 0.67f, -1.5f, 1.5f);
        h6.w(0.68f);
        h6.h(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
        h6.w(5.0f);
        h6.p(-1.29f, 1.29f);
        h6.i(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        h6.m(13.17f);
        h6.i(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
        h6.o(18.0f, 16.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2944r = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = f2945s;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Phone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 e10 = e2.a.e(19.23f, 15.26f, -2.54f, -0.29f);
        e10.i(-0.61f, -0.07f, -1.21f, 0.14f, -1.64f, 0.57f);
        e10.p(-1.84f, 1.84f);
        e10.i(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        e10.p(1.85f, -1.85f);
        e10.i(0.43f, -0.43f, 0.64f, -1.03f, 0.57f, -1.64f);
        e10.p(-0.29f, -2.52f);
        e10.i(-0.12f, -1.01f, -0.97f, -1.77f, -1.99f, -1.77f);
        e10.l(5.03f);
        e10.i(-1.13f, 0.0f, -2.07f, 0.94f, -2.0f, 2.07f);
        e10.i(0.53f, 8.54f, 7.36f, 15.36f, 15.89f, 15.89f);
        e10.i(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2.0f);
        e10.w(-1.73f);
        e10.i(0.01f, -1.01f, -0.75f, -1.86f, -1.76f, -1.98f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f2945s = b10;
        return b10;
    }

    public static final k3.e x() {
        k3.e eVar = f2946t;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Public", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(12.0f, 2.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.48f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        h6.e();
        h6.q(11.0f, 19.93f);
        h6.i(-3.95f, -0.49f, -7.0f, -3.85f, -7.0f, -7.93f);
        h6.i(0.0f, -0.62f, 0.08f, -1.21f, 0.21f, -1.79f);
        h6.o(9.0f, 15.0f);
        h6.w(1.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.w(1.93f);
        h6.e();
        h6.q(17.9f, 17.39f);
        h6.i(-0.26f, -0.81f, -1.0f, -1.39f, -1.9f, -1.39f);
        h6.m(-1.0f);
        h6.w(-3.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.o(8.0f, 12.0f);
        h6.w(-2.0f);
        h6.m(2.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.o(11.0f, 7.0f);
        h6.m(2.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.w(-0.41f);
        h6.i(2.93f, 1.19f, 5.0f, 4.06f, 5.0f, 7.41f);
        h6.i(0.0f, 2.08f, -0.8f, 3.97f, -2.1f, 5.39f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f2946t = b10;
        return b10;
    }

    public static final k3.e y() {
        k3.e eVar = f2947u;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Remove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(18.0f, 13.0f));
        arrayList.add(new k3.k(6.0f));
        arrayList.add(new k3.r(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f));
        arrayList.add(new k3.w(0.45f, -1.0f, 1.0f, -1.0f));
        arrayList.add(new k3.s(12.0f));
        arrayList.add(new k3.r(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f));
        arrayList.add(new k3.w(-0.45f, 1.0f, -1.0f, 1.0f));
        arrayList.add(k3.i.f5820c);
        k3.d.a(dVar, arrayList, q0Var);
        k3.e b10 = dVar.b();
        f2947u = b10;
        return b10;
    }

    public static final k3.e z() {
        k3.e eVar = f2948v;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Science", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = k3.g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.54f, 17.73f);
        i1Var.o(15.0f, 11.0f);
        i1Var.v(5.0f);
        i1Var.m(1.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.s(-0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(8.0f);
        i1Var.h(7.45f, 3.0f, 7.0f, 3.45f, 7.0f, 4.0f);
        i1Var.s(0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(1.0f);
        i1Var.w(6.0f);
        i1Var.p(-5.54f, 6.73f);
        i1Var.h(3.14f, 18.12f, 3.0f, 18.56f, 3.0f, 19.0f);
        i1Var.i(0.01f, 1.03f, 0.82f, 2.0f, 2.0f, 2.0f);
        i1Var.l(19.0f);
        i1Var.i(1.19f, 0.0f, 2.0f, -0.97f, 2.0f, -2.0f);
        i1Var.h(21.0f, 18.56f, 20.86f, 18.12f, 20.54f, 17.73f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f2948v = b10;
        return b10;
    }
}
