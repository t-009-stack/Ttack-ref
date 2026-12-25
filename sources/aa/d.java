package aa;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import s8.j;
import u9.m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends b {
    public final m S;
    public long T;
    public boolean U;
    public final /* synthetic */ h V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, m mVar) {
        super(hVar);
        j.f("url", mVar);
        this.V = hVar;
        this.S = mVar;
        this.T = -1L;
        this.U = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z3;
        if (this.Q) {
            return;
        }
        if (this.U) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = v9.b.f9108a;
            j.f("timeUnit", timeUnit);
            try {
                z3 = v9.b.s(this, 100);
            } catch (IOException unused) {
                z3 = false;
            }
            if (!z3) {
                this.V.f279b.k();
                c();
            }
        }
        this.Q = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r9.U == false) goto L25;
     */
    @Override // aa.b, ha.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long s(ha.f r10, long r11) {
        /*
            r9 = this;
            aa.h r11 = r9.V
            ha.h r12 = r11.f280c
            java.lang.String r0 = "sink"
            s8.j.f(r0, r10)
            boolean r0 = r9.Q
            if (r0 != 0) goto Lc6
            boolean r0 = r9.U
            r1 = -1
            if (r0 != 0) goto L14
            goto L78
        L14:
            long r3 = r9.T
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L20
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L79
        L20:
            java.lang.String r0 = "expected chunk size and optional extensions but was \""
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12.q()
        L29:
            long r3 = r12.F()     // Catch: java.lang.NumberFormatException -> Lbb
            r9.T = r3     // Catch: java.lang.NumberFormatException -> Lbb
            java.lang.String r12 = r12.q()     // Catch: java.lang.NumberFormatException -> Lbb
            java.lang.CharSequence r12 = a9.n.y0(r12)     // Catch: java.lang.NumberFormatException -> Lbb
            java.lang.String r12 = r12.toString()     // Catch: java.lang.NumberFormatException -> Lbb
            long r3 = r9.T     // Catch: java.lang.NumberFormatException -> Lbb
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L9f
            int r3 = r12.length()     // Catch: java.lang.NumberFormatException -> Lbb
            r4 = 0
            if (r3 <= 0) goto L50
            java.lang.String r3 = ";"
            boolean r3 = a9.u.R(r12, r3, r4)     // Catch: java.lang.NumberFormatException -> Lbb
            if (r3 == 0) goto L9f
        L50:
            long r7 = r9.T
            int r12 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r12 != 0) goto L74
            r9.U = r4
            aa.a r12 = r11.f282f
            u9.k r12 = r12.c()
            r11.f283g = r12
            u9.q r12 = r11.f278a
            s8.j.c(r12)
            u9.b r12 = r12.Y
            u9.k r0 = r11.f283g
            s8.j.c(r0)
            u9.m r3 = r9.S
            z9.e.b(r12, r3, r0)
            r9.c()
        L74:
            boolean r12 = r9.U
            if (r12 != 0) goto L79
        L78:
            return r1
        L79:
            long r3 = r9.T
            r5 = 8192(0x2000, double:4.0474E-320)
            long r3 = java.lang.Math.min(r5, r3)
            long r3 = super.s(r10, r3)
            int r10 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r10 == 0) goto L8f
            long r10 = r9.T
            long r10 = r10 - r3
            r9.T = r10
            return r3
        L8f:
            y9.k r10 = r11.f279b
            r10.k()
            java.net.ProtocolException r10 = new java.net.ProtocolException
            java.lang.String r11 = "unexpected end of stream"
            r10.<init>(r11)
            r9.c()
            throw r10
        L9f:
            java.net.ProtocolException r10 = new java.net.ProtocolException     // Catch: java.lang.NumberFormatException -> Lbb
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lbb
            r11.<init>(r0)     // Catch: java.lang.NumberFormatException -> Lbb
            long r0 = r9.T     // Catch: java.lang.NumberFormatException -> Lbb
            r11.append(r0)     // Catch: java.lang.NumberFormatException -> Lbb
            r11.append(r12)     // Catch: java.lang.NumberFormatException -> Lbb
            r9 = 34
            r11.append(r9)     // Catch: java.lang.NumberFormatException -> Lbb
            java.lang.String r9 = r11.toString()     // Catch: java.lang.NumberFormatException -> Lbb
            r10.<init>(r9)     // Catch: java.lang.NumberFormatException -> Lbb
            throw r10     // Catch: java.lang.NumberFormatException -> Lbb
        Lbb:
            r9 = move-exception
            java.net.ProtocolException r10 = new java.net.ProtocolException
            java.lang.String r9 = r9.getMessage()
            r10.<init>(r9)
            throw r10
        Lc6:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: aa.d.s(ha.f, long):long");
    }
}
