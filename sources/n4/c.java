package n4;

import a8.u0;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import i4.f0;
import i4.l0;
import i4.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final y3.t f6824a;

    /* renamed from: b, reason: collision with root package name */
    public final u0 f6825b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6827d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6828f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6829g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6830h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6831i;

    /* renamed from: j, reason: collision with root package name */
    public v f6832j;

    /* renamed from: k, reason: collision with root package name */
    public l0 f6833k;

    /* renamed from: l, reason: collision with root package name */
    public p f6834l;

    /* renamed from: n, reason: collision with root package name */
    public e3.c f6836n;

    /* renamed from: o, reason: collision with root package name */
    public e3.c f6837o;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6826c = new Object();

    /* renamed from: m, reason: collision with root package name */
    public r8.c f6835m = b.S;

    /* renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f6838p = new CursorAnchorInfo.Builder();

    /* renamed from: q, reason: collision with root package name */
    public final float[] f6839q = f3.d0.a();

    /* renamed from: r, reason: collision with root package name */
    public final Matrix f6840r = new Matrix();

    public c(y3.t tVar, u0 u0Var) {
        this.f6824a = tVar;
        this.f6825b = u0Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [c8.g, java.lang.Object] */
    public final void a() {
        View view;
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
        u0 u0Var = this.f6825b;
        ?? r22 = u0Var.Q;
        InputMethodManager inputMethodManager = (InputMethodManager) r22.getValue();
        View view2 = (View) u0Var.R;
        if (!inputMethodManager.isActive(view2)) {
            return;
        }
        r8.c cVar = this.f6835m;
        float[] fArr = this.f6839q;
        cVar.g(new f3.d0(fArr));
        this.f6824a.o(fArr);
        Matrix matrix = this.f6840r;
        f3.y.s(matrix, fArr);
        v vVar = this.f6832j;
        s8.j.c(vVar);
        long j7 = vVar.f6872b;
        p pVar = this.f6834l;
        s8.j.c(pVar);
        l0 l0Var = this.f6833k;
        s8.j.c(l0Var);
        i4.p pVar2 = l0Var.f4762b;
        e3.c cVar2 = this.f6836n;
        s8.j.c(cVar2);
        float f10 = cVar2.f3045d;
        float f11 = cVar2.f3043b;
        e3.c cVar3 = this.f6837o;
        s8.j.c(cVar3);
        boolean z10 = this.f6828f;
        boolean z11 = this.f6829g;
        boolean z12 = this.f6830h;
        boolean z13 = this.f6831i;
        CursorAnchorInfo.Builder builder2 = this.f6838p;
        builder2.reset();
        builder2.setMatrix(matrix);
        o0 o0Var = vVar.f6873c;
        int f12 = o0.f(j7);
        builder2.setSelectionRange(f12, o0.e(j7));
        if (z10 && f12 >= 0) {
            int y5 = pVar.y(f12);
            e3.c c10 = l0Var.c(y5);
            view = view2;
            float k10 = f2.e.k(c10.f3042a, 0.0f, (int) (l0Var.f4763c >> 32));
            boolean j9 = f2.f.j(cVar2, k10, c10.f3043b);
            boolean j10 = f2.f.j(cVar2, k10, c10.f3045d);
            if (l0Var.a(y5) == t4.j.Q) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!j9 && !j10) {
                i15 = 0;
            } else {
                i15 = 1;
            }
            if (!j9 || !j10) {
                i15 |= 2;
            }
            if (z3) {
                i15 |= 4;
            }
            float f13 = c10.f3043b;
            float f14 = c10.f3045d;
            builder2.setInsertionMarkerLocation(k10, f13, f14, f14, i15);
            builder = builder2;
        } else {
            view = view2;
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
                    float f15 = fArr2[i17];
                    float f16 = fArr2[i17 + 1];
                    CursorAnchorInfo.Builder builder3 = builder;
                    float f17 = fArr2[i17 + 2];
                    float f18 = fArr2[i17 + 3];
                    int i18 = i16;
                    if (cVar2.f3042a < f17) {
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    if (f15 < cVar2.f3044c) {
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                    int i19 = i11 & i12;
                    if (f11 < f18) {
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                    int i20 = i19 & i13;
                    if (f16 < f10) {
                        i14 = 1;
                    } else {
                        i14 = 0;
                    }
                    int i21 = i20 & i14;
                    if (!f2.f.j(cVar2, f15, f16) || !f2.f.j(cVar2, f17, f18)) {
                        i21 |= 2;
                    }
                    if (l0Var.a(y12) == t4.j.Q) {
                        i21 |= 4;
                    }
                    int i22 = i10;
                    builder3.addCharacterBounds(i22, f15, f16, f17, f18, i21);
                    builder = builder3;
                    i10 = i22 + 1;
                    i16 = i18;
                }
            }
        }
        int i23 = Build.VERSION.SDK_INT;
        if (i23 >= 33 && z12) {
            editorBounds = b.b.l().setEditorBounds(f3.y.w(cVar3));
            handwritingBounds = editorBounds.setHandwritingBounds(f3.y.w(cVar3));
            build = handwritingBounds.build();
            builder.setEditorBoundsInfo(build);
        }
        if (i23 >= 34 && z13 && !cVar2.g()) {
            int i24 = pVar2.f4783f - 1;
            if (i24 < 0) {
                i24 = 0;
            }
            int l10 = f2.e.l(pVar2.e(f11), 0, i24);
            int l11 = f2.e.l(pVar2.e(f10), 0, i24);
            if (l10 <= l11) {
                while (true) {
                    builder.addVisibleLineBounds(l0Var.f(l10), pVar2.f(l10), l0Var.g(l10), pVar2.b(l10));
                    if (l10 == l11) {
                        break;
                    } else {
                        l10++;
                    }
                }
            }
        }
        ((InputMethodManager) r22.getValue()).updateCursorAnchorInfo(view, builder.build());
        this.e = false;
    }
}
