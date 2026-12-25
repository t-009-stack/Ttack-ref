package a8;

import a1.p1;
import java.io.ByteArrayOutputStream;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public long f241a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f242b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f243c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f244d;

    public o0(byte[] bArr, byte[] bArr2) {
        this.f242b = bArr;
        this.f243c = bArr2;
        this.f241a = 0L;
        this.f244d = new qa.a();
    }

    public boolean a(u9.a aVar, y9.i iVar, ArrayList arrayList, boolean z3) {
        Iterator it = ((ConcurrentLinkedQueue) this.f244d).iterator();
        while (true) {
            boolean z10 = false;
            if (!it.hasNext()) {
                return false;
            }
            y9.k kVar = (y9.k) it.next();
            s8.j.e("connection", kVar);
            synchronized (kVar) {
                if (z3) {
                    try {
                        if (kVar.f10344g != null) {
                            z10 = true;
                        }
                        if (!z10) {
                            continue;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (kVar.h(aVar, arrayList)) {
                    iVar.b(kVar);
                    return true;
                }
            }
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2, int i10, boolean z3) {
        qa.a aVar = (qa.a) this.f244d;
        byte[] bArr3 = (byte[]) this.f242b;
        h3.c cVar = new h3.c(bArr3, bArr3.length);
        long j7 = this.f241a;
        this.f241a = 1 + j7;
        byte[] bArr4 = new byte[8];
        f2.h.d0(j7, 0, bArr4);
        byte[] p5 = f2.g.p((byte[]) this.f243c);
        int length = p5.length - 8;
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = length + i11;
            p5[i12] = (byte) (p5[i12] ^ bArr4[i11]);
        }
        aVar.d(z3, new ra.g(cVar, p5));
        aVar.e(bArr.length, bArr);
        int c10 = aVar.c(i10);
        byte[] bArr5 = new byte[c10];
        int f10 = aVar.f(bArr2, bArr5, i10);
        if (aVar.a(f10, bArr5) + f10 == c10) {
            return bArr5;
        }
        throw new IllegalStateException();
    }

    public int c(y9.k kVar, long j7) {
        byte[] bArr = v9.b.f9108a;
        ArrayList arrayList = kVar.f10353p;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                String str = "A connection to " + kVar.f10340b.f8958a.f8827h + " was leaked. Did you forget to close a response body?";
                ca.m mVar = ca.m.f1387a;
                ca.m.f1387a.j(str, ((y9.g) reference).f10333a);
                arrayList.remove(i10);
                kVar.f10347j = true;
                if (arrayList.isEmpty()) {
                    kVar.f10354q = j7 - this.f241a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public void d(p1 p1Var) {
        byte[] k10 = u8.b.k((UUID) this.f242b);
        int i10 = 0;
        ((ByteArrayOutputStream) p1Var.Q).write(k10, 0, k10.length);
        p1Var.Q(u8.b.F(this.f241a));
        byte[] bytes = ((String) this.f244d).getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        p1Var.E(bytes);
        s0 s0Var = (s0) this.f243c;
        if (s0Var != null) {
            i10 = 1;
        }
        p1Var.R(i10);
        if (s0Var != null) {
            p1Var.Q((int) (s0Var.f249a * 1000000.0d));
            p1Var.Q((int) (s0Var.f250b * 1000000.0d));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o0(java.util.UUID r4, long r5, java.lang.String r7, a8.s0 r8) {
        /*
            r3 = this;
            java.lang.String r0 = "id"
            s8.j.f(r0, r4)
            java.lang.String r0 = "text"
            s8.j.f(r0, r7)
            r3.<init>()
            r3.f242b = r4
            r3.f241a = r5
            r3.f243c = r8
            r4 = 1
            java.lang.String r5 = a8.e.b(r7, r4)
            int r6 = r5.length()
            int r6 = r6 - r4
            r7 = 0
            r8 = r7
            r0 = r8
        L20:
            if (r8 > r6) goto L4c
            if (r0 != 0) goto L26
            r1 = r8
            goto L27
        L26:
            r1 = r6
        L27:
            char r1 = r5.charAt(r1)
            r2 = 10
            if (r1 == r2) goto L3c
            java.util.regex.Pattern r2 = a8.e.f188a
            int r1 = java.lang.Character.getType(r1)
            r2 = 12
            if (r1 != r2) goto L3a
            goto L3c
        L3a:
            r1 = r7
            goto L3d
        L3c:
            r1 = r4
        L3d:
            if (r0 != 0) goto L46
            if (r1 != 0) goto L43
            r0 = r4
            goto L20
        L43:
            int r8 = r8 + 1
            goto L20
        L46:
            if (r1 != 0) goto L49
            goto L4c
        L49:
            int r6 = r6 + (-1)
            goto L20
        L4c:
            int r6 = r6 + r4
            java.lang.CharSequence r4 = r5.subSequence(r8, r6)
            java.lang.String r4 = r4.toString()
            r5 = 2000(0x7d0, float:2.803E-42)
            r6 = 8000(0x1f40, float:1.121E-41)
            java.lang.String r4 = a8.e.a(r5, r6, r4)
            r3.f244d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.o0.<init>(java.util.UUID, long, java.lang.String, a8.s0):void");
    }

    public o0(x9.c cVar) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        s8.j.f("taskRunner", cVar);
        s8.j.f("timeUnit", timeUnit);
        this.f241a = timeUnit.toNanos(5L);
        this.f242b = cVar.e();
        this.f243c = new ba.n(this, a1.a.p(new StringBuilder(), v9.b.f9112f, " ConnectionPool"));
        this.f244d = new ConcurrentLinkedQueue();
    }
}
