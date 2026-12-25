package f2;

import a9.n;
import a9.u;
import android.content.Intent;
import android.database.SQLException;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.oxprobabillity.hardtack.MainActivity;
import com.oxprobabillity.hardtack.i1;
import d8.l;
import d8.v;
import f3.q0;
import f3.s;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import k3.g0;
import r3.t;
import s.r0;
import s8.j;
import s9.o;
import y0.h0;
import y0.i0;
import y0.o0;
import z2.m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f3496a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3497b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3498c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3499d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3500f;

    public static final k3.e A() {
        k3.e eVar = f3496a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Sick", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(23.0f, 7.0f);
        h6.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        h6.s(-2.0f, -0.9f, -2.0f, -2.0f);
        h6.i(0.0f, -0.78f, 0.99f, -2.44f, 1.58f, -3.36f);
        h6.i(0.2f, -0.31f, 0.64f, -0.31f, 0.84f, 0.0f);
        h6.h(22.01f, 4.56f, 23.0f, 6.22f, 23.0f, 7.0f);
        h6.e();
        h6.q(21.86f, 10.38f);
        h6.h(21.94f, 10.91f, 22.0f, 11.45f, 22.0f, 12.0f);
        h6.i(0.0f, 5.52f, -4.48f, 10.0f, -10.01f, 10.0f);
        h6.h(6.47f, 22.0f, 2.0f, 17.52f, 2.0f, 12.0f);
        h6.h(2.0f, 6.48f, 6.47f, 2.0f, 11.99f, 2.0f);
        h6.i(2.45f, 0.0f, 4.69f, 0.88f, 6.43f, 2.34f);
        h6.h(17.91f, 5.29f, 17.5f, 6.27f, 17.5f, 7.0f);
        h6.i(0.0f, 1.93f, 1.57f, 3.5f, 3.5f, 3.5f);
        h6.h(21.3f, 10.5f, 21.58f, 10.45f, 21.86f, 10.38f);
        a1.a.A(h6, 14.03f, 10.03f, 1.06f, 1.06f);
        h6.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        h6.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        h6.o(15.62f, 9.5f);
        h6.p(0.53f, -0.53f);
        h6.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        h6.s(-0.77f, -0.29f, -1.06f, 0.0f);
        h6.p(-1.06f, 1.06f);
        h6.h(13.74f, 9.26f, 13.74f, 9.74f, 14.03f, 10.03f);
        a1.a.A(h6, 8.38f, 9.5f, -0.53f, 0.53f);
        h6.i(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        h6.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        h6.p(1.06f, -1.06f);
        h6.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        h6.o(8.91f, 7.91f);
        h6.i(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0.0f);
        h6.s(-0.29f, 0.77f, 0.0f, 1.06f);
        a1.a.B(h6, 8.38f, 9.5f, 16.47f, 15.8f);
        h6.i(-1.0f, -1.39f, -2.62f, -2.3f, -4.47f, -2.3f);
        h6.i(-0.87f, 0.0f, -1.69f, 0.2f, -2.43f, 0.56f);
        h6.o(5.99f, 12.0f);
        h6.i(0.0f, -0.52f, -0.26f, -1.02f, -0.74f, -1.29f);
        h6.i(-0.8f, -0.46f, -1.84f, -0.11f, -2.17f, 0.8f);
        h6.i(-0.21f, 0.57f, -0.03f, 1.25f, 0.44f, 1.64f);
        h6.i(0.52f, 0.44f, 1.2f, 0.45f, 1.72f, 0.16f);
        h6.p(2.97f, 1.72f);
        h6.i(-0.25f, 0.24f, -0.48f, 0.5f, -0.68f, 0.78f);
        h6.h(7.17f, 16.3f, 7.53f, 17.0f, 8.15f, 17.0f);
        h6.i(0.23f, 0.0f, 0.46f, -0.1f, 0.6f, -0.3f);
        h6.h(9.47f, 15.68f, 10.65f, 15.0f, 12.0f, 15.0f);
        h6.s(2.53f, 0.68f, 3.25f, 1.7f);
        h6.i(0.14f, 0.19f, 0.36f, 0.3f, 0.6f, 0.3f);
        h6.m(0.0f);
        h6.h(16.47f, 17.0f, 16.83f, 16.3f, 16.47f, 15.8f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3496a = b10;
        return b10;
    }

    public static final k3.e B() {
        k3.e eVar = f3497b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SquareFoot", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(17.66f, 17.66f, -0.71f, 0.71f);
        e10.i(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0.0f);
        e10.p(0.0f, 0.0f);
        e10.i(-0.2f, -0.2f, -0.2f, -0.51f, 0.0f, -0.71f);
        e10.p(0.71f, -0.71f);
        e10.p(-1.94f, -1.94f);
        e10.p(-0.71f, 0.71f);
        e10.i(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0.0f);
        e10.p(0.0f, 0.0f);
        e10.i(-0.2f, -0.2f, -0.2f, -0.51f, 0.0f, -0.71f);
        e10.p(0.71f, -0.71f);
        e10.p(-1.94f, -1.94f);
        e10.p(-0.71f, 0.71f);
        e10.i(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0.0f);
        e10.p(0.0f, 0.0f);
        e10.i(-0.2f, -0.2f, -0.2f, -0.51f, 0.0f, -0.71f);
        e10.p(0.71f, -0.71f);
        e10.o(9.7f, 9.7f);
        e10.p(-0.71f, 0.71f);
        e10.i(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0.0f);
        e10.p(0.0f, 0.0f);
        e10.i(-0.2f, -0.2f, -0.2f, -0.51f, 0.0f, -0.71f);
        e10.p(0.71f, -0.71f);
        e10.o(7.05f, 7.05f);
        e10.o(6.34f, 7.76f);
        e10.i(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0.0f);
        e10.p(0.0f, 0.0f);
        e10.i(-0.2f, -0.2f, -0.2f, -0.51f, 0.0f, -0.71f);
        e10.p(0.71f, -0.71f);
        e10.o(4.85f, 4.85f);
        e10.h(4.54f, 4.54f, 4.0f, 4.76f, 4.0f, 5.21f);
        e10.v(18.0f);
        e10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        e10.m(12.79f);
        e10.i(0.45f, 0.0f, 0.67f, -0.54f, 0.35f, -0.85f);
        a1.a.B(e10, 17.66f, 17.66f, 7.0f, 16.0f);
        e10.w(-4.76f);
        e10.o(12.76f, 17.0f);
        e10.l(8.0f);
        e10.h(7.45f, 17.0f, 7.0f, 16.55f, 7.0f, 16.0f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3497b = b10;
        return b10;
    }

    public static final k3.e C() {
        k3.e eVar = f3498c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SwapHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(6.14f, 11.86f, -2.78f, 2.79f);
        e10.i(-0.19f, 0.2f, -0.19f, 0.51f, 0.0f, 0.71f);
        e10.p(2.78f, 2.79f);
        e10.i(0.31f, 0.32f, 0.85f, 0.09f, 0.85f, -0.35f);
        e10.o(6.99f, 16.0f);
        e10.o(13.0f, 16.0f);
        e10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e10.s(-0.45f, -1.0f, -1.0f, -1.0f);
        e10.o(6.99f, 14.0f);
        e10.w(-1.79f);
        e10.i(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        a1.a.A(e10, 20.65f, 8.65f, -2.78f, -2.79f);
        e10.i(-0.31f, -0.32f, -0.85f, -0.09f, -0.85f, 0.35f);
        e10.o(17.02f, 8.0f);
        e10.o(11.0f, 8.0f);
        e10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        e10.s(0.45f, 1.0f, 1.0f, 1.0f);
        e10.m(6.01f);
        e10.w(1.79f);
        e10.i(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        e10.p(2.78f, -2.79f);
        e10.i(0.2f, -0.19f, 0.2f, -0.51f, 0.01f, -0.7f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3498c = b10;
        return b10;
    }

    public static final k3.e E() {
        k3.e eVar = f3499d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TouchApp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(8.79f, 9.24f);
        i1Var.v(5.5f);
        i1Var.i(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        i1Var.s(2.5f, 1.12f, 2.5f, 2.5f);
        i1Var.w(3.74f);
        i1Var.i(1.21f, -0.81f, 2.0f, -2.18f, 2.0f, -3.74f);
        i1Var.i(0.0f, -2.49f, -2.01f, -4.5f, -4.5f, -4.5f);
        i1Var.s(-4.5f, 2.01f, -4.5f, 4.5f);
        i1Var.h(6.79f, 7.06f, 7.58f, 8.43f, 8.79f, 9.24f);
        i1Var.e();
        i1Var.q(14.29f, 11.71f);
        i1Var.i(-0.28f, -0.14f, -0.58f, -0.21f, -0.89f, -0.21f);
        i1Var.m(-0.61f);
        i1Var.w(-6.0f);
        i1Var.i(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        i1Var.s(-1.5f, 0.67f, -1.5f, 1.5f);
        i1Var.w(10.74f);
        i1Var.p(-3.44f, -0.72f);
        i1Var.i(-0.37f, -0.08f, -0.76f, 0.04f, -1.03f, 0.31f);
        i1Var.i(-0.43f, 0.44f, -0.43f, 1.14f, 0.0f, 1.58f);
        i1Var.p(4.01f, 4.01f);
        i1Var.h(9.71f, 21.79f, 10.22f, 22.0f, 10.75f, 22.0f);
        i1Var.m(6.1f);
        i1Var.i(1.0f, 0.0f, 1.84f, -0.73f, 1.98f, -1.72f);
        i1Var.p(0.63f, -4.47f);
        i1Var.i(0.12f, -0.85f, -0.32f, -1.69f, -1.09f, -2.07f);
        i1Var.o(14.29f, 11.71f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3499d = b10;
        return b10;
    }

    public static final k3.e F() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TurnSlightLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(11.66f, 5.0f, 11.66f, 5.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.l(7.0f);
        i11.h(6.45f, 4.0f, 6.0f, 4.45f, 6.0f, 5.0f);
        i11.w(3.66f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(0.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.v(7.41f);
        i11.p(5.0f, 5.0f);
        i11.v(19.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(0.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.w(-6.58f);
        i11.i(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        i11.p(-5.0f, -5.0f);
        i11.m(1.24f);
        i11.h(11.21f, 6.0f, 11.66f, 5.55f, 11.66f, 5.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e G() {
        k3.e eVar = f3500f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 d10 = e2.a.d(4.47f, 21.0f, 15.06f);
        d10.i(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
        d10.o(13.73f, 4.99f);
        d10.i(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
        d10.o(2.74f, 18.0f);
        d10.i(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
        d10.e();
        d10.q(12.0f, 14.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.w(-2.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.s(1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(2.0f);
        d10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.z(d10, 13.0f, 18.0f, -2.0f, -2.0f);
        d10.m(2.0f);
        d10.w(2.0f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f3500f = b10;
        return b10;
    }

    public static final int H(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    public static final float I(float f10, float f11, float f12) {
        return (f12 * f11) + ((1 - f12) * f10);
    }

    public static final int J(float f10, int i10, int i11) {
        return i10 + ((int) Math.round((i11 - i10) * f10));
    }

    public static final void L(float[] fArr, float[] fArr2, int i10, float[] fArr3) {
        float s10;
        if (i10 == 0) {
            u3.a.a("At least one point must be provided");
        }
        int i11 = 2 >= i10 ? i10 - 1 : 2;
        int i12 = i11 + 1;
        float[][] fArr4 = new float[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            fArr4[i13] = new float[i10];
        }
        for (int i14 = 0; i14 < i10; i14++) {
            fArr4[0][i14] = 1.0f;
            for (int i15 = 1; i15 < i12; i15++) {
                fArr4[i15][i14] = fArr4[i15 - 1][i14] * fArr[i14];
            }
        }
        float[][] fArr5 = new float[i12];
        for (int i16 = 0; i16 < i12; i16++) {
            fArr5[i16] = new float[i10];
        }
        float[][] fArr6 = new float[i12];
        for (int i17 = 0; i17 < i12; i17++) {
            fArr6[i17] = new float[i12];
        }
        for (int i18 = 0; i18 < i12; i18++) {
            float[] fArr7 = fArr5[i18];
            float[] fArr8 = fArr4[i18];
            j.f("<this>", fArr8);
            j.f("destination", fArr7);
            System.arraycopy(fArr8, 0, fArr7, 0, i10);
            for (int i19 = 0; i19 < i18; i19++) {
                float[] fArr9 = fArr5[i19];
                float s11 = s(fArr7, fArr9);
                for (int i20 = 0; i20 < i10; i20++) {
                    fArr7[i20] = fArr7[i20] - (fArr9[i20] * s11);
                }
            }
            float sqrt = (float) Math.sqrt(s(fArr7, fArr7));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f10 = 1.0f / sqrt;
            for (int i21 = 0; i21 < i10; i21++) {
                fArr7[i21] = fArr7[i21] * f10;
            }
            float[] fArr10 = fArr6[i18];
            for (int i22 = 0; i22 < i12; i22++) {
                if (i22 < i18) {
                    s10 = 0.0f;
                } else {
                    s10 = s(fArr7, fArr4[i22]);
                }
                fArr10[i22] = s10;
            }
        }
        for (int i23 = i11; -1 < i23; i23--) {
            float s12 = s(fArr5[i23], fArr2);
            float[] fArr11 = fArr6[i23];
            int i24 = i23 + 1;
            if (i24 <= i11) {
                int i25 = i11;
                while (true) {
                    s12 -= fArr11[i25] * fArr3[i25];
                    if (i25 != i24) {
                        i25--;
                    }
                }
            }
            fArr3[i23] = s12 / fArr11[i23];
        }
    }

    public static final boolean M(h0 h0Var, Object obj, Object obj2) {
        Object g5 = h0Var.g(obj);
        if (g5 == null) {
            return false;
        }
        if (g5 instanceof i0) {
            i0 i0Var = (i0) g5;
            boolean l10 = i0Var.l(obj2);
            if (l10 && i0Var.g()) {
                h0Var.k(obj);
            }
            return l10;
        }
        if (!g5.equals(obj2)) {
            return false;
        }
        h0Var.k(obj);
        return true;
    }

    public static final void N(h0 h0Var, Object obj) {
        boolean z3;
        long[] jArr = h0Var.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj2 = h0Var.f9571b[i13];
                            Object obj3 = h0Var.f9572c[i13];
                            if (obj3 instanceof i0) {
                                i0 i0Var = (i0) obj3;
                                i0Var.l(obj);
                                z3 = i0Var.g();
                            } else if (obj3 == obj) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                h0Var.l(i13);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public static void O(Window window, boolean z3) {
        int i10;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35) {
            b4.a.g(window, z3);
            return;
        }
        if (i11 >= 30) {
            b4.a.f(window, z3);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z3) {
            i10 = systemUiVisibility & (-1793);
        } else {
            i10 = systemUiVisibility | 1792;
        }
        decorView.setSystemUiVisibility(i10);
    }

    public static x8.b P(x8.d dVar, int i10) {
        boolean z3;
        j.f("<this>", dVar);
        if (i10 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Integer valueOf = Integer.valueOf(i10);
        if (z3) {
            int i11 = dVar.P;
            int i12 = dVar.Q;
            if (dVar.R <= 0) {
                i10 = -i10;
            }
            return new x8.b(i11, i12, i10);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    public static g8.a Q(String str, r8.a aVar, int i10) {
        boolean z3;
        int i11;
        boolean z10 = false;
        if ((i10 & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i10 & 2) == 0) {
            z10 = true;
        }
        if ((i10 & 16) != 0) {
            i11 = -1;
        } else {
            i11 = 6;
        }
        g8.a aVar2 = new g8.a(aVar);
        if (z10) {
            aVar2.setDaemon(true);
        }
        if (i11 > 0) {
            aVar2.setPriority(i11);
        }
        aVar2.setName(str);
        if (z3) {
            aVar2.start();
        }
        return aVar2;
    }

    public static final void R(String str) {
        throw new SQLException("Error code: 21" + ", message: ".concat(str));
    }

    /* JADX WARN: Type inference failed for: r8v14, types: [ha.f, java.lang.Object] */
    public static final String S(String str) {
        InetAddress r4;
        j.f("<this>", str);
        int i10 = 0;
        int i11 = -1;
        if (n.V(str, ":", false)) {
            if (u.R(str, "[", false) && u.J(str, "]")) {
                r4 = r(1, str.length() - 1, str);
            } else {
                r4 = r(0, str.length(), str);
            }
            if (r4 != null) {
                byte[] address = r4.getAddress();
                if (address.length == 16) {
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < address.length) {
                        int i14 = i12;
                        while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                            i14 += 2;
                        }
                        int i15 = i14 - i12;
                        if (i15 > i13 && i15 >= 4) {
                            i11 = i12;
                            i13 = i15;
                        }
                        i12 = i14 + 2;
                    }
                    ?? obj = new Object();
                    while (i10 < address.length) {
                        if (i10 == i11) {
                            obj.z(58);
                            i10 += i13;
                            if (i10 == 16) {
                                obj.z(58);
                            }
                        } else {
                            if (i10 > 0) {
                                obj.z(58);
                            }
                            byte b10 = address[i10];
                            byte[] bArr = v9.b.f9108a;
                            obj.A(((b10 & 255) << 8) | (address[i10 + 1] & 255));
                            i10 += 2;
                        }
                    }
                    return obj.n();
                }
                if (address.length == 4) {
                    return r4.getHostAddress();
                }
                throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
            }
            return null;
        }
        try {
            String ascii = IDN.toASCII(str);
            j.e("toASCII(host)", ascii);
            Locale locale = Locale.US;
            j.e("US", locale);
            String lowerCase = ascii.toLowerCase(locale);
            j.e("this as java.lang.String).toLowerCase(locale)", lowerCase);
            if (lowerCase.length() != 0) {
                int length = lowerCase.length();
                for (int i16 = 0; i16 < length; i16++) {
                    char charAt = lowerCase.charAt(i16);
                    if (j.g(charAt, 31) <= 0 || j.g(charAt, 127) >= 0 || n.e0(" #%/:?@[\\]", charAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            }
            return null;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [x8.d, x8.b] */
    public static x8.d T(int i10, int i11) {
        if (i11 <= Integer.MIN_VALUE) {
            x8.d dVar = x8.d.S;
            return x8.d.S;
        }
        return new x8.b(i10, i11 - 1, 1);
    }

    public static final z2.e a(String str) {
        return new z2.e(d8.h0.E(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x02bb, code lost:
    
        if (r54.e(1) != false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0346, code lost:
    
        if (r54.e(0) == false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x035d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0399 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0349  */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r2v49, types: [y2.r] */
    /* JADX WARN: Type inference failed for: r54v0, types: [k2.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(y2.r r42, final o1.b r43, final j1.j1 r44, final g1.f r45, final boolean r46, final d1.i r47, final float r48, final o1.g r49, q3.a r50, final y2.i r51, final g1.m r52, final s2.d r53, k2.r r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.e.b(y2.r, o1.b, j1.j1, g1.f, boolean, d1.i, float, o1.g, q3.a, y2.i, g1.m, s2.d, k2.r, int, int):void");
    }

    public static final Object[] c(Object[] objArr, int i10, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        l.Y(objArr, objArr2, 0, i10, 6);
        l.V(objArr, objArr2, i10 + 2, i10, objArr.length);
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] d(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        l.Y(objArr, objArr2, 0, i10, 6);
        l.V(objArr, objArr2, i10, i10 + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] e(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        l.Y(objArr, objArr2, 0, i10, 6);
        l.V(objArr, objArr2, i10, i10 + 1, objArr.length);
        return objArr2;
    }

    public static final void f(o oVar) {
        o oVar2;
        j.f("<this>", oVar);
        if (oVar instanceof o) {
            oVar2 = oVar;
        } else {
            oVar2 = null;
        }
        if (oVar2 != null) {
            return;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + s8.u.a(oVar.getClass()));
    }

    public static final void g(h0 h0Var, Object obj, Object obj2) {
        boolean z3;
        Object obj3;
        int f10 = h0Var.f(obj);
        if (f10 < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            obj3 = null;
        } else {
            obj3 = h0Var.f9572c[f10];
        }
        if (obj3 != null) {
            if (obj3 instanceof i0) {
                ((i0) obj3).a(obj2);
            } else if (obj3 != obj2) {
                i0 i0Var = new i0();
                i0Var.a(obj3);
                i0Var.a(obj2);
                obj2 = i0Var;
            }
            obj2 = obj3;
        }
        if (z3) {
            int i10 = ~f10;
            h0Var.f9571b[i10] = obj;
            h0Var.f9572c[i10] = obj2;
            return;
        }
        h0Var.f9572c[f10] = obj2;
    }

    public static final void h(r0 r0Var, r3.u uVar, long j7) {
        r0.h hVar = (r0.h) r0Var.Q;
        hVar.getClass();
        s3.d dVar = (s3.d) hVar.R;
        s3.d dVar2 = (s3.d) hVar.Q;
        boolean b10 = t.b(uVar);
        long j9 = uVar.f7934b;
        if (b10) {
            l.e0(dVar2.f8497d);
            dVar2.e = 0;
            l.e0(dVar.f8497d);
            dVar.e = 0;
            hVar.P = 0L;
        }
        if (!t.d(uVar)) {
            List list = uVar.f7942k;
            if (list == null) {
                list = v.P;
            }
            int i10 = 0;
            for (int size = list.size(); i10 < size; size = size) {
                r3.c cVar = (r3.c) list.get(i10);
                hVar.d(cVar.f7875a, e3.b.f(cVar.f7877c, j7));
                i10++;
            }
            hVar.d(j9, e3.b.f(uVar.f7943l, j7));
        }
        if (t.d(uVar) && j9 - hVar.P > 40) {
            l.e0(dVar2.f8497d);
            dVar2.e = 0;
            l.e0(dVar.f8497d);
            dVar.e = 0;
            hVar.P = 0L;
        }
        hVar.P = j9;
    }

    public static final s9.n i(p9.b bVar) {
        s9.n nVar;
        j.f("<this>", bVar);
        if (bVar instanceof s9.n) {
            nVar = (s9.n) bVar;
        } else {
            nVar = null;
        }
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + s8.u.a(bVar.getClass()));
    }

    public static double j(double d10, double d11, double d12) {
        if (d11 <= d12) {
            if (d10 < d11) {
                return d11;
            }
            if (d10 > d12) {
                return d12;
            }
            return d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + '.');
    }

    public static float k(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            if (f10 > f12) {
                return f12;
            }
            return f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    public static int l(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            if (i10 > i12) {
                return i12;
            }
            return i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    public static long m(long j7, long j9, long j10) {
        if (j9 <= j10) {
            if (j7 < j9) {
                return j9;
            }
            if (j7 > j10) {
                return j10;
            }
            return j7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j10 + " is less than minimum " + j9 + '.');
    }

    public static Comparable n(Float f10, x8.a aVar) {
        j.f("range", aVar);
        float f11 = aVar.f9519b;
        float f12 = aVar.f9518a;
        if (f12 <= f11) {
            if (x8.a.a(f10, Float.valueOf(f12)) && !x8.a.a(Float.valueOf(f12), f10)) {
                return Float.valueOf(f12);
            }
            if (x8.a.a(Float.valueOf(f11), f10) && !x8.a.a(f10, Float.valueOf(f11))) {
                return Float.valueOf(f11);
            }
            return f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + aVar + '.');
    }

    public static h0 o() {
        long[] jArr = o0.f9596a;
        return new h0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static u5.q p(android.content.Context r12) {
        /*
            android.content.pm.PackageManager r0 = r12.getPackageManager()
            java.lang.String r1 = "Package manager required to locate emoji font provider"
            f2.c.j(r1, r0)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "androidx.content.action.LOAD_EMOJI_FONT"
            r1.<init>(r2)
            r2 = 0
            java.util.List r1 = r0.queryIntentContentProviders(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L35
            java.lang.Object r3 = r1.next()
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
            android.content.pm.ProviderInfo r3 = r3.providerInfo
            if (r3 == 0) goto L19
            android.content.pm.ApplicationInfo r5 = r3.applicationInfo
            if (r5 == 0) goto L19
            int r5 = r5.flags
            r6 = 1
            r5 = r5 & r6
            if (r5 != r6) goto L19
            goto L36
        L35:
            r3 = r4
        L36:
            if (r3 != 0) goto L3a
        L38:
            r5 = r4
            goto L6f
        L3a:
            java.lang.String r6 = r3.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            java.lang.String r7 = r3.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r1 = 64
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r7, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            android.content.pm.Signature[] r0 = r0.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            int r3 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
        L4c:
            if (r2 >= r3) goto L5a
            r5 = r0[r2]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            byte[] r5 = r5.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r1.add(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            int r2 = r2 + 1
            goto L4c
        L5a:
            java.util.List r9 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            i5.d r5 = new i5.d     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            java.lang.String r8 = "emojicompat-emoji-font"
            r10 = 0
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            goto L6f
        L68:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L38
        L6f:
            if (r5 != 0) goto L72
            goto L7c
        L72:
            u5.q r4 = new u5.q
            u5.p r0 = new u5.p
            r0.<init>(r12, r5)
            r4.<init>(r0)
        L7c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.e.p(android.content.Context):u5.q");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.net.InetAddress r(int r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.e.r(int, int, java.lang.String):java.net.InetAddress");
    }

    public static final float s(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            f10 += fArr[i10] * fArr2[i10];
        }
        return f10;
    }

    public static final k8.b t(Enum[] enumArr) {
        j.f("entries", enumArr);
        return new k8.b(enumArr);
    }

    public static final float u(float f10) {
        float intBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f10) & 8589934591L) / 3)) + 709952852);
        float f11 = intBitsToFloat - ((intBitsToFloat - (f10 / (intBitsToFloat * intBitsToFloat))) * 0.33333334f);
        return f11 - ((f11 - (f10 / (f11 * f11))) * 0.33333334f);
    }

    public static long v(int i10, int i11, int i12, int i13) {
        int min;
        int i14;
        int i15 = 262142;
        int min2 = Math.min(i12, 262142);
        int i16 = Integer.MAX_VALUE;
        if (i13 == Integer.MAX_VALUE) {
            min = Integer.MAX_VALUE;
        } else {
            min = Math.min(i13, 262142);
        }
        if (min == Integer.MAX_VALUE) {
            i14 = min2;
        } else {
            i14 = min;
        }
        if (i14 >= 8191) {
            if (i14 < 32767) {
                i15 = 65534;
            } else if (i14 < 65535) {
                i15 = 32766;
            } else if (i14 < 262143) {
                i15 = 8190;
            } else {
                u4.b.l(i14);
                throw new RuntimeException();
            }
        }
        if (i11 != Integer.MAX_VALUE) {
            i16 = Math.min(i15, i11);
        }
        return u4.b.a(Math.min(i15, i10), i16, min2, min);
    }

    public static long w(int i10, int i11, int i12, int i13) {
        int min;
        int i14;
        int i15 = 262142;
        int min2 = Math.min(i10, 262142);
        int i16 = Integer.MAX_VALUE;
        if (i11 == Integer.MAX_VALUE) {
            min = Integer.MAX_VALUE;
        } else {
            min = Math.min(i11, 262142);
        }
        if (min == Integer.MAX_VALUE) {
            i14 = min2;
        } else {
            i14 = min;
        }
        if (i14 >= 8191) {
            if (i14 < 32767) {
                i15 = 65534;
            } else if (i14 < 65535) {
                i15 = 32766;
            } else if (i14 < 262143) {
                i15 = 8190;
            } else {
                u4.b.l(i14);
                throw new RuntimeException();
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            i16 = Math.min(i15, i13);
        }
        return u4.b.a(min2, min, Math.min(i15, i12), i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static u9.j x(javax.net.ssl.SSLSession r6) {
        /*
            d8.v r0 = d8.v.P
            java.lang.String r1 = r6.getCipherSuite()
            if (r1 == 0) goto L7b
            java.lang.String r2 = "TLS_NULL_WITH_NULL_NULL"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L12
            r2 = 1
            goto L18
        L12:
            java.lang.String r2 = "SSL_NULL_WITH_NULL_NULL"
            boolean r2 = r1.equals(r2)
        L18:
            if (r2 != 0) goto L6f
            u9.b r2 = u9.g.f8849b
            u9.g r1 = r2.c(r1)
            java.lang.String r2 = r6.getProtocol()
            if (r2 == 0) goto L67
            java.lang.String r3 = "NONE"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L5f
            u9.w r2 = f2.b.f(r2)
            java.security.cert.Certificate[] r3 = r6.getPeerCertificates()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            if (r3 == 0) goto L42
            int r4 = r3.length     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            java.util.List r3 = v9.b.k(r3)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            goto L43
        L42:
            r3 = r0
        L43:
            u9.j r4 = new u9.j
            java.security.cert.Certificate[] r6 = r6.getLocalCertificates()
            if (r6 == 0) goto L54
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            java.util.List r0 = v9.b.k(r6)
        L54:
            a1.c0 r6 = new a1.c0
            r5 = 8
            r6.<init>(r5, r3)
            r4.<init>(r2, r1, r0, r6)
            return r4
        L5f:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r0 = "tlsVersion == NONE"
            r6.<init>(r0)
            throw r6
        L67:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "tlsVersion == null"
            r6.<init>(r0)
            throw r6
        L6f:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r0 = "cipherSuite == "
            java.lang.String r0 = r0.concat(r1)
            r6.<init>(r0)
            throw r6
        L7b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "cipherSuite == null"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.e.x(javax.net.ssl.SSLSession):u9.j");
    }

    public static final String[] y(m mVar) {
        j.d("null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType", mVar);
        return (String[]) ((z2.e) mVar).f10583b.toArray(new String[0]);
    }

    public static String z(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    public abstract g.a D(MainActivity mainActivity, Object obj);

    public abstract Object K(Intent intent, int i10);

    public abstract Intent q(MainActivity mainActivity, Object obj);
}
