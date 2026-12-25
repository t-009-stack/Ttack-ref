package f2;

import a9.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import android.view.Surface;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.oxprobabillity.hardtack.i1;
import f0.l;
import f0.n0;
import f0.r0;
import f1.n1;
import f3.q0;
import f3.s;
import f4.v;
import h0.j;
import i4.f0;
import i4.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import k2.o1;
import k2.p;
import k2.t1;
import k2.z0;
import k3.g0;
import k3.i;
import k3.k;
import k3.m;
import k3.o;
import k3.w;
import m4.a0;
import m4.q;
import o1.r;
import q9.w0;
import q9.x0;
import v3.h1;
import y3.e1;
import y3.h0;
import y3.k0;
import y4.t;
import y4.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f3501a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3502b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3503c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3504d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3505f;

    public static Context A(Context context) {
        int g5;
        Context applicationContext = context.getApplicationContext();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34 && (g5 = n0.g(context)) != n0.g(applicationContext)) {
            applicationContext = n0.a(applicationContext, g5);
        }
        if (i10 >= 30) {
            String c10 = b4.a.c(context);
            if (!Objects.equals(c10, b4.a.c(applicationContext))) {
                return b4.a.a(applicationContext, c10);
            }
        }
        return applicationContext;
    }

    public static Set B() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final int C(r rVar) {
        long g5;
        if (rVar.e == n1.P) {
            g5 = rVar.g() & 4294967295L;
        } else {
            g5 = rVar.g() >> 32;
        }
        return (int) g5;
    }

    public static final k3.e D() {
        k3.e eVar = f3501a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SmartDisplay", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 4.0f);
        i1Var.l(4.0f);
        i1Var.h(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        i1Var.w(12.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(16.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(6.0f);
        i1Var.h(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        i1Var.e();
        i1Var.q(9.5f, 14.67f);
        i1Var.v(9.33f);
        i1Var.i(0.0f, -0.79f, 0.88f, -1.27f, 1.54f, -0.84f);
        i1Var.p(4.15f, 2.67f);
        i1Var.i(0.61f, 0.39f, 0.61f, 1.29f, 0.0f, 1.68f);
        i1Var.p(-4.15f, 2.67f);
        i1Var.h(10.38f, 15.94f, 9.5f, 15.46f, 9.5f, 14.67f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3501a = b10;
        return b10;
    }

    public static final k3.e E() {
        k3.e eVar = f3502b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(12.0f, 17.27f, 4.15f, 2.51f);
        e10.i(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        e10.p(-1.1f, -4.72f);
        e10.p(3.67f, -3.18f);
        e10.i(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
        e10.p(-4.83f, -0.41f);
        e10.p(-1.89f, -4.46f);
        e10.i(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        e10.o(9.19f, 8.63f);
        e10.o(4.36f, 9.04f);
        e10.i(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        e10.p(3.67f, 3.18f);
        e10.p(-1.1f, 4.72f);
        e10.i(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        e10.o(12.0f, 17.27f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3502b = b10;
        return b10;
    }

    public static final k3.e F() {
        k3.e eVar = f3503c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Tag", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(20.0f, 9.0f, 20.0f, 9.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.m(-3.0f);
        i11.v(5.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.m(0.0f);
        i11.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i11.w(3.0f);
        i11.m(-4.0f);
        i11.v(5.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.m(0.0f);
        i11.h(8.45f, 4.0f, 8.0f, 4.45f, 8.0f, 5.0f);
        i11.w(3.0f);
        i11.l(5.0f);
        i11.h(4.45f, 8.0f, 4.0f, 8.45f, 4.0f, 9.0f);
        i11.w(0.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(3.0f);
        i11.w(4.0f);
        i11.l(5.0f);
        i11.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i11.w(0.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(3.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(0.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.w(-3.0f);
        i11.m(4.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(0.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.w(-3.0f);
        i11.m(3.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.w(0.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.m(-3.0f);
        i11.w(-4.0f);
        i11.m(3.0f);
        i11.h(19.55f, 10.0f, 20.0f, 9.55f, 20.0f, 9.0f);
        a1.a.z(i11, 14.0f, 14.0f, -4.0f, -4.0f);
        i11.m(4.0f);
        i11.v(14.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3503c = b10;
        return b10;
    }

    public static final k3.e G() {
        k3.e eVar = f3504d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Translate", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.65f, 15.67f);
        h6.i(0.14f, -0.36f, 0.05f, -0.77f, -0.23f, -1.05f);
        h6.p(-2.09f, -2.06f);
        h6.p(0.03f, -0.03f);
        h6.i(1.74f, -1.94f, 2.98f, -4.17f, 3.71f, -6.53f);
        h6.m(1.94f);
        h6.i(0.54f, 0.0f, 0.99f, -0.45f, 0.99f, -0.99f);
        h6.w(-0.02f);
        h6.i(0.0f, -0.54f, -0.45f, -0.99f, -0.99f, -0.99f);
        h6.o(10.0f, 4.0f);
        h6.o(10.0f, 3.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.s(-1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(1.0f);
        h6.o(1.99f, 4.0f);
        h6.i(-0.54f, 0.0f, -0.99f, 0.45f, -0.99f, 0.99f);
        h6.i(0.0f, 0.55f, 0.45f, 0.99f, 0.99f, 0.99f);
        h6.m(10.18f);
        h6.h(11.5f, 7.92f, 10.44f, 9.75f, 9.0f, 11.35f);
        h6.i(-0.81f, -0.89f, -1.49f, -1.86f, -2.06f, -2.88f);
        h6.i(-0.16f, -0.29f, -0.45f, -0.47f, -0.78f, -0.47f);
        h6.i(-0.69f, 0.0f, -1.13f, 0.75f, -0.79f, 1.35f);
        h6.i(0.63f, 1.13f, 1.4f, 2.21f, 2.3f, 3.21f);
        h6.o(3.3f, 16.87f);
        h6.i(-0.4f, 0.39f, -0.4f, 1.03f, 0.0f, 1.42f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
        h6.o(9.0f, 14.0f);
        h6.p(2.02f, 2.02f);
        h6.i(0.51f, 0.51f, 1.38f, 0.32f, 1.63f, -0.35f);
        h6.e();
        h6.q(17.5f, 10.0f);
        h6.i(-0.6f, 0.0f, -1.14f, 0.37f, -1.35f, 0.94f);
        h6.p(-3.67f, 9.8f);
        h6.i(-0.24f, 0.61f, 0.22f, 1.26f, 0.87f, 1.26f);
        h6.i(0.39f, 0.0f, 0.74f, -0.24f, 0.88f, -0.61f);
        h6.p(0.89f, -2.39f);
        h6.m(4.75f);
        h6.p(0.9f, 2.39f);
        h6.i(0.14f, 0.36f, 0.49f, 0.61f, 0.88f, 0.61f);
        h6.i(0.65f, 0.0f, 1.11f, -0.65f, 0.88f, -1.26f);
        h6.p(-3.67f, -9.8f);
        h6.i(-0.22f, -0.57f, -0.76f, -0.94f, -1.36f, -0.94f);
        a1.a.A(h6, 15.88f, 17.0f, 1.62f, -4.33f);
        h6.o(19.12f, 17.0f);
        h6.m(-3.24f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3504d = b10;
        return b10;
    }

    public static final k3.e H() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.UTurnLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(3.71f, 12.29f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.o(6.0f, 13.17f);
        h6.v(9.0f);
        h6.i(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        h6.s(6.0f, 2.69f, 6.0f, 6.0f);
        h6.w(11.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.s(-1.0f, -0.45f, -1.0f, -1.0f);
        h6.v(9.0f);
        h6.i(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        h6.r(8.0f, 6.79f, 8.0f, 9.0f);
        h6.w(4.17f);
        h6.p(0.88f, -0.88f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(-2.59f, 2.59f);
        h6.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        h6.p(-2.59f, -2.59f);
        h6.h(3.32f, 13.32f, 3.32f, 12.68f, 3.71f, 12.29f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e I() {
        k3.e eVar = f3505f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.WbTwilight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 e10 = e2.a.e(19.07f, 9.37f, 0.71f, -0.71f);
        e10.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e10.p(0.0f, 0.0f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.p(-0.71f, 0.71f);
        e10.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e10.h(18.04f, 9.76f, 18.68f, 9.76f, 19.07f, 9.37f);
        e10.e();
        q0 f10 = e2.a.f(dVar, e10.P, q0Var, j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(21.0f, 18.0f));
        arrayList.add(new k(3.0f));
        arrayList.add(new k3.r(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f));
        arrayList.add(new w(0.45f, 1.0f, 1.0f, 1.0f));
        arrayList.add(new k3.s(18.0f));
        arrayList.add(new k3.r(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f));
        arrayList.add(new o(21.55f, 18.0f, 21.0f, 18.0f));
        i iVar = i.f5820c;
        arrayList.add(iVar);
        k3.d.a(dVar, arrayList, f10);
        q0 q0Var2 = new q0(j7);
        i1 i11 = a1.a.i(12.0f, 7.0f, 12.0f, 7.0f);
        i11.i(0.56f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.v(5.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.m(0.0f);
        i11.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i11.w(1.0f);
        i11.h(11.0f, 6.55f, 11.45f, 7.0f, 12.0f, 7.0f);
        i11.e();
        q0 f11 = e2.a.f(dVar, i11.P, q0Var2, j7);
        i1 h6 = a1.a.h(4.96f, 9.34f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.p(0.0f, 0.0f);
        h6.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        h6.o(5.66f, 7.22f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.p(0.0f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(4.96f, 9.34f);
        h6.e();
        q0 f12 = e2.a.f(dVar, h6.P, f11, j7);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new m(19.0f, 16.0f));
        arrayList2.add(new k3.r(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f));
        arrayList2.add(new w(-7.0f, 3.13f, -7.0f, 7.0f));
        arrayList2.add(new k(19.0f));
        arrayList2.add(iVar);
        k3.d.a(dVar, arrayList2, f12);
        k3.e b10 = dVar.b();
        f3505f = b10;
        return b10;
    }

    public static h0.g K() {
        if (h0.g.R != null) {
            return h0.g.R;
        }
        synchronized (h0.g.class) {
            try {
                if (h0.g.R == null) {
                    h0.g.R = new h0.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return h0.g.R;
    }

    public static int L(int i10) {
        int i11 = (2 - (i10 * i10)) * i10;
        int i12 = (2 - (i10 * i11)) * i11;
        int i13 = (2 - (i10 * i12)) * i12;
        return (2 - (i10 * i13)) * i13;
    }

    public static h0.i M() {
        if (h0.i.Q != null) {
            return h0.i.Q;
        }
        synchronized (h0.i.class) {
            try {
                if (h0.i.Q == null) {
                    h0.i.Q = new h0.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return h0.i.Q;
    }

    public static h0.e N() {
        if (j.f4013a != null) {
            return j.f4013a;
        }
        synchronized (j.class) {
            try {
                if (j.f4013a == null) {
                    j.f4013a = new h0.e(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j.f4013a;
    }

    public static int O(int i10, int[] iArr) {
        int i11 = i10 - 1;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i12 - iArr[i13];
            iArr[i13] = 1073741823 & i14;
            i12 = i14 >> 30;
        }
        int i15 = i12 - iArr[i11];
        iArr[i11] = i15;
        return i15 >> 30;
    }

    public static final void T(f4.r rVar, m5.d dVar) {
        int size;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f6608a;
        Object g5 = rVar.k().P.g(v.f3681f);
        Object obj = null;
        if (g5 == null) {
            g5 = null;
        }
        f4.d dVar2 = (f4.d) g5;
        if (dVar2 != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(dVar2.f3611a, dVar2.f3612b, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object g10 = rVar.k().P.g(v.e);
        if (g10 != null) {
            obj = g10;
        }
        if (obj != null) {
            List j7 = f4.r.j(4, rVar);
            int size2 = j7.size();
            for (int i10 = 0; i10 < size2; i10++) {
                f4.r rVar2 = (f4.r) j7.get(i10);
                if (rVar2.k().P.c(v.I)) {
                    arrayList.add(rVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            boolean n9 = n(arrayList);
            int i11 = 1;
            if (n9) {
                size = 1;
            } else {
                size = arrayList.size();
            }
            if (n9) {
                i11 = arrayList.size();
            }
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size, i11, false, 0));
        }
    }

    public static final void U(f4.r rVar, m5.d dVar) {
        int i10;
        int i11;
        Object g5 = rVar.k().P.g(v.f3682g);
        Object obj = null;
        if (g5 == null) {
            g5 = null;
        }
        if (g5 == null) {
            f4.r l10 = rVar.l();
            if (l10 != null) {
                Object g10 = l10.k().P.g(v.e);
                if (g10 == null) {
                    g10 = null;
                }
                if (g10 != null) {
                    Object g11 = l10.k().P.g(v.f3681f);
                    if (g11 != null) {
                        obj = g11;
                    }
                    f4.d dVar2 = (f4.d) obj;
                    if (dVar2 == null || (dVar2.f3611a >= 0 && dVar2.f3612b >= 0)) {
                        if (rVar.k().P.c(v.I)) {
                            ArrayList arrayList = new ArrayList();
                            List j7 = f4.r.j(4, l10);
                            int size = j7.size();
                            int i12 = 0;
                            for (int i13 = 0; i13 < size; i13++) {
                                f4.r rVar2 = (f4.r) j7.get(i13);
                                if (rVar2.k().P.c(v.I)) {
                                    arrayList.add(rVar2);
                                    if (rVar2.f3666c.v() < rVar.f3666c.v()) {
                                        i12++;
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                boolean n9 = n(arrayList);
                                if (n9) {
                                    i10 = 0;
                                } else {
                                    i10 = i12;
                                }
                                if (n9) {
                                    i11 = i12;
                                } else {
                                    i11 = 0;
                                }
                                Object g12 = rVar.k().P.g(v.I);
                                if (g12 == null) {
                                    g12 = Boolean.FALSE;
                                }
                                dVar.f6608a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, 1, i11, 1, false, ((Boolean) g12).booleanValue()));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new ClassCastException();
    }

    public static void W(int i10, int[] iArr, int[] iArr2, int[] iArr3, int i11, int[] iArr4) {
        int i12 = i10;
        int i13 = iArr3[0];
        int i14 = iArr3[1];
        int i15 = iArr3[2];
        int i16 = iArr3[3];
        int i17 = i12 - 1;
        int i18 = iArr[i17] >> 31;
        int i19 = iArr2[i17] >> 31;
        int i20 = (i13 & i18) + (i14 & i19);
        int i21 = (i18 & i15) + (i19 & i16);
        int i22 = iArr4[0];
        long j7 = i13;
        long j9 = iArr[0];
        long j10 = i14;
        long j11 = iArr2[0];
        long j12 = (j10 * j11) + (j7 * j9);
        long j13 = i15;
        long j14 = i16;
        long j15 = (j14 * j11) + (j9 * j13);
        int i23 = i20 - (((((int) j12) * i11) + i20) & 1073741823);
        long j16 = i22;
        long j17 = i23;
        long j18 = (j16 * j17) + j12;
        long j19 = i21 - (((((int) j15) * i11) + i21) & 1073741823);
        char c10 = 30;
        long j20 = j18 >> 30;
        long j21 = ((j16 * j19) + j15) >> 30;
        int i24 = 1;
        while (i24 < i12) {
            int i25 = iArr4[i24];
            char c11 = c10;
            long j22 = j19;
            long j23 = iArr[i24];
            long j24 = j7 * j23;
            long j25 = iArr2[i24];
            long j26 = i25;
            long j27 = j17;
            long b10 = e2.a.b(j26, j27, (j10 * j25) + j24, j20);
            long b11 = e2.a.b(j26, j22, (j25 * j14) + (j13 * j23), j21);
            int i26 = i24 - 1;
            iArr[i26] = ((int) b10) & 1073741823;
            j20 = b10 >> c11;
            iArr2[i26] = ((int) b11) & 1073741823;
            j21 = b11 >> c11;
            i24++;
            i12 = i10;
            c10 = c11;
            j17 = j27;
            j19 = j22;
        }
        iArr[i17] = (int) j20;
        iArr2[i17] = (int) j21;
    }

    public static void X(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = iArr3[0];
        int i12 = 1;
        int i13 = iArr3[1];
        int i14 = iArr3[2];
        int i15 = iArr3[3];
        long j7 = i11;
        long j9 = iArr[0];
        long j10 = i13;
        long j11 = iArr2[0];
        long j12 = (j10 * j11) + (j7 * j9);
        long j13 = i14;
        long j14 = i15;
        long j15 = ((j11 * j14) + (j9 * j13)) >> 30;
        int i16 = 1;
        long j16 = j12 >> 30;
        while (i16 < i10) {
            long j17 = iArr[i16];
            int i17 = i12;
            long j18 = j13;
            long j19 = iArr2[i16];
            long b10 = e2.a.b(j10, j19, j7 * j17, j16);
            long j20 = j14;
            long b11 = e2.a.b(j20, j19, j18 * j17, j15);
            int i18 = i16 - 1;
            iArr[i18] = ((int) b10) & 1073741823;
            j16 = b10 >> 30;
            iArr2[i18] = ((int) b11) & 1073741823;
            j15 = b11 >> 30;
            i16++;
            i12 = i17;
            j14 = j20;
            j13 = j18;
        }
        int i19 = i10 - i12;
        iArr[i19] = (int) j16;
        iArr2[i19] = (int) j15;
    }

    public static final long Y(long j7, long j9) {
        boolean z3;
        boolean z10;
        int d10;
        boolean z11;
        boolean z12;
        boolean z13;
        int f10 = o0.f(j7);
        int e10 = o0.e(j7);
        boolean z14 = false;
        if (o0.f(j9) < o0.e(j7)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (o0.f(j7) < o0.e(j9)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z3 & z10) {
            if (o0.f(j9) <= o0.f(j7)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (o0.e(j7) <= o0.e(j9)) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z11 & z12) {
                f10 = o0.f(j9);
                e10 = f10;
            } else {
                if (o0.f(j7) <= o0.f(j9)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (o0.e(j9) <= o0.e(j7)) {
                    z14 = true;
                }
                if (z13 & z14) {
                    d10 = o0.d(j9);
                } else {
                    int f11 = o0.f(j9);
                    if (f10 < o0.e(j9) && f11 <= f10) {
                        f10 = o0.f(j9);
                        d10 = o0.d(j9);
                    } else {
                        e10 = o0.f(j9);
                    }
                }
                e10 -= d10;
            }
        } else if (e10 > o0.f(j9)) {
            f10 -= o0.d(j9);
            d10 = o0.d(j9);
            e10 -= d10;
        }
        return f0.b(f10, e10);
    }

    public static final void a(r8.a aVar, t tVar, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        boolean z10;
        rVar.d0(826668973);
        if (rVar.i(aVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i10 | i11;
        if (rVar.g(tVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        boolean z11 = true;
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            View view = (View) rVar.k(k0.f9749f);
            u4.c cVar = (u4.c) rVar.k(e1.f9699h);
            u4.m mVar = (u4.m) rVar.k(e1.f9705n);
            p A = k2.s.A(rVar);
            z0 B = k2.s.B(dVar, rVar);
            Object[] objArr = new Object[0];
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = y4.d.R;
                rVar.m0(Q);
            }
            UUID uuid = (UUID) v2.m.c(objArr, (r8.a) Q, rVar, 48);
            boolean g5 = rVar.g(view) | rVar.g(cVar);
            Object Q2 = rVar.Q();
            if (g5 || Q2 == obj) {
                u uVar = new u(aVar, tVar, view, mVar, cVar, uuid);
                s2.d dVar2 = new s2.d(new a1.i(5, B), true, 346960332);
                y4.s sVar = uVar.W;
                sVar.setParentCompositionContext(A);
                sVar.f9893b0.setValue(dVar2);
                sVar.f9897f0 = true;
                sVar.c();
                rVar.m0(uVar);
                Q2 = uVar;
            }
            u uVar2 = (u) Q2;
            boolean i15 = rVar.i(uVar2);
            Object Q3 = rVar.Q();
            if (i15 || Q3 == obj) {
                Q3 = new y4.a(uVar2, 0);
                rVar.m0(Q3);
            }
            k2.s.d(uVar2, (r8.c) Q3, rVar);
            boolean i16 = rVar.i(uVar2);
            if ((i14 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z12 = i16 | z10;
            if ((i14 & 112) != 32) {
                z11 = false;
            }
            boolean e10 = z12 | z11 | rVar.e(mVar.ordinal());
            Object Q4 = rVar.Q();
            if (e10 || Q4 == obj) {
                Q4 = new y4.b(uVar2, aVar, tVar, mVar);
                rVar.m0(Q4);
            }
            k2.s.i((r8.a) Q4, rVar);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new h0(aVar, tVar, dVar, i10, 2);
        }
    }

    public static final long b(float f10, float f11) {
        return (Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03c4  */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, l1.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final y2.r r38, l1.w r39, final j1.j1 r40, final boolean r41, final boolean r42, final f1.t0 r43, final boolean r44, final d1.i r45, y2.d r46, j1.i r47, y2.i r48, j1.g r49, final r8.c r50, k2.r r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.g.c(y2.r, l1.w, j1.j1, boolean, boolean, f1.t0, boolean, d1.i, y2.d, j1.i, y2.i, j1.g, r8.c, k2.r, int, int, int):void");
    }

    public static final w0 d(String str) {
        o9.c cVar = o9.c.f7117p;
        if (!n.h0(str)) {
            Object it = ((e8.i) x0.f7811a.values()).iterator();
            while (((e8.f) it).hasNext()) {
                m9.a aVar = (m9.a) ((e8.d) it).next();
                if (str.equals(aVar.d().b())) {
                    StringBuilder m10 = e2.a.m("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                    m10.append(s8.u.a(aVar.getClass()).b());
                    m10.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                    throw new IllegalArgumentException(a9.o.D(m10.toString()));
                }
            }
            return new w0(str, cVar);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited");
    }

    public static final void e(y2.r rVar, r8.e eVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        rVar2.d0(1090521195);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(eVar)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = y4.e.f9882b;
                rVar2.m0(Q);
            }
            v3.n0 n0Var = (v3.n0) Q;
            int hashCode = Long.hashCode(rVar2.T);
            o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, rVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            int i14 = (((((i11 << 3) & 112) | (((i11 >> 3) & 14) | 384)) << 6) & 896) | 6;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(n0Var, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            eVar.e(rVar2, Integer.valueOf((i14 >> 6) & 14));
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new h1(rVar, eVar, i10, 1);
        }
    }

    public static int f(int i10, int[] iArr, int[] iArr2) {
        int i11 = i10 - 1;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = iArr[i13] + iArr2[i13] + i12;
            iArr[i13] = 1073741823 & i14;
            i12 = i14 >> 30;
        }
        int i15 = iArr[i11] + iArr2[i11] + i12;
        iArr[i11] = i15;
        return i15 >> 30;
    }

    public static void g(r0 r0Var, CaptureRequest.Builder builder) {
        Range a10 = r0Var.a();
        if (!a10.equals(l.f3224h)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, a10);
        }
        c.q("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + a10);
    }

    public static void h(CaptureRequest.Builder builder, f0.t1 t1Var) {
        s.r0 b10 = r.a.c(t1Var).b();
        for (f0.g gVar : b10.e()) {
            CaptureRequest.Key key = (CaptureRequest.Key) gVar.f3184c;
            try {
                builder.set(key, b10.b(gVar));
            } catch (IllegalArgumentException unused) {
                c.u("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static void i(CaptureRequest.Builder builder, int i10, j1.g0 g0Var) {
        Map map;
        if (i10 == 3 && g0Var.f4991a) {
            HashMap hashMap = new HashMap();
            hashMap.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            map = Collections.unmodifiableMap(hashMap);
        } else {
            if (i10 == 4) {
                if (g0Var.f4992b) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                    map = Collections.unmodifiableMap(hashMap2);
                }
            } else {
                g0Var.getClass();
            }
            map = Collections.EMPTY_MAP;
        }
        for (Map.Entry entry : map.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static final boolean j(int i10, int i11, int i12, byte[] bArr, byte[] bArr2) {
        s8.j.f("a", bArr);
        s8.j.f("b", bArr2);
        for (int i13 = 0; i13 < i12; i13++) {
            if (bArr[i13 + i10] != bArr2[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static CaptureRequest k(r0 r0Var, CameraDevice cameraDevice, HashMap hashMap, boolean z3, j1.g0 g0Var) {
        CaptureRequest.Builder createCaptureRequest;
        int i10;
        Integer num = null;
        if (cameraDevice != null) {
            ArrayList arrayList = r0Var.f3271a;
            int i11 = r0Var.f3273c;
            f0.t1 t1Var = r0Var.f3272b;
            TreeMap treeMap = t1Var.P;
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                Surface surface = (Surface) hashMap.get((f0.w0) it.next());
                if (surface != null) {
                    arrayList2.add(surface);
                } else {
                    throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
                }
            }
            if (!arrayList2.isEmpty()) {
                f0.t tVar = r0Var.f3276g;
                if (i11 == 5 && tVar != null && (tVar.k() instanceof TotalCaptureResult)) {
                    c.q("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
                    createCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) tVar.k());
                } else {
                    c.q("Camera2CaptureRequestBuilder", "createCaptureRequest");
                    if (i11 == 5) {
                        if (z3) {
                            i10 = 1;
                        } else {
                            i10 = 2;
                        }
                        createCaptureRequest = cameraDevice.createCaptureRequest(i10);
                    } else {
                        createCaptureRequest = cameraDevice.createCaptureRequest(i11);
                    }
                }
                i(createCaptureRequest, i11, g0Var);
                g(r0Var, createCaptureRequest);
                int i12 = 0;
                if (r0Var.b() != 1 && r0Var.c() != 1) {
                    if (r0Var.b() == 2) {
                        num = 2;
                    } else if (r0Var.c() == 2) {
                        num = 1;
                    }
                } else {
                    num = 0;
                }
                if (num != null) {
                    createCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, num);
                }
                c.q("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + num);
                f0.g gVar = r0.f3268h;
                if (treeMap.containsKey(gVar)) {
                    createCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) t1Var.b(gVar));
                }
                f0.g gVar2 = r0.f3269i;
                if (treeMap.containsKey(gVar2)) {
                    createCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) t1Var.b(gVar2)).byteValue()));
                }
                h(createCaptureRequest, t1Var);
                int size = arrayList2.size();
                while (i12 < size) {
                    Object obj = arrayList2.get(i12);
                    i12++;
                    createCaptureRequest.addTarget((Surface) obj);
                }
                createCaptureRequest.setTag(r0Var.f3275f);
                return createCaptureRequest.build();
            }
        }
        return null;
    }

    public static o9.f l(String str, h hVar, o9.e[] eVarArr) {
        s8.j.f("serialName", str);
        if (!n.h0(str)) {
            if (!hVar.equals(o9.i.f7130h)) {
                o9.a aVar = new o9.a(str);
                return new o9.f(str, hVar, aVar.f7104b.size(), d8.l.p0(eVarArr), aVar);
            }
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        throw new IllegalArgumentException("Blank serial names are prohibited");
    }

    public static CaptureRequest m(r0 r0Var, CameraDevice cameraDevice, j1.g0 g0Var) {
        if (cameraDevice == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("template type = ");
        int i10 = r0Var.f3273c;
        sb2.append(i10);
        c.q("Camera2CaptureRequestBuilder", sb2.toString());
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(i10);
        i(createCaptureRequest, i10, g0Var);
        g(r0Var, createCaptureRequest);
        h(createCaptureRequest, r0Var.f3272b);
        return createCaptureRequest.build();
    }

    public static final boolean n(ArrayList arrayList) {
        List list;
        long j7;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = d8.v.P;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int v10 = z.c.v(arrayList);
                int i10 = 0;
                while (i10 < v10) {
                    i10++;
                    Object obj2 = arrayList.get(i10);
                    f4.r rVar = (f4.r) obj2;
                    f4.r rVar2 = (f4.r) obj;
                    float abs = Math.abs(Float.intBitsToFloat((int) (rVar2.g().c() >> 32)) - Float.intBitsToFloat((int) (rVar.g().c() >> 32)));
                    float abs2 = Math.abs(Float.intBitsToFloat((int) (rVar2.g().c() & 4294967295L)) - Float.intBitsToFloat((int) (rVar.g().c() & 4294967295L)));
                    arrayList2.add(new e3.b((Float.floatToRawIntBits(abs) << 32) | (Float.floatToRawIntBits(abs2) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j7 = ((e3.b) d8.o.h0(list)).f3041a;
            } else {
                if (list.isEmpty()) {
                    w4.a.c("Empty collection can't be reduced.");
                }
                Object h02 = d8.o.h0(list);
                int v11 = z.c.v(list);
                if (1 <= v11) {
                    int i11 = 1;
                    while (true) {
                        h02 = new e3.b(e3.b.f(((e3.b) h02).f3041a, ((e3.b) list.get(i11)).f3041a));
                        if (i11 == v11) {
                            break;
                        }
                        i11++;
                    }
                }
                j7 = ((e3.b) h02).f3041a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j7)) >= Float.intBitsToFloat((int) (j7 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static final void o(long j7, long j9, long j10) {
        if ((j9 | j10) >= 0 && j9 <= j7 && j7 - j9 >= j10) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("size=" + j7 + " offset=" + j9 + " byteCount=" + j10);
    }

    public static byte[] p(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static final void q(AutoCloseable autoCloseable, Throwable th) {
        boolean isTerminated;
        if (autoCloseable != null) {
            if (th == null) {
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                    return;
                }
                if (autoCloseable instanceof ExecutorService) {
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        boolean z3 = false;
                        while (!isTerminated) {
                            try {
                                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                            } catch (InterruptedException unused) {
                                if (!z3) {
                                    executorService.shutdownNow();
                                    z3 = true;
                                }
                            }
                        }
                        if (z3) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                throw new IllegalArgumentException();
            }
            try {
                a1.a.v(autoCloseable);
            } catch (Throwable th2) {
                u8.b.a(th, th2);
            }
        }
    }

    public static byte[] r(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return p(bArr2);
        }
        if (bArr2 == null) {
            return p(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] s(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return r(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return r(bArr, bArr3);
        }
        if (bArr3 == null) {
            return r(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static byte[] t(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null) {
            return s(bArr2, bArr3, bArr4);
        }
        if (bArr2 == null) {
            return s(bArr, bArr3, bArr4);
        }
        if (bArr3 == null) {
            return s(bArr, bArr2, bArr4);
        }
        if (bArr4 == null) {
            return s(bArr, bArr2, bArr3);
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr5, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr5, length2, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, length2 + bArr3.length, bArr4.length);
        return bArr5;
    }

    public static final q u(Context context) {
        int i10;
        m4.b bVar = new m4.b(context, 0);
        if (Build.VERSION.SDK_INT >= 31) {
            i10 = a0.f6570a.a(context);
        } else {
            i10 = 0;
        }
        return new q(bVar, new m4.d(i10));
    }

    public static void v(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0;
        long j7 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 > 0) {
            while (i11 < Math.min(32, i10)) {
                j7 |= iArr[i12] << i11;
                i11 += 30;
                i12++;
            }
            iArr2[i13] = (int) j7;
            j7 >>>= 32;
            i11 -= 32;
            i10 -= 32;
            i13++;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, h0.a] */
    public static h0.a w() {
        if (h0.a.P != null) {
            return h0.a.P;
        }
        synchronized (h0.a.class) {
            try {
                if (h0.a.P == null) {
                    h0.a.P = new Object();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return h0.a.P;
    }

    public static void x(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0;
        long j7 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 > 0) {
            if (i11 < Math.min(30, i10)) {
                j7 |= (iArr[i12] & 4294967295L) << i11;
                i11 += 32;
                i12++;
            }
            iArr2[i13] = ((int) j7) & 1073741823;
            j7 >>>= 30;
            i11 -= 30;
            i10 -= 30;
            i13++;
        }
    }

    public static int y(int i10, int i11, int[] iArr) {
        int i12 = i11 ^ iArr[0];
        for (int i13 = 1; i13 < i10; i13++) {
            i12 |= iArr[i13];
        }
        return (((i12 >>> 1) | (i12 & 1)) - 1) >> 31;
    }

    public static u9.o z(String str) {
        Matcher matcher = u9.o.f8905c.matcher(str);
        if (matcher.lookingAt()) {
            String group = matcher.group(1);
            s8.j.e("typeSubtype.group(1)", group);
            Locale locale = Locale.US;
            s8.j.e("US", locale);
            s8.j.e("this as java.lang.String).toLowerCase(locale)", group.toLowerCase(locale));
            String group2 = matcher.group(2);
            s8.j.e("typeSubtype.group(2)", group2);
            s8.j.e("this as java.lang.String).toLowerCase(locale)", group2.toLowerCase(locale));
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = u9.o.f8906d.matcher(str);
            int end = matcher.end();
            while (end < str.length()) {
                matcher2.region(end, str.length());
                if (matcher2.lookingAt()) {
                    String group3 = matcher2.group(1);
                    if (group3 == null) {
                        end = matcher2.end();
                    } else {
                        String group4 = matcher2.group(2);
                        if (group4 == null) {
                            group4 = matcher2.group(3);
                        } else if (a9.u.R(group4, "'", false) && a9.u.J(group4, "'") && group4.length() > 2) {
                            group4 = group4.substring(1, group4.length() - 1);
                            s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", group4);
                        }
                        arrayList.add(group3);
                        arrayList.add(group4);
                        end = matcher2.end();
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    s8.j.e("this as java.lang.String).substring(startIndex)", substring);
                    sb2.append(substring);
                    sb2.append("\" for: \"");
                    throw new IllegalArgumentException(e2.a.k(sb2, str, '\"').toString());
                }
            }
            return new u9.o(str, (String[]) arrayList.toArray(new String[0]));
        }
        throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
    }

    public abstract void J();

    public abstract void P(e0.g gVar);

    public abstract void Q(ib.a aVar, e0.g gVar, Looper looper);

    public abstract void R(boolean z3);

    public abstract void S(boolean z3);

    public abstract void V();
}
