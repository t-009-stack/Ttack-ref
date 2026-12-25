package s9;

import a9.u;
import c8.t;
import c8.v;
import d8.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends f2.h {

    /* renamed from: h, reason: collision with root package name */
    public final f3.g f8514h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(f3.g gVar, r9.c cVar) {
        super(16);
        s8.j.f("json", cVar);
        this.f8514h = gVar;
    }

    @Override // f2.h, p9.b
    public final long b() {
        f3.g gVar = this.f8514h;
        String j7 = gVar.j();
        try {
            s8.j.f("<this>", j7);
            v I = h0.I(j7);
            if (I != null) {
                return I.P;
            }
            u.L(j7);
            throw null;
        } catch (IllegalArgumentException unused) {
            f3.g.n(gVar, "Failed to parse type 'ULong' for input '" + j7 + '\'', 0, 6);
            throw null;
        }
    }

    @Override // f2.h, p9.b
    public final int o() {
        f3.g gVar = this.f8514h;
        String j7 = gVar.j();
        try {
            s8.j.f("<this>", j7);
            t H = h0.H(j7);
            if (H != null) {
                return H.P;
            }
            u.L(j7);
            throw null;
        } catch (IllegalArgumentException unused) {
            f3.g.n(gVar, "Failed to parse type 'UInt' for input '" + j7 + '\'', 0, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001d, B:10:0x0027, B:13:0x002a, B:14:0x002d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001d, B:10:0x0027, B:13:0x002a, B:14:0x002d), top: B:2:0x0007 }] */
    @Override // f2.h, p9.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte q() {
        /*
            r4 = this;
            f3.g r4 = r4.f8514h
            java.lang.String r0 = r4.j()
            r1 = 0
            java.lang.String r2 = "<this>"
            s8.j.f(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L2e
            c8.t r2 = d8.h0.H(r0)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r2 == 0) goto L24
            int r2 = r2.P     // Catch: java.lang.IllegalArgumentException -> L2e
            r3 = 255(0xff, float:3.57E-43)
            int r3 = java.lang.Integer.compareUnsigned(r2, r3)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r3 <= 0) goto L1d
            goto L24
        L1d:
            byte r2 = (byte) r2     // Catch: java.lang.IllegalArgumentException -> L2e
            c8.q r3 = new c8.q     // Catch: java.lang.IllegalArgumentException -> L2e
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L2e
            goto L25
        L24:
            r3 = r1
        L25:
            if (r3 == 0) goto L2a
            byte r4 = r3.P     // Catch: java.lang.IllegalArgumentException -> L2e
            return r4
        L2a:
            a9.u.L(r0)     // Catch: java.lang.IllegalArgumentException -> L2e
            throw r1     // Catch: java.lang.IllegalArgumentException -> L2e
        L2e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse type 'UByte' for input '"
            r2.<init>(r3)
            r2.append(r0)
            r0 = 39
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 0
            r3 = 6
            f3.g.n(r4, r0, r2, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.f.q():byte");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[Catch: IllegalArgumentException -> 0x002f, TryCatch #0 {IllegalArgumentException -> 0x002f, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001e, B:10:0x0028, B:13:0x002b, B:14:0x002e), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: IllegalArgumentException -> 0x002f, TryCatch #0 {IllegalArgumentException -> 0x002f, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001e, B:10:0x0028, B:13:0x002b, B:14:0x002e), top: B:2:0x0007 }] */
    @Override // f2.h, p9.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final short t() {
        /*
            r4 = this;
            f3.g r4 = r4.f8514h
            java.lang.String r0 = r4.j()
            r1 = 0
            java.lang.String r2 = "<this>"
            s8.j.f(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L2f
            c8.t r2 = d8.h0.H(r0)     // Catch: java.lang.IllegalArgumentException -> L2f
            if (r2 == 0) goto L25
            int r2 = r2.P     // Catch: java.lang.IllegalArgumentException -> L2f
            r3 = 65535(0xffff, float:9.1834E-41)
            int r3 = java.lang.Integer.compareUnsigned(r2, r3)     // Catch: java.lang.IllegalArgumentException -> L2f
            if (r3 <= 0) goto L1e
            goto L25
        L1e:
            short r2 = (short) r2     // Catch: java.lang.IllegalArgumentException -> L2f
            c8.y r3 = new c8.y     // Catch: java.lang.IllegalArgumentException -> L2f
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L2f
            goto L26
        L25:
            r3 = r1
        L26:
            if (r3 == 0) goto L2b
            short r4 = r3.P     // Catch: java.lang.IllegalArgumentException -> L2f
            return r4
        L2b:
            a9.u.L(r0)     // Catch: java.lang.IllegalArgumentException -> L2f
            throw r1     // Catch: java.lang.IllegalArgumentException -> L2f
        L2f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse type 'UShort' for input '"
            r2.<init>(r3)
            r2.append(r0)
            r0 = 39
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 0
            r3 = 6
            f3.g.n(r4, r0, r2, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.f.t():short");
    }

    @Override // p9.a
    public final int x(o9.e eVar) {
        s8.j.f("descriptor", eVar);
        throw new IllegalStateException("unsupported");
    }
}
