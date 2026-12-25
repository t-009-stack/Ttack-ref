package d2;

import android.view.MotionEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2679a;

    /* renamed from: b, reason: collision with root package name */
    public int f2680b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2681c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2682d;

    public /* synthetic */ h(int i10) {
        this.f2679a = i10;
    }

    public static /* synthetic */ void g(h hVar, int i10, int i11, int i12, int i13, int i14, int i15, boolean z3, boolean z10, boolean z11, int i16) {
        int i17;
        if ((i16 & 32) != 0) {
            i17 = -1;
        } else {
            i17 = i15;
        }
        hVar.f(i10, i11, i12, i13, i14, i17, z3, z10, z11, -1);
    }

    public void a(int i10, n1.s sVar) {
        if (i10 < 0) {
            i1.b.a("size should be >=0");
        }
        if (i10 == 0) {
            return;
        }
        n1.i iVar = new n1.i(this.f2680b, i10, sVar);
        this.f2680b += i10;
        ((m2.e) this.f2681c).b(iVar);
    }

    public n1.i b(int i10) {
        if (i10 < 0 || i10 >= this.f2680b) {
            StringBuilder l10 = e2.a.l(i10, "Index ", ", size ");
            l10.append(this.f2680b);
            i1.b.e(l10.toString());
        }
        n1.i iVar = (n1.i) this.f2682d;
        if (iVar != null) {
            int i11 = iVar.f6745a;
            if (i10 < iVar.f6746b + i11 && i11 <= i10) {
                return iVar;
            }
        }
        m2.e eVar = (m2.e) this.f2681c;
        n1.i iVar2 = (n1.i) eVar.P[n1.m.e(i10, eVar)];
        this.f2682d = iVar2;
        return iVar2;
    }

    public int c(Object obj) {
        y0.c0 c0Var = (y0.c0) this.f2681c;
        int d10 = c0Var.d(obj);
        if (d10 >= 0) {
            return c0Var.f9556c[d10];
        }
        return -1;
    }

    public Object d(int i10) {
        Object[] objArr = (Object[]) this.f2682d;
        int i11 = i10 - this.f2680b;
        if (i11 >= 0 && i11 < objArr.length) {
            return objArr[i11];
        }
        return null;
    }

    public String e() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.f2680b + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = ((Object[]) this.f2681c)[i11];
            if (obj instanceof o9.e) {
                o9.e eVar = (o9.e) obj;
                if (s8.j.b(eVar.c(), o9.i.f7131i)) {
                    if (((int[]) this.f2682d)[i11] != -1) {
                        sb2.append("[");
                        sb2.append(((int[]) this.f2682d)[i11]);
                        sb2.append("]");
                    }
                } else {
                    int i12 = ((int[]) this.f2682d)[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(eVar.e(i12));
                    }
                }
            } else if (obj != s9.j.f8518a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        return sb2.toString();
    }

    public void f(int i10, int i11, int i12, int i13, int i14, int i15, boolean z3, boolean z10, boolean z11, int i16) {
        int i17;
        long[] jArr = (long[]) this.f2681c;
        int i18 = this.f2680b;
        int i19 = i18 + 3;
        this.f2680b = i19;
        int length = jArr.length;
        if (length <= i19) {
            int max = Math.max(length * 2, i19);
            long[] copyOf = Arrays.copyOf(jArr, max);
            s8.j.e("copyOf(...)", copyOf);
            this.f2681c = copyOf;
            long[] copyOf2 = Arrays.copyOf((long[]) this.f2682d, max);
            s8.j.e("copyOf(...)", copyOf2);
            this.f2682d = copyOf2;
        }
        long[] jArr2 = (long[]) this.f2681c;
        jArr2[i18] = (i11 << 32) | (i12 & 4294967295L);
        jArr2[i18 + 1] = (i13 << 32) | (i14 & 4294967295L);
        int i20 = i15 & 33554431;
        jArr2[i18 + 2] = ((z11 ? 1L : 0L) << 63) | ((z10 ? 1L : 0L) << 62) | ((z3 ? 1L : 0L) << 61) | (1 << 60) | (Math.min(0, 1023) << 50) | (i20 << 25) | (i10 & 33554431);
        if (i15 >= 0) {
            if (i16 != -1) {
                i17 = i16;
            } else {
                i17 = i18 - 3;
            }
            while (i17 >= 0) {
                int i21 = i17 + 2;
                long j7 = jArr2[i21];
                if ((((int) j7) & 33554431) == i20) {
                    jArr2[i21] = (Math.min((i18 - i17) / 3, 1023) << 50) | (j7 & g4.a.f3875a);
                    return;
                }
                i17 -= 3;
            }
        }
    }

    public void h(float f10, long j7) {
        int i10 = this.f2680b;
        float[] fArr = (float[]) this.f2681c;
        if (i10 == fArr.length) {
            float[] copyOf = Arrays.copyOf(fArr, i10 * 2);
            s8.j.e("copyOf(...)", copyOf);
            this.f2681c = copyOf;
            long[] copyOf2 = Arrays.copyOf((long[]) this.f2682d, this.f2680b * 2);
            s8.j.e("copyOf(...)", copyOf2);
            this.f2682d = copyOf2;
        }
        int i11 = this.f2680b;
        this.f2680b = i11 + 1;
        while (i11 > 0) {
            int i12 = (i11 - 1) >> 2;
            float[] fArr2 = (float[]) this.f2681c;
            float f11 = fArr2[i12];
            if (f11 <= f10) {
                break;
            }
            fArr2[i11] = f11;
            long[] jArr = (long[]) this.f2682d;
            jArr[i11] = jArr[i12];
            i11 = i12;
        }
        ((float[]) this.f2681c)[i11] = f10;
        ((long[]) this.f2682d)[i11] = j7;
    }

    public void i() {
        int i10 = this.f2680b * 2;
        Object[] copyOf = Arrays.copyOf((Object[]) this.f2681c, i10);
        s8.j.e("copyOf(...)", copyOf);
        this.f2681c = copyOf;
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = -1;
        }
        d8.l.W(0, 0, 14, (int[]) this.f2682d, iArr);
        this.f2682d = iArr;
    }

    public void j(int i10, boolean z3) {
        int i11 = i10 & 33554431;
        long[] jArr = (long[]) this.f2681c;
        int i12 = this.f2680b;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j7 = jArr[i14];
            if ((((int) j7) & 33554431) == i11) {
                long j9 = 8070450532247928831L & j7;
                long j10 = z3 ? 1L : 0L;
                jArr[i14] = j9 | (1152921504606846976L * j10) | (j10 * Long.MIN_VALUE);
                return;
            }
        }
    }

    public void k(long j7, int i10, int i11) {
        int i12;
        int i13;
        char c10;
        char c11;
        long[] jArr = (long[]) this.f2681c;
        long[] jArr2 = (long[]) this.f2682d;
        jArr2[0] = j7;
        int i14 = 1;
        while (i14 > 0) {
            i14--;
            long j9 = jArr2[i14];
            int i15 = 33554431;
            int i16 = ((int) j9) & 33554431;
            char c12 = 25;
            int i17 = ((int) (j9 >> 25)) & 33554431;
            char c13 = '2';
            int i18 = ((int) (j9 >> 50)) & 1023;
            if (i18 == 1023) {
                i12 = this.f2680b;
            } else {
                i12 = (i18 * 3) + i17;
            }
            if (i17 >= 0) {
                while (i17 < jArr.length - 2 && i17 < i12) {
                    int i19 = i17 + 2;
                    long j10 = jArr[i19];
                    if ((((int) (j10 >> c12)) & i15) == i16) {
                        long j11 = jArr[i17];
                        int i20 = i17 + 1;
                        i13 = i15;
                        c10 = c12;
                        long j12 = jArr[i20];
                        c11 = c13;
                        jArr[i17] = ((((int) j11) + i11) & 4294967295L) | ((((int) (j11 >> 32)) + i10) << 32);
                        jArr[i20] = ((((int) j12) + i11) & 4294967295L) | ((((int) (j12 >> 32)) + i10) << 32);
                        jArr[i19] = (((j10 >> 63) & 1) << 60) | j10;
                        if ((((int) (j10 >> c11)) & 1023) > 0) {
                            jArr2[i14] = (g4.a.f3876b & j10) | (((i17 + 3) & i13) << c10);
                            i14++;
                        }
                    } else {
                        i13 = i15;
                        c10 = c12;
                        c11 = c13;
                    }
                    i17 += 3;
                    i15 = i13;
                    c12 = c10;
                    c13 = c11;
                }
            } else {
                return;
            }
        }
    }

    public Object l(r8.c cVar) {
        Object remove;
        synchronized (((ArrayList) this.f2682d)) {
            if (((ArrayList) this.f2682d).isEmpty()) {
                remove = null;
            } else {
                remove = ((ArrayList) this.f2682d).remove(r1.size() - 1);
            }
        }
        if (remove == null) {
            remove = ((r8.a) this.f2681c).a();
        }
        try {
            Object g5 = cVar.g(remove);
            synchronized (((ArrayList) this.f2682d)) {
                if (((ArrayList) this.f2682d).size() < this.f2680b) {
                    ((ArrayList) this.f2682d).add(remove);
                }
            }
            return g5;
        } catch (Throwable th) {
            synchronized (((ArrayList) this.f2682d)) {
                if (((ArrayList) this.f2682d).size() < this.f2680b) {
                    ((ArrayList) this.f2682d).add(remove);
                }
                throw th;
            }
        }
    }

    public void m(int i10, r8.g gVar) {
        int i11 = i10 & 33554431;
        long[] jArr = (long[]) this.f2681c;
        int i12 = this.f2680b;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                long j7 = jArr[i13];
                long j9 = jArr[i13 + 1];
                gVar.j(Integer.valueOf((int) (j7 >> 32)), Integer.valueOf((int) j7), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) j9));
                return;
            }
        }
    }

    public String toString() {
        switch (this.f2679a) {
            case 5:
                return e();
            case 11:
                StringBuilder sb2 = new StringBuilder();
                if (((u9.r) this.f2681c) == u9.r.Q) {
                    sb2.append("HTTP/1.0");
                } else {
                    sb2.append("HTTP/1.1");
                }
                sb2.append(' ');
                sb2.append(this.f2680b);
                sb2.append(' ');
                sb2.append((String) this.f2682d);
                String sb3 = sb2.toString();
                s8.j.e("StringBuilder().apply(builderAction).toString()", sb3);
                return sb3;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h(Object obj, int i10, Serializable serializable, int i11) {
        this.f2679a = i11;
        this.f2681c = obj;
        this.f2680b = i10;
        this.f2682d = serializable;
    }

    public h(ArrayList arrayList, int i10, MotionEvent motionEvent) {
        this.f2679a = 4;
        this.f2681c = arrayList;
        this.f2680b = i10;
        this.f2682d = motionEvent;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("changes cannot be empty");
        }
    }

    public h(e7.b bVar, ArrayList arrayList, int i10) {
        this.f2679a = 6;
        this.f2681c = bVar;
        this.f2682d = arrayList;
        this.f2680b = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cf, code lost:
    
        if (r9 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(x8.d r13, n1.m r14) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.h.<init>(x8.d, n1.m):void");
    }

    public h() {
        this.f2679a = 2;
        this.f2681c = new m2.e(new n1.i[16]);
    }

    public h(int i10, r8.a aVar) {
        this.f2679a = 9;
        this.f2680b = i10;
        this.f2681c = aVar;
        this.f2682d = new ArrayList();
    }

    public h(l2 l2Var) {
        this.f2679a = 0;
        this.f2681c = l2Var;
    }
}
