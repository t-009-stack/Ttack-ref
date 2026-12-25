package y4;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends b.n {
    public r8.a T;
    public t U;
    public final View V;
    public final s W;
    public boolean X;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public u(r8.a r5, y4.t r6, android.view.View r7, u4.m r8, u4.c r9, java.util.UUID r10) {
        /*
            r4 = this;
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r7.getContext()
            boolean r2 = r6.e
            if (r2 == 0) goto Le
            r2 = 2131689633(0x7f0f00a1, float:1.9008287E38)
            goto L11
        Le:
            r2 = 2131689636(0x7f0f00a4, float:1.9008293E38)
        L11:
            r0.<init>(r1, r2)
            r4.<init>(r0)
            r4.T = r5
            r4.U = r6
            r4.V = r7
            r5 = 8
            float r5 = (float) r5
            android.view.Window r6 = r4.getWindow()
            if (r6 == 0) goto Lea
            r0 = 1
            r6.requestFeature(r0)
            r0 = 17170445(0x106000d, float:2.461195E-38)
            r6.setBackgroundDrawableResource(r0)
            y4.t r0 = r4.U
            boolean r0 = r0.e
            f2.e.O(r6, r0)
            r0 = 17
            r6.setGravity(r0)
            y4.t r0 = r4.U
            boolean r0 = r0.e
            r1 = 0
            if (r0 != 0) goto L63
            r0 = 65792(0x10100, float:9.2194E-41)
            r6.addFlags(r0)
            android.view.WindowManager$LayoutParams r0 = r6.getAttributes()
            int r2 = android.os.Build.VERSION.SDK_INT
            y4.n r3 = y4.n.f9888a
            r3.a(r0)
            r3 = 30
            if (r2 < r3) goto L60
            y4.o r2 = y4.o.f9889a
            r2.b(r0, r1)
            r2.c(r0, r1)
        L60:
            r6.setAttributes(r0)
        L63:
            y4.s r0 = new y4.s
            android.content.Context r2 = r4.getContext()
            r0.<init>(r2, r6)
            y4.t r2 = r4.U
            java.lang.String r2 = r2.f9902f
            r4.setTitle(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Dialog:"
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            r2 = 2131296340(0x7f090054, float:1.8210594E38)
            r0.setTag(r2, r10)
            r0.setClipChildren(r1)
            float r5 = r9.z(r5)
            r0.setElevation(r5)
            h2.t3 r5 = new h2.t3
            r9 = 2
            r5.<init>(r9)
            r0.setOutlineProvider(r5)
            r4.W = r0
            android.view.View r5 = r6.getDecorView()
            boolean r6 = r5 instanceof android.view.ViewGroup
            if (r6 == 0) goto La7
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            goto La8
        La7:
            r5 = 0
        La8:
            if (r5 == 0) goto Lad
            f(r5)
        Lad:
            r4.setContentView(r0)
            androidx.lifecycle.t r5 = androidx.lifecycle.m0.d(r7)
            androidx.lifecycle.m0.g(r0, r5)
            androidx.lifecycle.w0 r5 = androidx.lifecycle.m0.e(r7)
            r6 = 2131296492(0x7f0900ec, float:1.8210902E38)
            r0.setTag(r6, r5)
            e6.e r5 = d8.h0.e(r7)
            r6 = 2131296491(0x7f0900eb, float:1.82109E38)
            r0.setTag(r6, r5)
            r8.a r5 = r4.T
            y4.t r6 = r4.U
            r4.h(r5, r6, r8)
            b.b0 r5 = r4.a()
            y4.a r6 = new y4.a
            r7 = 1
            r6.<init>(r4, r7)
            java.lang.String r7 = "<this>"
            s8.j.f(r7, r5)
            b.c0 r7 = new b.c0
            r7.<init>(r6)
            r5.a(r4, r7)
            return
        Lea:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Dialog has no window"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.u.<init>(r8.a, y4.t, android.view.View, u4.m, u4.c, java.util.UUID):void");
    }

    public static final void f(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        viewGroup.setClipChildren(false);
        if (!(viewGroup instanceof s)) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) childAt;
                } else {
                    viewGroup2 = null;
                }
                if (viewGroup2 != null) {
                    f(viewGroup2);
                }
            }
        }
    }

    public final void h(r8.a aVar, t tVar, u4.m mVar) {
        int i10;
        int i11;
        boolean z3;
        int i12;
        this.T = aVar;
        this.U = tVar;
        a0 a0Var = tVar.f9900c;
        boolean b10 = l.b(this.V);
        int ordinal = a0Var.ordinal();
        int i13 = 0;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    b10 = false;
                } else {
                    throw new RuntimeException();
                }
            } else {
                b10 = true;
            }
        }
        Window window = getWindow();
        s8.j.c(window);
        if (b10) {
            i10 = 8192;
        } else {
            i10 = -8193;
        }
        window.setFlags(i10, 8192);
        int ordinal2 = mVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                i11 = 1;
            } else {
                throw new RuntimeException();
            }
        } else {
            i11 = 0;
        }
        s sVar = this.W;
        sVar.setLayoutDirection(i11);
        boolean z10 = tVar.e;
        boolean z11 = tVar.f9901d;
        Window window2 = sVar.f9892a0;
        if (sVar.f9896e0 && z11 == sVar.f9894c0 && z10 == sVar.f9895d0) {
            z3 = false;
        } else {
            z3 = true;
        }
        sVar.f9894c0 = z11;
        sVar.f9895d0 = z10;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (z11) {
                i12 = -2;
            } else {
                i12 = -1;
            }
            if (i12 != attributes.width || !sVar.f9896e0) {
                window2.setLayout(i12, -2);
                sVar.f9896e0 = true;
            }
        }
        setCanceledOnTouchOutside(tVar.f9899b);
        Window window3 = getWindow();
        if (window3 != null) {
            if (!z10) {
                if (Build.VERSION.SDK_INT < 31) {
                    i13 = 16;
                } else {
                    i13 = 48;
                }
            }
            window3.setSoftInputMode(i13);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.U.f9898a && keyEvent.isTracking() && !keyEvent.isCanceled() && i10 == 111) {
            this.T.a();
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        if (r5 <= r1) goto L35;
     */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = super.onTouchEvent(r10)
            y4.t r1 = r9.U
            boolean r1 = r1.f9899b
            r2 = 3
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L8b
            y4.s r1 = r9.W
            r1.getClass()
            float r5 = r10.getX()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            float r5 = r10.getY()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            android.view.View r5 = r1.getChildAt(r3)
            if (r5 != 0) goto L39
            goto L6e
        L39:
            int r6 = r1.getLeft()
            int r7 = r5.getLeft()
            int r7 = r7 + r6
            int r6 = r5.getWidth()
            int r6 = r6 + r7
            int r1 = r1.getTop()
            int r8 = r5.getTop()
            int r8 = r8 + r1
            int r1 = r5.getHeight()
            int r1 = r1 + r8
            float r5 = r10.getX()
            int r5 = u8.b.I(r5)
            if (r7 > r5) goto L6e
            if (r5 > r6) goto L6e
            float r5 = r10.getY()
            int r5 = u8.b.I(r5)
            if (r8 > r5) goto L6e
            if (r5 > r1) goto L6e
            goto L8b
        L6e:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L88
            if (r10 == r4) goto L7c
            if (r10 == r2) goto L79
            goto L95
        L79:
            r9.X = r3
            return r0
        L7c:
            boolean r10 = r9.X
            if (r10 == 0) goto L95
            r8.a r10 = r9.T
            r10.a()
            r9.X = r3
            return r4
        L88:
            r9.X = r4
            return r4
        L8b:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L96
            if (r10 == r4) goto L96
            if (r10 == r2) goto L96
        L95:
            return r0
        L96:
            r9.X = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.u.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
