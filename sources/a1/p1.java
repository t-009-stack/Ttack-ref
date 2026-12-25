package a1;

import android.graphics.Region;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.widget.Magnifier;
import androidx.profileinstaller.ProfileInstallReceiver;
import b1.b2;
import b1.d2;
import b1.e2;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.kf;
import d2.s1;
import f0.q2;
import h2.s2;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p1 implements b1.d0, d2, d8.y, d6.d, f0.g1, y4.y, g9.f, g1.k, n4.p {
    public final /* synthetic */ int P;
    public Object Q;

    public /* synthetic */ p1(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    public static z.h1 F(z.x0 x0Var) {
        if (x0Var == null) {
            return null;
        }
        return new z.h1(x0Var, new Size(x0Var.b(), x0Var.a()), new j0.c(new r0.h(null, q2.f3266b, x0Var.k().c())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r2 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0083, code lost:
    
        if (r6 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008a, code lost:
    
        return new d0.d(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        if (r1 == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d0.d K(a0.b r5, java.util.List r6) {
        /*
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Lc
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto Lc
        La:
            r2 = r1
            goto L21
        Lc:
            java.util.Iterator r2 = r6.iterator()
        L10:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La
            java.lang.Object r3 = r2.next()
            z.p1 r3 = (z.p1) r3
            boolean r3 = r3 instanceof z.r0
            if (r3 == 0) goto L10
            r2 = r0
        L21:
            if (r6 == 0) goto L2a
            boolean r3 = r6.isEmpty()
            if (r3 == 0) goto L2a
            goto L45
        L2a:
            java.util.Iterator r6 = r6.iterator()
        L2e:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r6.next()
            z.p1 r3 = (z.p1) r3
            boolean r4 = r3 instanceof z.e1
            if (r4 != 0) goto L44
            boolean r3 = j0.g.B(r3)
            if (r3 == 0) goto L2e
        L44:
            r1 = r0
        L45:
            c0.b r6 = r5.a()
            int r6 = r6.ordinal()
            r3 = 0
            if (r6 == 0) goto L69
            if (r6 == r0) goto L69
            r0 = 2
            if (r6 == r0) goto L69
            r0 = 3
            if (r6 != r0) goto L63
            b0.d r6 = b0.d.S
            java.lang.String r6 = r6.toString()
            if (r2 != 0) goto L61
            goto L83
        L61:
            r6 = r3
            goto L83
        L63:
            c8.f r5 = new c8.f
            r5.<init>()
            throw r5
        L69:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            b0.d r0 = b0.d.R
            r6.append(r0)
            java.lang.String r0 = " or "
            r6.append(r0)
            b0.d r0 = b0.d.T
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            if (r1 != 0) goto L61
        L83:
            if (r6 == 0) goto L8b
            d0.d r0 = new d0.d
            r0.<init>(r6, r5)
            return r0
        L8b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.p1.K(a0.b, java.util.List):d0.d");
    }

    public static void O(p1 p1Var, String str, Long l10, int i10) {
        long j7;
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        p1Var.getClass();
        s8.j.f("host", str);
        HashMap hashMap = (HashMap) p1Var.Q;
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = new kf();
            hashMap.put(str, obj);
        }
        kf kfVar = (kf) obj;
        kfVar.f1877d++;
        if (l10 != null) {
            j7 = l10.longValue();
        } else {
            j7 = 0;
        }
        kfVar.f1876c = (Math.min(600L, Math.max(j7, 30 << (Math.min(kfVar.f1877d, 5) - 1))) * 1000) + currentTimeMillis;
    }

    @Override // f0.g1
    public z.x0 A() {
        return F(((s1) this.Q).A());
    }

    @Override // g1.k
    public float B(float f10) {
        return ((b2.s) this.Q).B(f10);
    }

    @Override // b1.d0
    public float C(float f10, float f11, long j7) {
        float f12;
        long j9 = j7 / 1000000;
        h1 a10 = ((i1) this.Q).a(f11);
        long j10 = a10.f48c;
        if (j10 > 0) {
            f12 = ((float) j9) / ((float) j10);
        } else {
            f12 = 1.0f;
        }
        return (Math.signum(a10.f46a) * a10.f47b * c.a(f12).f23a) + f10;
    }

    @Override // d8.y
    public Iterator D() {
        return ((Iterable) this.Q).iterator();
    }

    public void E(byte[] bArr) {
        int min = Math.min(bArr.length, 65535);
        R(min >> 8);
        R(min & 255);
        ((ByteArrayOutputStream) this.Q).write(bArr, 0, min);
    }

    public int G(int i10, int[] iArr) {
        int[] iArr2;
        int[] iArr3;
        int i11;
        int i12;
        int i13;
        g7.a aVar = (g7.a) this.Q;
        if (iArr.length != 0) {
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i14 = 1;
                while (i14 < length && iArr[i14] == 0) {
                    i14++;
                }
                if (i14 == length) {
                    iArr2 = new int[]{0};
                } else {
                    int i15 = length - i14;
                    int[] iArr4 = new int[i15];
                    System.arraycopy(iArr, i14, iArr4, 0, i15);
                    iArr2 = iArr4;
                }
            } else {
                iArr2 = iArr;
            }
            int[] iArr5 = new int[i10];
            boolean z3 = true;
            for (int i16 = 0; i16 < i10; i16++) {
                int i17 = aVar.f3921a[aVar.f3926g + i16];
                if (i17 == 0) {
                    i13 = iArr2[iArr2.length - 1];
                } else {
                    if (i17 == 1) {
                        i12 = 0;
                        for (int i18 : iArr2) {
                            g7.a aVar2 = g7.a.f3913h;
                            i12 ^= i18;
                        }
                    } else {
                        i12 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i19 = 1; i19 < length2; i19++) {
                            i12 = aVar.c(i17, i12) ^ iArr2[i19];
                        }
                    }
                    i13 = i12;
                }
                iArr5[(i10 - 1) - i16] = i13;
                if (i13 != 0) {
                    z3 = false;
                }
            }
            if (z3) {
                return 0;
            }
            g7.b bVar = new g7.b(aVar, iArr5);
            g7.b a10 = aVar.a(i10, 1);
            g7.b bVar2 = aVar.f3923c;
            if (a10.d() >= bVar.d()) {
                a10 = bVar;
                bVar = a10;
            }
            g7.b bVar3 = aVar.f3924d;
            g7.b bVar4 = a10;
            g7.b bVar5 = bVar;
            g7.b bVar6 = bVar4;
            g7.b bVar7 = bVar2;
            while (bVar6.d() * 2 >= i10) {
                if (!bVar6.e()) {
                    int b10 = aVar.b(bVar6.c(bVar6.d()));
                    g7.b bVar8 = bVar2;
                    while (bVar5.d() >= bVar6.d() && !bVar5.e()) {
                        int d10 = bVar5.d() - bVar6.d();
                        int c10 = aVar.c(bVar5.c(bVar5.d()), b10);
                        bVar8 = bVar8.a(aVar.a(d10, c10));
                        bVar5 = bVar5.a(bVar6.h(d10, c10));
                    }
                    g7.b a11 = bVar8.g(bVar3).a(bVar7);
                    if (bVar5.d() < bVar6.d()) {
                        g7.b bVar9 = bVar5;
                        bVar5 = bVar6;
                        bVar6 = bVar9;
                        bVar7 = bVar3;
                        bVar3 = a11;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + bVar5 + ", rLast: " + bVar6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c11 = bVar3.c(0);
            if (c11 != 0) {
                int b11 = aVar.b(c11);
                g7.b[] bVarArr = {bVar3.f(b11), bVar6.f(b11)};
                g7.b bVar10 = bVarArr[0];
                g7.b bVar11 = bVarArr[1];
                int d11 = bVar10.d();
                if (d11 == 1) {
                    iArr3 = new int[]{bVar10.c(1)};
                } else {
                    int[] iArr6 = new int[d11];
                    int i20 = 0;
                    for (int i21 = 1; i21 < aVar.e && i20 < d11; i21++) {
                        if (bVar10.b(i21) == 0) {
                            iArr6[i20] = aVar.b(i21);
                            i20++;
                        }
                    }
                    if (i20 == d11) {
                        iArr3 = iArr6;
                    } else {
                        throw new Exception("Error locator degree does not match number of roots");
                    }
                }
                int length3 = iArr3.length;
                int[] iArr7 = new int[length3];
                for (int i22 = 0; i22 < length3; i22++) {
                    int b12 = aVar.b(iArr3[i22]);
                    int i23 = 1;
                    for (int i24 = 0; i24 < length3; i24++) {
                        if (i22 != i24) {
                            int c12 = aVar.c(iArr3[i24], b12);
                            if ((c12 & 1) == 0) {
                                i11 = c12 | 1;
                            } else {
                                i11 = c12 & (-2);
                            }
                            i23 = aVar.c(i23, i11);
                        }
                    }
                    int c13 = aVar.c(bVar11.b(b12), aVar.b(i23));
                    iArr7[i22] = c13;
                    if (aVar.f3926g != 0) {
                        iArr7[i22] = aVar.c(c13, b12);
                    }
                }
                for (int i25 = 0; i25 < iArr3.length; i25++) {
                    int length4 = iArr.length - 1;
                    int i26 = iArr3[i25];
                    if (i26 != 0) {
                        int i27 = length4 - aVar.f3922b[i26];
                        if (i27 >= 0) {
                            iArr[i27] = iArr[i27] ^ iArr7[i25];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        throw new IllegalArgumentException();
    }

    public b1.c0 H(int i10) {
        switch (this.P) {
            case Logger.DEBUG /* 3 */:
                return ((b1.e0[]) this.Q)[i10];
            case Logger.INFO /* 4 */:
                return (b1.e0) this.Q;
            default:
                return (b1.c0) this.Q;
        }
    }

    public byte[] I() {
        byte[] byteArray = ((ByteArrayOutputStream) this.Q).toByteArray();
        s8.j.e("toByteArray(...)", byteArray);
        return byteArray;
    }

    public d0.e J(d6.a aVar, ArrayList arrayList, int i10, List list) {
        if (i10 >= arrayList.size()) {
            LinkedHashSet C = d8.h0.C((Set) aVar.S, list);
            f2.c.q("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + C + ", useCases = " + ((List) aVar.U));
            f0.a0 a0Var = (f0.a0) this.Q;
            b0.c cVar = new b0.c(C);
            Iterator it = C.iterator();
            while (true) {
                if (it.hasNext()) {
                    a0.b bVar = (a0.b) it.next();
                    if (!bVar.b(aVar, a0Var)) {
                        f2.c.q("CameraInfoInternal", bVar + " is not supported.");
                        break;
                    }
                } else {
                    try {
                        d8.h0.F(a0Var, aVar, cVar);
                        return new d0.a(new b0.c(C));
                    } catch (j0.e | IllegalArgumentException e) {
                        f2.c.r("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e);
                    }
                }
            }
            return d0.b.f2457a;
        }
        int i11 = i10 + 1;
        d0.e J = J(aVar, arrayList, i11, d8.o.w0(list, arrayList.get(i10)));
        if (J instanceof d0.a) {
            return J;
        }
        return J(aVar, arrayList, i11, list);
    }

    public long L() {
        Magnifier magnifier = (Magnifier) this.Q;
        return (magnifier.getWidth() << 32) | (magnifier.getHeight() & 4294967295L);
    }

    public Double M(long j7, String str) {
        s8.j.f("host", str);
        kf kfVar = (kf) ((HashMap) this.Q).get(str);
        if (kfVar != null) {
            if (j7 - kfVar.f1875b >= 600000) {
                kfVar = null;
            }
            if (kfVar != null) {
                return kfVar.f1874a;
            }
        }
        return null;
    }

    public void N(byte[] bArr) {
        ((ByteArrayOutputStream) this.Q).write(bArr, 0, bArr.length);
    }

    public List P(List list, long j7) {
        double d10;
        long j9;
        double d11;
        ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
        Iterator it = list.iterator();
        int i10 = 0;
        while (true) {
            Double d12 = null;
            if (it.hasNext()) {
                Object next = it.next();
                int i11 = i10 + 1;
                if (i10 >= 0) {
                    String str = (String) next;
                    Double M = M(j7, e9.o1(str));
                    if (M != null) {
                        d11 = M.doubleValue();
                    } else {
                        d11 = 1500000 / ((i10 * 0.35d) + 1);
                    }
                    arrayList.add(new c8.j(str, Double.valueOf(d11)));
                    i10 = i11;
                } else {
                    z.c.P();
                    throw null;
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    kf kfVar = (kf) ((HashMap) this.Q).get(e9.o1((String) ((c8.j) obj).P));
                    if (kfVar != null) {
                        j9 = kfVar.f1876c;
                    } else {
                        j9 = 0;
                    }
                    if (j9 <= j7) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    double doubleValue = ((Number) ((c8.j) it2.next()).Q).doubleValue();
                    while (it2.hasNext()) {
                        doubleValue = Math.max(doubleValue, ((Number) ((c8.j) it2.next()).Q).doubleValue());
                    }
                    d12 = Double.valueOf(doubleValue);
                }
                if (d12 != null) {
                    d10 = d12.doubleValue();
                } else {
                    d10 = 0.0d;
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj2 = arrayList2.get(i13);
                    i13++;
                    if (((Number) ((c8.j) obj2).Q).doubleValue() > d10 / 5) {
                        arrayList3.add(obj2);
                    }
                }
                return d8.o.C0(d8.o.A0(arrayList3, new com.oxprobabillity.hardtack.w0(12)), 3);
            }
        }
    }

    public void Q(long j7) {
        int i10 = 24;
        int Q = f2.h.Q(24, 0, -8);
        if (Q > 24) {
            return;
        }
        while (true) {
            ((ByteArrayOutputStream) this.Q).write((int) (j7 >> i10));
            if (i10 != Q) {
                i10 -= 8;
            } else {
                return;
            }
        }
    }

    public void R(int i10) {
        ((ByteArrayOutputStream) this.Q).write(i10);
    }

    @Override // f0.g1
    public int a() {
        return ((s1) this.Q).a();
    }

    @Override // f0.g1
    public int b() {
        return ((s1) this.Q).b();
    }

    @Override // b1.d2, b1.a2
    public boolean c() {
        ((e2) this.Q).getClass();
        return false;
    }

    @Override // f0.g1
    public void close() {
        ((s1) this.Q).close();
    }

    @Override // b1.a2
    public long d(b1.s sVar, b1.s sVar2, b1.s sVar3) {
        return ((e2) this.Q).d(sVar, sVar2, sVar3);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r5v4, types: [j8.i, r8.e] */
    @Override // g9.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(g9.g r6, h8.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof g9.a
            if (r0 == 0) goto L13
            r0 = r7
            g9.a r0 = (g9.a) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            g9.a r0 = new g9.a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            c8.a0 r3 = c8.a0.f1343a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            h9.k r5 = r0.S
            za.b.H(r7)     // Catch: java.lang.Throwable -> L2b
            goto L56
        L2b:
            r6 = move-exception
            goto L60
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            za.b.H(r7)
            h9.k r7 = new h9.k
            h8.h r2 = r0.Q
            s8.j.c(r2)
            r7.<init>(r6, r2)
            r0.S = r7     // Catch: java.lang.Throwable -> L5e
            r0.V = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r5 = r5.Q     // Catch: java.lang.Throwable -> L5a
            j8.i r5 = (j8.i) r5     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r5 = r5.e(r7, r0)     // Catch: java.lang.Throwable -> L5a
            if (r5 != r1) goto L51
            goto L52
        L51:
            r5 = r3
        L52:
            if (r5 != r1) goto L55
            return r1
        L55:
            r5 = r7
        L56:
            r5.p()
            return r3
        L5a:
            r5 = move-exception
            r6 = r5
        L5c:
            r5 = r7
            goto L60
        L5e:
            r6 = move-exception
            goto L5c
        L60:
            r5.p()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.p1.e(g9.g, h8.c):java.lang.Object");
    }

    @Override // d8.y
    public String f(Object obj) {
        return (String) obj;
    }

    @Override // f0.g1
    public z.x0 g() {
        return F(((s1) this.Q).g());
    }

    @Override // f0.g1
    public Surface getSurface() {
        return ((s1) this.Q).getSurface();
    }

    @Override // f0.g1
    public int h() {
        return ((s1) this.Q).h();
    }

    @Override // f0.g1
    public void i(f0.f1 f1Var, Executor executor) {
        ((s1) this.Q).i(new e0.h(0, this, f1Var), executor);
    }

    @Override // b1.d0
    public long j(float f10) {
        return ((long) (Math.exp(((i1) this.Q).b(f10) / (j1.f53a - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // f0.g1
    public void k() {
        ((s1) this.Q).k();
    }

    @Override // b1.d0
    public float m() {
        return 0.0f;
    }

    @Override // b1.a2
    public b1.s n(b1.s sVar, b1.s sVar2, b1.s sVar3) {
        return ((e2) this.Q).n(sVar, sVar2, sVar3);
    }

    @Override // g1.k
    public float o(float f10, float f11) {
        return 0.0f;
    }

    @Override // b1.d0
    public float p(float f10, float f11) {
        double b10 = ((i1) this.Q).b(f11);
        double d10 = j1.f53a;
        return (Math.signum(f11) * ((float) (Math.exp((d10 / (d10 - 1.0d)) * b10) * r8.P * r8.Q))) + f10;
    }

    @Override // b1.a2
    public b1.s q(long j7, b1.s sVar, b1.s sVar2, b1.s sVar3) {
        return ((e2) this.Q).q(j7, sVar, sVar2, sVar3);
    }

    @Override // b1.a2
    public b1.s r(long j7, b1.s sVar, b1.s sVar2, b1.s sVar3) {
        return ((e2) this.Q).r(j7, sVar, sVar2, sVar3);
    }

    @Override // d6.d
    public void s() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // y4.y
    public long t(u4.k kVar, long j7, u4.m mVar, long j9) {
        boolean z3;
        long j10 = ((u4.j) ((r8.a) this.Q).a()).f8673a;
        int i10 = kVar.f8674a + ((int) (j10 >> 32));
        int i11 = (int) (j9 >> 32);
        int i12 = (int) (j7 >> 32);
        if (mVar == u4.m.P) {
            z3 = true;
        } else {
            z3 = false;
        }
        int a10 = e1.b.a(i10, i11, i12, z3);
        return (e1.b.a(kVar.f8675b + ((int) (j10 & 4294967295L)), (int) (j9 & 4294967295L), (int) (j7 & 4294967295L), true) & 4294967295L) | (a10 << 32);
    }

    @Override // d6.d
    public void u(int i10, Object obj) {
        String str;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case Logger.VERBOSE /* 2 */:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case Logger.DEBUG /* 3 */:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case Logger.INFO /* 4 */:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case j1.d.f4947d /* 9 */:
            default:
                str = BuildConfig.FLAVOR;
                break;
            case j1.d.f4948f /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
        ((ProfileInstallReceiver) this.Q).setResultCode(i10);
    }

    @Override // n4.p
    public int v(int i10) {
        s2 s2Var = (s2) this.Q;
        if (i10 <= s2Var.Q - 1) {
            return i10;
        }
        if (i10 <= s2Var.R - 1) {
            return i10 - 1;
        }
        int i11 = s2Var.S;
        if (i10 <= i11 + 1) {
            return i10 - 2;
        }
        return i11;
    }

    @Override // f0.g1
    public int x() {
        return ((s1) this.Q).x();
    }

    @Override // n4.p
    public int y(int i10) {
        s2 s2Var = (s2) this.Q;
        if (i10 < s2Var.Q) {
            return i10;
        }
        if (i10 < s2Var.R) {
            return i10 + 1;
        }
        int i11 = s2Var.S;
        if (i10 <= i11) {
            return i10 + 2;
        }
        return i11 + 2;
    }

    @Override // b1.d0
    public float z(float f10, long j7) {
        float f11;
        long j9 = j7 / 1000000;
        h1 a10 = ((i1) this.Q).a(f10);
        long j10 = a10.f48c;
        if (j10 > 0) {
            f11 = ((float) j9) / ((float) j10);
        } else {
            f11 = 1.0f;
        }
        return (((Math.signum(a10.f46a) * c.a(f11).f24b) * a10.f47b) / ((float) j10)) * 1000.0f;
    }

    public /* synthetic */ p1(int i10, boolean z3) {
        this.P = i10;
    }

    public p1(u4.c cVar) {
        this.P = 0;
        this.Q = new i1(q1.f72a, cVar);
    }

    public p1(int i10) {
        this.P = i10;
        switch (i10) {
            case 12:
                this.Q = new HashMap();
                return;
            case 18:
                this.Q = k2.s.x(Boolean.FALSE);
                return;
            case 21:
                this.Q = new f3.a();
                return;
            case 23:
                this.Q = new Region();
                return;
            default:
                this.Q = new ByteArrayOutputStream();
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r7 == r3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[LOOP:1: B:14:0x0046->B:15:0x0048, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p1(int[] r22, float[] r23, float[][] r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = 2
            r0.P = r2
            r0.<init>()
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            b1.t[][] r4 = new b1.t[r2]
            r5 = 0
            r7 = r3
            r8 = r7
            r6 = r5
        L13:
            if (r6 >= r2) goto L6a
            r9 = r22[r6]
            r10 = 3
            r11 = 2
            if (r9 == 0) goto L29
            if (r9 == r3) goto L32
            if (r9 == r11) goto L30
            if (r9 == r10) goto L2b
            r10 = 4
            if (r9 == r10) goto L29
            r10 = 5
            if (r9 == r10) goto L29
            r13 = r8
            goto L34
        L29:
            r13 = r10
            goto L34
        L2b:
            if (r7 != r3) goto L32
            goto L30
        L2e:
            r13 = r7
            goto L34
        L30:
            r7 = r11
            goto L2e
        L32:
            r7 = r3
            goto L2e
        L34:
            r8 = r24[r6]
            int r9 = r6 + 1
            r10 = r24[r9]
            r14 = r1[r6]
            r15 = r1[r9]
            int r12 = r8.length
            int r12 = r12 / r11
            int r3 = r8.length
            int r3 = r3 % r11
            int r3 = r3 + r12
            b1.t[] r11 = new b1.t[r3]
            r12 = r5
        L46:
            if (r12 >= r3) goto L64
            int r16 = r12 * 2
            r17 = r12
            b1.t r12 = new b1.t
            r18 = r16
            r16 = r8[r18]
            int r19 = r18 + 1
            r20 = r17
            r17 = r8[r19]
            r18 = r10[r18]
            r19 = r10[r19]
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r11[r20] = r12
            int r12 = r20 + 1
            goto L46
        L64:
            r4[r6] = r11
            r6 = r9
            r8 = r13
            r3 = 1
            goto L13
        L6a:
            r0.Q = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.p1.<init>(int[], float[], float[][]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p1(r8.e eVar) {
        this.P = 27;
        this.Q = (j8.i) eVar;
    }

    public p1(float f10, float f11, b1.s sVar) {
        p1 p1Var;
        this.P = 6;
        int[] iArr = b2.f564a;
        if (sVar != null) {
            p1Var = new p1(sVar, f10, f11);
        } else {
            p1Var = new p1(f10, f11);
        }
        this.Q = new e2(p1Var);
    }

    public p1(b1.s sVar, float f10, float f11) {
        this.P = 3;
        int b10 = sVar.b();
        b1.e0[] e0VarArr = new b1.e0[b10];
        for (int i10 = 0; i10 < b10; i10++) {
            e0VarArr[i10] = new b1.e0(f10, f11, sVar.a(i10));
        }
        this.Q = e0VarArr;
    }

    public p1(float f10, float f11) {
        this.P = 4;
        this.Q = new b1.e0(f10, f11, 0.01f);
    }
}
