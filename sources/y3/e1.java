package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.v2 f9693a = new k2.r1(g0.X);

    /* renamed from: b, reason: collision with root package name */
    public static final k2.v2 f9694b = new k2.r1(g0.Y);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.v2 f9695c = new k2.r1(g0.f9718a0);

    /* renamed from: d, reason: collision with root package name */
    public static final k2.v2 f9696d = new k2.r1(g0.Z);
    public static final k2.v2 e = new k2.r1(g0.f9720c0);

    /* renamed from: f, reason: collision with root package name */
    public static final k2.v2 f9697f = new k2.r1(g0.f9719b0);

    /* renamed from: g, reason: collision with root package name */
    public static final k2.v2 f9698g = new k2.r1(g0.f9726i0);

    /* renamed from: h, reason: collision with root package name */
    public static final k2.v2 f9699h = new k2.r1(g0.f9722e0);

    /* renamed from: i, reason: collision with root package name */
    public static final k2.v2 f9700i = new k2.r1(g0.f9723f0);

    /* renamed from: j, reason: collision with root package name */
    public static final k2.v2 f9701j = new k2.r1(g0.f9725h0);

    /* renamed from: k, reason: collision with root package name */
    public static final k2.v2 f9702k = new k2.r1(g0.f9724g0);

    /* renamed from: l, reason: collision with root package name */
    public static final k2.v2 f9703l = new k2.r1(g0.f9727j0);

    /* renamed from: m, reason: collision with root package name */
    public static final k2.v2 f9704m = new k2.r1(g0.f9728k0);

    /* renamed from: n, reason: collision with root package name */
    public static final k2.v2 f9705n = new k2.r1(g0.f9729l0);

    /* renamed from: o, reason: collision with root package name */
    public static final k2.v2 f9706o = new k2.r1(g0.f9733p0);

    /* renamed from: p, reason: collision with root package name */
    public static final k2.v2 f9707p = new k2.r1(g0.f9732o0);

    /* renamed from: q, reason: collision with root package name */
    public static final k2.v2 f9708q = new k2.r1(g0.f9734q0);

    /* renamed from: r, reason: collision with root package name */
    public static final k2.v2 f9709r = new k2.r1(g0.f9735r0);

    /* renamed from: s, reason: collision with root package name */
    public static final k2.v2 f9710s = new k2.r1(g0.f9736s0);

    /* renamed from: t, reason: collision with root package name */
    public static final k2.v2 f9711t = new k2.r1(g0.f9737t0);

    /* renamed from: u, reason: collision with root package name */
    public static final k2.v2 f9712u = new k2.r1(g0.f9730m0);

    /* renamed from: v, reason: collision with root package name */
    public static final k2.c0 f9713v = new k2.c0(g0.f9731n0);

    /* renamed from: w, reason: collision with root package name */
    public static final k2.v2 f9714w = new k2.r1(g0.f9721d0);

    public static final void a(x3.m1 m1Var, r0 r0Var, r8.e eVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        rVar.d0(1925803616);
        if (rVar.g(m1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i10 | i11;
        if (rVar.g(r0Var)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if (rVar.i(eVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i16 = i15 | i13;
        if ((i16 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i16 & 1, z3)) {
            t tVar = (t) m1Var;
            k2.s1 a10 = f9693a.a(tVar.getAccessibilityManager());
            k2.s1 a11 = f9694b.a(tVar.getAutofill());
            k2.s1 a12 = f9696d.a(tVar.getAutofillManager());
            k2.s1 a13 = f9695c.a(tVar.getAutofillTree());
            k2.s1 a14 = e.a(tVar.getClipboardManager());
            k2.s1 a15 = f9697f.a(tVar.m7getClipboard());
            k2.s1 a16 = f9699h.a(tVar.getDensity());
            k2.s1 a17 = f9700i.a(tVar.getFocusOwner());
            k2.s1 a18 = f9701j.a(tVar.getFontLoader());
            a18.f5671f = false;
            k2.s1 a19 = f9702k.a(tVar.getFontFamilyResolver());
            a19.f5671f = false;
            k2.s.b(new k2.s1[]{a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, f9703l.a(tVar.getHapticFeedBack()), f9704m.a(tVar.getInputModeManager()), f9705n.a(tVar.getLayoutDirection()), f9706o.a(tVar.getTextInputService()), f9707p.a(tVar.getSoftwareKeyboardController()), f9708q.a(tVar.getTextToolbar()), f9709r.a(r0Var), f9710s.a(tVar.getViewConfiguration()), f9711t.a(tVar.getWindowInfo()), f9712u.a(tVar.getPointerIconService()), f9698g.a(tVar.getGraphicsContext()), t2.b.f8560a.a(tVar.getRetainedValuesStore())}, eVar, rVar, ((i16 >> 3) & 112) | 8);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new h0(m1Var, r0Var, eVar, i10, 1);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
