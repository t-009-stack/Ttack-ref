package f2;

import a9.n;
import android.hardware.camera2.CameraDevice;
import android.location.Location;
import android.opengl.Matrix;
import android.view.inputmethod.ExtractedText;
import com.oxprobabillity.hardtack.i1;
import f1.n1;
import f3.q0;
import h1.k;
import i4.o0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k2.m;
import k2.r;
import k2.s;
import k2.z0;
import k3.g0;
import l1.q;
import m4.e0;
import m4.x;
import m4.y;
import m4.z;
import n1.f0;
import n4.v;
import o1.p;
import q9.u0;
import s.m0;
import s8.j;
import s8.u;
import y0.w;
import y2.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h implements p9.b, p9.a {

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3506b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3507c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3508d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3509f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f3510g;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3511a;

    public /* synthetic */ h(int i10) {
        this.f3511a = i10;
    }

    public static e0 C(int i10, z zVar) {
        return new e0(i10, zVar, new y(new x[0]));
    }

    public static int D(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        long j7 = (iArr[i10] & 4294967295L) + (iArr2[i11] & 4294967295L) + (i12 & 4294967295L);
        iArr2[i11] = (int) j7;
        long j9 = (iArr[i10 + 1] & 4294967295L) + (iArr2[r6] & 4294967295L) + (j7 >>> 32);
        iArr2[i11 + 1] = (int) j9;
        long j10 = (iArr[i10 + 2] & 4294967295L) + (iArr2[r6] & 4294967295L) + (j9 >>> 32);
        iArr2[i11 + 2] = (int) j10;
        long j11 = (iArr[i10 + 3] & 4294967295L) + (iArr2[r6] & 4294967295L) + (j10 >>> 32);
        iArr2[i11 + 3] = (int) j11;
        long j12 = (iArr[i10 + 4] & 4294967295L) + (iArr2[r6] & 4294967295L) + (j11 >>> 32);
        iArr2[i11 + 4] = (int) j12;
        long j13 = (iArr[i10 + 5] & 4294967295L) + (iArr2[r6] & 4294967295L) + (j12 >>> 32);
        iArr2[i11 + 5] = (int) j13;
        long j14 = (iArr[i10 + 6] & 4294967295L) + (iArr2[r6] & 4294967295L) + (j13 >>> 32);
        iArr2[i11 + 6] = (int) j14;
        long j15 = (iArr[i10 + 7] & 4294967295L) + (4294967295L & iArr2[r10]) + (j14 >>> 32);
        iArr2[i11 + 7] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static ha.e E() {
        ha.e eVar = ha.e.f4510l;
        j.c(eVar);
        ha.e eVar2 = eVar.f4511f;
        if (eVar2 == null) {
            long nanoTime = System.nanoTime();
            ha.e.f4507i.await(ha.e.f4508j, TimeUnit.MILLISECONDS);
            ha.e eVar3 = ha.e.f4510l;
            j.c(eVar3);
            if (eVar3.f4511f != null || System.nanoTime() - nanoTime < ha.e.f4509k) {
                return null;
            }
            return ha.e.f4510l;
        }
        long nanoTime2 = eVar2.f4512g - System.nanoTime();
        if (nanoTime2 > 0) {
            ha.e.f4507i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        ha.e eVar4 = ha.e.f4510l;
        j.c(eVar4);
        eVar4.f4511f = eVar2.f4511f;
        eVar2.f4511f = null;
        return eVar2;
    }

    public static int F(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | (bArr[i10] << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static final z0 J(k kVar, r rVar, int i10) {
        boolean z3;
        Object Q = rVar.Q();
        k2.f fVar = m.f5607a;
        if (Q == fVar) {
            Q = s.x(Boolean.FALSE);
            rVar.m0(Q);
        }
        z0 z0Var = (z0) Q;
        if ((((i10 & 14) ^ 6) > 4 && rVar.g(kVar)) || (i10 & 6) == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        Object Q2 = rVar.Q();
        if (z3 || Q2 == fVar) {
            Q2 = new h1.g(kVar, z0Var, null, 0);
            rVar.m0(Q2);
        }
        s.h(kVar, rVar, (r8.e) Q2);
        return z0Var;
    }

    public static CameraDevice.StateCallback K(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return new CameraDevice.StateCallback();
        }
        if (arrayList.size() == 1) {
            return (CameraDevice.StateCallback) arrayList.get(0);
        }
        return new m0(arrayList);
    }

    public static u9.r M(String str) {
        if (str.equals("http/1.0")) {
            return u9.r.Q;
        }
        if (str.equals("http/1.1")) {
            return u9.r.R;
        }
        if (str.equals("h2_prior_knowledge")) {
            return u9.r.U;
        }
        if (str.equals("h2")) {
            return u9.r.T;
        }
        if (str.equals("spdy/3.1")) {
            return u9.r.S;
        }
        if (str.equals("quic")) {
            return u9.r.V;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static final o1.f N(f0 f0Var, int i10, long j7, p pVar, long j9, i iVar, u4.m mVar, int i11, w wVar) {
        List list;
        n1 n1Var = n1.P;
        Object b10 = pVar.b(i10);
        List list2 = (List) wVar.b(i10);
        if (list2 != null) {
            list = list2;
        } else {
            List a10 = f0Var.a(i10);
            int size = a10.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(((v3.m0) a10.get(i12)).e(j7));
            }
            wVar.i(i10, arrayList);
            list = arrayList;
        }
        return new o1.f(i10, i11, list, j9, b10, iVar, mVar);
    }

    public static int O(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | (bArr[i10] << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static int P(int i10, byte[] bArr) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static final int Q(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i10 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i11 - i15;
            }
        } else if (i12 < 0) {
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                if (i17 < 0) {
                    i17 += i16;
                }
                int i18 = i11 % i16;
                if (i18 < 0) {
                    i18 += i16;
                }
                int i19 = (i17 - i18) % i16;
                if (i19 < 0) {
                    i19 += i16;
                }
                return i19 + i11;
            }
        } else {
            throw new IllegalArgumentException("Step is zero.");
        }
        return i11;
    }

    public static final k3.e R() {
        k3.e eVar = f3506b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Smartphone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(17.0f, 1.01f, 7.0f, 1.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i11.w(18.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(10.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.v(3.0f);
        i11.i(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
        i11.e();
        i11.q(17.0f, 19.0f);
        i11.l(7.0f);
        i11.v(5.0f);
        i11.m(10.0f);
        i11.w(14.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3506b = b10;
        return b10;
    }

    public static final k3.e S() {
        k3.e eVar = f3507c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Stop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 d10 = e2.a.d(8.0f, 6.0f, 8.0f);
        d10.i(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        d10.w(8.0f);
        d10.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        d10.l(8.0f);
        d10.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        d10.v(8.0f);
        d10.i(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        d10.e();
        k3.d.a(dVar, d10.P, q0Var);
        k3.e b10 = dVar.b();
        f3507c = b10;
        return b10;
    }

    public static final k3.e T() {
        k3.e eVar = f3508d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Terminal", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 4.0f);
        i1Var.l(4.0f);
        i1Var.h(2.89f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        i1Var.w(12.0f);
        i1Var.i(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        i1Var.m(16.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(6.0f);
        i1Var.h(22.0f, 4.9f, 21.11f, 4.0f, 20.0f, 4.0f);
        i1Var.e();
        i1Var.q(20.0f, 18.0f);
        i1Var.l(4.0f);
        i1Var.v(8.0f);
        i1Var.m(16.0f);
        i1Var.v(18.0f);
        i1Var.e();
        i1Var.q(12.0f, 16.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(4.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.m(-4.0f);
        i1Var.h(12.45f, 17.0f, 12.0f, 16.55f, 12.0f, 16.0f);
        i1Var.e();
        i1Var.q(6.79f, 9.71f);
        i1Var.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        i1Var.p(2.59f, 2.59f);
        i1Var.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        i1Var.p(-2.59f, 2.59f);
        i1Var.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        i1Var.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.o(8.67f, 13.0f);
        i1Var.p(-1.88f, -1.88f);
        i1Var.h(6.4f, 10.73f, 6.4f, 10.1f, 6.79f, 9.71f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3508d = b10;
        return b10;
    }

    public static final k3.e U() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Tsunami", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(18.16f, 17.98f);
        h6.i(-2.76f, 1.76f, -4.67f, 0.77f, -5.61f, 0.08f);
        h6.i(-0.34f, -0.24f, -0.78f, -0.23f, -1.12f, 0.01f);
        h6.i(-0.97f, 0.7f, -2.83f, 1.65f, -5.55f, -0.06f);
        h6.h(5.55f, 17.8f, 5.13f, 17.78f, 4.81f, 18.0f);
        h6.i(-0.91f, 0.61f, -1.53f, 0.85f, -2.0f, 0.94f);
        h6.h(2.34f, 19.03f, 2.0f, 19.44f, 2.0f, 19.91f);
        h6.w(0.0f);
        h6.i(0.0f, 0.6f, 0.54f, 1.09f, 1.13f, 0.98f);
        h6.i(0.77f, -0.14f, 1.51f, -0.42f, 2.2f, -0.83f);
        h6.i(2.04f, 1.21f, 4.63f, 1.21f, 6.67f, 0.0f);
        h6.i(2.06f, 1.22f, 4.61f, 1.22f, 6.67f, 0.0f);
        h6.i(0.69f, 0.41f, 1.44f, 0.69f, 2.21f, 0.83f);
        h6.i(0.59f, 0.11f, 1.13f, -0.38f, 1.13f, -0.98f);
        h6.w(-0.01f);
        h6.i(0.0f, -0.47f, -0.33f, -0.88f, -0.8f, -0.97f);
        h6.i(-0.49f, -0.1f, -1.11f, -0.34f, -2.02f, -0.94f);
        h6.h(18.88f, 17.79f, 18.47f, 17.78f, 18.16f, 17.98f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        i1 i1Var = new i1(3);
        i1Var.q(19.33f, 12.0f);
        i1Var.l(21.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.p(-1.61f, 0.0f);
        i1Var.i(-1.86f, 0.0f, -3.4f, -1.5f, -3.39f, -3.36f);
        i1Var.i(0.0f, -0.37f, 0.06f, -0.7f, 0.16f, -1.05f);
        i1Var.h(16.53f, 4.3f, 15.6f, 3.03f, 14.27f, 3.0f);
        i1Var.h(14.18f, 3.0f, 14.09f, 3.0f, 14.0f, 3.0f);
        i1Var.h(7.36f, 3.0f, 2.15f, 8.03f, 2.01f, 14.5f);
        i1Var.p(0.0f, 0.03f);
        i1Var.i(-0.04f, 1.13f, 1.07f, 1.98f, 2.14f, 1.6f);
        i1Var.i(0.4f, -0.14f, 0.78f, -0.32f, 1.15f, -0.54f);
        i1Var.i(2.08f, 1.2f, 4.64f, 1.22f, 6.7f, -0.02f);
        i1Var.i(2.06f, 1.22f, 4.61f, 1.22f, 6.67f, 0.0f);
        i1Var.i(0.68f, 0.41f, 1.42f, 0.68f, 2.18f, 0.82f);
        i1Var.i(0.6f, 0.11f, 1.16f, -0.36f, 1.16f, -0.98f);
        i1Var.w(-0.01f);
        i1Var.i(0.0f, -0.46f, -0.32f, -0.88f, -0.78f, -0.97f);
        i1Var.i(-0.49f, -0.09f, -1.12f, -0.33f, -2.03f, -0.94f);
        i1Var.i(-0.31f, -0.21f, -0.73f, -0.22f, -1.05f, -0.01f);
        i1Var.i(-2.73f, 1.74f, -4.63f, 0.77f, -5.58f, 0.09f);
        i1Var.i(-0.35f, -0.25f, -0.81f, -0.26f, -1.16f, -0.01f);
        i1Var.i(-0.15f, 0.11f, -0.09f, 0.06f, -0.32f, 0.2f);
        i1Var.h(10.39f, 12.82f, 10.0f, 11.7f, 10.0f, 10.5f);
        i1Var.i(0.0f, -2.58f, 1.77f, -4.74f, 4.21f, -5.33f);
        i1Var.h(14.08f, 5.68f, 14.0f, 6.19f, 14.0f, 6.67f);
        i1Var.h(14.0f, 9.61f, 16.39f, 12.0f, 19.33f, 12.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, f10);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e V() {
        k3.e eVar = f3509f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Umbrella", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(17.12f, 6.28f, 14.5f, 6.92f);
        i11.o(13.0f, 5.77f);
        i11.v(3.88f);
        i11.v(3.4f);
        i11.i(0.0f, -0.26f, 0.22f, -0.48f, 0.5f, -0.48f);
        i11.i(0.23f, 0.0f, 0.43f, 0.16f, 0.49f, 0.36f);
        i11.h(14.1f, 3.7f, 14.49f, 4.0f, 14.94f, 4.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.i(0.0f, -0.1f, -0.02f, -0.2f, -0.05f, -0.3f);
        i11.h(15.59f, 1.72f, 14.63f, 1.0f, 13.5f, 1.0f);
        i11.h(12.12f, 1.0f, 11.0f, 2.07f, 11.0f, 3.4f);
        i11.w(0.48f);
        i11.w(1.89f);
        i11.o(9.5f, 6.92f);
        i11.o(6.88f, 6.28f);
        i11.h(6.5f, 6.19f, 6.16f, 6.55f, 6.28f, 6.92f);
        i11.p(4.77f, 14.39f);
        i11.h(11.2f, 21.77f, 11.6f, 22.0f, 12.0f, 22.0f);
        i11.s(0.8f, -0.23f, 0.95f, -0.69f);
        i11.p(4.77f, -14.39f);
        i11.h(17.84f, 6.55f, 17.5f, 6.19f, 17.12f, 6.28f);
        a1.a.u(i11, 11.0f, 14.8f, 9.03f, 8.86f);
        i11.p(0.92f, 0.23f);
        i11.p(0.76f, -0.58f);
        i11.o(11.0f, 8.29f);
        i11.v(14.8f);
        i11.e();
        i11.q(13.0f, 14.8f);
        i11.v(8.29f);
        i11.p(0.28f, 0.22f);
        i11.p(0.76f, 0.58f);
        i11.p(0.92f, -0.23f);
        i11.o(13.0f, 14.8f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3509f = b10;
        return b10;
    }

    public static final k3.e W() {
        k3.e eVar = f3510g;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Wc", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(5.5f, 21.0f);
        i1Var.w(-6.5f);
        i1Var.o(5.0f, 14.5f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.o(4.0f, 9.0f);
        i1Var.i(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        i1Var.m(3.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        i1Var.w(4.5f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.m(-0.5f);
        i1Var.o(9.5f, 21.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.m(-2.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.e();
        i1Var.q(18.0f, 21.0f);
        i1Var.w(-5.0f);
        i1Var.m(1.61f);
        i1Var.i(0.68f, 0.0f, 1.16f, -0.67f, 0.95f, -1.32f);
        i1Var.p(-2.1f, -6.31f);
        i1Var.h(18.18f, 7.55f, 17.42f, 7.0f, 16.56f, 7.0f);
        i1Var.m(-0.12f);
        i1Var.i(-0.86f, 0.0f, -1.63f, 0.55f, -1.9f, 1.37f);
        i1Var.p(-2.1f, 6.31f);
        i1Var.i(-0.22f, 0.65f, 0.26f, 1.32f, 0.95f, 1.32f);
        i1Var.o(15.0f, 16.0f);
        i1Var.w(5.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(1.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.e();
        i1Var.q(7.5f, 6.0f);
        i1Var.i(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        i1Var.s(-0.89f, -2.0f, -2.0f, -2.0f);
        i1Var.s(-2.0f, 0.89f, -2.0f, 2.0f);
        i1Var.s(0.89f, 2.0f, 2.0f, 2.0f);
        i1Var.e();
        i1Var.q(16.5f, 6.0f);
        i1Var.i(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        i1Var.s(-0.89f, -2.0f, -2.0f, -2.0f);
        i1Var.s(-2.0f, 0.89f, -2.0f, 2.0f);
        i1Var.s(0.89f, 2.0f, 2.0f, 2.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3510g = b10;
        return b10;
    }

    public static boolean X(int[] iArr, int[] iArr2) {
        for (int i10 = 7; i10 >= 0; i10--) {
            int i11 = iArr[i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static void Y(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) (i10 >>> 24);
        bArr[i11 + 1] = (byte) (i10 >>> 16);
        bArr[i11 + 2] = (byte) (i10 >>> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    public static void Z(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static boolean a0(Location location, Location location2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean equals;
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        if (time > 120000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (time < -120000) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (time > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z3) {
            return true;
        }
        if (z10) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        if (accuracy > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (accuracy < 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (accuracy > 200) {
            z14 = true;
        } else {
            z14 = false;
        }
        String provider = location.getProvider();
        String provider2 = location2.getProvider();
        if (provider == null) {
            if (provider2 == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = provider.equals(provider2);
        }
        if (z13) {
            return true;
        }
        if (z11 && !z12) {
            return true;
        }
        if (z11 && !z14 && equals) {
            return true;
        }
        return false;
    }

    public static int b0(int i10, byte[] bArr) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static void c0(int i10, int i11, byte[] bArr, int[] iArr) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            iArr[i10 + i13] = b0(i12, bArr);
            i12 += 4;
        }
    }

    public static void d0(long j7, int i10, byte[] bArr) {
        Y(bArr, (int) (j7 >>> 32), i10);
        Y(bArr, (int) (j7 & 4294967295L), i10 + 4);
    }

    public static void e0(long j7, int i10, byte[] bArr) {
        Z(bArr, (int) (4294967295L & j7), i10);
        Z(bArr, (int) (j7 >>> 32), i10 + 4);
    }

    public static final long f0(long j7, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) + ((int) (j9 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) + ((int) (j9 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static void g0(float[] fArr, float f10) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, f10, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static void h0(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.0f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, 0.0f);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [e8.f, v5.b] */
    public static v5.b k0(MappedByteBuffer mappedByteBuffer) {
        long j7;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i10 = duplicate.getShort() & 65535;
        if (i10 <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i11 = 0;
            while (true) {
                if (i11 < i10) {
                    int i12 = duplicate.getInt();
                    duplicate.position(duplicate.position() + 4);
                    j7 = duplicate.getInt() & 4294967295L;
                    duplicate.position(duplicate.position() + 4);
                    if (1835365473 == i12) {
                        break;
                    }
                    i11++;
                } else {
                    j7 = -1;
                    break;
                }
            }
            if (j7 != -1) {
                duplicate.position(duplicate.position() + ((int) (j7 - duplicate.position())));
                duplicate.position(duplicate.position() + 12);
                long j9 = duplicate.getInt() & 4294967295L;
                for (int i13 = 0; i13 < j9; i13++) {
                    int i14 = duplicate.getInt();
                    long j10 = duplicate.getInt() & 4294967295L;
                    duplicate.getInt();
                    if (1164798569 == i14 || 1701669481 == i14) {
                        duplicate.position((int) (j10 + j7));
                        ?? fVar = new e8.f();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        fVar.S = duplicate;
                        fVar.P = position;
                        int i15 = position - duplicate.getInt(position);
                        fVar.Q = i15;
                        fVar.R = ((ByteBuffer) fVar.S).getShort(i15);
                        return fVar;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final long l0(long j7) {
        return (Math.round(Float.intBitsToFloat((int) (j7 & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j7 >> 32))) << 32);
    }

    public static void m0(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >>> 24);
        bArr[i10 + 1] = (byte) (i11 >>> 16);
        bArr[i10 + 2] = (byte) (i11 >>> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public static void n0(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) i11;
        bArr[i10 + 1] = (byte) (i11 >>> 8);
        bArr[i10 + 2] = (byte) (i11 >>> 16);
        bArr[i10 + 3] = (byte) (i11 >>> 24);
    }

    public static void o0(int[] iArr, int[] iArr2) {
        long j7 = iArr[0] & 4294967295L;
        int i10 = 16;
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i12 - 1;
            long j9 = iArr[i12] & 4294967295L;
            long j10 = j9 * j9;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j10 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j10 >>> 1);
            i11 = (int) j10;
            if (i13 <= 0) {
                long j11 = j7 * j7;
                long j12 = (j11 >>> 33) | ((i11 << 31) & 4294967295L);
                iArr2[0] = (int) j11;
                int i14 = ((int) (j11 >>> 32)) & 1;
                long j13 = iArr[1] & 4294967295L;
                long j14 = (j13 * j7) + j12;
                int i15 = (int) j14;
                iArr2[1] = i14 | (i15 << 1);
                long j15 = iArr[2] & 4294967295L;
                long j16 = (j15 * j7) + (iArr2[2] & 4294967295L) + (j14 >>> 32);
                int i16 = (int) j16;
                iArr2[2] = (i16 << 1) | (i15 >>> 31);
                long b10 = e2.a.b(j15, j13, j16 >>> 32, iArr2[3] & 4294967295L);
                long j17 = (iArr2[4] & 4294967295L) + (b10 >>> 32);
                long j18 = iArr[3] & 4294967295L;
                long j19 = (iArr2[5] & 4294967295L) + (j17 >>> 32);
                long j20 = j17 & 4294967295L;
                long j21 = (iArr2[6] & 4294967295L) + (j19 >>> 32);
                long j22 = j19 & 4294967295L;
                long j23 = (j18 * j7) + (b10 & 4294967295L);
                int i17 = (int) j23;
                iArr2[3] = (i16 >>> 31) | (i17 << 1);
                int i18 = i17 >>> 31;
                long b11 = e2.a.b(j18, j13, j23 >>> 32, j20);
                long b12 = e2.a.b(j18, j15, b11 >>> 32, j22);
                long j24 = j21 + (b12 >>> 32);
                long j25 = b12 & 4294967295L;
                long j26 = iArr[4] & 4294967295L;
                long j27 = (iArr2[7] & 4294967295L) + (j24 >>> 32);
                long j28 = (iArr2[8] & 4294967295L) + (j27 >>> 32);
                long j29 = j27 & 4294967295L;
                long j30 = (j26 * j7) + (b11 & 4294967295L);
                int i19 = (int) j30;
                iArr2[4] = i18 | (i19 << 1);
                long b13 = e2.a.b(j26, j13, j30 >>> 32, j25);
                long b14 = e2.a.b(j26, j15, b13 >>> 32, j24 & 4294967295L);
                long b15 = e2.a.b(j26, j18, b14 >>> 32, j29);
                long j31 = b14 & 4294967295L;
                long j32 = j28 + (b15 >>> 32);
                long j33 = b15 & 4294967295L;
                long j34 = iArr[5] & 4294967295L;
                long j35 = (iArr2[9] & 4294967295L) + (j32 >>> 32);
                long j36 = (j34 * j7) + (b13 & 4294967295L);
                int i20 = (int) j36;
                iArr2[5] = (i19 >>> 31) | (i20 << 1);
                int i21 = i20 >>> 31;
                long b16 = e2.a.b(j34, j13, j36 >>> 32, j31);
                long b17 = e2.a.b(j34, j15, b16 >>> 32, j33);
                long b18 = e2.a.b(j34, j18, b17 >>> 32, j32 & 4294967295L);
                long j37 = b17 & 4294967295L;
                long b19 = e2.a.b(j34, j26, b18 >>> 32, j35 & 4294967295L);
                long j38 = b18 & 4294967295L;
                long j39 = (iArr2[10] & 4294967295L) + (j35 >>> 32) + (b19 >>> 32);
                long j40 = iArr[6] & 4294967295L;
                long j41 = (iArr2[11] & 4294967295L) + (j39 >>> 32);
                long j42 = (iArr2[12] & 4294967295L) + (j41 >>> 32);
                long j43 = (j40 * j7) + (b16 & 4294967295L);
                int i22 = (int) j43;
                iArr2[6] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                long b20 = e2.a.b(j40, j13, j43 >>> 32, j37);
                long b21 = e2.a.b(j40, j15, b20 >>> 32, j38);
                long b22 = e2.a.b(j40, j18, b21 >>> 32, b19 & 4294967295L);
                long j44 = b21 & 4294967295L;
                long b23 = e2.a.b(j40, j26, b22 >>> 32, j39 & 4294967295L);
                long j45 = b22 & 4294967295L;
                long b24 = e2.a.b(j40, j34, b23 >>> 32, j41 & 4294967295L);
                long j46 = j42 + (b24 >>> 32);
                long j47 = iArr[7] & 4294967295L;
                long j48 = (iArr2[13] & 4294967295L) + (j46 >>> 32);
                long j49 = (iArr2[14] & 4294967295L) + (j48 >>> 32);
                long j50 = j48 & 4294967295L;
                long j51 = (j47 * j7) + (b20 & 4294967295L);
                int i24 = (int) j51;
                iArr2[7] = (i24 << 1) | i23;
                int i25 = i24 >>> 31;
                long b25 = e2.a.b(j47, j13, j51 >>> 32, j44);
                long b26 = e2.a.b(j47, j15, b25 >>> 32, j45);
                long b27 = e2.a.b(j47, j18, b26 >>> 32, b23 & 4294967295L);
                long b28 = e2.a.b(j47, j26, b27 >>> 32, b24 & 4294967295L);
                long b29 = e2.a.b(j47, j34, b28 >>> 32, j46 & 4294967295L);
                long b30 = e2.a.b(j47, j40, b29 >>> 32, j50);
                long j52 = j49 + (b30 >>> 32);
                int i26 = (int) b25;
                iArr2[8] = (i26 << 1) | i25;
                int i27 = (int) b26;
                iArr2[9] = (i26 >>> 31) | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) b27;
                iArr2[10] = i28 | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) b28;
                iArr2[11] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) b29;
                iArr2[12] = i32 | (i33 << 1);
                int i34 = i33 >>> 31;
                int i35 = (int) b30;
                iArr2[13] = i34 | (i35 << 1);
                int i36 = i35 >>> 31;
                int i37 = (int) j52;
                iArr2[14] = i36 | (i37 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j52 >>> 32))) << 1) | (i37 >>> 31);
                return;
            }
            i12 = i13;
        }
    }

    public static final ExtractedText p0(v vVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = vVar.f6871a.Q;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j7 = vVar.f6872b;
        extractedText.selectionStart = o0.f(j7);
        extractedText.selectionEnd = o0.e(j7);
        extractedText.flags = !n.W(vVar.f6871a.Q, '\n') ? 1 : 0;
        return extractedText;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public static final int q0(l1.p pVar) {
        ?? r02 = pVar.f6047k;
        if (r02.isEmpty()) {
            return 0;
        }
        int size = r02.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += ((q) r02.get(i11)).f6067n;
        }
        return (i10 / r02.size()) + pVar.f6054r;
    }

    @Override // p9.b
    public double B() {
        L();
        throw null;
    }

    public abstract boolean G(z4.h hVar, z4.d dVar, z4.d dVar2);

    public abstract boolean H(z4.h hVar, Object obj, Object obj2);

    public abstract boolean I(z4.h hVar, z4.g gVar, z4.g gVar2);

    public void L() {
        throw new IllegalArgumentException(u.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // p9.a
    public Object a(o9.e eVar, int i10, m9.a aVar, Object obj) {
        j.f("descriptor", eVar);
        j.f("deserializer", aVar);
        if (!aVar.d().h() && !h()) {
            return null;
        }
        return A(aVar);
    }

    @Override // p9.b
    public abstract long b();

    @Override // p9.b
    public p9.b c(o9.e eVar) {
        j.f("descriptor", eVar);
        return this;
    }

    @Override // p9.a
    public long d(o9.e eVar, int i10) {
        j.f("descriptor", eVar);
        return b();
    }

    @Override // p9.a
    public p9.b e(u0 u0Var, int i10) {
        j.f("descriptor", u0Var);
        return c(u0Var.j(i10));
    }

    @Override // p9.a
    public boolean f(o9.e eVar, int i10) {
        j.f("descriptor", eVar);
        return g();
    }

    @Override // p9.b
    public boolean g() {
        L();
        throw null;
    }

    @Override // p9.b
    public boolean h() {
        return true;
    }

    public int hashCode() {
        switch (this.f3511a) {
            case j1.d.f4950h /* 15 */:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // p9.b
    public char i() {
        L();
        throw null;
    }

    public abstract void i0(z4.g gVar, z4.g gVar2);

    @Override // p9.a
    public byte j(u0 u0Var, int i10) {
        j.f("descriptor", u0Var);
        return q();
    }

    public abstract void j0(z4.g gVar, Thread thread);

    @Override // p9.a
    public float k(u0 u0Var, int i10) {
        j.f("descriptor", u0Var);
        return v();
    }

    @Override // p9.a
    public Object l(o9.e eVar, int i10, m9.a aVar, Object obj) {
        j.f("descriptor", eVar);
        j.f("deserializer", aVar);
        return A(aVar);
    }

    @Override // p9.a
    public double m(o9.e eVar, int i10) {
        j.f("descriptor", eVar);
        return B();
    }

    @Override // p9.b
    public p9.a n(o9.e eVar) {
        j.f("descriptor", eVar);
        return this;
    }

    @Override // p9.b
    public abstract int o();

    @Override // p9.b
    public int p(o9.e eVar) {
        j.f("enumDescriptor", eVar);
        L();
        throw null;
    }

    @Override // p9.b
    public abstract byte q();

    @Override // p9.a
    public char r(u0 u0Var, int i10) {
        j.f("descriptor", u0Var);
        return i();
    }

    @Override // p9.a
    public short s(u0 u0Var, int i10) {
        j.f("descriptor", u0Var);
        return t();
    }

    @Override // p9.b
    public abstract short t();

    public String toString() {
        switch (this.f3511a) {
            case j1.d.f4950h /* 15 */:
                String b10 = u.a(getClass()).b();
                j.c(b10);
                return b10;
            default:
                return super.toString();
        }
    }

    @Override // p9.b
    public String u() {
        L();
        throw null;
    }

    @Override // p9.b
    public float v() {
        L();
        throw null;
    }

    @Override // p9.a
    public String w(o9.e eVar, int i10) {
        j.f("descriptor", eVar);
        return u();
    }

    @Override // p9.a
    public void y(o9.e eVar) {
        j.f("descriptor", eVar);
    }

    @Override // p9.a
    public int z(o9.e eVar, int i10) {
        j.f("descriptor", eVar);
        return o();
    }
}
