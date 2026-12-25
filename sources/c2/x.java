package c2;

import f4.a0;
import f4.z;
import i4.p0;
import java.util.HashMap;
import x3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends y2.q implements x3.w, x3.n, v1 {

    /* renamed from: d0, reason: collision with root package name */
    public String f1300d0;

    /* renamed from: e0, reason: collision with root package name */
    public p0 f1301e0;

    /* renamed from: f0, reason: collision with root package name */
    public m4.o f1302f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f1303g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f1304h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f1305i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f1306j0;

    /* renamed from: k0, reason: collision with root package name */
    public HashMap f1307k0;

    /* renamed from: l0, reason: collision with root package name */
    public g f1308l0;

    /* renamed from: m0, reason: collision with root package name */
    public v f1309m0;

    /* renamed from: n0, reason: collision with root package name */
    public w f1310n0;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r3 != null) goto L12;
     */
    @Override // x3.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int C(x3.n0 r2, v3.m0 r3, int r4) {
        /*
            r1 = this;
            c2.w r3 = r1.f1310n0
            if (r3 == 0) goto L10
            boolean r0 = r3.f1298c
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            c2.g r3 = r3.f1299d
            if (r3 != 0) goto L14
        L10:
            c2.g r3 = r1.O0()
        L14:
            r3.d(r2)
            u4.m r1 = r2.getLayoutDirection()
            int r1 = r3.a(r4, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.x.C(x3.n0, v3.m0, int):int");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [c2.v] */
    @Override // x3.v1
    public final void D(a0 a0Var) {
        v vVar = this.f1309m0;
        v vVar2 = vVar;
        if (vVar == null) {
            final int i10 = 0;
            ?? r02 = new r8.c(this) { // from class: c2.v
                public final /* synthetic */ x Q;

                {
                    this.Q = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x0117  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x011d  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x011f  */
                @Override // r8.c
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object g(java.lang.Object r27) {
                    /*
                        Method dump skipped, instructions count: 302
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c2.v.g(java.lang.Object):java.lang.Object");
                }
            };
            this.f1309m0 = r02;
            vVar2 = r02;
        }
        i4.g gVar = new i4.g(this.f1300d0);
        y8.d[] dVarArr = f4.x.f3704a;
        a0Var.a(f4.v.B, z.c.J(gVar));
        w wVar = this.f1310n0;
        if (wVar != null) {
            boolean z3 = wVar.f1298c;
            z zVar = f4.v.D;
            y8.d[] dVarArr2 = f4.x.f3704a;
            y8.d dVar = dVarArr2[17];
            a0Var.a(zVar, Boolean.valueOf(z3));
            i4.g gVar2 = new i4.g(wVar.f1297b);
            z zVar2 = f4.v.C;
            y8.d dVar2 = dVarArr2[16];
            a0Var.a(zVar2, gVar2);
        }
        final int i11 = 1;
        a0Var.a(f4.m.f3647l, new f4.a(null, new r8.c(this) { // from class: c2.v
            public final /* synthetic */ x Q;

            {
                this.Q = this;
            }

            @Override // r8.c
            public final Object g(Object obj) {
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.IContainer.get(jadx.api.plugins.input.data.attributes.IJadxAttrType)" because "cont" is null
                    	at jadx.core.codegen.RegionGen.declareVars(RegionGen.java:70)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: c2.v.g(java.lang.Object):java.lang.Object");
            }
        }));
        final int i12 = 2;
        a0Var.a(f4.m.f3648m, new f4.a(null, new r8.c(this) { // from class: c2.v
            public final /* synthetic */ x Q;

            {
                this.Q = this;
            }

            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.IContainer.get(jadx.api.plugins.input.data.attributes.IJadxAttrType)" because "cont" is null
                	at jadx.core.codegen.RegionGen.declareVars(RegionGen.java:70)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                */
            @Override // r8.c
            public final java.lang.Object g(java.lang.Object r27) {
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: c2.v.g(java.lang.Object):java.lang.Object");
            }
        }));
        a0Var.a(f4.m.f3649n, new f4.a(null, new a0.a(9, this)));
        f4.x.a(a0Var, vVar2);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    public final g O0() {
        if (this.f1308l0 == null) {
            this.f1308l0 = new g(this.f1300d0, this.f1301e0, this.f1302f0, this.f1303g0, this.f1304h0, this.f1305i0, this.f1306j0);
        }
        g gVar = this.f1308l0;
        s8.j.c(gVar);
        return gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0013, code lost:
    
        if (r0 != null) goto L13;
     */
    @Override // x3.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v3.o0 d(v3.p0 r5, v3.m0 r6, long r7) {
        /*
            r4 = this;
            java.lang.String r0 = "TextStringSimpleNode::measure"
            android.os.Trace.beginSection(r0)
            c2.w r0 = r4.f1310n0     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto L15
            boolean r1 = r0.f1298c     // Catch: java.lang.Throwable -> L97
            if (r1 == 0) goto Le
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L15
            c2.g r0 = r0.f1299d     // Catch: java.lang.Throwable -> L97
            if (r0 != 0) goto L19
        L15:
            c2.g r0 = r4.O0()     // Catch: java.lang.Throwable -> L97
        L19:
            r0.d(r5)     // Catch: java.lang.Throwable -> L97
            u4.m r1 = r5.getLayoutDirection()     // Catch: java.lang.Throwable -> L97
            boolean r7 = r0.b(r7, r1)     // Catch: java.lang.Throwable -> L97
            i4.t r8 = r0.f1229n     // Catch: java.lang.Throwable -> L97
            if (r8 == 0) goto L2b
            r8.b()     // Catch: java.lang.Throwable -> L97
        L2b:
            i4.a r8 = r0.f1225j     // Catch: java.lang.Throwable -> L97
            s8.j.c(r8)     // Catch: java.lang.Throwable -> L97
            j4.j r8 = r8.f4686d     // Catch: java.lang.Throwable -> L97
            long r0 = r0.f1227l     // Catch: java.lang.Throwable -> L97
            if (r7 == 0) goto L70
            r7 = 2
            x3.c1 r2 = x3.l.t(r4, r7)     // Catch: java.lang.Throwable -> L97
            r2.e1()     // Catch: java.lang.Throwable -> L97
            java.util.HashMap r2 = r4.f1307k0     // Catch: java.lang.Throwable -> L97
            if (r2 != 0) goto L49
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L97
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L97
            r4.f1307k0 = r2     // Catch: java.lang.Throwable -> L97
        L49:
            v3.k r7 = v3.d.f9008a     // Catch: java.lang.Throwable -> L97
            r3 = 0
            float r3 = r8.d(r3)     // Catch: java.lang.Throwable -> L97
            int r3 = java.lang.Math.round(r3)     // Catch: java.lang.Throwable -> L97
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L97
            r2.put(r7, r3)     // Catch: java.lang.Throwable -> L97
            v3.k r7 = v3.d.f9009b     // Catch: java.lang.Throwable -> L97
            int r3 = r8.f5474g     // Catch: java.lang.Throwable -> L97
            int r3 = r3 + (-1)
            float r8 = r8.d(r3)     // Catch: java.lang.Throwable -> L97
            int r8 = java.lang.Math.round(r8)     // Catch: java.lang.Throwable -> L97
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L97
            r2.put(r7, r8)     // Catch: java.lang.Throwable -> L97
        L70:
            r7 = 32
            long r7 = r0 >> r7
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L97
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r8 = (int) r0     // Catch: java.lang.Throwable -> L97
            long r0 = f2.e.w(r7, r7, r8, r8)     // Catch: java.lang.Throwable -> L97
            v3.c1 r6 = r6.e(r0)     // Catch: java.lang.Throwable -> L97
            java.util.HashMap r4 = r4.f1307k0     // Catch: java.lang.Throwable -> L97
            s8.j.c(r4)     // Catch: java.lang.Throwable -> L97
            c2.q r0 = new c2.q     // Catch: java.lang.Throwable -> L97
            r1 = 1
            r0.<init>(r6, r1)     // Catch: java.lang.Throwable -> L97
            v3.o0 r4 = r5.x0(r7, r8, r4, r0)     // Catch: java.lang.Throwable -> L97
            android.os.Trace.endSection()
            return r4
        L97:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.x.d(v3.p0, v3.m0, long):v3.o0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r3 != null) goto L12;
     */
    @Override // x3.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int o0(x3.n0 r2, v3.m0 r3, int r4) {
        /*
            r1 = this;
            c2.w r3 = r1.f1310n0
            if (r3 == 0) goto L10
            boolean r0 = r3.f1298c
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            c2.g r3 = r3.f1299d
            if (r3 != 0) goto L14
        L10:
            c2.g r3 = r1.O0()
        L14:
            r3.d(r2)
            u4.m r1 = r2.getLayoutDirection()
            int r1 = r3.a(r4, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.x.o0(x3.n0, v3.m0, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r0 != null) goto L15;
     */
    @Override // x3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(x3.h0 r11) {
        /*
            r10 = this;
            boolean r0 = r10.f9666c0
            if (r0 != 0) goto L6
            goto L9a
        L6:
            c2.w r0 = r10.f1310n0
            if (r0 == 0) goto L16
            boolean r1 = r0.f1298c
            if (r1 == 0) goto Lf
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L16
            c2.g r0 = r0.f1299d
            if (r0 != 0) goto L1a
        L16:
            c2.g r0 = r10.O0()
        L1a:
            i4.a r1 = r0.f1225j
            if (r1 == 0) goto La1
            h3.b r11 = r11.P
            a8.u0 r11 = r11.Q
            f3.r r2 = r11.n()
            boolean r11 = r0.f1226k
            if (r11 == 0) goto L43
            long r3 = r0.f1227l
            r0 = 32
            long r5 = r3 >> r0
            int r0 = (int) r5
            float r5 = (float) r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r0 = (int) r3
            float r6 = (float) r0
            r2.m()
            r4 = 0
            r7 = 1
            r3 = 0
            r2.h(r3, r4, r5, r6, r7)
        L43:
            i4.p0 r0 = r10.f1301e0     // Catch: java.lang.Throwable -> L4f
            i4.g0 r0 = r0.f4787a     // Catch: java.lang.Throwable -> L4f
            t4.l r3 = r0.f4736m     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L4d
            t4.l r3 = t4.l.f8579b     // Catch: java.lang.Throwable -> L4f
        L4d:
            r6 = r3
            goto L52
        L4f:
            r0 = move-exception
            r10 = r0
            goto L9b
        L52:
            f3.n0 r3 = r0.f4737n     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L58
            f3.n0 r3 = f3.n0.f3559d     // Catch: java.lang.Throwable -> L4f
        L58:
            r5 = r3
            h3.f r3 = r0.f4739p     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L5f
            h3.h r3 = h3.h.f4495a     // Catch: java.lang.Throwable -> L4f
        L5f:
            r7 = r3
            t4.o r0 = r0.f4725a     // Catch: java.lang.Throwable -> L4f
            f3.p r3 = r0.b()     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L76
            i4.p0 r10 = r10.f1301e0     // Catch: java.lang.Throwable -> L4f
            i4.g0 r10 = r10.f4787a     // Catch: java.lang.Throwable -> L4f
            t4.o r10 = r10.f4725a     // Catch: java.lang.Throwable -> L4f
            float r4 = r10.c()     // Catch: java.lang.Throwable -> L4f
            r1.g(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L4f
            goto L95
        L76:
            long r3 = f3.s.f3586g     // Catch: java.lang.Throwable -> L4f
            r8 = 16
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L7f
            goto L92
        L7f:
            i4.p0 r0 = r10.f1301e0     // Catch: java.lang.Throwable -> L4f
            long r3 = r0.b()     // Catch: java.lang.Throwable -> L4f
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L90
            i4.p0 r10 = r10.f1301e0     // Catch: java.lang.Throwable -> L4f
            long r3 = r10.b()     // Catch: java.lang.Throwable -> L4f
            goto L92
        L90:
            long r3 = f3.s.f3582b     // Catch: java.lang.Throwable -> L4f
        L92:
            r1.f(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L4f
        L95:
            if (r11 == 0) goto L9a
            r2.j()
        L9a:
            return
        L9b:
            if (r11 == 0) goto La0
            r2.j()
        La0:
            throw r10
        La1:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache="
            r11.<init>(r0)
            c2.g r0 = r10.f1308l0
            r11.append(r0)
            java.lang.String r0 = ", textSubstitution="
            r11.append(r0)
            c2.w r10 = r10.f1310n0
            r11.append(r10)
            r10 = 41
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            i1.b.b(r10)
            c8.f r10 = new c8.f
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.x.t(x3.h0):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r2 != null) goto L12;
     */
    @Override // x3.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int u0(x3.n0 r1, v3.m0 r2, int r3) {
        /*
            r0 = this;
            c2.w r2 = r0.f1310n0
            if (r2 == 0) goto L10
            boolean r3 = r2.f1298c
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            c2.g r2 = r2.f1299d
            if (r2 != 0) goto L14
        L10:
            c2.g r2 = r0.O0()
        L14:
            r2.d(r1)
            u4.m r0 = r1.getLayoutDirection()
            i4.t r0 = r2.e(r0)
            float r0 = r0.a()
            int r0 = s1.m0.o(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.x.u0(x3.n0, v3.m0, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r2 != null) goto L12;
     */
    @Override // x3.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int w(x3.n0 r1, v3.m0 r2, int r3) {
        /*
            r0 = this;
            c2.w r2 = r0.f1310n0
            if (r2 == 0) goto L10
            boolean r3 = r2.f1298c
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            c2.g r2 = r2.f1299d
            if (r2 != 0) goto L14
        L10:
            c2.g r2 = r0.O0()
        L14:
            r2.d(r1)
            u4.m r0 = r1.getLayoutDirection()
            i4.t r0 = r2.e(r0)
            float r0 = r0.c()
            int r0 = s1.m0.o(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.x.w(x3.n0, v3.m0, int):int");
    }
}
