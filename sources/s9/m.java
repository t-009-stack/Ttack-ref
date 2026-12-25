package s9;

import c8.a0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import r9.b0;
import r9.u;
import r9.x;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final f3.g f8519a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8520b;

    /* renamed from: c, reason: collision with root package name */
    public int f8521c;

    public m(r9.j jVar, f3.g gVar) {
        this.f8519a = gVar;
        this.f8520b = jVar.f8026c;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(s9.m r11, c8.b r12, j8.a r13) {
        /*
            f3.g r0 = r11.f8519a
            boolean r1 = r13 instanceof s9.l
            if (r1 == 0) goto L15
            r1 = r13
            s9.l r1 = (s9.l) r1
            int r2 = r1.Z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.Z = r2
            goto L1a
        L15:
            s9.l r1 = new s9.l
            r1.<init>(r11, r13)
        L1a:
            java.lang.Object r13 = r1.X
            i8.a r2 = i8.a.P
            int r3 = r1.Z
            r4 = 0
            r5 = 6
            r6 = 0
            r7 = 7
            r8 = 4
            r9 = 1
            if (r3 == 0) goto L5a
            if (r3 != r9) goto L52
            int r11 = r1.W
            java.lang.String r12 = r1.V
            java.util.LinkedHashMap r0 = r1.U
            s9.m r3 = r1.T
            c8.b r10 = r1.S
            za.b.H(r13)
            r9.l r13 = (r9.l) r13
            r0.put(r12, r13)
            f3.g r12 = r3.f8519a
            byte r12 = r12.e()
            if (r12 == r8) goto L4f
            if (r12 != r7) goto L47
            goto L9a
        L47:
            f3.g r11 = r3.f8519a
            java.lang.String r12 = "Expected end of the object or comma"
            f3.g.n(r11, r12, r6, r5)
            throw r4
        L4f:
            r6 = r11
            r11 = r3
            goto L6e
        L52:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L5a:
            za.b.H(r13)
            byte r13 = r0.f(r5)
            byte r3 = r0.w()
            if (r3 == r8) goto Lb0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r10 = r12
            r12 = r13
        L6e:
            f3.g r13 = r11.f8519a
            boolean r3 = r13.b()
            if (r3 == 0) goto L99
            boolean r12 = r11.f8520b
            if (r12 == 0) goto L7f
            java.lang.String r12 = r13.j()
            goto L83
        L7f:
            java.lang.String r12 = r13.i()
        L83:
            r3 = 5
            r13.f(r3)
            r1.S = r10
            r1.T = r11
            r1.U = r0
            r1.V = r12
            r1.W = r6
            r1.Z = r9
            r10.getClass()
            r10.Q = r1
            return r2
        L99:
            r3 = r11
        L9a:
            f3.g r11 = r3.f8519a
            if (r12 != r5) goto La2
            r11.f(r7)
            goto La4
        La2:
            if (r12 == r8) goto Laa
        La4:
            r9.x r11 = new r9.x
            r11.<init>(r0)
            return r11
        Laa:
            java.lang.String r12 = "object"
            s9.i.g(r11, r12)
            throw r4
        Lb0:
            java.lang.String r11 = "Unexpected leading comma"
            f3.g.n(r0, r11, r6, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.m.a(s9.m, c8.b, j8.a):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [c8.b, h8.c, java.lang.Object] */
    public final r9.l b() {
        r9.l xVar;
        String i10;
        Object obj;
        f3.g gVar = this.f8519a;
        byte w10 = gVar.w();
        if (w10 == 1) {
            return d(true);
        }
        if (w10 == 0) {
            return d(false);
        }
        if (w10 == 6) {
            int i11 = this.f8521c + 1;
            this.f8521c = i11;
            if (i11 == 200) {
                k kVar = new k(this, null);
                i8.a aVar = c8.a.f1342a;
                ?? obj2 = new Object();
                obj2.P = kVar;
                obj2.Q = obj2;
                i8.a aVar2 = c8.a.f1342a;
                obj2.R = aVar2;
                while (true) {
                    obj = obj2.R;
                    h8.c cVar = obj2.Q;
                    if (cVar == null) {
                        break;
                    }
                    if (s8.j.b(aVar2, obj)) {
                        try {
                            k kVar2 = obj2.P;
                            w.b(3, kVar2);
                            k kVar3 = new k(kVar2.T, cVar);
                            kVar3.S = obj2;
                            Object o10 = kVar3.o(a0.f1343a);
                            if (o10 != i8.a.P) {
                                cVar.q(o10);
                            }
                        } catch (Throwable th) {
                            cVar.q(za.b.d(th));
                        }
                    } else {
                        obj2.R = aVar2;
                        cVar.q(obj);
                    }
                }
                za.b.H(obj);
                xVar = (r9.l) obj;
            } else {
                byte f10 = gVar.f((byte) 6);
                if (gVar.w() != 4) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (true) {
                        if (!gVar.b()) {
                            break;
                        }
                        if (this.f8520b) {
                            i10 = gVar.j();
                        } else {
                            i10 = gVar.i();
                        }
                        gVar.f((byte) 5);
                        linkedHashMap.put(i10, b());
                        f10 = gVar.e();
                        if (f10 != 4) {
                            if (f10 != 7) {
                                f3.g.n(gVar, "Expected end of the object or comma", 0, 6);
                                throw null;
                            }
                        }
                    }
                    if (f10 == 6) {
                        gVar.f((byte) 7);
                    } else if (f10 == 4) {
                        i.g(gVar, "object");
                        throw null;
                    }
                    xVar = new x(linkedHashMap);
                } else {
                    f3.g.n(gVar, "Unexpected leading comma", 0, 6);
                    throw null;
                }
            }
            this.f8521c--;
            return xVar;
        }
        if (w10 == 8) {
            return c();
        }
        f3.g.n(gVar, "Cannot read Json element because of unexpected ".concat(i.l(w10)), 0, 6);
        throw null;
    }

    public final r9.e c() {
        boolean z3;
        f3.g gVar = this.f8519a;
        byte e = gVar.e();
        if (gVar.w() != 4) {
            ArrayList arrayList = new ArrayList();
            while (gVar.b()) {
                arrayList.add(b());
                e = gVar.e();
                if (e != 4) {
                    if (e == 9) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i10 = gVar.f3529b;
                    if (!z3) {
                        f3.g.n(gVar, "Expected end of the array or comma", i10, 4);
                        throw null;
                    }
                }
            }
            if (e == 8) {
                gVar.f((byte) 9);
            } else if (e == 4) {
                i.g(gVar, "array");
                throw null;
            }
            return new r9.e(arrayList);
        }
        f3.g.n(gVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final b0 d(boolean z3) {
        String j7;
        boolean z10 = this.f8520b;
        f3.g gVar = this.f8519a;
        if (!z10 && z3) {
            j7 = gVar.i();
        } else {
            j7 = gVar.j();
        }
        if (!z3 && s8.j.b(j7, "null")) {
            return u.INSTANCE;
        }
        return new r9.r(j7, z3);
    }
}
