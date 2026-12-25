package f2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import c8.a0;
import com.oxprobabillity.hardtack.i1;
import com.oxprobabillity.hardtack.zl;
import com.oxprobabillity.hardtack.zn;
import d8.l;
import d9.x;
import f0.n;
import f1.n1;
import f1.t0;
import f3.q0;
import f3.s;
import f3.w;
import h2.p4;
import ha.i;
import j1.j1;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import k2.m;
import k2.t1;
import k2.u2;
import k2.z0;
import k3.g0;
import l1.p;
import m1.v;
import m1.y;
import n1.e0;
import n1.g1;
import n1.i0;
import org.maplibre.android.log.Logger;
import s.d0;
import s.o0;
import s8.j;
import u4.o;
import y2.r;
import y3.e1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f3484a = null;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3485b = null;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3486c = null;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3487d = null;
    public static k3.e e = null;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3488f = null;

    /* renamed from: g, reason: collision with root package name */
    public static int f3489g = 3;

    public static final int A(p pVar) {
        long g5;
        if (pVar.f6052p == n1.P) {
            g5 = pVar.g() & 4294967295L;
        } else {
            g5 = pVar.g() >> 32;
        }
        return (int) g5;
    }

    public static final long B(double d10) {
        return L((float) d10, 4294967296L);
    }

    public static final long C(int i10) {
        return L(i10, 4294967296L);
    }

    public static final k3.e D() {
        k3.e eVar = f3485b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SportsEsports", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(21.58f, 16.09f, -1.09f, -7.66f);
        e10.h(20.21f, 6.46f, 18.52f, 5.0f, 16.53f, 5.0f);
        e10.l(7.47f);
        e10.h(5.48f, 5.0f, 3.79f, 6.46f, 3.51f, 8.43f);
        e10.p(-1.09f, 7.66f);
        e10.h(2.2f, 17.63f, 3.39f, 19.0f, 4.94f, 19.0f);
        e10.m(0.0f);
        e10.i(0.68f, 0.0f, 1.32f, -0.27f, 1.8f, -0.75f);
        e10.o(9.0f, 16.0f);
        e10.m(6.0f);
        e10.p(2.25f, 2.25f);
        e10.i(0.48f, 0.48f, 1.13f, 0.75f, 1.8f, 0.75f);
        e10.m(0.0f);
        e10.h(20.61f, 19.0f, 21.8f, 17.63f, 21.58f, 16.09f);
        e10.e();
        e10.q(11.0f, 11.0f);
        e10.l(9.0f);
        e10.w(2.0f);
        e10.l(8.0f);
        e10.w(-2.0f);
        e10.l(6.0f);
        e10.w(-1.0f);
        e10.m(2.0f);
        e10.v(8.0f);
        e10.m(1.0f);
        e10.w(2.0f);
        e10.m(2.0f);
        e10.v(11.0f);
        e10.e();
        e10.q(15.0f, 10.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        e10.s(1.0f, 0.45f, 1.0f, 1.0f);
        e10.h(16.0f, 9.55f, 15.55f, 10.0f, 15.0f, 10.0f);
        e10.e();
        e10.q(17.0f, 13.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        e10.s(1.0f, 0.45f, 1.0f, 1.0f);
        e10.h(18.0f, 12.55f, 17.55f, 13.0f, 17.0f, 13.0f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3485b = b10;
        return b10;
    }

    public static final k3.e E() {
        k3.e eVar = f3486c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Straighten", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(21.0f, 6.0f, 3.0f, 6.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i11.w(8.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(18.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.o(23.0f, 8.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.u(i11, 20.0f, 16.0f, 4.0f, 16.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.o(3.0f, 9.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(1.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.s(1.0f, -0.45f, 1.0f, -1.0f);
        i11.o(7.0f, 8.0f);
        i11.m(2.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.s(1.0f, -0.45f, 1.0f, -1.0f);
        i11.o(11.0f, 8.0f);
        i11.m(2.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.s(1.0f, -0.45f, 1.0f, -1.0f);
        i11.o(15.0f, 8.0f);
        i11.m(2.0f);
        i11.w(3.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.s(1.0f, -0.45f, 1.0f, -1.0f);
        i11.o(19.0f, 8.0f);
        i11.m(1.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(6.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3486c = b10;
        return b10;
    }

    public static final k3.e F() {
        k3.e eVar = f3487d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Thunderstorm", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(17.92f, 7.02f);
        h6.h(17.45f, 4.18f, 14.97f, 2.0f, 12.0f, 2.0f);
        h6.h(9.82f, 2.0f, 7.83f, 3.18f, 6.78f, 5.06f);
        h6.h(4.09f, 5.41f, 2.0f, 7.74f, 2.0f, 10.5f);
        h6.h(2.0f, 13.53f, 4.47f, 16.0f, 7.5f, 16.0f);
        h6.m(10.0f);
        h6.i(2.48f, 0.0f, 4.5f, -2.02f, 4.5f, -4.5f);
        h6.h(22.0f, 9.16f, 20.21f, 7.23f, 17.92f, 7.02f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        i1 e10 = e2.a.e(15.95f, 20.11f, -0.84f, -0.42f);
        e10.p(0.9f, -1.03f);
        e10.i(0.36f, -0.42f, 0.32f, -1.05f, -0.09f, -1.41f);
        e10.i(-0.42f, -0.36f, -1.05f, -0.32f, -1.41f, 0.09f);
        e10.p(-1.75f, 2.0f);
        e10.i(-0.2f, 0.23f, -0.29f, 0.55f, -0.23f, 0.85f);
        e10.i(0.06f, 0.3f, 0.26f, 0.56f, 0.53f, 0.7f);
        e10.p(0.84f, 0.42f);
        e10.o(13.0f, 22.34f);
        e10.i(-0.36f, 0.42f, -0.32f, 1.05f, 0.09f, 1.41f);
        e10.i(0.19f, 0.17f, 0.42f, 0.25f, 0.66f, 0.25f);
        e10.i(0.28f, 0.0f, 0.55f, -0.12f, 0.75f, -0.34f);
        e10.p(1.75f, -2.0f);
        e10.i(0.2f, -0.23f, 0.29f, -0.55f, 0.23f, -0.85f);
        e10.h(16.42f, 20.5f, 16.22f, 20.24f, 15.95f, 20.11f);
        e10.e();
        q0 f11 = e2.a.f(dVar, e10.P, f10, j7);
        i1 i11 = a1.a.i(9.95f, 20.11f, 9.1f, 19.68f);
        i11.p(0.9f, -1.03f);
        i11.i(0.36f, -0.42f, 0.32f, -1.05f, -0.09f, -1.41f);
        i11.i(-0.42f, -0.36f, -1.05f, -0.32f, -1.41f, 0.09f);
        i11.p(-1.75f, 2.0f);
        i11.i(-0.2f, 0.23f, -0.29f, 0.55f, -0.23f, 0.85f);
        i11.i(0.06f, 0.3f, 0.26f, 0.56f, 0.53f, 0.7f);
        i11.p(0.84f, 0.42f);
        i11.o(7.0f, 22.34f);
        i11.i(-0.36f, 0.42f, -0.32f, 1.05f, 0.09f, 1.41f);
        i11.h(7.28f, 23.92f, 7.52f, 24.0f, 7.75f, 24.0f);
        i11.i(0.28f, 0.0f, 0.55f, -0.12f, 0.75f, -0.34f);
        i11.p(1.75f, -2.0f);
        i11.i(0.2f, -0.23f, 0.29f, -0.55f, 0.23f, -0.85f);
        i11.h(10.42f, 20.5f, 10.22f, 20.24f, 9.95f, 20.11f);
        i11.e();
        k3.d.a(dVar, i11.P, f11);
        k3.e b10 = dVar.b();
        f3487d = b10;
        return b10;
    }

    public static final k3.e G() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TurnSharpLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(8.0f, 6.83f, 0.88f, 0.88f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e10.o(7.71f, 3.71f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.o(3.71f, 6.29f);
        e10.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.o(6.0f, 6.83f);
        e10.v(13.0f);
        e10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        e10.m(8.0f);
        e10.w(5.0f);
        e10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e10.m(0.0f);
        e10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e10.w(-5.0f);
        e10.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        e10.l(8.0f);
        e10.v(6.83f);
        e10.o(8.0f, 6.83f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e H() {
        k3.e eVar = f3488f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.ViewInAr", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(2.0f, 6.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.v(4.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(1.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.r(5.55f, 1.0f, 5.0f, 1.0f);
        h6.l(4.0f);
        h6.h(2.34f, 1.0f, 1.0f, 2.34f, 1.0f, 4.0f);
        h6.w(1.0f);
        h6.h(1.0f, 5.55f, 1.45f, 6.0f, 2.0f, 6.0f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        i1 i1Var = new i1(3);
        i1Var.q(5.0f, 21.0f);
        i1Var.l(4.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.w(-1.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.w(1.0f);
        i1Var.i(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        i1Var.m(1.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.r(5.55f, 21.0f, 5.0f, 21.0f);
        i1Var.e();
        q0 f11 = e2.a.f(dVar, i1Var.P, f10, j7);
        i1 d10 = e2.a.d(20.0f, 1.0f, -1.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.s(0.45f, 1.0f, 1.0f, 1.0f);
        d10.m(1.0f);
        d10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(1.0f);
        d10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        d10.v(4.0f);
        d10.h(23.0f, 2.34f, 21.66f, 1.0f, 20.0f, 1.0f);
        d10.e();
        q0 f12 = e2.a.f(dVar, d10.P, f11, j7);
        i1 h10 = a1.a.h(22.0f, 18.0f);
        h10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h10.w(1.0f);
        h10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h10.m(-1.0f);
        h10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h10.s(0.45f, 1.0f, 1.0f, 1.0f);
        h10.m(1.0f);
        h10.i(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        h10.w(-1.0f);
        h10.h(23.0f, 18.45f, 22.55f, 18.0f, 22.0f, 18.0f);
        h10.e();
        q0 f13 = e2.a.f(dVar, h10.P, f12, j7);
        i1 i1Var2 = new i1(3);
        i1Var2.q(19.0f, 14.87f);
        i1Var2.v(9.13f);
        i1Var2.i(0.0f, -0.72f, -0.38f, -1.38f, -1.0f, -1.73f);
        i1Var2.p(-5.0f, -2.88f);
        i1Var2.i(-0.31f, -0.18f, -0.65f, -0.27f, -1.0f, -0.27f);
        i1Var2.s(-0.69f, 0.09f, -1.0f, 0.27f);
        i1Var2.o(6.0f, 7.39f);
        i1Var2.h(5.38f, 7.75f, 5.0f, 8.41f, 5.0f, 9.13f);
        i1Var2.w(5.74f);
        i1Var2.i(0.0f, 0.72f, 0.38f, 1.38f, 1.0f, 1.73f);
        i1Var2.p(5.0f, 2.88f);
        i1Var2.i(0.31f, 0.18f, 0.65f, 0.27f, 1.0f, 0.27f);
        i1Var2.s(0.69f, -0.09f, 1.0f, -0.27f);
        i1Var2.p(5.0f, -2.88f);
        i1Var2.h(18.62f, 16.25f, 19.0f, 15.59f, 19.0f, 14.87f);
        a1.a.A(i1Var2, 11.0f, 17.17f, -4.0f, -2.3f);
        i1Var2.w(-4.63f);
        i1Var2.p(4.0f, 2.33f);
        i1Var2.v(17.17f);
        i1Var2.e();
        i1Var2.q(12.0f, 10.84f);
        i1Var2.o(8.04f, 8.53f);
        i1Var2.o(12.0f, 6.25f);
        i1Var2.p(3.96f, 2.28f);
        i1Var2.o(12.0f, 10.84f);
        i1Var2.e();
        i1Var2.q(17.0f, 14.87f);
        i1Var2.p(-4.0f, 2.3f);
        i1Var2.w(-4.6f);
        i1Var2.p(4.0f, -2.33f);
        i1Var2.v(14.87f);
        i1Var2.e();
        k3.d.a(dVar, i1Var2.P, f13);
        k3.e b10 = dVar.b();
        f3488f = b10;
        return b10;
    }

    public static void I(String str, String str2) {
        if (J(4, str)) {
            Log.i(str, str2);
        }
    }

    public static boolean J(int i10, String str) {
        if (f3489g > i10 && !Log.isLoggable(str, i10)) {
            return false;
        }
        return true;
    }

    public static void K(int i10, String str) {
        Logger.log(i10, "Mbgl-HttpRequest", str);
    }

    public static final long L(float f10, long j7) {
        long floatToRawIntBits = j7 | (Float.floatToRawIntBits(f10) & 4294967295L);
        u4.p[] pVarArr = o.f8680b;
        return floatToRawIntBits;
    }

    public static final boolean M(String str) {
        j.f("method", str);
        if (!str.equals("GET") && !str.equals("HEAD")) {
            return true;
        }
        return false;
    }

    public static String N(X509Certificate x509Certificate) {
        StringBuilder sb2 = new StringBuilder("sha256/");
        i iVar = i.S;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        j.e("publicKey.encoded", encoded);
        int length = encoded.length;
        int i10 = 0;
        g.o(encoded.length, 0, length);
        byte[] Z = l.Z(encoded, 0, length);
        i iVar2 = new i(Z);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(Z, 0, iVar2.a());
        byte[] digest = messageDigest.digest();
        j.c(digest);
        new i(digest);
        byte[] bArr = ha.a.f4505a;
        j.f("map", bArr);
        byte[] bArr2 = new byte[((digest.length + 2) / 3) * 4];
        int length2 = digest.length - (digest.length % 3);
        int i11 = 0;
        while (i10 < length2) {
            byte b10 = digest[i10];
            int i12 = i10 + 2;
            byte b11 = digest[i10 + 1];
            i10 += 3;
            byte b12 = digest[i12];
            bArr2[i11] = bArr[(b10 & 255) >> 2];
            bArr2[i11 + 1] = bArr[((b10 & 3) << 4) | ((b11 & 255) >> 4)];
            int i13 = i11 + 3;
            bArr2[i11 + 2] = bArr[((b11 & 15) << 2) | ((b12 & 255) >> 6)];
            i11 += 4;
            bArr2[i13] = bArr[b12 & 63];
        }
        int length3 = digest.length - length2;
        if (length3 != 1) {
            if (length3 == 2) {
                int i14 = i10 + 1;
                byte b13 = digest[i10];
                byte b14 = digest[i14];
                bArr2[i11] = bArr[(b13 & 255) >> 2];
                bArr2[i11 + 1] = bArr[((b13 & 3) << 4) | ((b14 & 255) >> 4)];
                bArr2[i11 + 2] = bArr[(b14 & 15) << 2];
                bArr2[i11 + 3] = 61;
            }
        } else {
            byte b15 = digest[i10];
            bArr2[i11] = bArr[(b15 & 255) >> 2];
            bArr2[i11 + 1] = bArr[(b15 & 3) << 4];
            bArr2[i11 + 2] = 61;
            bArr2[i11 + 3] = 61;
        }
        sb2.append(new String(bArr2, a9.b.f263a));
        return sb2.toString();
    }

    public static final byte[] O(InputStream inputStream) {
        j.f("<this>", inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        p(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        j.e("toByteArray(...)", byteArray);
        return byteArray;
    }

    public static int P(float f10) {
        float f11;
        if (f10 < 0.0f) {
            f11 = -0.5f;
        } else {
            f11 = 0.5f;
        }
        return (int) (f10 + f11);
    }

    public static int Q(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        return i10;
    }

    public static void R(n nVar, ArrayList arrayList) {
        if (nVar instanceof f0.o) {
            ArrayList arrayList2 = ((f0.o) nVar).f3254a;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                R((n) obj, arrayList);
            }
            return;
        }
        if (nVar instanceof o0) {
            arrayList.add(((o0) nVar).f8224a);
        } else {
            arrayList.add(new d0(nVar));
        }
    }

    public static String S(int i10) {
        if (i10 == 1) {
            return "Clip";
        }
        if (i10 == 2) {
            return "Ellipsis";
        }
        if (i10 == 5) {
            return "MiddleEllipsis";
        }
        if (i10 == 3) {
            return "Visible";
        }
        if (i10 == 4) {
            return "StartEllipsis";
        }
        return "Invalid";
    }

    public static void T(String str, String str2) {
        if (J(5, str)) {
            Log.w(str, str2);
        }
    }

    public static void U(String str, String str2, Throwable th) {
        if (J(5, str)) {
            Log.w(str, str2, th);
        }
    }

    public static final void a(final r rVar, v vVar, final m1.c cVar, final j1 j1Var, final t0 t0Var, final boolean z3, final d1.i iVar, final j1.i iVar2, final j1.g gVar, final r8.c cVar2, k2.r rVar2, final int i10, final int i11) {
        int i12;
        int i13;
        boolean z10;
        v vVar2;
        boolean z11;
        boolean z12;
        boolean z13;
        i0 i0Var;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        Object mVar;
        Object obj;
        boolean z21;
        v vVar3;
        y8.c cVar3;
        boolean z22;
        r rVar3;
        boolean z23;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean i23;
        int i24;
        int i25;
        int i26;
        rVar2.d0(708740370);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i26 = 4;
            } else {
                i26 = 2;
            }
            i12 = i26 | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(vVar)) {
                i25 = 32;
            } else {
                i25 = 16;
            }
            i12 |= i25;
        }
        if ((i10 & 384) == 0) {
            if ((i10 & 512) == 0) {
                i23 = rVar2.g(cVar);
            } else {
                i23 = rVar2.i(cVar);
            }
            if (i23) {
                i24 = 256;
            } else {
                i24 = 128;
            }
            i12 |= i24;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(j1Var)) {
                i22 = 2048;
            } else {
                i22 = 1024;
            }
            i12 |= i22;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.h(false)) {
                i21 = 16384;
            } else {
                i21 = 8192;
            }
            i12 |= i21;
        }
        if ((i10 & 196608) == 0) {
            if (rVar2.h(true)) {
                i20 = 131072;
            } else {
                i20 = 65536;
            }
            i12 |= i20;
        }
        if ((i10 & 1572864) == 0) {
            if (rVar2.g(t0Var)) {
                i19 = 1048576;
            } else {
                i19 = 524288;
            }
            i12 |= i19;
        }
        if ((i10 & 12582912) == 0) {
            if (rVar2.h(z3)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i12 |= i18;
        }
        if ((i10 & 100663296) == 0) {
            if (rVar2.g(iVar)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i12 |= i17;
        }
        if ((i10 & 805306368) == 0) {
            if (rVar2.g(iVar2)) {
                i16 = 536870912;
            } else {
                i16 = 268435456;
            }
            i12 |= i16;
        }
        if ((i11 & 6) == 0) {
            if (rVar2.g(gVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i13 = i11 | i15;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            if (rVar2.i(cVar2)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i13 |= i14;
        }
        if ((i12 & 306783379) == 306783378 && (i13 & 19) == 18) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (rVar2.T(i12 & 1, z10)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
            }
            rVar2.r();
            int i27 = i12 >> 3;
            int i28 = i27 & 14;
            int i29 = i28 | (i13 & 112);
            z0 B = k2.s.B(cVar2, rVar2);
            int i30 = i12;
            if ((((i29 & 14) ^ 6) > 4 && rVar2.g(vVar)) || (i29 & 6) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q = rVar2.Q();
            Object obj2 = m.f5607a;
            if (z11 || Q == obj2) {
                k2.f fVar = k2.f.T;
                int i31 = 0;
                int i32 = 4;
                Class<u2> cls = u2.class;
                Q = new p4(i31, i32, cls, k2.s.p(fVar, new zl(15, k2.s.p(fVar, new zn(B, 6)), vVar)), "value", "getValue()Ljava/lang/Object;");
                rVar2.m0(Q);
            }
            y8.c cVar4 = (y8.c) Q;
            int i33 = i28 | ((i30 >> 9) & 112);
            if ((((i33 & 14) ^ 6) > 4 && rVar2.g(vVar)) || (i33 & 6) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z24 = z12;
            if ((((i33 & 112) ^ 48) > 32 && rVar2.h(false)) || (i33 & 48) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z25 = z24 | z13;
            Object Q2 = rVar2.Q();
            if (z25 || Q2 == obj2) {
                Q2 = new y(vVar);
                rVar2.m0(Q2);
            }
            y yVar = (y) Q2;
            Object Q3 = rVar2.Q();
            if (Q3 == obj2) {
                Q3 = k2.s.n(rVar2);
                rVar2.m0(Q3);
            }
            x xVar = (x) Q3;
            w wVar = (w) rVar2.k(e1.f9698g);
            if (!((Boolean) rVar2.k(e1.f9713v)).booleanValue()) {
                i0Var = g1.f6741a;
            } else {
                i0Var = null;
            }
            i0 i0Var2 = i0Var;
            int i34 = (i30 & 524272) | ((i13 << 18) & 3670016) | ((i30 >> 6) & 29360128);
            if ((((i34 & 112) ^ 48) > 32 && rVar2.g(vVar)) || (i34 & 48) == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            if ((((i34 & 896) ^ 384) > 256 && rVar2.g(cVar)) || (i34 & 384) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            boolean z26 = z15 | z14;
            if ((((i34 & 7168) ^ 3072) > 2048 && rVar2.g(j1Var)) || (i34 & 3072) == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z27 = z26 | z16;
            if ((((57344 & i34) ^ 24576) > 16384 && rVar2.h(false)) || (i34 & 24576) == 16384) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z28 = z27 | z17;
            if ((((458752 & i34) ^ 196608) > 131072 && rVar2.h(true)) || (i34 & 196608) == 131072) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean z29 = z28 | z18;
            if ((((i34 & 3670016) ^ 1572864) > 1048576 && rVar2.g(gVar)) || (i34 & 1572864) == 1048576) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z30 = z29 | z19;
            if ((((i34 & 29360128) ^ 12582912) > 8388608 && rVar2.g(iVar2)) || (i34 & 12582912) == 8388608) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean g5 = z20 | z30 | rVar2.g(wVar);
            Object Q4 = rVar2.Q();
            if (!g5 && Q4 != obj2) {
                vVar3 = vVar;
                mVar = Q4;
                obj = obj2;
                cVar3 = cVar4;
                z21 = true;
            } else {
                obj = obj2;
                z21 = true;
                mVar = new m1.m(vVar, j1Var, cVar4, cVar, iVar2, gVar, xVar, wVar, i0Var2);
                vVar3 = vVar;
                cVar3 = cVar4;
                rVar2.m0(mVar);
            }
            e0 e0Var = (e0) mVar;
            n1 n1Var = n1.P;
            if (z3) {
                rVar2.c0(27281635);
                if (((i28 ^ 6) > 4 && rVar2.g(vVar3)) || (i27 & 6) == 4) {
                    z23 = z21;
                } else {
                    z23 = false;
                }
                Object Q5 = rVar2.Q();
                if (z23 || Q5 == obj) {
                    Q5 = new m1.d(vVar3);
                    rVar2.m0(Q5);
                }
                z22 = false;
                rVar3 = n1.m.m((m1.d) Q5, vVar3.f6554n, false, n1Var);
                rVar2.q(false);
            } else {
                z22 = false;
                rVar2.c0(27577840);
                rVar2.q(false);
                rVar3 = y2.o.f9663a;
            }
            y8.c cVar5 = cVar3;
            v vVar4 = vVar3;
            r s10 = d1.n.s(n1.m.n(rVar.e(vVar3.f6551k).e(vVar3.f6552l), cVar3, yVar, n1Var, z3, z22).e(rVar3).e(vVar3.f6553m.f6800i), vVar4, n1Var, iVar, z3, z22, t0Var, vVar3.f6546f, null);
            vVar2 = vVar4;
            n1.m.a(cVar5, s10, vVar2.f6555o, e0Var, rVar2, 0);
        } else {
            vVar2 = vVar;
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            final v vVar5 = vVar2;
            u10.f5679d = new r8.e() { // from class: m1.j
                @Override // r8.e
                public final Object e(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    f2.c.a(y2.r.this, vVar5, cVar, j1Var, t0Var, z3, iVar, iVar2, gVar, cVar2, (k2.r) obj3, k2.s.G(i10 | 1), k2.s.G(i11));
                    return a0.f1343a;
                }
            };
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(r3.k0 r7, j8.a r8) {
        /*
            boolean r0 = r8 instanceof w1.a
            if (r0 == 0) goto L13
            r0 = r8
            w1.a r0 = (w1.a) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            w1.a r0 = new w1.a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            r3.k0 r7 = r0.S
            za.b.H(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            za.b.H(r8)
        L34:
            r0.S = r7
            r0.U = r3
            r3.m r8 = r3.m.Q
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            r3.l r8 = (r3.l) r8
            int r2 = r8.f7914d
            java.lang.Object r8 = r8.f7911a
            r2 = r2 & 66
            if (r2 == 0) goto L34
            int r2 = r8.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L63
            java.lang.Object r6 = r8.get(r5)
            r3.u r6 = (r3.u) r6
            boolean r6 = r3.t.a(r6)
            if (r6 != 0) goto L60
            goto L34
        L60:
            int r5 = r5 + 1
            goto L51
        L63:
            java.lang.Object r7 = r8.get(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.c.b(r3.k0, j8.a):java.lang.Object");
    }

    public static final Bundle c(c8.j... jVarArr) {
        Bundle bundle = new Bundle(jVarArr.length);
        for (c8.j jVar : jVarArr) {
            String str = (String) jVar.P;
            Object obj = jVar.Q;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                j.c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(str, (Serializable) obj);
                } else {
                    throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else if (obj instanceof SizeF) {
                bundle.putSizeF(str, (SizeF) obj);
            } else {
                throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
            }
        }
        return bundle;
    }

    public static void d(String str, boolean z3) {
        if (z3) {
        } else {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void e(boolean z3) {
        if (z3) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static void f(int i10, int i11, int i12, String str) {
        if (i10 >= i11) {
            if (i10 <= i12) {
                return;
            }
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i11 + ", " + i12 + "] (too high)");
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i11 + ", " + i12 + "] (too low)");
    }

    public static final void g(long j7) {
        boolean z3;
        u4.p[] pVarArr = o.f8680b;
        if ((j7 & 1095216660480L) == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            u4.i.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final void h(long j7, long j9) {
        u4.p[] pVarArr = o.f8680b;
        if ((j7 & 1095216660480L) == 0 || (1095216660480L & j9) == 0) {
            u4.i.a("Cannot perform operation for Unspecified type.");
        }
        if (!u4.p.a(o.b(j7), o.b(j9))) {
            u4.i.a("Cannot perform operation for " + ((Object) u4.p.b(o.b(j7))) + " and " + ((Object) u4.p.b(o.b(j9))));
        }
    }

    public static final void i(int i10, int i11) {
        if (i10 >= 0 && i10 < i11) {
        } else {
            throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
        }
    }

    public static void j(String str, Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static final void k(int i10, int i11) {
        if (i10 >= 0 && i10 <= i11) {
        } else {
            throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
        }
    }

    public static final void l(int i10, int i11, int i12) {
        if (i10 >= 0 && i11 <= i12) {
            if (i10 <= i11) {
                return;
            } else {
                throw new IllegalArgumentException(e2.a.g(i10, i11, "fromIndex: ", " > toIndex: "));
            }
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i10 + ", toIndex: " + i11 + ", size: " + i12);
    }

    public static void m(String str, boolean z3) {
        if (z3) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public static String n(int i10) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
        decimalFormat.applyPattern("#.###");
        return "rgba(" + ((i10 >> 16) & 255) + ", " + ((i10 >> 8) & 255) + ", " + (i10 & 255) + ", " + decimalFormat.format(((i10 >> 24) & 255) / 255.0f) + ")";
    }

    public static int o(int i10, int i11) {
        int i12 = i10 - i11;
        if (i12 > i11) {
            i12 = i11;
            i11 = i12;
        }
        int i13 = 1;
        int i14 = 1;
        while (i10 > i11) {
            i13 *= i10;
            if (i14 <= i12) {
                i13 /= i14;
                i14++;
            }
            i10--;
        }
        while (i14 <= i12) {
            i13 /= i14;
            i14++;
        }
        return i13;
    }

    public static final long p(InputStream inputStream, OutputStream outputStream, int i10) {
        j.f("<this>", inputStream);
        byte[] bArr = new byte[i10];
        int read = inputStream.read(bArr);
        long j7 = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j7 += read;
            read = inputStream.read(bArr);
        }
        return j7;
    }

    public static void q(String str, String str2) {
        if (J(3, str)) {
            Log.d(str, str2);
        }
    }

    public static void r(String str, String str2, Throwable th) {
        if (J(3, str)) {
            Log.d(str, str2, th);
        }
    }

    public static float s(float f10, float f11, float f12, float f13) {
        double d10 = f10 - f12;
        double d11 = f11 - f13;
        return (float) Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static float t(int i10, int i11, int i12, int i13) {
        double d10 = i10 - i12;
        double d11 = i11 - i13;
        return (float) Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static void u(String str, String str2) {
        if (J(6, str)) {
            Log.e(str, str2);
        }
    }

    public static void v(String str, String str2, Throwable th) {
        if (J(6, str)) {
            Log.e(str, str2, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:274:0x050b, code lost:
    
        if ("gta8wifi".equalsIgnoreCase(r6) == false) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x055e, code lost:
    
        if (a9.u.R(r3, "sp", false) != false) goto L311;
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0644  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oxprobabillity.hardtack.i1 w(t.b r17) {
        /*
            Method dump skipped, instructions count: 1650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.c.w(t.b):com.oxprobabillity.hardtack.i1");
    }

    public static final long x(double d10) {
        return L((float) d10, 8589934592L);
    }

    public static int y(int[] iArr, int i10, boolean z3) {
        boolean z10;
        int[] iArr2 = iArr;
        int i11 = 0;
        for (int i12 : iArr2) {
            i11 += i12;
        }
        int length = iArr2.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int i16 = length - 1;
            if (i13 < i16) {
                int i17 = 1 << i13;
                i15 |= i17;
                int i18 = 1;
                while (i18 < iArr2[i13]) {
                    int i19 = i11 - i18;
                    int i20 = length - i13;
                    int i21 = i20 - 2;
                    int o10 = o(i19 - 1, i21);
                    if (z3 && i15 == 0) {
                        int i22 = i20 - 1;
                        if (i19 - i22 >= i22) {
                            o10 -= o(i19 - i20, i21);
                        }
                    }
                    boolean z11 = true;
                    if (i20 - 1 > 1) {
                        int i23 = i19 - i21;
                        int i24 = 0;
                        while (i23 > i10) {
                            i24 += o((i19 - i23) - 1, i20 - 3);
                            i23--;
                            z11 = z11;
                        }
                        z10 = z11;
                        o10 -= (i16 - i13) * i24;
                    } else {
                        z10 = true;
                        if (i19 > i10) {
                            o10--;
                        }
                    }
                    i14 += o10;
                    i18++;
                    i15 &= ~i17;
                    iArr2 = iArr;
                }
                i11 -= i18;
                i13++;
                iArr2 = iArr;
            } else {
                return i14;
            }
        }
    }

    public static final k3.e z() {
        k3.e eVar = f3484a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.ShoppingCart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(7.0f, 18.0f);
        h6.i(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        h6.r(5.9f, 22.0f, 7.0f, 22.0f);
        h6.s(2.0f, -0.9f, 2.0f, -2.0f);
        h6.s(-0.9f, -2.0f, -2.0f, -2.0f);
        h6.e();
        h6.q(1.0f, 3.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(1.0f);
        h6.p(3.6f, 7.59f);
        h6.p(-1.35f, 2.44f);
        h6.h(4.52f, 15.37f, 5.48f, 17.0f, 7.0f, 17.0f);
        h6.m(11.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.o(7.0f, 15.0f);
        h6.p(1.1f, -2.0f);
        h6.m(7.45f);
        h6.i(0.75f, 0.0f, 1.41f, -0.41f, 1.75f, -1.03f);
        h6.p(3.58f, -6.49f);
        h6.i(0.37f, -0.66f, -0.11f, -1.48f, -0.87f, -1.48f);
        h6.o(5.21f, 4.0f);
        h6.p(-0.67f, -1.43f);
        h6.i(-0.16f, -0.35f, -0.52f, -0.57f, -0.9f, -0.57f);
        h6.o(2.0f, 2.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.e();
        h6.q(17.0f, 18.0f);
        h6.i(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        h6.s(0.89f, 2.0f, 1.99f, 2.0f);
        h6.s(2.0f, -0.9f, 2.0f, -2.0f);
        h6.s(-0.9f, -2.0f, -2.0f, -2.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3484a = b10;
        return b10;
    }
}
