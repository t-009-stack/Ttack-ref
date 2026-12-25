package b2;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import f3.d0;
import i4.f0;
import i4.l0;
import i4.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final d f760a;

    /* renamed from: b, reason: collision with root package name */
    public final s f761b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f763d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f764f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f765g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f766h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f767i;

    /* renamed from: j, reason: collision with root package name */
    public n4.v f768j;

    /* renamed from: k, reason: collision with root package name */
    public l0 f769k;

    /* renamed from: l, reason: collision with root package name */
    public n4.p f770l;

    /* renamed from: m, reason: collision with root package name */
    public e3.c f771m;

    /* renamed from: n, reason: collision with root package name */
    public e3.c f772n;

    /* renamed from: c, reason: collision with root package name */
    public final Object f762c = new Object();

    /* renamed from: o, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f773o = new CursorAnchorInfo.Builder();

    /* renamed from: p, reason: collision with root package name */
    public final float[] f774p = d0.a();

    /* renamed from: q, reason: collision with root package name */
    public final Matrix f775q = new Matrix();

    public w(d dVar, s sVar) {
        this.f760a = dVar;
        this.f761b = sVar;
    }

    public final void a() {
        CursorAnchorInfo.Builder builder;
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z3;
        int i15;
        s sVar = this.f761b;
        InputMethodManager l10 = sVar.l();
        View view = (View) sVar.Q;
        if (l10.isActive(view) && this.f768j != null && this.f770l != null && this.f769k != null && this.f771m != null && this.f772n != null) {
            float[] fArr = this.f774p;
            d0.d(fArr);
            v3.u uVar = (v3.u) this.f760a.W.f759g0.getValue();
            if (uVar != null) {
                if (!uVar.F()) {
                    uVar = null;
                }
                if (uVar != null) {
                    uVar.H(fArr);
                }
            }
            e3.c cVar = this.f772n;
            s8.j.c(cVar);
            float f10 = -cVar.f3042a;
            e3.c cVar2 = this.f772n;
            s8.j.c(cVar2);
            d0.f(fArr, f10, -cVar2.f3043b);
            Matrix matrix = this.f775q;
            f3.y.s(matrix, fArr);
            n4.v vVar = this.f768j;
            s8.j.c(vVar);
            long j7 = vVar.f6872b;
            n4.p pVar = this.f770l;
            s8.j.c(pVar);
            l0 l0Var = this.f769k;
            s8.j.c(l0Var);
            i4.p pVar2 = l0Var.f4762b;
            e3.c cVar3 = this.f771m;
            s8.j.c(cVar3);
            float f11 = cVar3.f3045d;
            float f12 = cVar3.f3043b;
            e3.c cVar4 = this.f772n;
            s8.j.c(cVar4);
            boolean z10 = this.f764f;
            boolean z11 = this.f765g;
            boolean z12 = this.f766h;
            boolean z13 = this.f767i;
            CursorAnchorInfo.Builder builder2 = this.f773o;
            builder2.reset();
            builder2.setMatrix(matrix);
            o0 o0Var = vVar.f6873c;
            int f13 = o0.f(j7);
            builder2.setSelectionRange(f13, o0.e(j7));
            if (z10 && f13 >= 0) {
                int y5 = pVar.y(f13);
                e3.c c10 = l0Var.c(y5);
                float k10 = f2.e.k(c10.f3042a, 0.0f, (int) (l0Var.f4763c >> 32));
                boolean f14 = v.f(cVar3, k10, c10.f3043b);
                boolean f15 = v.f(cVar3, k10, c10.f3045d);
                if (l0Var.a(y5) == t4.j.Q) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!f14 && !f15) {
                    i15 = 0;
                } else {
                    i15 = 1;
                }
                if (!f14 || !f15) {
                    i15 |= 2;
                }
                if (z3) {
                    i15 |= 4;
                }
                float f16 = c10.f3043b;
                float f17 = c10.f3045d;
                builder2.setInsertionMarkerLocation(k10, f16, f17, f17, i15);
                builder = builder2;
            } else {
                builder = builder2;
            }
            if (z11) {
                int i16 = -1;
                if (o0Var != null) {
                    i10 = o0.f(o0Var.f4778a);
                } else {
                    i10 = -1;
                }
                if (o0Var != null) {
                    i16 = o0.e(o0Var.f4778a);
                }
                if (i10 >= 0 && i10 < i16) {
                    builder.setComposingText(i10, vVar.f6871a.Q.subSequence(i10, i16));
                    int y10 = pVar.y(i10);
                    int y11 = pVar.y(i16);
                    float[] fArr2 = new float[(y11 - y10) * 4];
                    pVar2.a(f0.b(y10, y11), fArr2);
                    while (i10 < i16) {
                        int y12 = pVar.y(i10);
                        int i17 = (y12 - y10) * 4;
                        float f18 = fArr2[i17];
                        CursorAnchorInfo.Builder builder3 = builder;
                        float f19 = fArr2[i17 + 1];
                        int i18 = i16;
                        float f20 = fArr2[i17 + 2];
                        float f21 = fArr2[i17 + 3];
                        int i19 = y10;
                        if (cVar3.f3042a < f20) {
                            i11 = 1;
                        } else {
                            i11 = 0;
                        }
                        if (f18 < cVar3.f3044c) {
                            i12 = 1;
                        } else {
                            i12 = 0;
                        }
                        int i20 = i11 & i12;
                        if (f12 < f21) {
                            i13 = 1;
                        } else {
                            i13 = 0;
                        }
                        int i21 = i20 & i13;
                        if (f19 < f11) {
                            i14 = 1;
                        } else {
                            i14 = 0;
                        }
                        int i22 = i21 & i14;
                        if (!v.f(cVar3, f18, f19) || !v.f(cVar3, f20, f21)) {
                            i22 |= 2;
                        }
                        if (l0Var.a(y12) == t4.j.Q) {
                            i22 |= 4;
                        }
                        int i23 = i10;
                        builder3.addCharacterBounds(i23, f18, f19, f20, f21, i22);
                        builder = builder3;
                        i10 = i23 + 1;
                        i16 = i18;
                        y10 = i19;
                    }
                }
            }
            int i24 = Build.VERSION.SDK_INT;
            if (i24 >= 33 && z12) {
                editorBounds = b.b.l().setEditorBounds(f3.y.w(cVar4));
                handwritingBounds = editorBounds.setHandwritingBounds(f3.y.w(cVar4));
                build = handwritingBounds.build();
                builder.setEditorBoundsInfo(build);
            }
            if (i24 >= 34 && z13 && !cVar3.g()) {
                int i25 = pVar2.f4783f - 1;
                if (i25 < 0) {
                    i25 = 0;
                }
                int l11 = f2.e.l(pVar2.e(f12), 0, i25);
                int l12 = f2.e.l(pVar2.e(f11), 0, i25);
                if (l11 <= l12) {
                    while (true) {
                        builder.addVisibleLineBounds(l0Var.f(l11), pVar2.f(l11), l0Var.g(l11), pVar2.b(l11));
                        if (l11 == l12) {
                            break;
                        } else {
                            l11++;
                        }
                    }
                }
            }
            sVar.l().updateCursorAnchorInfo(view, builder.build());
            this.e = false;
        }
    }
}
