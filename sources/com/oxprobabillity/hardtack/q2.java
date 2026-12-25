package com.oxprobabillity.hardtack;

import a9.l;
import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PathMeasure;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.view.textclassifier.TextClassification;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import c.f;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.im;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q2 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ q2(SensorManager sensorManager, Sensor sensor, hl hlVar) {
        this.P = 5;
        wc wcVar = wc.f2330a;
        this.Q = sensorManager;
        this.R = sensor;
        this.S = hlVar;
    }

    private final Object d(Object obj) {
        Integer e;
        Integer d10;
        Integer d11;
        Integer e10;
        i4.l0 l0Var;
        i4.l0 l0Var2;
        s1.h1 h1Var;
        s1.h1 h1Var2;
        i4.l0 l0Var3;
        i4.l0 l0Var4;
        s1.h1 h1Var3;
        s1.h1 h1Var4;
        Integer d12;
        Integer e11;
        Integer e12;
        Integer d13;
        l0.a aVar;
        s1.i0 i0Var = (s1.i0) this.Q;
        s1.z0 z0Var = (s1.z0) this.R;
        s8.q qVar = (s8.q) this.S;
        d2.m1 m1Var = (d2.m1) obj;
        int i10 = 19;
        n4.v vVar = null;
        switch (i0Var.ordinal()) {
            case 0:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    if (i4.o0.c(m1Var.f2710f)) {
                        m1Var.i();
                        break;
                    } else if (m1Var.f()) {
                        int f10 = i4.o0.f(m1Var.f2710f);
                        m1Var.q(f10, f10);
                        break;
                    } else {
                        int e13 = i4.o0.e(m1Var.f2710f);
                        m1Var.q(e13, e13);
                        break;
                    }
                }
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    if (i4.o0.c(m1Var.f2710f)) {
                        m1Var.m();
                        break;
                    } else if (m1Var.f()) {
                        int e14 = i4.o0.e(m1Var.f2710f);
                        m1Var.q(e14, e14);
                        break;
                    } else {
                        int f11 = i4.o0.f(m1Var.f2710f);
                        m1Var.q(f11, f11);
                        break;
                    }
                }
                break;
            case Logger.VERBOSE /* 2 */:
                d2.z1 z1Var = m1Var.e;
                z1Var.f2808a = null;
                i4.g gVar = m1Var.f2711g;
                String str = gVar.Q;
                String str2 = gVar.Q;
                if (str.length() > 0) {
                    if (m1Var.f()) {
                        z1Var.f2808a = null;
                        if (str2.length() > 0 && (d10 = m1Var.d()) != null) {
                            int intValue = d10.intValue();
                            m1Var.q(intValue, intValue);
                            break;
                        }
                    } else {
                        z1Var.f2808a = null;
                        if (str2.length() > 0 && (e = m1Var.e()) != null) {
                            int intValue2 = e.intValue();
                            m1Var.q(intValue2, intValue2);
                            break;
                        }
                    }
                }
                break;
            case Logger.DEBUG /* 3 */:
                d2.z1 z1Var2 = m1Var.e;
                z1Var2.f2808a = null;
                i4.g gVar2 = m1Var.f2711g;
                String str3 = gVar2.Q;
                String str4 = gVar2.Q;
                if (str3.length() > 0) {
                    if (m1Var.f()) {
                        z1Var2.f2808a = null;
                        if (str4.length() > 0 && (e10 = m1Var.e()) != null) {
                            int intValue3 = e10.intValue();
                            m1Var.q(intValue3, intValue3);
                            break;
                        }
                    } else {
                        z1Var2.f2808a = null;
                        if (str4.length() > 0 && (d11 = m1Var.d()) != null) {
                            int intValue4 = d11.intValue();
                            m1Var.q(intValue4, intValue4);
                            break;
                        }
                    }
                }
                break;
            case Logger.INFO /* 4 */:
                m1Var.j();
                break;
            case 5:
                m1Var.l();
                break;
            case 6:
                m1Var.o();
                break;
            case 7:
                m1Var.n();
                break;
            case 8:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    if (m1Var.f()) {
                        m1Var.o();
                        break;
                    } else {
                        m1Var.n();
                        break;
                    }
                }
                break;
            case j1.d.f4947d /* 9 */:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    if (m1Var.f()) {
                        m1Var.n();
                        break;
                    } else {
                        m1Var.o();
                        break;
                    }
                }
                break;
            case j1.d.f4948f /* 10 */:
                if (m1Var.f2711g.Q.length() > 0 && (l0Var = m1Var.f2708c) != null) {
                    int g5 = m1Var.g(l0Var, -1);
                    m1Var.q(g5, g5);
                    break;
                }
                break;
            case 11:
                if (m1Var.f2711g.Q.length() > 0 && (l0Var2 = m1Var.f2708c) != null) {
                    int g10 = m1Var.g(l0Var2, 1);
                    m1Var.q(g10, g10);
                    break;
                }
                break;
            case 12:
            case 48:
                break;
            case 13:
                if (m1Var.f2711g.Q.length() > 0 && (h1Var = m1Var.f2713i) != null) {
                    int h6 = m1Var.h(h1Var, -1);
                    m1Var.q(h6, h6);
                    break;
                }
                break;
            case 14:
                if (m1Var.f2711g.Q.length() > 0 && (h1Var2 = m1Var.f2713i) != null) {
                    int h10 = m1Var.h(h1Var2, 1);
                    m1Var.q(h10, h10);
                    break;
                }
                break;
            case j1.d.f4950h /* 15 */:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    m1Var.q(0, 0);
                    break;
                }
                break;
            case 16:
                m1Var.e.f2808a = null;
                i4.g gVar3 = m1Var.f2711g;
                if (gVar3.Q.length() > 0) {
                    int length = gVar3.Q.length();
                    m1Var.q(length, length);
                    break;
                }
                break;
            case 17:
                z0Var.f8462b.d(false);
                break;
            case 18:
                z0Var.f8462b.p();
                break;
            case 19:
                z0Var.f8462b.f();
                break;
            case 20:
                List a10 = m1Var.a(new j1.g2(18));
                if (a10 != null) {
                    z0Var.a(a10);
                    break;
                }
                break;
            case 21:
                List a11 = m1Var.a(new j1.g2(i10));
                if (a11 != null) {
                    z0Var.a(a11);
                    break;
                }
                break;
            case 22:
                List a12 = m1Var.a(new j1.g2(20));
                if (a12 != null) {
                    z0Var.a(a12);
                    break;
                }
                break;
            case 23:
                List a13 = m1Var.a(new j1.g2(21));
                if (a13 != null) {
                    z0Var.a(a13);
                    break;
                }
                break;
            case 24:
                List a14 = m1Var.a(new j1.g2(22));
                if (a14 != null) {
                    z0Var.a(a14);
                    break;
                }
                break;
            case 25:
                List a15 = m1Var.a(new j1.g2(23));
                if (a15 != null) {
                    z0Var.a(a15);
                    break;
                }
                break;
            case 26:
                m1Var.e.f2808a = null;
                i4.g gVar4 = m1Var.f2711g;
                if (gVar4.Q.length() > 0) {
                    m1Var.q(0, gVar4.Q.length());
                    break;
                }
                break;
            case 27:
                m1Var.i();
                m1Var.p();
                break;
            case 28:
                m1Var.m();
                m1Var.p();
                break;
            case 29:
                if (m1Var.f2711g.Q.length() > 0 && (l0Var3 = m1Var.f2708c) != null) {
                    int g11 = m1Var.g(l0Var3, -1);
                    m1Var.q(g11, g11);
                }
                m1Var.p();
                break;
            case 30:
                if (m1Var.f2711g.Q.length() > 0 && (l0Var4 = m1Var.f2708c) != null) {
                    int g12 = m1Var.g(l0Var4, 1);
                    m1Var.q(g12, g12);
                }
                m1Var.p();
                break;
            case 31:
                if (m1Var.f2711g.Q.length() > 0 && (h1Var3 = m1Var.f2713i) != null) {
                    int h11 = m1Var.h(h1Var3, -1);
                    m1Var.q(h11, h11);
                }
                m1Var.p();
                break;
            case 32:
                if (m1Var.f2711g.Q.length() > 0 && (h1Var4 = m1Var.f2713i) != null) {
                    int h12 = m1Var.h(h1Var4, 1);
                    m1Var.q(h12, h12);
                }
                m1Var.p();
                break;
            case 33:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    m1Var.q(0, 0);
                }
                m1Var.p();
                break;
            case 34:
                m1Var.e.f2808a = null;
                i4.g gVar5 = m1Var.f2711g;
                if (gVar5.Q.length() > 0) {
                    int length2 = gVar5.Q.length();
                    m1Var.q(length2, length2);
                }
                m1Var.p();
                break;
            case 35:
                d2.z1 z1Var3 = m1Var.e;
                z1Var3.f2808a = null;
                i4.g gVar6 = m1Var.f2711g;
                String str5 = gVar6.Q;
                String str6 = gVar6.Q;
                if (str5.length() > 0) {
                    if (m1Var.f()) {
                        z1Var3.f2808a = null;
                        if (str6.length() > 0 && (e11 = m1Var.e()) != null) {
                            int intValue5 = e11.intValue();
                            m1Var.q(intValue5, intValue5);
                        }
                    } else {
                        z1Var3.f2808a = null;
                        if (str6.length() > 0 && (d12 = m1Var.d()) != null) {
                            int intValue6 = d12.intValue();
                            m1Var.q(intValue6, intValue6);
                        }
                    }
                }
                m1Var.p();
                break;
            case 36:
                d2.z1 z1Var4 = m1Var.e;
                z1Var4.f2808a = null;
                i4.g gVar7 = m1Var.f2711g;
                String str7 = gVar7.Q;
                String str8 = gVar7.Q;
                if (str7.length() > 0) {
                    if (m1Var.f()) {
                        z1Var4.f2808a = null;
                        if (str8.length() > 0 && (d13 = m1Var.d()) != null) {
                            int intValue7 = d13.intValue();
                            m1Var.q(intValue7, intValue7);
                        }
                    } else {
                        z1Var4.f2808a = null;
                        if (str8.length() > 0 && (e12 = m1Var.e()) != null) {
                            int intValue8 = e12.intValue();
                            m1Var.q(intValue8, intValue8);
                        }
                    }
                }
                m1Var.p();
                break;
            case 37:
                m1Var.j();
                m1Var.p();
                break;
            case 38:
                m1Var.l();
                m1Var.p();
                break;
            case 39:
                m1Var.o();
                m1Var.p();
                break;
            case 40:
                m1Var.n();
                m1Var.p();
                break;
            case 41:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    if (m1Var.f()) {
                        m1Var.o();
                    } else {
                        m1Var.n();
                    }
                }
                m1Var.p();
                break;
            case 42:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    if (m1Var.f()) {
                        m1Var.n();
                    } else {
                        m1Var.o();
                    }
                }
                m1Var.p();
                break;
            case 43:
                m1Var.e.f2808a = null;
                if (m1Var.f2711g.Q.length() > 0) {
                    long j7 = m1Var.f2710f;
                    int i11 = i4.o0.f4777c;
                    int i12 = (int) (j7 & 4294967295L);
                    m1Var.q(i12, i12);
                    break;
                }
                break;
            case 44:
                if (!z0Var.e) {
                    z0Var.a(z.c.J(new n4.a("\n", 1)));
                    break;
                } else {
                    qVar.P = z0Var.f8461a.f8416x.Q.f8410r.c(z0Var.f8471l);
                    break;
                }
            case 45:
                if (!z0Var.e) {
                    z0Var.a(z.c.J(new n4.a("\t", 1)));
                    break;
                } else {
                    qVar.P = false;
                    break;
                }
            case 46:
                s1.n1 n1Var = z0Var.f8467h;
                if (n1Var != null) {
                    n1Var.a(n4.v.a(m1Var.f2712h, m1Var.f2711g, m1Var.f2710f, 4));
                }
                s1.n1 n1Var2 = z0Var.f8467h;
                if (n1Var2 != null) {
                    l0.a aVar2 = n1Var2.f8375a;
                    if (aVar2 != null && (aVar = (l0.a) aVar2.Q) != null) {
                        n1Var2.f8375a = aVar;
                        n1Var2.f8377c -= ((n4.v) aVar2.R).f6871a.Q.length();
                        n1Var2.f8376b = new l0.a(i10, n1Var2.f8376b, (n4.v) aVar2.R);
                        vVar = (n4.v) aVar.R;
                    }
                    if (vVar != null) {
                        z0Var.f8470k.g(vVar);
                        break;
                    }
                }
                break;
            case 47:
                s1.n1 n1Var3 = z0Var.f8467h;
                if (n1Var3 != null) {
                    l0.a aVar3 = n1Var3.f8376b;
                    if (aVar3 != null) {
                        n1Var3.f8376b = (l0.a) aVar3.Q;
                        n4.v vVar2 = (n4.v) aVar3.R;
                        n1Var3.f8375a = new l0.a(i10, n1Var3.f8375a, vVar2);
                        n1Var3.f8377c = vVar2.f6871a.Q.length() + n1Var3.f8377c;
                        vVar = (n4.v) aVar3.R;
                    }
                    if (vVar != null) {
                        z0Var.f8470k.g(vVar);
                        break;
                    }
                }
                break;
            default:
                throw new RuntimeException();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v111, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // r8.c
    public final Object g(Object obj) {
        long j7;
        boolean z3;
        long j9;
        long d10;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        f3.s sVar;
        long j10;
        f3.p b10;
        t4.n nVar;
        f3.r rVar;
        long j11;
        float f15;
        i4.e eVar;
        int i11;
        boolean z14;
        s2.d dVar;
        s2.d dVar2;
        s2.d dVar3;
        int i12 = this.P;
        int i13 = 10;
        int i14 = 9;
        int i15 = 6;
        int i16 = 5;
        int i17 = 3;
        int i18 = 2;
        final int i19 = 0;
        c8.a0 a0Var = c8.a0.f1343a;
        final int i20 = 1;
        Object obj2 = this.S;
        Object obj3 = this.R;
        Object obj4 = this.Q;
        switch (i12) {
            case 0:
                String str = (String) obj3;
                l1.i iVar = (l1.i) obj;
                s8.j.f("$this$LazyColumn", iVar);
                a9.h hVar = new a9.h((List) obj4);
                int i21 = 0;
                iVar.q(hVar.a(), new y2(i21, new b8.b0(8), hVar), new z2(i21, hVar), new s2.d(new a3(hVar, hVar, str, i21), true, 2039820996));
                l1.i.p(iVar, "top", new s2.d(new e(i20, str, (c2) obj2), true, 1185096141), 2);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                androidx.lifecycle.t tVar = (androidx.lifecycle.t) obj4;
                id idVar = (id) obj3;
                s8.j.f("$this$DisposableEffect", (k2.i0) obj);
                jd jdVar = new jd(0, (k2.z0) obj2);
                tVar.g().a(jdVar);
                rd.f2112b = idVar;
                return new a1.j(tVar, jdVar, idVar, 2);
            case Logger.VERBOSE /* 2 */:
                Sensor sensor = (Sensor) obj4;
                SensorManager sensorManager = (SensorManager) obj3;
                s8.j.f("$this$DisposableEffect", (k2.i0) obj);
                zf zfVar = new zf((k2.z0) obj2);
                if (sensor != null) {
                    sensorManager.registerListener(zfVar, sensor, 2);
                }
                return new b1.l0(i16, sensorManager, zfVar);
            case Logger.DEBUG /* 3 */:
                r8.c cVar = (r8.c) obj3;
                r8.a aVar = (r8.a) obj2;
                l1.i iVar2 = (l1.i) obj;
                s8.j.f("$this$LazyColumn", iVar2);
                List list = (List) ((k2.z0) obj4).getValue();
                if (list == null) {
                    list = d8.v.P;
                }
                iVar2.q(list.size(), new y2(i16, new vc(25), list), new ec(list, 5), new s2.d(new a3(list, cVar, aVar, 3), true, 802480018));
                return a0Var;
            case Logger.INFO /* 4 */:
                k2.z0 z0Var = (k2.z0) obj4;
                l1.i iVar3 = (l1.i) obj;
                s8.j.f("$this$LazyColumn", iVar3);
                l1.i.r(iVar3, ((List) z0Var.getValue()).size(), new s2.d(new j((Integer) obj3, z0Var, (k2.z0) obj2, i20), true, -959282501));
                return a0Var;
            case 5:
                SensorManager sensorManager2 = (SensorManager) obj4;
                wc wcVar = wc.f2330a;
                x5.c cVar2 = (x5.c) obj;
                s8.j.f("$this$LifecycleResumeEffect", cVar2);
                fm fmVar = new fm((hl) obj2);
                sensorManager2.registerListener(fmVar, (Sensor) obj3, 1);
                return new im(cVar2, sensorManager2, fmVar);
            case 6:
                mh mhVar = (mh) obj3;
                List list2 = (List) obj4;
                b1.d dVar4 = (b1.d) obj2;
                h3.e eVar2 = (h3.e) obj;
                s8.j.f("$this$Canvas", eVar2);
                if (mhVar.f1938q) {
                    j7 = 4279572498L;
                } else {
                    j7 = 4293519583L;
                }
                h3.e.k(eVar2, f3.y.d(j7), 0L, 0.0f, 126);
                for (c8.j jVar : z.c.K(new c8.j(1, 9), new c8.j(22, 31), new c8.j(38, 46))) {
                    int intValue = ((Number) jVar.P).intValue();
                    int intValue2 = ((Number) jVar.Q).intValue();
                    long F = nn.F(eVar2, intValue);
                    long F2 = nn.F(eVar2, intValue2);
                    long b11 = f3.s.b(0.22f, mhVar.f1935n);
                    int i22 = (int) (F >> 32);
                    int i23 = (int) (F2 >> 32);
                    float min = Math.min(Float.intBitsToFloat(i22), Float.intBitsToFloat(i23));
                    int i24 = (int) (F & 4294967295L);
                    int i25 = (int) (F2 & 4294967295L);
                    float min2 = Math.min(Float.intBitsToFloat(i24), Float.intBitsToFloat(i25));
                    float abs = Math.abs(Float.intBitsToFloat(i22) - Float.intBitsToFloat(i23));
                    float abs2 = Math.abs(Float.intBitsToFloat(i24) - Float.intBitsToFloat(i25));
                    long floatToRawIntBits = (Float.floatToRawIntBits(abs) << 32) | (Float.floatToRawIntBits(abs2) & 4294967295L);
                    float z15 = eVar2.z(12);
                    h3.e.p0(eVar2, b11, (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(min2) & 4294967295L), floatToRawIntBits, (Float.floatToRawIntBits(z15) << 32) | (Float.floatToRawIntBits(z15) & 4294967295L), null, 240);
                    dVar4 = dVar4;
                }
                b1.d dVar5 = dVar4;
                float intBitsToFloat = Float.intBitsToFloat((int) (eVar2.c() >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (eVar2.c() & 4294967295L));
                float z16 = eVar2.z(10);
                f3.i a10 = f3.l.a();
                a10.g(-z16, 0.4f * intBitsToFloat2);
                a10.f3537a.cubicTo(intBitsToFloat * 0.35f, intBitsToFloat2 * 0.52f, intBitsToFloat * 0.6f, intBitsToFloat2 * 0.34f, intBitsToFloat + z16, intBitsToFloat2 * 0.45f);
                h3.e.S(eVar2, a10, f3.s.b(0.45f, mhVar.f1936o), new h3.i(intBitsToFloat2 * 0.055f, 0.0f, 0, 0, null, 30), 52);
                int size = vo.f2320b.size();
                for (int i26 = 0; i26 < size; i26++) {
                    Iterator it = ((ArrayList) vo.f2321c.get(i26)).iterator();
                    s8.j.e("iterator(...)", it);
                    while (it.hasNext()) {
                        Object next = it.next();
                        s8.j.e("next(...)", next);
                        int intValue3 = ((Number) next).intValue();
                        if (intValue3 > i26) {
                            if ((i26 / 7 == 4 && intValue3 == i26 + 1) || (i26 % 7 == 1 && intValue3 == i26 + 7)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!mhVar.f1938q) {
                                d10 = f3.s.f3583c;
                            } else {
                                if (z3) {
                                    j9 = 4284244049L;
                                } else {
                                    j9 = 4282007091L;
                                }
                                d10 = f3.y.d(j9);
                            }
                            long j12 = d10;
                            long F3 = nn.F(eVar2, i26);
                            long F4 = nn.F(eVar2, intValue3);
                            if (z3) {
                                i10 = 7;
                            } else {
                                i10 = 4;
                            }
                            h3.e.X(eVar2, j12, F3, F4, eVar2.z(i10), null, 480);
                        }
                    }
                }
                if (list2.size() > 1) {
                    f3.i a11 = f3.l.a();
                    int i27 = 0;
                    for (Object obj5 : list2) {
                        int i28 = i27 + 1;
                        if (i27 >= 0) {
                            long F5 = nn.F(eVar2, ((Number) obj5).intValue());
                            if (i27 == 0) {
                                a11.g(Float.intBitsToFloat((int) (F5 >> 32)), Float.intBitsToFloat((int) (F5 & 4294967295L)));
                            } else {
                                a11.f(Float.intBitsToFloat((int) (F5 >> 32)), Float.intBitsToFloat((int) (F5 & 4294967295L)));
                            }
                            i27 = i28;
                        } else {
                            z.c.P();
                            throw null;
                        }
                    }
                    PathMeasure pathMeasure = new PathMeasure();
                    pathMeasure.setPath(a11.f3537a, false);
                    f3.i a12 = f3.l.a();
                    pathMeasure.getSegment(0.0f, ((Number) dVar5.d()).floatValue() * pathMeasure.getLength(), a12.f3537a, true);
                    h3.e.S(eVar2, a12, f3.s.b(0.25f, f3.s.f3582b), new h3.i(eVar2.z(9), 0.0f, 1, 1, null, 18), 52);
                    h3.e.S(eVar2, a12, mhVar.f1928g, new h3.i(eVar2.z(6), 0.0f, 1, 1, null, 18), 52);
                }
                return a0Var;
            case 7:
                h8.h hVar2 = (h8.h) obj4;
                MessageDigest messageDigest = (MessageDigest) obj3;
                uj ujVar = (uj) obj2;
                InputStream inputStream = (InputStream) obj;
                s8.j.f("s", inputStream);
                FileOutputStream fileOutputStream = new FileOutputStream(zo.c());
                try {
                    byte[] bArr = new byte[65536];
                    long j13 = 0;
                    while (true) {
                        d9.z.h(hVar2);
                        int read = inputStream.read(bArr);
                        if (read >= 0) {
                            fileOutputStream.write(bArr, 0, read);
                            messageDigest.update(bArr, 0, read);
                            j13 += read;
                            long j14 = ujVar.f2250i;
                            if (j14 > 0) {
                                zo.f2450c.i(f2.e.k(((float) j13) / ((float) j14), 0.0f, 1.0f));
                            }
                        } else {
                            fileOutputStream.close();
                            return a0Var;
                        }
                    }
                } finally {
                }
            case 8:
                s8.q qVar = (s8.q) obj2;
                r3.u uVar = (r3.u) obj;
                if (((d2.m) obj4).f(uVar.f7935c, (d2.y) obj3)) {
                    uVar.a();
                    qVar.P = true;
                }
                return a0Var;
            case j1.d.f4947d /* 9 */:
                final d2.v1 v1Var = (d2.v1) obj4;
                d9.x xVar = (d9.x) obj3;
                Context context = (Context) obj2;
                u1.a aVar2 = (u1.a) obj;
                aVar2.a();
                y0.d0 d0Var = aVar2.f8667a;
                s1.u0[] u0VarArr = s1.u0.Q;
                if (!i4.o0.c(v1Var.n().f6872b) && v1Var.j() && v1Var.f2768g != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zl zlVar = new zl(xVar, new d2.p1(v1Var, null, i20));
                Resources resources = context.getResources();
                i5 i5Var = new i5(zlVar, null == true ? 1 : 0, 2);
                if (z10) {
                    d0Var.a(new v1.d(v1.e.f8989a, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, i5Var));
                }
                s1.u0[] u0VarArr2 = s1.u0.Q;
                if (!i4.o0.c(v1Var.n().f6872b) && v1Var.f2768g != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                int i29 = 2;
                zl zlVar2 = new zl(xVar, new d2.p1(v1Var, null, i29));
                Resources resources2 = context.getResources();
                i5 i5Var2 = new i5(zlVar2, null == true ? 1 : 0, i29);
                if (z11) {
                    d0Var.a(new v1.d(v1.e.f8990b, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, i5Var2));
                }
                s1.u0[] u0VarArr3 = s1.u0.Q;
                if (v1Var.j() && ((Boolean) v1Var.f2784w.getValue()).booleanValue() && v1Var.f2768g != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zl zlVar3 = new zl(xVar, new d2.p1(v1Var, null, 3));
                Resources resources3 = context.getResources();
                i5 i5Var3 = new i5(zlVar3, null == true ? 1 : 0, 2);
                if (z12) {
                    d0Var.a(new v1.d(v1.e.f8991c, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, i5Var3));
                }
                s1.u0[] u0VarArr4 = s1.u0.Q;
                if (i4.o0.d(v1Var.n().f6872b) != v1Var.n().f6871a.Q.length()) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                final int i30 = 0;
                r8.a aVar3 = new r8.a() { // from class: d2.y1
                    @Override // r8.a
                    public final Object a() {
                        switch (i30) {
                            case 0:
                                return Boolean.valueOf(!v1Var.A);
                            case BuildConfig.VERSION_CODE /* 1 */:
                                v1 v1Var2 = v1Var;
                                n4.v e = v1.e(v1Var2.n().f6871a, i4.f0.b(0, v1Var2.n().f6871a.Q.length()));
                                v1Var2.f2765c.g(e);
                                long j15 = e.f6872b;
                                v1Var2.f2783v = new i4.o0(j15);
                                v1Var2.f2781t = n4.v.a(v1Var2.f2781t, null, j15, 5);
                                v1Var2.h(true);
                                return c8.a0.f1343a;
                            default:
                                r8.a aVar4 = v1Var.f2767f;
                                if (aVar4 != null) {
                                    aVar4.a();
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                r8.a aVar4 = new r8.a() { // from class: d2.y1
                    @Override // r8.a
                    public final Object a() {
                        switch (i20) {
                            case 0:
                                return Boolean.valueOf(!v1Var.A);
                            case BuildConfig.VERSION_CODE /* 1 */:
                                v1 v1Var2 = v1Var;
                                n4.v e = v1.e(v1Var2.n().f6871a, i4.f0.b(0, v1Var2.n().f6871a.Q.length()));
                                v1Var2.f2765c.g(e);
                                long j15 = e.f6872b;
                                v1Var2.f2783v = new i4.o0(j15);
                                v1Var2.f2781t = n4.v.a(v1Var2.f2781t, null, j15, 5);
                                v1Var2.h(true);
                                return c8.a0.f1343a;
                            default:
                                r8.a aVar42 = v1Var.f2767f;
                                if (aVar42 != null) {
                                    aVar42.a();
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                Resources resources4 = context.getResources();
                i5 i5Var4 = new i5(aVar4, aVar3, 2);
                if (z13) {
                    d0Var.a(new v1.d(v1.e.f8992d, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, i5Var4));
                }
                s1.u0[] u0VarArr5 = s1.u0.Q;
                if (!v1Var.j() || !i4.o0.c(v1Var.n().f6872b)) {
                    i20 = 0;
                }
                final int i31 = 2;
                r8.a aVar5 = new r8.a() { // from class: d2.y1
                    @Override // r8.a
                    public final Object a() {
                        switch (i31) {
                            case 0:
                                return Boolean.valueOf(!v1Var.A);
                            case BuildConfig.VERSION_CODE /* 1 */:
                                v1 v1Var2 = v1Var;
                                n4.v e = v1.e(v1Var2.n().f6871a, i4.f0.b(0, v1Var2.n().f6871a.Q.length()));
                                v1Var2.f2765c.g(e);
                                long j15 = e.f6872b;
                                v1Var2.f2783v = new i4.o0(j15);
                                v1Var2.f2781t = n4.v.a(v1Var2.f2781t, null, j15, 5);
                                v1Var2.h(true);
                                return c8.a0.f1343a;
                            default:
                                r8.a aVar42 = v1Var.f2767f;
                                if (aVar42 != null) {
                                    aVar42.a();
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                Resources resources5 = context.getResources();
                i5 i5Var5 = new i5(aVar5, null, i31);
                if (i20 != 0) {
                    d0Var.a(new v1.d(v1.e.e, resources5.getString(R.string.autofill), 0, i5Var5));
                }
                aVar2.a();
                return a0Var;
            case j1.d.f4948f /* 10 */:
                f1.i iVar4 = (f1.i) obj4;
                d9.b1 b1Var = (d9.b1) obj3;
                f1.o2 o2Var = (f1.o2) obj2;
                float floatValue = ((Float) obj).floatValue();
                if (iVar4.f3369f0) {
                    f10 = 1.0f;
                } else {
                    f10 = -1.0f;
                }
                f1.q2 q2Var = iVar4.f3368e0;
                long e = q2Var.e(q2Var.h(f10 * floatValue));
                f1.q2 q2Var2 = o2Var.f3426a;
                float g5 = q2Var.g(q2Var.e(q2Var2.c(q2Var2.f3443k, e, 1))) * f10;
                if (Math.abs(g5) < Math.abs(floatValue)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + g5 + " < " + floatValue + ')');
                    cancellationException.initCause(null);
                    b1Var.e(cancellationException);
                }
                return a0Var;
            case 11:
                s8.r rVar2 = (s8.r) obj4;
                b1.l lVar = (b1.l) obj;
                float floatValue2 = ((Number) lVar.e.getValue()).floatValue() - rVar2.P;
                float a13 = ((f1.m2) obj3).a(floatValue2);
                rVar2.P = ((Number) lVar.e.getValue()).floatValue();
                ((s8.r) obj2).P = ((Number) lVar.f628a.f717b.g(lVar.f632f)).floatValue();
                if (Math.abs(floatValue2 - a13) > 0.5f) {
                    lVar.a();
                }
                return a0Var;
            case 12:
                h2.s5 s5Var = (h2.s5) obj3;
                d9.z.r((d9.x) obj4, null, null, new h2.e7(s5Var, ((Float) obj).floatValue(), null, 2), 3).m(new h2.z3(s5Var, (r8.a) obj2, i20));
                return a0Var;
            case 13:
                j1.j1 j1Var = (j1.j1) obj3;
                y2.d dVar6 = (y2.d) obj2;
                x3.h0 h0Var = (x3.h0) obj;
                long j15 = ((e3.e) ((i2.x0) obj4).get()).f3053a;
                float intBitsToFloat3 = Float.intBitsToFloat((int) (j15 >> 32));
                if (intBitsToFloat3 > 0.0f) {
                    float z17 = h0Var.z(h2.x4.f4453a);
                    h3.b bVar = h0Var.P;
                    float a14 = dVar6.a(u8.b.I(intBitsToFloat3), u8.b.I((Float.intBitsToFloat((int) (bVar.c() >> 32)) - r7) - h0Var.z(j1Var.c(h0Var.getLayoutDirection()))), h0Var.getLayoutDirection()) + h0Var.z(j1Var.b(h0Var.getLayoutDirection()));
                    float f16 = 2;
                    float f17 = intBitsToFloat3 / f16;
                    float f18 = a14 + f17;
                    float f19 = (f18 - f17) - z17;
                    if (f19 < 0.0f) {
                        f11 = 0.0f;
                    } else {
                        f11 = f19;
                    }
                    float f20 = f18 + f17 + z17;
                    float intBitsToFloat4 = Float.intBitsToFloat((int) (bVar.c() >> 32));
                    if (f20 > intBitsToFloat4) {
                        f12 = intBitsToFloat4;
                    } else {
                        f12 = f20;
                    }
                    float intBitsToFloat5 = Float.intBitsToFloat((int) (j15 & 4294967295L));
                    float f21 = (-intBitsToFloat5) / f16;
                    float f22 = intBitsToFloat5 / f16;
                    a8.u0 u0Var = bVar.Q;
                    long u10 = u0Var.u();
                    u0Var.n().m();
                    try {
                        ((a8.u0) ((h3.c) u0Var.R).Q).n().h(f11, f21, f12, f22, 0);
                        h0Var.a();
                    } finally {
                        a1.a.s(u0Var, u10);
                    }
                } else {
                    h0Var.a();
                }
                return a0Var;
            case 14:
                androidx.lifecycle.t tVar2 = (androidx.lifecycle.t) obj4;
                jd jdVar2 = new jd(2, (r8.c) obj3);
                tVar2.g().a(jdVar2);
                return new a1.j((r8.a) obj2, tVar2, jdVar2, 3);
            case j1.d.f4950h /* 15 */:
                zl zlVar4 = new zl(12, (d9.x) obj4, (h2.j8) obj2);
                y8.d[] dVarArr = f4.x.f3704a;
                ((f4.a0) obj).a(f4.m.f3639c, new f4.a((String) obj3, zlVar4));
                return a0Var;
            case 16:
                i2.f0 f0Var = (i2.f0) obj3;
                v3.c1 c1Var = (v3.c1) obj2;
                v3.b1 b1Var2 = (v3.b1) obj;
                if (((v3.p0) obj4).o()) {
                    f13 = f0Var.f4580d0.d().d(f0Var.f4580d0.f4611h.getValue());
                } else {
                    f13 = f0Var.f4580d0.f();
                }
                f1.n1 n1Var = f0Var.f4582f0;
                if (n1Var == f1.n1.Q) {
                    f14 = f13;
                } else {
                    f14 = 0.0f;
                }
                if (n1Var != f1.n1.P) {
                    f13 = 0.0f;
                }
                b1Var2.P = true;
                b1Var2.g(c1Var, u8.b.I(f14), u8.b.I(f13), 0.0f);
                b1Var2.P = false;
                return a0Var;
            case 17:
                r8.c cVar3 = (r8.c) obj4;
                k2.z0 z0Var2 = (k2.z0) obj2;
                n4.v vVar = (n4.v) obj;
                ((k2.z0) obj3).setValue(vVar);
                boolean b12 = s8.j.b((String) z0Var2.getValue(), vVar.f6871a.Q);
                i4.g gVar = vVar.f6871a;
                z0Var2.setValue(gVar.Q);
                if (!b12) {
                    cVar3.g(gVar.Q);
                }
                return a0Var;
            case 18:
                s1.q0 q0Var = (s1.q0) obj4;
                n4.v vVar2 = (n4.v) obj3;
                n4.p pVar = (n4.p) obj2;
                h3.e eVar3 = (h3.e) obj;
                s1.h1 d11 = q0Var.d();
                if (d11 != null) {
                    f3.r n9 = eVar3.G().n();
                    long j16 = ((i4.o0) q0Var.A.getValue()).f4778a;
                    long j17 = ((i4.o0) q0Var.B.getValue()).f4778a;
                    i4.l0 l0Var = d11.f8323a;
                    i4.p pVar2 = l0Var.f4762b;
                    i4.k0 k0Var = l0Var.f4761a;
                    f3.g gVar2 = q0Var.f8417y;
                    long j18 = q0Var.f8418z;
                    if (!i4.o0.c(j16)) {
                        gVar2.B(j18);
                        int y5 = pVar.y(i4.o0.f(j16));
                        int y10 = pVar.y(i4.o0.e(j16));
                        if (y5 != y10) {
                            n9.k(l0Var.j(y5, y10), gVar2);
                        }
                    } else if (!i4.o0.c(j17)) {
                        long b13 = k0Var.f4751b.b();
                        f3.s sVar2 = new f3.s(b13);
                        if (b13 == 16) {
                            sVar = null;
                        } else {
                            sVar = sVar2;
                        }
                        if (sVar != null) {
                            j10 = sVar.f3588a;
                        } else {
                            j10 = f3.s.f3582b;
                        }
                        gVar2.B(f3.s.b(f3.s.d(j10) * 0.2f, j10));
                        int y11 = pVar.y(i4.o0.f(j17));
                        int y12 = pVar.y(i4.o0.e(j17));
                        if (y11 != y12) {
                            n9.k(l0Var.j(y11, y12), gVar2);
                        }
                    } else if (!i4.o0.c(vVar2.f6872b)) {
                        gVar2.B(j18);
                        long j19 = vVar2.f6872b;
                        int y13 = pVar.y(i4.o0.f(j19));
                        int y14 = pVar.y(i4.o0.e(j19));
                        if (y13 != y14) {
                            n9.k(l0Var.j(y13, y14), gVar2);
                        }
                    }
                    if (!l0Var.e() || k0Var.f4754f == 3) {
                        i20 = 0;
                    }
                    if (i20 != 0) {
                        long j20 = l0Var.f4763c;
                        e3.c a15 = g0.d.a(0L, (Float.floatToRawIntBits((int) (j20 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j20 >> 32)) << 32));
                        n9.m();
                        f3.r.d(n9, a15);
                    }
                    i4.g0 g0Var = k0Var.f4751b.f4787a;
                    t4.l lVar2 = g0Var.f4736m;
                    t4.o oVar = g0Var.f4725a;
                    if (lVar2 == null) {
                        lVar2 = t4.l.f8579b;
                    }
                    t4.l lVar3 = lVar2;
                    f3.n0 n0Var = g0Var.f4737n;
                    if (n0Var == null) {
                        n0Var = f3.n0.f3559d;
                    }
                    f3.n0 n0Var2 = n0Var;
                    h3.f fVar = g0Var.f4739p;
                    if (fVar == null) {
                        fVar = h3.h.f4495a;
                    }
                    h3.f fVar2 = fVar;
                    try {
                        b10 = oVar.b();
                        nVar = t4.n.f8584a;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        if (b10 != null) {
                            if (oVar != nVar) {
                                f15 = oVar.c();
                            } else {
                                f15 = 1.0f;
                            }
                            rVar = n9;
                            pVar2.j(rVar, b10, f15, n0Var2, lVar3, fVar2);
                        } else {
                            rVar = n9;
                            if (oVar != nVar) {
                                j11 = oVar.a();
                            } else {
                                j11 = f3.s.f3582b;
                            }
                            pVar2.i(rVar, j11, n0Var2, lVar3, fVar2);
                        }
                        if (i20 != 0) {
                            rVar.j();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (i20 != 0) {
                            n9.j();
                        }
                        throw th;
                    }
                }
                return a0Var;
            case 19:
                s8.q qVar2 = (s8.q) obj4;
                i4.e eVar4 = (i4.e) obj3;
                i4.g0 g0Var2 = (i4.g0) obj2;
                i4.e eVar5 = (i4.e) obj;
                if (qVar2.P) {
                    Object obj6 = eVar5.f4692a;
                    int i32 = eVar5.f4694c;
                    int i33 = eVar5.f4693b;
                    if ((obj6 instanceof i4.g0) && i33 == eVar4.f4693b && i32 == eVar4.f4694c) {
                        if (g0Var2 == null) {
                            g0Var2 = new i4.g0(0L, 0L, (m4.z) null, (m4.v) null, (m4.w) null, (m4.p) null, (String) null, 0L, (t4.a) null, (t4.p) null, (p4.b) null, 0L, (t4.l) null, (f3.n0) null, 65535);
                        }
                        eVar = new i4.e(g0Var2, i33, i32);
                        qVar2.P = eVar4.equals(eVar5);
                        return eVar;
                    }
                }
                eVar = eVar5;
                qVar2.P = eVar4.equals(eVar5);
                return eVar;
            case 20:
                r8.c cVar4 = (r8.c) obj3;
                n4.a0 a0Var2 = (n4.a0) ((a9.l) obj2).Q;
                n4.v p5 = ((l0.a) obj4).p((List) obj);
                if (a0Var2 != null) {
                    a0Var2.a(null, p5);
                }
                cVar4.g(p5);
                return a0Var;
            case 21:
                return d(obj);
            case 22:
                v2.e eVar6 = (v2.e) obj4;
                v2.k kVar = (v2.k) obj2;
                y0.h0 h0Var2 = eVar6.Q;
                if (!h0Var2.b(obj3)) {
                    eVar6.P.remove(obj3);
                    h0Var2.m(obj3, kVar);
                    return new a1.j(eVar6, obj3, kVar, 4);
                }
                throw new IllegalArgumentException(("Key " + obj3 + " was used multiple times ").toString());
            case 23:
                Context context2 = (Context) obj3;
                v1.g gVar3 = (v1.g) obj2;
                e1.d dVar7 = (e1.d) obj;
                ?? r12 = ((v1.c) obj4).f8985a;
                int size2 = r12.size();
                int i34 = 0;
                while (i34 < size2) {
                    v1.b bVar2 = (v1.b) r12.get(i34);
                    int i35 = 26;
                    if (bVar2 instanceof v1.d) {
                        v1.d dVar8 = (v1.d) bVar2;
                        k2.t tVar3 = new k2.t(i14, dVar8);
                        i11 = i14;
                        if (dVar8.f8987c == 0) {
                            dVar3 = null;
                        } else {
                            dVar3 = new s2.d(new h2.q4(i18, dVar8), true, -1930700965);
                        }
                        e1.d.b(dVar7, tVar3, dVar3, new zl(i35, dVar8, gVar3), 6);
                    } else {
                        i11 = i14;
                        if (bVar2 instanceof v1.h) {
                            v1.h hVar3 = (v1.h) bVar2;
                            if (context2 != null) {
                                int i36 = hVar3.f8995c;
                                TextClassification textClassification = hVar3.f8994b;
                                if (i36 < 0) {
                                    k2.t tVar4 = new k2.t(i13, textClassification);
                                    Drawable icon = textClassification.getIcon();
                                    if (icon != null) {
                                        dVar2 = new s2.d(new h2.q4(i17, icon), true, -1123224187);
                                    } else {
                                        dVar2 = null;
                                    }
                                    e1.d.b(dVar7, tVar4, dVar2, new zl(27, context2, textClassification), 6);
                                } else {
                                    RemoteAction remoteAction = textClassification.getActions().get(i36);
                                    if (i36 == 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    k2.t tVar5 = new k2.t(11, remoteAction);
                                    if (!z14 && !remoteAction.shouldShowIcon()) {
                                        dVar = null;
                                    } else {
                                        dVar = new s2.d(new h2.q4(4, remoteAction), true, -1261173016);
                                    }
                                    e1.d.b(dVar7, tVar5, dVar, new jp(i35, remoteAction), 6);
                                }
                            }
                        } else if (bVar2 instanceof v1.f) {
                            dVar7.f3020a.add(e1.b.f3015b);
                        }
                    }
                    i34++;
                    i14 = i11;
                    i18 = 2;
                }
                return a0Var;
            case 24:
                androidx.lifecycle.t tVar6 = (androidx.lifecycle.t) obj4;
                final x5.c cVar5 = (x5.c) obj3;
                final r8.c cVar6 = (r8.c) obj2;
                final a9.l lVar4 = new a9.l();
                androidx.lifecycle.r rVar3 = new androidx.lifecycle.r() { // from class: x5.a
                    @Override // androidx.lifecycle.r
                    public final void g(t tVar7, n nVar2) {
                        switch (i20) {
                            case 0:
                                d dVar9 = (d) cVar5;
                                int i37 = b.f9489a[nVar2.ordinal()];
                                l lVar5 = lVar4;
                                if (i37 != 1) {
                                    if (i37 == 2) {
                                        f fVar3 = (f) lVar5.Q;
                                        if (fVar3 != null) {
                                            fVar3.a();
                                        }
                                        lVar5.Q = null;
                                        return;
                                    }
                                    return;
                                }
                                lVar5.Q = cVar6.g(dVar9);
                                return;
                            default:
                                c cVar7 = (c) cVar5;
                                int i38 = b.f9489a[nVar2.ordinal()];
                                l lVar6 = lVar4;
                                if (i38 != 3) {
                                    if (i38 == 4) {
                                        im imVar = (im) lVar6.Q;
                                        if (imVar != null) {
                                            imVar.f1801a.unregisterListener(imVar.f1802b);
                                        }
                                        lVar6.Q = null;
                                        return;
                                    }
                                    return;
                                }
                                lVar6.Q = cVar6.g(cVar7);
                                return;
                        }
                    }
                };
                tVar6.g().a(rVar3);
                return new a1.j(tVar6, rVar3, lVar4, i16);
            default:
                androidx.lifecycle.t tVar7 = (androidx.lifecycle.t) obj4;
                final x5.d dVar9 = (x5.d) obj3;
                final r8.c cVar7 = (r8.c) obj2;
                final a9.l lVar5 = new a9.l();
                androidx.lifecycle.r rVar4 = new androidx.lifecycle.r() { // from class: x5.a
                    @Override // androidx.lifecycle.r
                    public final void g(t tVar72, n nVar2) {
                        switch (i19) {
                            case 0:
                                d dVar92 = (d) dVar9;
                                int i37 = b.f9489a[nVar2.ordinal()];
                                l lVar52 = lVar5;
                                if (i37 != 1) {
                                    if (i37 == 2) {
                                        f fVar3 = (f) lVar52.Q;
                                        if (fVar3 != null) {
                                            fVar3.a();
                                        }
                                        lVar52.Q = null;
                                        return;
                                    }
                                    return;
                                }
                                lVar52.Q = cVar7.g(dVar92);
                                return;
                            default:
                                c cVar72 = (c) dVar9;
                                int i38 = b.f9489a[nVar2.ordinal()];
                                l lVar6 = lVar5;
                                if (i38 != 3) {
                                    if (i38 == 4) {
                                        im imVar = (im) lVar6.Q;
                                        if (imVar != null) {
                                            imVar.f1801a.unregisterListener(imVar.f1802b);
                                        }
                                        lVar6.Q = null;
                                        return;
                                    }
                                    return;
                                }
                                lVar6.Q = cVar7.g(cVar72);
                                return;
                        }
                    }
                };
                tVar7.g().a(rVar4);
                return new a1.j(tVar7, rVar4, lVar5, i15);
        }
    }

    public /* synthetic */ q2(f1.i iVar, f1.e3 e3Var, d9.b1 b1Var, f1.o2 o2Var) {
        this.P = 10;
        this.Q = iVar;
        this.R = b1Var;
        this.S = o2Var;
    }

    public /* synthetic */ q2(Object obj, Object obj2, Object obj3, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }

    public /* synthetic */ q2(Object obj, Object obj2, Object obj3, int i10, boolean z3) {
        this.P = i10;
        this.R = obj;
        this.Q = obj2;
        this.S = obj3;
    }

    public /* synthetic */ q2(s8.r rVar, f1.m2 m2Var, s8.r rVar2, f1.k kVar) {
        this.P = 11;
        this.Q = rVar;
        this.R = m2Var;
        this.S = rVar2;
    }
}
