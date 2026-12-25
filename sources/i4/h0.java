package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f4741a = f2.c.C(14);

    /* renamed from: b, reason: collision with root package name */
    public static final long f4742b = f2.c.C(0);

    /* renamed from: c, reason: collision with root package name */
    public static final long f4743c = f3.s.f3585f;

    /* renamed from: d, reason: collision with root package name */
    public static final t4.o f4744d;

    static {
        t4.o oVar;
        long j7 = f3.s.f3582b;
        if (j7 != 16) {
            oVar = new t4.c(j7);
        } else {
            oVar = t4.n.f8584a;
        }
        f4744d = oVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x00b6, code lost:
    
        if (r15.equals(r24.f4732i) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00c5, code lost:
    
        if (r39.equals(r24.f4733j) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00d4, code lost:
    
        if (r40.equals(r24.f4734k) == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final i4.g0 a(i4.g0 r24, long r25, f3.p r27, float r28, long r29, m4.z r31, m4.v r32, m4.w r33, m4.p r34, java.lang.String r35, long r36, t4.a r38, t4.p r39, p4.b r40, long r41, t4.l r43, f3.n0 r44, i4.x r45, h3.f r46) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.h0.a(i4.g0, long, f3.p, float, long, m4.z, m4.v, m4.w, m4.p, java.lang.String, long, t4.a, t4.p, p4.b, long, t4.l, f3.n0, i4.x, h3.f):i4.g0");
    }

    public static final Object b(float f10, Object obj, Object obj2) {
        if (f10 < 0.5d) {
            return obj;
        }
        return obj2;
    }

    public static final long c(long j7, long j9, float f10) {
        u4.p[] pVarArr = u4.o.f8680b;
        long j10 = j7 & 1095216660480L;
        if (j10 == 0 || (1095216660480L & j9) == 0) {
            return ((u4.o) b(f10, new u4.o(j7), new u4.o(j9))).f8682a;
        }
        f2.c.h(j7, j9);
        return f2.c.L(f2.e.I(u4.o.c(j7), u4.o.c(j9), f10), j10);
    }
}
