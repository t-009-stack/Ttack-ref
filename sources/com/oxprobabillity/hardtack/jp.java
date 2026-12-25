package com.oxprobabillity.hardtack;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayInputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class jp implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ jp(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // r8.a
    public final Object a() {
        d1.i iVar;
        int i10;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        int i11 = this.P;
        Object obj = this.Q;
        switch (i11) {
            case 0:
                return new ByteArrayInputStream(((b8.z0) obj).f1057d);
            case BuildConfig.VERSION_CODE /* 1 */:
                r8.a aVar = ((d1.f0) obj).B0;
                if (aVar != null) {
                    aVar.a();
                }
                return Boolean.TRUE;
            case Logger.VERBOSE /* 2 */:
                d1.v1 v1Var = (d1.v1) obj;
                d1.j jVar = (d1.j) x3.l.h(v1Var, d1.n1.f2557a);
                v1Var.f2630q0 = jVar;
                if (jVar != null) {
                    iVar = new d1.i(jVar.f2518a, jVar.f2519b, jVar.f2520c, jVar.f2521d);
                } else {
                    iVar = null;
                }
                v1Var.f2631r0 = iVar;
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                return s8.j.i((Object[]) obj);
            case Logger.INFO /* 4 */:
                e6.e eVar = (e6.e) obj;
                eVar.g().a(new e6.b(0, eVar));
                return c8.a0.f1343a;
            case 5:
                Object k10 = ((f9.g) obj).k();
                if (k10 instanceof f9.i) {
                    k10 = null;
                }
                return (f1.i1) k10;
            case 6:
                x3.l.k((g2.a) obj);
                return c8.a0.f1343a;
            case 7:
                h2.i0 i0Var = (h2.i0) obj;
                d9.z.r(i0Var.C0(), null, null, new xa(i0Var, null, 15), 3);
                return c8.a0.f1343a;
            case 8:
                ((h2.w3) obj).T.a();
                return c8.a0.f1343a;
            case j1.d.f4947d /* 9 */:
                return new u4.f(f2.e.I(i2.d1.f4576d, i2.d1.e, ((i2.c1) obj).a()));
            case j1.d.f4948f /* 10 */:
                return ((h2.s5) obj).f4359c;
            case 11:
                ((Boolean) ((h2.m6) obj).f4300b0.getValue()).booleanValue();
                return c8.a0.f1343a;
            case 12:
                Object obj2 = ((List) obj).get(2);
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj2);
                return (Integer) obj2;
            case 13:
                o9.f fVar = (o9.f) obj;
                return Integer.valueOf(q9.q0.e(fVar, fVar.f7126j));
            case 14:
                return (e3.c) obj;
            case j1.d.f4950h /* 15 */:
                ((q1.f) obj).D0.g(Boolean.valueOf(!r0.C0));
                return c8.a0.f1343a;
            case 16:
                return (i4.g) obj;
            case 17:
                return ((s1.q0) obj).d();
            case 18:
                return new s1.f1((f1.n1) obj, 0.0f);
            case 19:
                return new u4.j(((u4.k) obj).c());
            case 20:
                s4.b bVar = (s4.b) obj;
                k2.j1 j1Var = bVar.R;
                if (((e3.e) j1Var.getValue()).f3053a == 9205357640488583168L || e3.e.c(((e3.e) j1Var.getValue()).f3053a)) {
                    return null;
                }
                return bVar.P.b(((e3.e) j1Var.getValue()).f3053a);
            case 21:
                v2.b bVar2 = (v2.b) obj;
                v2.l lVar = bVar2.P;
                Object obj3 = bVar2.S;
                if (obj3 != null) {
                    return lVar.e(bVar2, obj3);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 22:
                b2.s sVar = ((v2.k) obj).R;
                if (sVar != null) {
                    Bundle c10 = f2.c.c((c8.j[]) Arrays.copyOf(new c8.j[0], 0));
                    sVar.x(c10);
                    if (!c10.isEmpty()) {
                        return c10;
                    }
                }
                return null;
            case 23:
                w2.u uVar = (w2.u) obj;
                do {
                    synchronized (uVar.f9186g) {
                        try {
                            if (!uVar.f9183c) {
                                uVar.f9183c = true;
                                try {
                                    m2.e eVar2 = uVar.f9185f;
                                    Object[] objArr = eVar2.P;
                                    int i12 = eVar2.R;
                                    for (int i13 = 0; i13 < i12; i13++) {
                                        w2.t tVar = (w2.t) objArr[i13];
                                        y0.i0 i0Var2 = tVar.f9174g;
                                        r8.c cVar = tVar.f9169a;
                                        Object[] objArr2 = i0Var2.f9577b;
                                        long[] jArr = i0Var2.f9576a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i14 = 0;
                                            while (true) {
                                                long j7 = jArr[i14];
                                                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i15 = 8;
                                                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                                                    int i17 = 0;
                                                    while (i17 < i16) {
                                                        if ((j7 & 255) < 128) {
                                                            i10 = i15;
                                                            cVar.g(objArr2[(i14 << 3) + i17]);
                                                        } else {
                                                            i10 = i15;
                                                        }
                                                        j7 >>= i10;
                                                        i17++;
                                                        i15 = i10;
                                                    }
                                                    if (i16 != i15) {
                                                    }
                                                }
                                                if (i14 != length) {
                                                    i14++;
                                                }
                                            }
                                        }
                                        i0Var2.b();
                                    }
                                    uVar.f9183c = false;
                                } catch (Throwable th) {
                                    uVar.f9183c = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } while (uVar.b());
                return c8.a0.f1343a;
            case 24:
                return ((z1.e) obj).v0();
            case 25:
                ((v1.g) obj).close();
                return c8.a0.f1343a;
            case 26:
                PendingIntent actionIntent = ((RemoteAction) obj).getActionIntent();
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                        actionIntent.send(pendingIntentBackgroundActivityStartMode.toBundle());
                    } catch (PendingIntent.CanceledException e) {
                        Log.e("TextClassification", "error sending pendingIntent: " + actionIntent + " error: " + e);
                    }
                } else {
                    actionIntent.send();
                }
                return c8.a0.f1343a;
            case 27:
                y1.j jVar2 = (y1.j) obj;
                if (jVar2.f9666c0) {
                    return y1.h.b(jVar2);
                }
                return v1.c.f8984b;
            case 28:
                d9.z.h((h8.h) obj);
                return c8.a0.f1343a;
            default:
                Socket socket = (Socket) obj;
                z7.b0.j(socket);
                return socket;
        }
    }

    public /* synthetic */ jp(Socket socket, z7.b0 b0Var) {
        this.P = 29;
        this.Q = socket;
    }
}
