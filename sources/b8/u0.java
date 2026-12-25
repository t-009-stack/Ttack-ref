package b8;

import java.math.BigDecimal;
import java.math.MathContext;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final p f1008a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1009b;

    /* renamed from: c, reason: collision with root package name */
    public final i0 f1010c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1011d;
    public final Integer e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f1012f;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if (r10.equals("russian") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008f, code lost:
    
        r10 = b8.i0.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01ac, code lost:
    
        if (r1.byteValue() == 90) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0047, code lost:
    
        if (r10.equals("spa") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e3, code lost:
    
        r10 = b8.i0.U;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0051, code lost:
    
        if (r10.equals("rus") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x005b, code lost:
    
        if (r10.equals("ger") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00bf, code lost:
    
        r10 = b8.i0.S;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0065, code lost:
    
        if (r10.equals("fre") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00cb, code lost:
    
        r10 = b8.i0.T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x006f, code lost:
    
        if (r10.equals("fra") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0079, code lost:
    
        if (r10.equals("eng") != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00d7, code lost:
    
        r10 = b8.i0.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0082, code lost:
    
        if (r10.equals("deu") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x008c, code lost:
    
        if (r10.equals("ru") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0098, code lost:
    
        if (r10.equals("fr") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00a1, code lost:
    
        if (r10.equals("es") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00aa, code lost:
    
        if (r10.equals("en") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00b3, code lost:
    
        if (r10.equals("de") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00bc, code lost:
    
        if (r10.equals("german") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00c8, code lost:
    
        if (r10.equals("french") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00d4, code lost:
    
        if (r10.equals("english") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00e0, code lost:
    
        if (r10.equals("spanish") == false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0198  */
    /* JADX WARN: Type inference failed for: r7v3, types: [x8.d, x8.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public u0(b8.d1 r10) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.u0.<init>(b8.d1):void");
    }

    public static final ArrayList e(String str) {
        ArrayList d10 = l0.d(str);
        ArrayList arrayList = new ArrayList();
        int size = d10.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = d10.get(i10);
            i10++;
            if (d1.v(((k0) obj).f949a).length <= 64) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList a(List list) {
        Boolean bool;
        ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d1.v((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            byte[] bArr = (byte[]) obj;
            if (bArr.length != 0 && bArr.length < 240) {
                p pVar = this.f1008a;
                n nVar = new n(pVar, pVar.f972b);
                try {
                    bool = Boolean.valueOf(nVar.e(bArr));
                } catch (a1 unused) {
                    bool = null;
                }
                if (s8.j.b(bool, Boolean.TRUE) && Arrays.equals(nVar.f960f, bArr)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00af A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List b(java.util.ArrayList r39, b8.r0 r40) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.u0.b(java.util.ArrayList, b8.r0):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [b8.s0] */
    public final s0[] c(List list, a0 a0Var) {
        y yVar;
        z zVar;
        double doubleValue;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            p pVar = this.f1008a;
            s8.j.f("database", pVar);
            s8.j.f("terms", list2);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (true) {
                yVar = null;
                if (!it2.hasNext()) {
                    break;
                }
                byte[] bArr = (byte[]) it2.next();
                if (hashSet.add(ByteBuffer.wrap(bArr))) {
                    s8.j.f("term", bArr);
                    if (bArr.length != 0 && bArr.length < 240) {
                        int i10 = 0;
                        for (byte b10 : bArr) {
                            if (b10 == 0) {
                                i10++;
                            }
                        }
                        byte[] bArr2 = new byte[bArr.length + i10 + 1];
                        int i11 = 0;
                        for (byte b11 : bArr) {
                            int i12 = i11 + 1;
                            bArr2[i11] = b11;
                            if (b11 == 0) {
                                i11 += 2;
                                bArr2[i12] = -1;
                            } else {
                                i11 = i12;
                            }
                        }
                        byte[] copyOf = Arrays.copyOf(bArr2, i11);
                        s8.j.e("copyOf(...)", copyOf);
                        n nVar = new n(pVar, pVar.f972b);
                        if (nVar.e(copyOf) && Arrays.equals(nVar.f960f, copyOf)) {
                            yVar = new y(nVar, bArr2);
                        }
                    }
                }
                if (yVar != null) {
                    arrayList2.add(yVar);
                }
            }
            if (arrayList2.isEmpty()) {
                zVar = null;
            } else {
                zVar = new z(pVar, (y[]) arrayList2.toArray(new y[0]));
            }
            if (zVar != null) {
                double d10 = zVar.f1051b;
                double d11 = ((a0Var.f862a - d10) + 0.5d) / (d10 + 0.5d);
                if (d11 < 2.0d) {
                    d11 = (d11 * 0.5d) + 1;
                }
                BigDecimal bigDecimal = v0.f1015a;
                MathContext mathContext = new MathContext(34);
                int exponent = Math.getExponent(d11);
                BigDecimal bigDecimal2 = new BigDecimal(Math.scalb(d11, -exponent));
                BigDecimal bigDecimal3 = BigDecimal.ONE;
                s8.j.e("ONE", bigDecimal3);
                BigDecimal subtract = bigDecimal2.subtract(bigDecimal3);
                s8.j.e("subtract(...)", subtract);
                BigDecimal add = bigDecimal2.add(bigDecimal3);
                s8.j.e("add(...)", add);
                BigDecimal divide = subtract.divide(add, mathContext);
                BigDecimal multiply = divide.multiply(divide, mathContext);
                int Q = f2.h.Q(3, 75, 2);
                if (3 <= Q) {
                    int i13 = 3;
                    BigDecimal bigDecimal4 = divide;
                    while (true) {
                        divide = divide.multiply(multiply, mathContext);
                        bigDecimal4 = bigDecimal4.add(divide.divide(new BigDecimal(i13), mathContext), mathContext);
                        if (i13 == Q) {
                            break;
                        }
                        i13 += 2;
                    }
                    divide = bigDecimal4;
                }
                s8.j.c(divide);
                BigDecimal add2 = divide.add(divide);
                s8.j.e("add(...)", add2);
                if (exponent == 0) {
                    doubleValue = add2.doubleValue();
                } else {
                    doubleValue = add2.add(v0.f1015a.multiply(new BigDecimal(exponent)), mathContext).doubleValue();
                }
                double d12 = doubleValue;
                yVar = new s0(zVar, d12, (1 + ((r0) a0Var.f865d).f990b) * d12);
            }
            if (yVar != null) {
                arrayList.add(yVar);
            }
        }
        return (s0[]) d8.o.A0(arrayList, new a8.i0(4)).toArray(new s0[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01da, code lost:
    
        if (java.util.Arrays.equals(r7.f960f, r3) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e0, code lost:
    
        if (r7.f() != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e6, code lost:
    
        if (r7.f963i > 1) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e8, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e2, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02af A[LOOP:10: B:140:0x02ad->B:141:0x02af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r22v0, types: [b8.u0] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [d8.v] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.Map, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final b2.s d(java.lang.String r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.u0.d(java.lang.String, boolean, boolean):b2.s");
    }

    public final String f(long j7) {
        byte[] bArr;
        byte[] q8;
        n nVar;
        try {
            p pVar = this.f1008a;
            pVar.getClass();
            byte[] bArr2 = p.f970h;
            q8 = d1.q(j7);
            nVar = new n(pVar, pVar.f973c);
        } catch (a1 unused) {
        }
        if (nVar.e(q8) && Arrays.equals(nVar.f960f, q8)) {
            bArr = nVar.g();
            if (bArr == null && bArr.length != 0) {
                return d1.g(bArr, 0, bArr.length);
            }
        }
        bArr = null;
        return bArr == null ? null : null;
    }

    public final String g(String str) {
        s8.j.f("word", str);
        i0 i0Var = this.f1010c;
        if (i0Var != null) {
            return i0Var.a(str);
        }
        return str;
    }

    public final String h(long j7, int i10) {
        try {
            byte[] bArr = {0, -40, (byte) i10};
            p pVar = this.f1008a;
            n nVar = new n(pVar, pVar.f972b);
            byte[] bArr2 = p.f970h;
            if (nVar.e(d8.l.l0(bArr, d1.q(j7))) && d1.r(nVar.f960f, bArr)) {
                long n9 = d1.n(3, nVar.f960f);
                if (n9 >= 0) {
                    a8.t0 t0Var = new a8.t0(1, false, nVar.g());
                    while (0 <= n9 && n9 <= j7) {
                        int e = t0Var.e();
                        if (n9 == j7) {
                            byte[] bArr3 = t0Var.f251a;
                            int i11 = t0Var.f252b;
                            return d1.g(bArr3, i11 - e, i11);
                        }
                        n9 += t0Var.h() + 1;
                    }
                    return null;
                }
                return null;
            }
            return null;
        } catch (a1 unused) {
            return null;
        }
    }
}
