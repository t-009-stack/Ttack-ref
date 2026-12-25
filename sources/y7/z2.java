package y7;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z2 extends j8.i implements r8.e {
    public u2 T;
    public v0 U;
    public Iterator V;
    public a3 W;
    public s2 X;
    public u2 Y;
    public s3.b Z;

    /* renamed from: a0, reason: collision with root package name */
    public k2.o0 f10302a0;

    /* renamed from: b0, reason: collision with root package name */
    public k2.o0 f10303b0;

    /* renamed from: c0, reason: collision with root package name */
    public Iterator f10304c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f10305d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f10306e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f10307f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f10308g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f10309h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f10310i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f10311j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f10312k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f10313l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f10314m0;

    /* renamed from: n0, reason: collision with root package name */
    public /* synthetic */ Object f10315n0;

    /* renamed from: o0, reason: collision with root package name */
    public final /* synthetic */ a3 f10316o0;

    /* renamed from: p0, reason: collision with root package name */
    public final /* synthetic */ int f10317p0;

    /* renamed from: q0, reason: collision with root package name */
    public final /* synthetic */ int f10318q0;

    /* renamed from: r0, reason: collision with root package name */
    public final /* synthetic */ r f10319r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(a3 a3Var, int i10, int i11, r rVar, h8.c cVar) {
        super(2, cVar);
        this.f10316o0 = a3Var;
        this.f10317p0 = i10;
        this.f10318q0 = i11;
        this.f10319r0 = rVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((z2) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        z2 z2Var = new z2(this.f10316o0, this.f10317p0, this.f10318q0, this.f10319r0, cVar);
        z2Var.f10315n0 = obj;
        return z2Var;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:24:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0261 A[LOOP:4: B:54:0x0261->B:64:0x02af, LOOP_START, PHI: r3 r5 r6 r7 r11
      0x0261: PHI (r3v18 y7.u2) = (r3v10 y7.u2), (r3v19 y7.u2) binds: [B:53:0x025f, B:64:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x0261: PHI (r5v31 int) = (r5v25 int), (r5v32 int) binds: [B:53:0x025f, B:64:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x0261: PHI (r6v19 java.util.Iterator) = (r6v14 java.util.Iterator), (r6v20 java.util.Iterator) binds: [B:53:0x025f, B:64:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x0261: PHI (r7v13 y7.s2) = (r7v11 y7.s2), (r7v14 y7.s2) binds: [B:53:0x025f, B:64:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x0261: PHI (r11v11 int) = (r11v9 int), (r11v12 int) binds: [B:53:0x025f, B:64:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x043d A[LOOP:0: B:8:0x043d->B:19:0x0490, LOOP_START, PHI: r2 r4 r7 r8
      0x043d: PHI (r2v18 int) = (r2v16 int), (r2v19 int) binds: [B:7:0x043b, B:19:0x0490] A[DONT_GENERATE, DONT_INLINE]
      0x043d: PHI (r4v54 int) = (r4v52 int), (r4v55 int) binds: [B:7:0x043b, B:19:0x0490] A[DONT_GENERATE, DONT_INLINE]
      0x043d: PHI (r7v24 java.util.Iterator) = (r7v22 java.util.Iterator), (r7v25 java.util.Iterator) binds: [B:7:0x043b, B:19:0x0490] A[DONT_GENERATE, DONT_INLINE]
      0x043d: PHI (r8v24 int) = (r8v22 int), (r8v25 int) binds: [B:7:0x043b, B:19:0x0490] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x03b2 -> B:6:0x03c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x032e -> B:20:0x0356). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r41) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.z2.o(java.lang.Object):java.lang.Object");
    }
}
