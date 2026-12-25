package a8;

import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.GuidanceService;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.eo;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.id;
import com.oxprobabillity.hardtack.nd;
import com.oxprobabillity.hardtack.nm;
import com.oxprobabillity.hardtack.om;
import com.oxprobabillity.hardtack.rd;
import com.oxprobabillity.hardtack.wc;
import org.maplibre.android.log.Logger;
import y7.c2;
import y7.c3;
import y7.e2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c1 extends s8.h implements r8.a {
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(int i10, Object obj, Class cls, String str, String str2, int i11, int i12, int i13) {
        super(i10, obj, cls, str, str2, i11, i12);
        this.W = i13;
    }

    @Override // r8.a
    public final Object a() {
        Location location;
        double d10;
        x3.z0 z0Var;
        int i10 = this.W;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj = this.Q;
        switch (i10) {
            case 0:
                ((d1) obj).c();
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((om) obj).a();
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                ((rd) obj).getClass();
                rd.g();
                return a0Var;
            case Logger.DEBUG /* 3 */:
                ((eo) obj).getClass();
                eo.g();
                return a0Var;
            case Logger.INFO /* 4 */:
                ((eo) obj).getClass();
                eo.g();
                return a0Var;
            case 5:
                ((rd) obj).getClass();
                rd.f();
                return a0Var;
            case 6:
                ((rd) obj).getClass();
                rd.c();
                return a0Var;
            case 7:
                rd rdVar = (rd) obj;
                rdVar.getClass();
                c2 n9 = rd.n();
                if (n9 != null) {
                    rd.f2126q.setValue(Boolean.TRUE);
                    rd.f2113c.setValue(nd.R);
                    id idVar = rd.f2112b;
                    if (idVar != null) {
                        if (rd.l() == c3.R) {
                            d10 = 15.5d;
                        } else {
                            d10 = 16.8d;
                        }
                        idVar.f1782j = Double.valueOf(d10);
                        idVar.i();
                    }
                    wc.f2330a.b(true);
                    wc.f2335g = new b1(1, rdVar, rd.class, "moved", "moved(Landroid/location/Location;)V", 0, 0, 2);
                    try {
                        h7.g().startForegroundService(new Intent(h7.g(), (Class<?>) GuidanceService.class));
                    } catch (Throwable th) {
                        za.b.d(th);
                    }
                    e9.Z0();
                    nm nmVar = nm.f1961a;
                    nm.d();
                    e2 e2Var = (e2) d8.o.j0(n9.f9979d);
                    if (e2Var != null) {
                        rd rdVar2 = rd.f2111a;
                        rd.r(e2Var.f9996b, "start");
                    }
                    wc wcVar = wc.f2330a;
                    Location h6 = wc.h();
                    if (h6 != null) {
                        if (wc.k()) {
                            location = h6;
                        } else {
                            location = null;
                        }
                        if (location != null) {
                            rd.p(location);
                        }
                    }
                }
                return a0Var;
            case 8:
                ((rd) obj).getClass();
                rd.e();
                return a0Var;
            case j1.d.f4947d /* 9 */:
                ((nm) obj).getClass();
                nm.f();
                return a0Var;
            case j1.d.f4948f /* 10 */:
                ((nm) obj).getClass();
                nm.f();
                return a0Var;
            case 11:
                return Boolean.valueOf(d3.c0.W0(((d1.m0) obj).f2554k0));
            case 12:
                d3.i iVar = (d3.i) obj;
                y0.i0 i0Var = iVar.f2825c;
                y0.i0 i0Var2 = iVar.f2826d;
                d3.p pVar = iVar.f2823a;
                d3.c0 g5 = pVar.g();
                if (g5 == null) {
                    Object[] objArr = i0Var2.f9577b;
                    long[] jArr = i0Var2.f9576a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j7 = jArr[i11];
                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((j7 & 255) < 128) {
                                        ((d3.g) objArr[(i11 << 3) + i13]).d0(d3.a0.R);
                                    }
                                    j7 >>= 8;
                                }
                                if (i12 != 8) {
                                }
                            }
                            if (i11 != length) {
                                i11++;
                            }
                        }
                    }
                } else if (g5.f9666c0) {
                    if (i0Var.c(g5)) {
                        g5.U0();
                    }
                    d3.a0 T0 = g5.T0();
                    if (!g5.P.f9666c0) {
                        u3.a.b("visitAncestors called on an unattached node");
                    }
                    y2.q qVar = g5.P;
                    x3.f0 v10 = x3.l.v(g5);
                    int i14 = 0;
                    while (v10 != null) {
                        if ((v10.v0.f9446f.S & 5120) != 0) {
                            while (qVar != null) {
                                int i15 = qVar.R;
                                if ((i15 & 5120) != 0) {
                                    if ((i15 & 1024) != 0) {
                                        i14++;
                                    }
                                    if ((qVar instanceof d3.g) && i0Var2.c(qVar)) {
                                        if (i14 <= 1) {
                                            ((d3.g) qVar).d0(T0);
                                        } else {
                                            ((d3.g) qVar).d0(d3.a0.Q);
                                        }
                                        i0Var2.l(qVar);
                                    }
                                }
                                qVar = qVar.T;
                            }
                        }
                        v10 = v10.u();
                        if (v10 != null && (z0Var = v10.v0) != null) {
                            qVar = z0Var.e;
                        } else {
                            qVar = null;
                        }
                    }
                    Object[] objArr2 = i0Var2.f9577b;
                    long[] jArr2 = i0Var2.f9576a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i16 = 0;
                        while (true) {
                            long j9 = jArr2[i16];
                            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                for (int i18 = 0; i18 < i17; i18++) {
                                    if ((j9 & 255) < 128) {
                                        ((d3.g) objArr2[(i16 << 3) + i18]).d0(d3.a0.R);
                                    }
                                    j9 >>= 8;
                                }
                                if (i17 != 8) {
                                }
                            }
                            if (i16 != length2) {
                                i16++;
                            }
                        }
                    }
                }
                if (pVar.g() == null || pVar.f2830c.T0() == d3.a0.R) {
                    pVar.d();
                }
                i0Var.b();
                i0Var2.b();
                iVar.e = false;
                return a0Var;
            case 13:
                return ((z1.e) obj).v0();
            case 14:
                View view = (View) obj;
                if (Build.VERSION.SDK_INT >= 30) {
                    b4.a.h(view);
                }
                ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
                if (contentCaptureSession == null) {
                    return null;
                }
                return new b2.s(contentCaptureSession, view);
            default:
                ((z7.b0) obj).f();
                return a0Var;
        }
    }
}
