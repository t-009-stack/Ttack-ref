package x3;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public Object f9349a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9350b;

    public j1(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f9349a = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
                byte[] bArr = new byte[128];
                this.f9350b = bArr;
                int i11 = 0;
                for (int i12 = 0; i12 < bArr.length; i12++) {
                    bArr[i12] = -1;
                }
                while (true) {
                    byte[] bArr2 = (byte[]) this.f9349a;
                    if (i11 < bArr2.length) {
                        bArr[bArr2[i11]] = (byte) i11;
                        i11++;
                    } else {
                        bArr[65] = bArr[97];
                        bArr[66] = bArr[98];
                        bArr[67] = bArr[99];
                        bArr[68] = bArr[100];
                        bArr[69] = bArr[101];
                        bArr[70] = bArr[102];
                        return;
                    }
                }
            case Logger.VERBOSE /* 2 */:
                this.f9350b = y1.k.P;
                return;
            case Logger.DEBUG /* 3 */:
                this.f9349a = new m2.e(new Reference[16]);
                this.f9350b = new ReferenceQueue();
                return;
            default:
                this.f9349a = new m2.e(new f0[16]);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void c(f0 f0Var) {
        if (f0Var.F0 > 0) {
            if (f0Var.f9312w0.f9336d == b0.T && !f0Var.p() && !f0Var.q() && !f0Var.G0 && f0Var.I()) {
                y2.q qVar = f0Var.v0.f9446f;
                if ((qVar.S & 256) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 256) != 0) {
                            k kVar = qVar;
                            ?? r52 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof o) {
                                    o oVar = (o) kVar;
                                    oVar.O(l.t(oVar, 256));
                                } else if ((kVar.R & 256) != 0 && (kVar instanceof k)) {
                                    y2.q qVar2 = kVar.f9352e0;
                                    int i10 = 0;
                                    kVar = kVar;
                                    r52 = r52;
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 256) != 0) {
                                            i10++;
                                            r52 = r52;
                                            if (i10 == 1) {
                                                kVar = qVar2;
                                            } else {
                                                if (r52 == 0) {
                                                    r52 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r52.b(kVar);
                                                    kVar = 0;
                                                }
                                                r52.b(qVar2);
                                            }
                                        }
                                        qVar2 = qVar2.U;
                                        kVar = kVar;
                                        r52 = r52;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                kVar = l.e(r52);
                            }
                        }
                        if ((qVar.S & 256) == 0) {
                            break;
                        } else {
                            qVar = qVar.U;
                        }
                    }
                }
            }
            f0Var.E0 = false;
            m2.e y5 = f0Var.y();
            Object[] objArr = y5.P;
            int i11 = y5.R;
            for (int i12 = 0; i12 < i11; i12++) {
                c((f0) objArr[i12]);
            }
        }
    }

    public double a(double d10, double d11) {
        return e(Math.max(0.0d, d10)).a(e(Math.min(((double[]) this.f9350b)[r4.length - 1], d11)));
    }

    public byte[] b(int i10, String str) {
        byte[] bArr = (byte[]) this.f9350b;
        if (i10 >= 0 && str.length() - i10 >= 0) {
            if ((i10 & 1) == 0) {
                int i11 = i10 >>> 1;
                byte[] bArr2 = new byte[i11];
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    int i14 = i12 + 1;
                    byte b10 = bArr[str.charAt(i12)];
                    i12 += 2;
                    int i15 = bArr[str.charAt(i14)] | (b10 << 4);
                    if (i15 >= 0) {
                        bArr2[i13] = (byte) i15;
                    } else {
                        throw new IOException("invalid characters encountered in Hex string");
                    }
                }
                return bArr2;
            }
            throw new IOException("a hexadecimal encoding must have an even number of characters");
        }
        throw new IndexOutOfBoundsException("invalid offset and/or length specified");
    }

    public int d(double d10) {
        double[] dArr = (double[]) this.f9350b;
        int length = dArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = (i10 + length) / 2;
            if (dArr[i11] < d10 - 0.01d) {
                i10 = i11 + 1;
            } else {
                length = i11;
            }
        }
        return i10;
    }

    public y7.u e(double d10) {
        List list = (List) this.f9349a;
        int d11 = d(d10);
        if (d11 != 0) {
            double[] dArr = (double[]) this.f9350b;
            double d12 = dArr[d11];
            if (d12 > d10) {
                int i10 = d11 - 1;
                double d13 = dArr[i10];
                double max = (d10 - d13) / Math.max(1.0E-9d, d12 - d13);
                y7.u uVar = (y7.u) list.get(i10);
                y7.u uVar2 = (y7.u) list.get(d11);
                double d14 = uVar.f10210a;
                double d15 = ((uVar2.f10210a - d14) * max) + d14;
                double d16 = uVar.f10211b;
                return new y7.u(d15, ((uVar2.f10211b - d16) * max) + d16);
            }
        }
        return (y7.u) list.get(d11);
    }

    public void f() {
        z1.f fVar;
        if (((y1.k) this.f9350b) == y1.k.P) {
            i1.b.c("ToolbarRequester is not initialized.");
        }
        y1.j jVar = (y1.j) this.f9349a;
        if (jVar != null && jVar.f9666c0) {
            d9.p1 p1Var = jVar.f9641j0;
            if ((p1Var == null || !p1Var.c()) && (fVar = (z1.f) l.h(jVar, z1.g.f10581b)) != null) {
                jVar.f9641j0 = d9.z.r(jVar.C0(), null, d9.y.S, new a1.e0(jVar, fVar, (h8.c) null, 29), 1);
            }
        }
    }
}
