package y3;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z extends l5.b implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final y0.v D0 = y0.j.a(2131296263, 2131296264, 2131296275, 2131296286, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296265, 2131296266, 2131296267, 2131296268, 2131296269, 2131296270, 2131296271, 2131296272, 2131296273, 2131296274, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296284, 2131296285, 2131296287, 2131296288);
    public final t0.c A0;
    public final ArrayList B0;
    public final y C0;
    public final t S;
    public int T = Integer.MIN_VALUE;
    public final y U = new y(this, 0);
    public final AccessibilityManager V;
    public long W;
    public List X;
    public final Handler Y;
    public final u Z;

    /* renamed from: a0 */
    public int f9856a0;

    /* renamed from: b0 */
    public int f9857b0;

    /* renamed from: c0 */
    public m5.d f9858c0;

    /* renamed from: d0 */
    public m5.d f9859d0;

    /* renamed from: e0 */
    public boolean f9860e0;

    /* renamed from: f0 */
    public final y0.w f9861f0;

    /* renamed from: g0 */
    public final y0.w f9862g0;

    /* renamed from: h0 */
    public final y0.r0 f9863h0;

    /* renamed from: i0 */
    public final y0.r0 f9864i0;

    /* renamed from: j0 */
    public int f9865j0;

    /* renamed from: k0 */
    public Integer f9866k0;

    /* renamed from: l0 */
    public final y0.f f9867l0;

    /* renamed from: m0 */
    public final f9.c f9868m0;

    /* renamed from: n0 */
    public boolean f9869n0;

    /* renamed from: o0 */
    public v f9870o0;

    /* renamed from: p0 */
    public y0.w f9871p0;

    /* renamed from: q0 */
    public final y0.x f9872q0;

    /* renamed from: r0 */
    public final y0.u f9873r0;

    /* renamed from: s0 */
    public final y0.u f9874s0;

    /* renamed from: t0 */
    public final String f9875t0;

    /* renamed from: u0 */
    public final String f9876u0;
    public final a8.u0 v0;

    /* renamed from: w0 */
    public final y0.w f9877w0;

    /* renamed from: x0 */
    public d2 f9878x0;

    /* renamed from: y0 */
    public boolean f9879y0;

    /* renamed from: z0 */
    public final y0.u f9880z0;

    public z(t tVar) {
        this.S = tVar;
        Object systemService = tVar.getContext().getSystemService("accessibility");
        s8.j.d("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager", systemService);
        this.V = (AccessibilityManager) systemService;
        this.W = 100L;
        this.Y = new Handler(Looper.getMainLooper());
        this.Z = new u(this);
        this.f9856a0 = Integer.MIN_VALUE;
        this.f9857b0 = Integer.MIN_VALUE;
        this.f9861f0 = new y0.w();
        this.f9862g0 = new y0.w();
        this.f9863h0 = new y0.r0(0);
        this.f9864i0 = new y0.r0(0);
        this.f9865j0 = -1;
        this.f9867l0 = new y0.f();
        this.f9868m0 = f9.j.a(1, 6, null);
        this.f9869n0 = true;
        y0.w wVar = y0.l.f9588a;
        s8.j.d("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", wVar);
        this.f9871p0 = wVar;
        this.f9872q0 = new y0.x();
        this.f9873r0 = new y0.u();
        this.f9874s0 = new y0.u();
        this.f9875t0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f9876u0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.v0 = new a8.u0(22, (byte) 0);
        this.f9877w0 = new y0.w();
        f4.r a10 = tVar.getSemanticsOwner().a();
        s8.j.d("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", wVar);
        this.f9878x0 = new d2(a10, wVar);
        int i10 = y0.h.f9569a;
        this.f9880z0 = new y0.u();
        tVar.addOnAttachStateChangeListener(this);
        this.A0 = new t0.c(5, this);
        this.B0 = new ArrayList();
        this.C0 = new y(this, 1);
    }

    public static Rect G(f3.y yVar, float f10, float f11) {
        if (!(yVar instanceof f3.f0) && !(yVar instanceof f3.g0)) {
            return null;
        }
        e3.c m10 = yVar.m();
        return new Rect((int) (m10.f3042a + f10), (int) (m10.f3043b + f11), (int) (m10.f3044c + f10), (int) (m10.f3045d + f11));
    }

    public static float[] I(f3.y yVar) {
        if (yVar instanceof f3.g0) {
            e3.d dVar = ((f3.g0) yVar).f3533c;
            long j7 = dVar.f3052h;
            long j9 = dVar.f3051g;
            long j10 = dVar.f3050f;
            long j11 = dVar.e;
            return new float[]{Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)), Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L))};
        }
        return null;
    }

    public static Region J(f3.y yVar, float f10, float f11) {
        if (yVar instanceof f3.e0) {
            f3.e0 e0Var = (f3.e0) yVar;
            e3.c i10 = e0Var.m().i(f10, f11);
            Region region = new Region(new Rect((int) (i10.f3042a + 0.0f), (int) (i10.f3043b + 0.0f), (int) (i10.f3044c + 0.0f), (int) (i10.f3045d + 0.0f)));
            Region region2 = new Region();
            f3.i iVar = e0Var.f3525c;
            if (iVar instanceof f3.i) {
                Path path = iVar.f3537a;
                path.offset(f10, f11);
                region2.setPath(path, region);
                return region2;
            }
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence K(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i10 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i10 = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i10);
                s8.j.d("null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize", subSequence);
                return subSequence;
            }
        }
        return charSequence;
    }

    public static String o(f4.r rVar) {
        i4.g gVar;
        if (rVar != null) {
            f4.n nVar = rVar.f3667d;
            y0.h0 h0Var = nVar.P;
            f4.z zVar = f4.v.f3677a;
            if (h0Var.c(zVar)) {
                return w4.a.a((List) nVar.c(zVar), ",", null, 62);
            }
            f4.z zVar2 = f4.v.F;
            if (h0Var.c(zVar2)) {
                Object g5 = h0Var.g(zVar2);
                if (g5 == null) {
                    g5 = null;
                }
                i4.g gVar2 = (i4.g) g5;
                if (gVar2 != null) {
                    return gVar2.Q;
                }
            } else {
                Object g10 = h0Var.g(f4.v.B);
                if (g10 == null) {
                    g10 = null;
                }
                List list = (List) g10;
                if (list != null && (gVar = (i4.g) d8.o.j0(list)) != null) {
                    return gVar.Q;
                }
            }
        }
        return null;
    }

    public static final boolean s(f4.k kVar, float f10) {
        r8.a aVar = kVar.f3622a;
        if (f10 >= 0.0f || ((Number) aVar.a()).floatValue() <= 0.0f) {
            if (f10 > 0.0f && ((Number) aVar.a()).floatValue() < ((Number) kVar.f3623b.a()).floatValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean t(f4.k kVar) {
        r8.a aVar = kVar.f3622a;
        boolean z3 = kVar.f3624c;
        if (((Number) aVar.a()).floatValue() <= 0.0f || z3) {
            if (((Number) aVar.a()).floatValue() < ((Number) kVar.f3623b.a()).floatValue() && z3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean u(f4.k kVar) {
        r8.a aVar = kVar.f3622a;
        boolean z3 = kVar.f3624c;
        if (((Number) aVar.a()).floatValue() >= ((Number) kVar.f3623b.a()).floatValue() || z3) {
            if (((Number) aVar.a()).floatValue() > 0.0f && z3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static /* synthetic */ void z(z zVar, int i10, int i11, Integer num, int i12) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        zVar.y(i10, i11, num, null);
    }

    public final void A(int i10, int i11, String str) {
        AccessibilityEvent j7 = j(v(i10), 32);
        j7.setContentChangeTypes(i11);
        if (str != null) {
            j7.getText().add(str);
        }
        x(j7);
    }

    public final void B(int i10) {
        v vVar = this.f9870o0;
        if (vVar != null) {
            f4.r rVar = vVar.f9845a;
            if (i10 != rVar.f3669g) {
                return;
            }
            if (SystemClock.uptimeMillis() - vVar.f9849f <= 1000) {
                AccessibilityEvent j7 = j(v(rVar.f3669g), 131072);
                j7.setFromIndex(vVar.f9848d);
                j7.setToIndex(vVar.e);
                j7.setAction(vVar.f9846b);
                j7.setMovementGranularity(vVar.f9847c);
                j7.getText().add(o(rVar));
                x(j7);
            }
        }
        this.f9870o0 = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x04d8, code lost:
    
        if (r1.isEmpty() == false) goto L552;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0507, code lost:
    
        if (r12 != null) goto L572;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x050c, code lost:
    
        if (r12 == null) goto L572;
     */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0515  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(y0.k r59) {
        /*
            Method dump skipped, instructions count: 1679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.z.C(y0.k):void");
    }

    public final void D(x3.f0 f0Var, y0.x xVar) {
        f4.n w10;
        if (f0Var.H() && !this.S.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(f0Var)) {
            x3.f0 f0Var2 = null;
            if (!f0Var.v0.d(8)) {
                f0Var = f0Var.u();
                while (true) {
                    if (f0Var != null) {
                        if (f0Var.v0.d(8)) {
                            break;
                        } else {
                            f0Var = f0Var.u();
                        }
                    } else {
                        f0Var = null;
                        break;
                    }
                }
            }
            if (f0Var != null && (w10 = f0Var.w()) != null) {
                if (!w10.R) {
                    x3.f0 u10 = f0Var.u();
                    while (true) {
                        if (u10 != null) {
                            f4.n w11 = u10.w();
                            if (w11 != null && w11.R) {
                                f0Var2 = u10;
                                break;
                            }
                            u10 = u10.u();
                        } else {
                            break;
                        }
                    }
                    if (f0Var2 != null) {
                        f0Var = f0Var2;
                    }
                }
                int i10 = f0Var.Q;
                if (xVar.a(i10)) {
                    z(this, v(i10), 2048, 1, 8);
                }
            }
        }
    }

    public final void E(x3.f0 f0Var) {
        if (f0Var.H() && !this.S.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(f0Var)) {
            int i10 = f0Var.Q;
            f4.k kVar = (f4.k) this.f9861f0.b(i10);
            f4.k kVar2 = (f4.k) this.f9862g0.b(i10);
            if (kVar == null && kVar2 == null) {
                return;
            }
            AccessibilityEvent j7 = j(i10, 4096);
            if (kVar != null) {
                j7.setScrollX((int) ((Number) kVar.f3622a.a()).floatValue());
                j7.setMaxScrollX((int) ((Number) kVar.f3623b.a()).floatValue());
            }
            if (kVar2 != null) {
                j7.setScrollY((int) ((Number) kVar2.f3622a.a()).floatValue());
                j7.setMaxScrollY((int) ((Number) kVar2.f3623b.a()).floatValue());
            }
            x(j7);
        }
    }

    public final boolean F(f4.r rVar, int i10, int i11, boolean z3) {
        String o10;
        Integer num;
        Integer num2;
        f4.n nVar = rVar.f3667d;
        int i12 = rVar.f3669g;
        f4.z zVar = f4.m.f3645j;
        boolean z10 = false;
        if (nVar.P.c(zVar) && f0.b(rVar)) {
            r8.f fVar = (r8.f) ((f4.a) rVar.f3667d.c(zVar)).f3605b;
            if (fVar != null) {
                return ((Boolean) fVar.c(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z3))).booleanValue();
            }
        } else if ((i10 != i11 || i11 != this.f9865j0) && (o10 = o(rVar)) != null) {
            if (i10 < 0 || i10 != i11 || i11 > o10.length()) {
                i10 = -1;
            }
            this.f9865j0 = i10;
            if (o10.length() > 0) {
                z10 = true;
            }
            int v10 = v(i12);
            Integer num3 = null;
            if (z10) {
                num = Integer.valueOf(this.f9865j0);
            } else {
                num = null;
            }
            if (z10) {
                num2 = Integer.valueOf(this.f9865j0);
            } else {
                num2 = null;
            }
            if (z10) {
                num3 = Integer.valueOf(o10.length());
            }
            x(k(v10, num, num2, num3, o10));
            B(i12);
            return true;
        }
        return false;
    }

    public final Rect H(float f10, float f11, float f12, float f13) {
        long floatToRawIntBits = Float.floatToRawIntBits(f10);
        t tVar = this.S;
        long p5 = tVar.p((Float.floatToRawIntBits(f11) & 4294967295L) | (floatToRawIntBits << 32));
        long p8 = tVar.p((Float.floatToRawIntBits(f13) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32));
        int i10 = (int) (p5 >> 32);
        int i11 = (int) (p8 >> 32);
        int i12 = (int) (p5 & 4294967295L);
        int i13 = (int) (p8 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.floor(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L() {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.z.L():void");
    }

    @Override // l5.b
    public final h3.c a(View view) {
        return this.Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i10, m5.d dVar, String str, Bundle bundle) {
        f4.r rVar;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i11;
        e3.c cVar;
        int i12;
        int i13;
        t tVar;
        RectF rectF;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f6608a;
        f4.s sVar = (f4.s) n().b(i10);
        if (sVar != null && (rVar = sVar.f3670a) != null) {
            x3.f0 f0Var = rVar.f3666c;
            f4.n nVar = rVar.f3667d;
            y0.h0 h0Var = nVar.P;
            String o10 = o(rVar);
            if (s8.j.b(str, this.f9875t0)) {
                int d10 = this.f9873r0.d(i10);
                if (d10 != -1) {
                    accessibilityNodeInfo.getExtras().putInt(str, d10);
                    return;
                }
                return;
            }
            if (s8.j.b(str, this.f9876u0)) {
                int d11 = this.f9874s0.d(i10);
                if (d11 != -1) {
                    accessibilityNodeInfo.getExtras().putInt(str, d11);
                    return;
                }
                return;
            }
            boolean c10 = h0Var.c(f4.m.f3637a);
            t tVar2 = this.S;
            x3.c1 c1Var = null;
            if (c10 && bundle != null && s8.j.b(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                int i14 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                int i15 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                if (i15 > 0 && i14 >= 0) {
                    if (o10 != null) {
                        i11 = o10.length();
                    } else {
                        i11 = Integer.MAX_VALUE;
                    }
                    if (i14 < i11) {
                        i4.l0 k10 = f0.k(nVar);
                        if (k10 != null) {
                            ArrayList arrayList = new ArrayList();
                            int i16 = 0;
                            while (i16 < i15) {
                                int i17 = i14 + i16;
                                if (i17 >= k10.f4761a.f4750a.Q.length()) {
                                    arrayList.add(c1Var);
                                    i12 = i14;
                                    i13 = i15;
                                    tVar = tVar2;
                                } else {
                                    e3.c b10 = k10.b(i17);
                                    x3.c1 d12 = rVar.d();
                                    long j7 = 0;
                                    if (d12 != null) {
                                        if (!d12.X0().f9666c0) {
                                            d12 = c1Var;
                                        }
                                        if (d12 != null) {
                                            j7 = d12.N(0L);
                                        }
                                    }
                                    e3.c j9 = b10.j(j7);
                                    e3.c g5 = rVar.g();
                                    if (j9.h(g5)) {
                                        cVar = j9.f(g5);
                                    } else {
                                        cVar = c1Var;
                                    }
                                    if (cVar != 0) {
                                        float f10 = cVar.f3042a;
                                        long p5 = tVar2.p((Float.floatToRawIntBits(cVar.f3043b) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
                                        float f11 = cVar.f3044c;
                                        tVar = tVar2;
                                        long p8 = tVar.p((Float.floatToRawIntBits(cVar.f3045d) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32));
                                        int i18 = (int) (p5 >> 32);
                                        i12 = i14;
                                        i13 = i15;
                                        int i19 = (int) (p8 >> 32);
                                        int i20 = (int) (p5 & 4294967295L);
                                        int i21 = (int) (p8 & 4294967295L);
                                        rectF = new RectF(Math.min(Float.intBitsToFloat(i18), Float.intBitsToFloat(i19)), Math.min(Float.intBitsToFloat(i20), Float.intBitsToFloat(i21)), Math.max(Float.intBitsToFloat(i18), Float.intBitsToFloat(i19)), Math.max(Float.intBitsToFloat(i20), Float.intBitsToFloat(i21)));
                                    } else {
                                        i12 = i14;
                                        i13 = i15;
                                        tVar = tVar2;
                                        rectF = null;
                                    }
                                    arrayList.add(rectF);
                                }
                                i16++;
                                i15 = i13;
                                tVar2 = tVar;
                                i14 = i12;
                                c1Var = null;
                            }
                            accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                            return;
                        }
                        return;
                    }
                }
                Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
                return;
            }
            f4.z zVar = f4.v.f3701z;
            if (h0Var.c(zVar) && bundle != null && s8.j.b(str, "androidx.compose.ui.semantics.testTag")) {
                Object g10 = h0Var.g(zVar);
                if (g10 == null) {
                    obj5 = null;
                } else {
                    obj5 = g10;
                }
                String str2 = (String) obj5;
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
            if (s8.j.b(str, "androidx.compose.ui.semantics.id")) {
                accessibilityNodeInfo.getExtras().putInt(str, rVar.f3669g);
                return;
            }
            if (s8.j.b(str, "androidx.compose.ui.semantics.shapeType")) {
                Object g11 = h0Var.g(f4.v.P);
                if (g11 == null) {
                    obj4 = null;
                } else {
                    obj4 = g11;
                }
                f3.o0 o0Var = (f3.o0) obj4;
                if (o0Var != null) {
                    Rect rect = new Rect();
                    accessibilityNodeInfo.getBoundsInScreen(rect);
                    e3.c p10 = p(rVar, rect, o0Var);
                    float f12 = p10.f3043b;
                    float f13 = p10.f3042a;
                    f3.y a10 = o0Var.a(p10.d(), f0Var.f9306p0, tVar2.getDensity());
                    if (a10 instanceof f3.f0) {
                        accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                        accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(a10, f13, f12));
                        return;
                    } else if (a10 instanceof f3.g0) {
                        accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                        accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(a10, f13, f12));
                        accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", I(a10));
                        return;
                    } else {
                        if (a10 instanceof f3.e0) {
                            accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                            accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", J(a10, f13, f12));
                            return;
                        }
                        throw new RuntimeException();
                    }
                }
                return;
            }
            if (s8.j.b(str, "androidx.compose.ui.semantics.shapeRect")) {
                Object g12 = h0Var.g(f4.v.P);
                if (g12 == null) {
                    obj3 = null;
                } else {
                    obj3 = g12;
                }
                f3.o0 o0Var2 = (f3.o0) obj3;
                if (o0Var2 != null) {
                    Rect rect2 = new Rect();
                    accessibilityNodeInfo.getBoundsInScreen(rect2);
                    e3.c p11 = p(rVar, rect2, o0Var2);
                    Rect G = G(o0Var2.a(p11.d(), f0Var.f9306p0, tVar2.getDensity()), p11.f3042a, p11.f3043b);
                    if (G != null) {
                        accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G);
                        return;
                    }
                    return;
                }
                return;
            }
            if (s8.j.b(str, "androidx.compose.ui.semantics.shapeCorners")) {
                Object g13 = h0Var.g(f4.v.P);
                if (g13 == null) {
                    obj2 = null;
                } else {
                    obj2 = g13;
                }
                f3.o0 o0Var3 = (f3.o0) obj2;
                if (o0Var3 != null) {
                    Rect rect3 = new Rect();
                    accessibilityNodeInfo.getBoundsInScreen(rect3);
                    float[] I = I(o0Var3.a(p(rVar, rect3, o0Var3).d(), f0Var.f9306p0, tVar2.getDensity()));
                    if (I != null) {
                        accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", I);
                        return;
                    }
                    return;
                }
                return;
            }
            if (s8.j.b(str, "androidx.compose.ui.semantics.shapeRegion")) {
                Object g14 = h0Var.g(f4.v.P);
                if (g14 == null) {
                    obj = null;
                } else {
                    obj = g14;
                }
                f3.o0 o0Var4 = (f3.o0) obj;
                if (o0Var4 != null) {
                    Rect rect4 = new Rect();
                    accessibilityNodeInfo.getBoundsInScreen(rect4);
                    e3.c p12 = p(rVar, rect4, o0Var4);
                    Region J = J(o0Var4.a(p12.d(), f0Var.f9306p0, tVar2.getDensity()), p12.f3042a, p12.f3043b);
                    if (J != null) {
                        accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", J);
                    }
                }
            }
        }
    }

    public final Rect f(f4.s sVar) {
        u4.k kVar = sVar.f3671b;
        return H(kVar.f8674a, kVar.f8675b, kVar.f8676c, kVar.f8677d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f2, code lost:
    
        if (d9.z.g(r5, r2) == r3) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0030, B:15:0x005d, B:21:0x006f, B:23:0x0077, B:25:0x0080, B:27:0x0085, B:29:0x0094, B:31:0x009d, B:53:0x0047, B:55:0x004e), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f2 -> B:14:0x00f5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(j8.c r17) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.z.g(j8.c):java.lang.Object");
    }

    public final boolean h(boolean z3, int i10, long j7) {
        f4.z zVar;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        if (!s8.j.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        y0.k n9 = n();
        if (e3.b.c(j7, 9205357640488583168L) || (((9223372034707292159L & j7) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z3) {
            zVar = f4.v.f3697v;
        } else if (!z3) {
            zVar = f4.v.f3696u;
        } else {
            throw new RuntimeException();
        }
        Object[] objArr = n9.f9586c;
        long[] jArr = n9.f9584a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i13 = 0;
        boolean z14 = false;
        while (true) {
            long j9 = jArr[i13];
            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8;
                int i15 = 8 - ((~(i13 - length)) >>> 31);
                int i16 = 0;
                while (i16 < i15) {
                    if ((j9 & 255) < 128) {
                        f4.s sVar = (f4.s) objArr[(i13 << 3) + i16];
                        u4.k kVar = sVar.f3671b;
                        i11 = i14;
                        float f10 = kVar.f8674a;
                        float f11 = kVar.f8675b;
                        float f12 = kVar.f8676c;
                        float f13 = kVar.f8677d;
                        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                        if (intBitsToFloat >= f10) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (intBitsToFloat < f12) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z15 = z10 & z11;
                        if (intBitsToFloat2 >= f11) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        boolean z16 = z15 & z12;
                        if (intBitsToFloat2 < f13) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13 & z16) {
                            Object g5 = sVar.f3670a.f3667d.P.g(zVar);
                            if (g5 == null) {
                                g5 = null;
                            }
                            f4.k kVar2 = (f4.k) g5;
                            if (kVar2 != null) {
                                r8.a aVar = kVar2.f3622a;
                                boolean z17 = kVar2.f3624c;
                                if (z17) {
                                    i12 = -i10;
                                } else {
                                    i12 = i10;
                                }
                                if (i10 == 0 && z17) {
                                    i12 = -1;
                                }
                                if (i12 < 0) {
                                    if (((Number) aVar.a()).floatValue() <= 0.0f) {
                                    }
                                    z14 = true;
                                } else {
                                    if (((Number) aVar.a()).floatValue() >= ((Number) kVar2.f3623b.a()).floatValue()) {
                                    }
                                    z14 = true;
                                }
                            }
                        }
                    } else {
                        i11 = i14;
                    }
                    j9 >>= i11;
                    i16++;
                    i14 = i11;
                }
                if (i15 != i14) {
                    return z14;
                }
            }
            if (i13 != length) {
                i13++;
            } else {
                return z14;
            }
        }
    }

    public final void i() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (q()) {
                w(this.S.getSemanticsOwner().a(), this.f9878x0);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                C(n());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    L();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent j(int i10, int i11) {
        f4.s sVar;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i11);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        t tVar = this.S;
        obtain.setPackageName(tVar.getContext().getPackageName());
        obtain.setSource(tVar, i10);
        if (q() && (sVar = (f4.s) n().b(i10)) != null) {
            f4.r rVar = sVar.f3670a;
            obtain.setPassword(rVar.f3667d.P.c(f4.v.K));
            Object g5 = rVar.f3667d.P.g(f4.v.f3689n);
            if (g5 == null) {
                g5 = null;
            }
            boolean b10 = s8.j.b(g5, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                f0.n0.l(obtain, b10);
            }
        }
        return obtain;
    }

    public final AccessibilityEvent k(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent j7 = j(i10, 8192);
        if (num != null) {
            j7.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            j7.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            j7.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            j7.getText().add(charSequence);
        }
        return j7;
    }

    public final int l(f4.r rVar) {
        f4.n nVar = rVar.f3667d;
        f4.n nVar2 = rVar.f3667d;
        f4.z zVar = f4.v.f3677a;
        if (!nVar.P.c(f4.v.f3677a)) {
            f4.z zVar2 = f4.v.G;
            if (nVar2.P.c(zVar2)) {
                return (int) (((i4.o0) nVar2.c(zVar2)).f4778a & 4294967295L);
            }
        }
        return this.f9865j0;
    }

    public final int m(f4.r rVar) {
        f4.n nVar = rVar.f3667d;
        f4.n nVar2 = rVar.f3667d;
        f4.z zVar = f4.v.f3677a;
        if (!nVar.P.c(f4.v.f3677a)) {
            f4.z zVar2 = f4.v.G;
            if (nVar2.P.c(zVar2)) {
                return (int) (((i4.o0) nVar2.c(zVar2)).f4778a >> 32);
            }
        }
        return this.f9865j0;
    }

    public final y0.k n() {
        f4.r rVar;
        if (this.f9869n0) {
            this.f9869n0 = false;
            t tVar = this.S;
            this.f9871p0 = f4.u.b(tVar.getSemanticsOwner(), n.S);
            if (q()) {
                y0.w wVar = this.f9871p0;
                Resources resources = tVar.getContext().getResources();
                y0.u uVar = this.f9873r0;
                uVar.a();
                y0.u uVar2 = this.f9874s0;
                uVar2.a();
                f4.s sVar = (f4.s) wVar.b(-1);
                if (sVar != null) {
                    rVar = sVar.f3670a;
                } else {
                    rVar = null;
                }
                s8.j.c(rVar);
                ArrayList b10 = f4.b0.b(rVar, new a1.h(22, wVar), new a1.h(23, resources), z.c.J(rVar));
                int v10 = z.c.v(b10);
                int i10 = 1;
                if (1 <= v10) {
                    while (true) {
                        int i11 = ((f4.r) b10.get(i10 - 1)).f3669g;
                        int i12 = ((f4.r) b10.get(i10)).f3669g;
                        uVar.f(i11, i12);
                        uVar2.f(i12, i11);
                        if (i10 == v10) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return this.f9871p0;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z3) {
        this.X = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        this.X = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.V;
        if (accessibilityManager.isEnabled()) {
            this.X = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.Y.removeCallbacks(this.A0);
        AccessibilityManager accessibilityManager = this.V;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final e3.c p(f4.r rVar, Rect rect, f3.o0 o0Var) {
        x xVar = new x(o0Var);
        x3.f0 f0Var = rVar.f3666c;
        y2.q qVar = f0Var.v0.f9446f;
        x3.j jVar = null;
        if ((qVar.S & 8) != 0) {
            loop0: while (true) {
                if (qVar == null) {
                    break;
                }
                if ((qVar.R & 8) != 0) {
                    y2.q qVar2 = qVar;
                    m2.e eVar = null;
                    while (qVar2 != null) {
                        if (qVar2 instanceof x3.v1) {
                            ((x3.v1) qVar2).D(xVar);
                            if (xVar.P) {
                                jVar = qVar2;
                                break loop0;
                            }
                        } else if ((qVar2.R & 8) != 0 && (qVar2 instanceof x3.k)) {
                            int i10 = 0;
                            for (y2.q qVar3 = ((x3.k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                if ((qVar3.R & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        qVar2 = qVar3;
                                    } else {
                                        if (eVar == null) {
                                            eVar = new m2.e(new y2.q[16]);
                                        }
                                        if (qVar2 != null) {
                                            eVar.b(qVar2);
                                            qVar2 = null;
                                        }
                                        eVar.b(qVar3);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        qVar2 = x3.l.e(eVar);
                    }
                }
                if ((qVar.S & 8) == 0) {
                    break;
                }
                qVar = qVar.U;
            }
        }
        x3.j jVar2 = (x3.v1) jVar;
        if (jVar2 != null && ((y2.q) jVar2).P.f9666c0) {
            x3.c1 u10 = x3.l.u(jVar2);
            e3.c K = v3.x.h(u10).K(u10, true);
            Rect H = H(K.f3042a, K.f3043b, K.f3044c, K.f3045d);
            float f10 = H.left - rect.left;
            float f11 = H.top - rect.top;
            return new e3.c(f10, f11, H.width() + f10, H.height() + f11);
        }
        return v3.x.f(f0Var.v0.f9445d, false);
    }

    public final boolean q() {
        AccessibilityManager accessibilityManager = this.V;
        if (accessibilityManager.isEnabled()) {
            List<AccessibilityServiceInfo> list = this.X;
            if (list == null) {
                list = accessibilityManager.getEnabledAccessibilityServiceList(-1);
                this.X = list;
            }
            if (!list.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r(x3.f0 f0Var) {
        if (this.f9867l0.add(f0Var)) {
            this.f9868m0.r(c8.a0.f1343a);
        }
    }

    public final int v(int i10) {
        if (i10 == this.S.getSemanticsOwner().a().f3669g) {
            return -1;
        }
        return i10;
    }

    public final void w(f4.r rVar, d2 d2Var) {
        int[] iArr = y0.m.f9590a;
        y0.x xVar = new y0.x();
        List j7 = f4.r.j(4, rVar);
        x3.f0 f0Var = rVar.f3666c;
        int size = j7.size();
        for (int i10 = 0; i10 < size; i10++) {
            f4.r rVar2 = (f4.r) j7.get(i10);
            y0.k n9 = n();
            int i11 = rVar2.f3669g;
            if (n9.a(i11)) {
                if (!d2Var.f9690b.b(i11)) {
                    r(f0Var);
                    return;
                }
                xVar.a(i11);
            }
        }
        y0.x xVar2 = d2Var.f9690b;
        int[] iArr2 = xVar2.f9616b;
        long[] jArr = xVar2.f9615a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j9 = jArr[i12];
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j9) < 128 && !xVar.b(iArr2[(i12 << 3) + i14])) {
                            r(f0Var);
                            return;
                        }
                        j9 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                }
                if (i12 == length) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        List j10 = f4.r.j(4, rVar);
        int size2 = j10.size();
        for (int i15 = 0; i15 < size2; i15++) {
            f4.r rVar3 = (f4.r) j10.get(i15);
            d2 d2Var2 = (d2) this.f9877w0.b(rVar3.f3669g);
            if (d2Var2 != null && n().a(rVar3.f3669g)) {
                w(rVar3, d2Var2);
            }
        }
    }

    public final boolean x(AccessibilityEvent accessibilityEvent) {
        if (!q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f9860e0 = true;
        }
        try {
            return ((Boolean) this.U.g(accessibilityEvent)).booleanValue();
        } finally {
            this.f9860e0 = false;
        }
    }

    public final boolean y(int i10, int i11, Integer num, List list) {
        if (i10 != Integer.MIN_VALUE && q()) {
            AccessibilityEvent j7 = j(i10, i11);
            if (num != null) {
                j7.setContentChangeTypes(num.intValue());
            }
            if (list != null) {
                j7.setContentDescription(w4.a.a(list, ",", null, 62));
            }
            return x(j7);
        }
        return false;
    }
}
