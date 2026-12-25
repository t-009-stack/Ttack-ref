package r3;

import d2.s1;
import java.util.ArrayList;
import java.util.List;
import x3.c1;
import x3.r1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends k {

    /* renamed from: c, reason: collision with root package name */
    public final y2.q f7902c;

    /* renamed from: d, reason: collision with root package name */
    public final s3.b f7903d;
    public final y0.q e;

    /* renamed from: f, reason: collision with root package name */
    public c1 f7904f;

    /* renamed from: g, reason: collision with root package name */
    public l f7905g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7906h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7907i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7908j;

    public j(y2.q qVar) {
        this.f7902c = qVar;
        s3.b bVar = new s3.b(0, (byte) 0);
        bVar.f8492b = new long[2];
        this.f7903d = bVar;
        this.e = new y0.q(2);
        this.f7907i = true;
        this.f7908j = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // r3.k
    public final boolean a(y0.q qVar, v3.u uVar, s1 s1Var, boolean z3) {
        y0.q qVar2;
        s3.b bVar;
        Object obj;
        boolean z10;
        boolean z11;
        l lVar;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10;
        int i11;
        boolean z16;
        int i12;
        boolean z17;
        List list;
        int i13;
        List list2;
        u uVar2;
        v3.u uVar3 = uVar;
        boolean a10 = super.a(qVar, uVar, s1Var, z3);
        x3.k kVar = this.f7902c;
        boolean z18 = true;
        if (kVar.f9666c0) {
            ?? r82 = 0;
            while (kVar != 0) {
                if (kVar instanceof r1) {
                    this.f7904f = x3.l.t((r1) kVar, 16);
                } else if ((kVar.R & 16) != 0 && (kVar instanceof x3.k)) {
                    y2.q qVar3 = kVar.f9352e0;
                    int i14 = 0;
                    kVar = kVar;
                    r82 = r82;
                    while (qVar3 != null) {
                        if ((qVar3.R & 16) != 0) {
                            i14++;
                            r82 = r82;
                            if (i14 == 1) {
                                kVar = qVar3;
                            } else {
                                if (r82 == 0) {
                                    r82 = new m2.e(new y2.q[16]);
                                }
                                if (kVar != 0) {
                                    r82.b(kVar);
                                    kVar = 0;
                                }
                                r82.b(qVar3);
                            }
                        }
                        qVar3 = qVar3.U;
                        kVar = kVar;
                        r82 = r82;
                    }
                    if (i14 == 1) {
                    }
                }
                kVar = x3.l.e(r82);
            }
            if (this.f7904f != null) {
                int e = qVar.e();
                int i15 = 0;
                while (true) {
                    qVar2 = this.e;
                    bVar = this.f7903d;
                    if (i15 >= e) {
                        break;
                    }
                    long b10 = qVar.b(i15);
                    u uVar4 = (u) qVar.f(i15);
                    if (bVar.c(b10)) {
                        boolean z19 = z18;
                        long j7 = uVar4.f7938g;
                        List list3 = uVar4.f7942k;
                        long j9 = uVar4.f7935c;
                        if ((((j7 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j9 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z17 = z19;
                            List list4 = d8.v.P;
                            if (list3 == null) {
                                list = list4;
                            } else {
                                list = list3;
                            }
                            z16 = a10;
                            ArrayList arrayList = new ArrayList(list.size());
                            if (list3 == null) {
                                list3 = list4;
                            }
                            int size = list3.size();
                            i12 = e;
                            int i16 = 0;
                            while (i16 < size) {
                                int i17 = size;
                                c cVar = (c) list3.get(i16);
                                long j10 = b10;
                                List list5 = list3;
                                long j11 = cVar.f7876b;
                                if ((((j11 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    list2 = list5;
                                    uVar2 = uVar4;
                                    long j12 = cVar.f7875a;
                                    i13 = i16;
                                    c1 c1Var = this.f7904f;
                                    s8.j.c(c1Var);
                                    arrayList.add(new c(j12, c1Var.D(uVar3, j11), cVar.f7877c));
                                } else {
                                    i13 = i16;
                                    list2 = list5;
                                    uVar2 = uVar4;
                                }
                                i16 = i13 + 1;
                                list3 = list2;
                                size = i17;
                                b10 = j10;
                                uVar4 = uVar2;
                            }
                            long j13 = b10;
                            c1 c1Var2 = this.f7904f;
                            s8.j.c(c1Var2);
                            long D = c1Var2.D(uVar3, j7);
                            c1 c1Var3 = this.f7904f;
                            s8.j.c(c1Var3);
                            u uVar5 = new u(uVar4.f7933a, uVar4.f7934b, c1Var3.D(uVar3, j9), uVar4.f7936d, uVar4.e, uVar4.f7937f, D, uVar4.f7939h, uVar4.f7940i, arrayList, uVar4.f7941j, uVar4.f7943l);
                            u uVar6 = uVar4.f7946o;
                            if (uVar6 == null) {
                                uVar6 = uVar4;
                            }
                            uVar5.f7946o = uVar6;
                            u uVar7 = uVar4.f7946o;
                            if (uVar7 != null) {
                                uVar4 = uVar7;
                            }
                            uVar5.f7946o = uVar4;
                            qVar2.c(j13, uVar5);
                        } else {
                            z16 = a10;
                            i12 = e;
                            z17 = z19;
                        }
                    } else {
                        z16 = a10;
                        i12 = e;
                        z17 = z18;
                    }
                    i15++;
                    uVar3 = uVar;
                    z18 = z17;
                    e = i12;
                    a10 = z16;
                }
                boolean z20 = a10;
                boolean z21 = z18;
                if (qVar2.e() == 0) {
                    bVar.f8493c = 0;
                    this.f7909a.g();
                    return z21;
                }
                int i18 = bVar.f8493c;
                while (true) {
                    i18--;
                    if (-1 >= i18) {
                        break;
                    }
                    long j14 = bVar.f8492b[i18];
                    if (qVar.P) {
                        int i19 = qVar.S;
                        long[] jArr = qVar.Q;
                        Object[] objArr = qVar.R;
                        int i20 = 0;
                        for (int i21 = 0; i21 < i19; i21++) {
                            Object obj2 = objArr[i21];
                            if (obj2 != y0.r.f9599a) {
                                if (i21 != i20) {
                                    jArr[i20] = jArr[i21];
                                    objArr[i20] = obj2;
                                    objArr[i21] = null;
                                }
                                i20++;
                            }
                        }
                        qVar.P = false;
                        qVar.S = i20;
                    }
                    if (z0.a.b(qVar.Q, qVar.S, j14) < 0 && i18 < (i11 = bVar.f8493c)) {
                        int i22 = i11 - 1;
                        int i23 = i18;
                        while (i23 < i22) {
                            long[] jArr2 = bVar.f8492b;
                            int i24 = i23 + 1;
                            jArr2[i23] = jArr2[i24];
                            i23 = i24;
                        }
                        bVar.f8493c--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(qVar2.e());
                int e10 = qVar2.e();
                for (int i25 = 0; i25 < e10; i25++) {
                    arrayList2.add(qVar2.f(i25));
                }
                l lVar2 = new l(arrayList2, s1Var);
                int size2 = arrayList2.size();
                int i26 = 0;
                while (true) {
                    if (i26 < size2) {
                        obj = arrayList2.get(i26);
                        if (s1Var.m(((u) obj).f7933a)) {
                            break;
                        }
                        i26++;
                    } else {
                        obj = null;
                        break;
                    }
                }
                u uVar8 = (u) obj;
                if (uVar8 != null) {
                    boolean z22 = uVar8.f7936d;
                    if (!z3) {
                        z10 = false;
                        this.f7907i = false;
                    } else {
                        z10 = false;
                        if (!this.f7907i && (z22 || uVar8.f7939h)) {
                            c1 c1Var4 = this.f7904f;
                            s8.j.c(c1Var4);
                            long j15 = c1Var4.R;
                            long j16 = uVar8.f7935c;
                            float intBitsToFloat = Float.intBitsToFloat((int) (j16 >> 32));
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j16 & 4294967295L));
                            int i27 = (int) (j15 >> 32);
                            int i28 = (int) (j15 & 4294967295L);
                            if (intBitsToFloat < 0.0f) {
                                z12 = z21;
                            } else {
                                z12 = false;
                            }
                            if (intBitsToFloat > i27) {
                                z13 = z21;
                            } else {
                                z13 = false;
                            }
                            boolean z23 = z13 | z12;
                            if (intBitsToFloat2 < 0.0f) {
                                z14 = z21;
                            } else {
                                z14 = false;
                            }
                            boolean z24 = z14 | z23;
                            if (intBitsToFloat2 > i28) {
                                z15 = z21;
                            } else {
                                z15 = false;
                            }
                            this.f7907i = !(z15 | z24);
                        }
                    }
                    boolean z25 = this.f7907i;
                    boolean z26 = this.f7906h;
                    int i29 = 5;
                    if (z25 != z26 && ((i10 = lVar2.f7915f) == 3 || i10 == 4 || i10 == 5)) {
                        if (z25) {
                            i29 = 4;
                        }
                        lVar2.f7915f = i29;
                    } else {
                        int i30 = lVar2.f7915f;
                        if (i30 == 4 && z26 && !this.f7908j) {
                            lVar2.f7915f = 3;
                        } else if (i30 == 5 && z25 && z22) {
                            lVar2.f7915f = 3;
                        }
                    }
                } else {
                    z10 = false;
                }
                if (!z20 && lVar2.f7915f == 3 && (lVar = this.f7905g) != null) {
                    ?? r12 = lVar.f7911a;
                    int size3 = r12.size();
                    ?? r4 = lVar2.f7911a;
                    if (size3 == r4.size()) {
                        int size4 = r4.size();
                        for (?? r52 = z10; r52 < size4; r52++) {
                            if (e3.b.c(((u) r12.get(r52)).f7935c, ((u) r4.get(r52)).f7935c)) {
                            }
                        }
                        z11 = z10;
                        this.f7905g = lVar2;
                        return z11;
                    }
                }
                z11 = z21;
                this.f7905g = lVar2;
                return z11;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // r3.k
    public final void b(s1 s1Var) {
        super.b(s1Var);
        l lVar = this.f7905g;
        if (lVar == null) {
            return;
        }
        this.f7906h = this.f7907i;
        ?? r12 = lVar.f7911a;
        int size = r12.size();
        boolean z3 = false;
        for (int i10 = 0; i10 < size; i10++) {
            u uVar = (u) r12.get(i10);
            boolean z10 = uVar.f7936d;
            long j7 = uVar.f7933a;
            boolean m10 = s1Var.m(j7);
            boolean z11 = this.f7907i;
            if ((!z10 && !m10) || (!z10 && !z11)) {
                this.f7903d.d(j7);
            }
        }
        this.f7907i = false;
        if (lVar.f7915f == 5) {
            z3 = true;
        }
        this.f7908j = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        m2.e eVar = this.f7909a;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            ((j) objArr[i11]).c();
        }
        x3.k kVar = this.f7902c;
        ?? r12 = 0;
        while (kVar != 0) {
            if (kVar instanceof r1) {
                ((r1) kVar).e0();
            } else if ((kVar.R & 16) != 0 && (kVar instanceof x3.k)) {
                y2.q qVar = kVar.f9352e0;
                int i12 = 0;
                r12 = r12;
                kVar = kVar;
                while (qVar != null) {
                    if ((qVar.R & 16) != 0) {
                        i12++;
                        r12 = r12;
                        if (i12 == 1) {
                            kVar = qVar;
                        } else {
                            if (r12 == 0) {
                                r12 = new m2.e(new y2.q[16]);
                            }
                            if (kVar != 0) {
                                r12.b(kVar);
                                kVar = 0;
                            }
                            r12.b(qVar);
                        }
                    }
                    qVar = qVar.U;
                    r12 = r12;
                    kVar = kVar;
                }
                if (i12 == 1) {
                }
            }
            kVar = x3.l.e(r12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x008d A[LOOP:0: B:5:0x008b->B:6:0x008d, LOOP_END] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(d2.s1 r15) {
        /*
            r14 = this;
            y0.q r0 = r14.e
            int r1 = r0.e()
            r2 = 0
            r3 = 0
            if (r1 != 0) goto Ld
        La:
            r9 = r3
            goto L83
        Ld:
            y2.q r1 = r14.f7902c
            boolean r4 = r1.f9666c0
            if (r4 != 0) goto L14
            goto La
        L14:
            r3.l r4 = r14.f7905g
            s8.j.c(r4)
            x3.c1 r5 = r14.f7904f
            s8.j.c(r5)
            long r5 = r5.R
            r7 = r1
            r8 = r2
        L22:
            r9 = 1
            if (r7 == 0) goto L6c
            boolean r10 = r7 instanceof x3.r1
            if (r10 == 0) goto L31
            x3.r1 r7 = (x3.r1) r7
            r3.m r9 = r3.m.R
            r7.y(r4, r9, r5)
            goto L67
        L31:
            int r10 = r7.R
            r11 = 16
            r10 = r10 & r11
            if (r10 == 0) goto L67
            boolean r10 = r7 instanceof x3.k
            if (r10 == 0) goto L67
            r10 = r7
            x3.k r10 = (x3.k) r10
            y2.q r10 = r10.f9352e0
            r12 = r3
        L42:
            if (r10 == 0) goto L64
            int r13 = r10.R
            r13 = r13 & r11
            if (r13 == 0) goto L61
            int r12 = r12 + 1
            if (r12 != r9) goto L4f
            r7 = r10
            goto L61
        L4f:
            if (r8 != 0) goto L58
            m2.e r8 = new m2.e
            y2.q[] r13 = new y2.q[r11]
            r8.<init>(r13)
        L58:
            if (r7 == 0) goto L5e
            r8.b(r7)
            r7 = r2
        L5e:
            r8.b(r10)
        L61:
            y2.q r10 = r10.U
            goto L42
        L64:
            if (r12 != r9) goto L67
            goto L22
        L67:
            y2.q r7 = x3.l.e(r8)
            goto L22
        L6c:
            boolean r1 = r1.f9666c0
            if (r1 == 0) goto L83
            m2.e r1 = r14.f7909a
            java.lang.Object[] r4 = r1.P
            int r1 = r1.R
            r5 = r3
        L77:
            if (r5 >= r1) goto L83
            r6 = r4[r5]
            r3.j r6 = (r3.j) r6
            r6.d(r15)
            int r5 = r5 + 1
            goto L77
        L83:
            r14.b(r15)
            int r15 = r0.S
            java.lang.Object[] r1 = r0.R
            r4 = r3
        L8b:
            if (r4 >= r15) goto L92
            r1[r4] = r2
            int r4 = r4 + 1
            goto L8b
        L92:
            r0.S = r3
            r0.P = r3
            r14.f7904f = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.j.d(d2.s1):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r6v10, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(s1 s1Var, boolean z3) {
        if (this.e.e() == 0) {
            return false;
        }
        x3.k kVar = this.f7902c;
        if (!kVar.f9666c0) {
            return false;
        }
        l lVar = this.f7905g;
        s8.j.c(lVar);
        c1 c1Var = this.f7904f;
        s8.j.c(c1Var);
        long j7 = c1Var.R;
        x3.k kVar2 = kVar;
        ?? r72 = 0;
        while (kVar2 != 0) {
            if (kVar2 instanceof r1) {
                ((r1) kVar2).y(lVar, m.P, j7);
            } else if ((kVar2.R & 16) != 0 && (kVar2 instanceof x3.k)) {
                y2.q qVar = kVar2.f9352e0;
                int i10 = 0;
                kVar2 = kVar2;
                r72 = r72;
                while (qVar != null) {
                    if ((qVar.R & 16) != 0) {
                        i10++;
                        r72 = r72;
                        if (i10 == 1) {
                            kVar2 = qVar;
                        } else {
                            if (r72 == 0) {
                                r72 = new m2.e(new y2.q[16]);
                            }
                            if (kVar2 != 0) {
                                r72.b(kVar2);
                                kVar2 = 0;
                            }
                            r72.b(qVar);
                        }
                    }
                    qVar = qVar.U;
                    kVar2 = kVar2;
                    r72 = r72;
                }
                if (i10 == 1) {
                }
            }
            kVar2 = x3.l.e(r72);
        }
        if (kVar.f9666c0) {
            m2.e eVar = this.f7909a;
            Object[] objArr = eVar.P;
            int i11 = eVar.R;
            for (int i12 = 0; i12 < i11; i12++) {
                j jVar = (j) objArr[i12];
                s8.j.c(this.f7904f);
                jVar.e(s1Var, z3);
            }
        }
        if (kVar.f9666c0) {
            ?? r13 = 0;
            while (kVar != 0) {
                if (kVar instanceof r1) {
                    ((r1) kVar).y(lVar, m.Q, j7);
                } else if ((kVar.R & 16) != 0 && (kVar instanceof x3.k)) {
                    y2.q qVar2 = kVar.f9352e0;
                    int i13 = 0;
                    kVar = kVar;
                    r13 = r13;
                    while (qVar2 != null) {
                        if ((qVar2.R & 16) != 0) {
                            i13++;
                            r13 = r13;
                            if (i13 == 1) {
                                kVar = qVar2;
                            } else {
                                if (r13 == 0) {
                                    r13 = new m2.e(new y2.q[16]);
                                }
                                if (kVar != 0) {
                                    r13.b(kVar);
                                    kVar = 0;
                                }
                                r13.b(qVar2);
                            }
                        }
                        qVar2 = qVar2.U;
                        kVar = kVar;
                        r13 = r13;
                    }
                    if (i13 == 1) {
                    }
                }
                kVar = x3.l.e(r13);
            }
        }
        return true;
    }

    public final void f(long j7, y0.d0 d0Var) {
        s3.b bVar = this.f7903d;
        if (bVar.c(j7) && d0Var.g(this) < 0) {
            bVar.d(j7);
            this.e.d(j7);
        }
        m2.e eVar = this.f7909a;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            ((j) objArr[i11]).f(j7, d0Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f7902c + ", children=" + this.f7909a + ", pointerIds=" + this.f7903d + ')';
    }
}
