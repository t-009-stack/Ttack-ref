package b2;

import a1.p1;
import android.R;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import d2.v1;
import i4.k0;
import i4.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;
import s1.f0;
import s1.h1;
import s1.q0;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final p1 f718a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f719b;

    /* renamed from: c, reason: collision with root package name */
    public final q0 f720c;

    /* renamed from: d, reason: collision with root package name */
    public final v1 f721d;
    public final l2 e;

    /* renamed from: f, reason: collision with root package name */
    public int f722f;

    /* renamed from: g, reason: collision with root package name */
    public n4.v f723g;

    /* renamed from: h, reason: collision with root package name */
    public int f724h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f725i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f726j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public boolean f727k = true;

    public a0(n4.v vVar, p1 p1Var, boolean z3, q0 q0Var, v1 v1Var, l2 l2Var) {
        this.f718a = p1Var;
        this.f719b = z3;
        this.f720c = q0Var;
        this.f721d = v1Var;
        this.e = l2Var;
        this.f723g = vVar;
    }

    public final void a(n4.g gVar) {
        this.f722f++;
        try {
            this.f726j.add(gVar);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i10 = this.f722f - 1;
        this.f722f = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.f726j;
            if (!arrayList.isEmpty()) {
                ((z) this.f718a.Q).f779c.g(d8.o.I0(arrayList));
                arrayList.clear();
            }
        }
        if (this.f722f > 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z3 = this.f727k;
        if (z3) {
            this.f722f++;
            return true;
        }
        return z3;
    }

    public final void c(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        boolean z3 = this.f727k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f726j.clear();
        this.f722f = 0;
        this.f727k = false;
        ArrayList arrayList = ((z) this.f718a.Q).f785j;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (s8.j.b(((WeakReference) arrayList.get(i10)).get(), this)) {
                arrayList.remove(i10);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z3 = this.f727k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z3 = this.f727k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z3 = this.f727k;
        if (z3) {
            return this.f719b;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        boolean z3 = this.f727k;
        if (z3) {
            a(new n4.a(String.valueOf(charSequence), i10));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        boolean z3 = this.f727k;
        if (z3) {
            a(new n4.e(i10, i11));
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z3 = this.f727k;
        if (z3) {
            a(new n4.f(i10, i11));
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, n4.g] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z3 = this.f727k;
        if (z3) {
            a(new Object());
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        n4.v vVar = this.f723g;
        return TextUtils.getCapsMode(vVar.f6871a.Q, o0.f(vVar.f6872b), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z3 = true;
        int i11 = 0;
        if ((i10 & 1) == 0) {
            z3 = false;
        }
        this.f725i = z3;
        if (z3) {
            if (extractedTextRequest != null) {
                i11 = extractedTextRequest.token;
            }
            this.f724h = i11;
        }
        return v.d(this.f723g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        if (o0.c(this.f723g.f6872b)) {
            return null;
        }
        return f2.a.p(this.f723g).Q;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        return f2.a.t(this.f723g, i10).Q;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        return f2.a.u(this.f723g, i10).Q;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        boolean z3 = this.f727k;
        if (z3) {
            z3 = false;
            switch (i10) {
                case R.id.selectAll:
                    a(new n4.u(0, this.f723g.f6871a.Q.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i10) {
        int i11;
        boolean z3 = this.f727k;
        if (z3) {
            z3 = true;
            if (i10 != 0) {
                switch (i10) {
                    case Logger.VERBOSE /* 2 */:
                        i11 = 2;
                        break;
                    case Logger.DEBUG /* 3 */:
                        i11 = 3;
                        break;
                    case Logger.INFO /* 4 */:
                        i11 = 4;
                        break;
                    case 5:
                        i11 = 6;
                        break;
                    case 6:
                        i11 = 7;
                        break;
                    case 7:
                        i11 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i10);
                        break;
                }
                ((z) this.f718a.Q).f780d.g(new n4.i(i11));
            }
            i11 = 1;
            ((z) this.f718a.Q).f780d.g(new n4.i(i11));
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e0  */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, s8.s] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, s8.s] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r19, java.util.concurrent.Executor r20, java.util.function.IntConsumer r21) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.a0.performHandwritingGesture(android.view.inputmethod.HandwritingGesture, java.util.concurrent.Executor, java.util.function.IntConsumer):void");
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z3 = this.f727k;
        if (z3) {
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        q0 q0Var;
        i4.g gVar;
        i4.g gVar2;
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        int i10;
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity2;
        int i11;
        RectF deletionArea;
        int granularity3;
        int i12;
        RectF selectionArea;
        int granularity4;
        int i13;
        k0 k0Var;
        if (Build.VERSION.SDK_INT >= 34 && (q0Var = this.f720c) != null && (gVar = q0Var.f8402j) != null) {
            h1 d10 = q0Var.d();
            if (d10 != null && (k0Var = d10.f8323a.f4761a) != null) {
                gVar2 = k0Var.f4750a;
            } else {
                gVar2 = null;
            }
            if (gVar.equals(gVar2)) {
                boolean t3 = m.t(previewableHandwritingGesture);
                v1 v1Var = this.f721d;
                if (t3) {
                    SelectGesture n9 = m.n(previewableHandwritingGesture);
                    if (v1Var != null) {
                        selectionArea = n9.getSelectionArea();
                        e3.c A = f3.y.A(selectionArea);
                        granularity4 = n9.getGranularity();
                        if (granularity4 != 1) {
                            i13 = 0;
                        } else {
                            i13 = 1;
                        }
                        long i14 = v.i(q0Var, A, i13);
                        q0 q0Var2 = v1Var.f2766d;
                        if (q0Var2 != null) {
                            q0Var2.f(i14);
                        }
                        q0 q0Var3 = v1Var.f2766d;
                        if (q0Var3 != null) {
                            q0Var3.e(o0.f4776b);
                        }
                        if (!o0.c(i14)) {
                            v1Var.t(false);
                            v1Var.q(f0.P);
                        }
                    }
                } else if (p.v(previewableHandwritingGesture)) {
                    DeleteGesture o10 = p.o(previewableHandwritingGesture);
                    if (v1Var != null) {
                        deletionArea = o10.getDeletionArea();
                        e3.c A2 = f3.y.A(deletionArea);
                        granularity3 = o10.getGranularity();
                        if (granularity3 != 1) {
                            i12 = 0;
                        } else {
                            i12 = 1;
                        }
                        long i15 = v.i(q0Var, A2, i12);
                        q0 q0Var4 = v1Var.f2766d;
                        if (q0Var4 != null) {
                            q0Var4.e(i15);
                        }
                        q0 q0Var5 = v1Var.f2766d;
                        if (q0Var5 != null) {
                            q0Var5.f(o0.f4776b);
                        }
                        if (!o0.c(i15)) {
                            v1Var.t(false);
                            v1Var.q(f0.P);
                        }
                    }
                } else if (p.B(previewableHandwritingGesture)) {
                    SelectRangeGesture q8 = p.q(previewableHandwritingGesture);
                    if (v1Var != null) {
                        selectionStartArea = q8.getSelectionStartArea();
                        e3.c A3 = f3.y.A(selectionStartArea);
                        selectionEndArea = q8.getSelectionEndArea();
                        e3.c A4 = f3.y.A(selectionEndArea);
                        granularity2 = q8.getGranularity();
                        if (granularity2 != 1) {
                            i11 = 0;
                        } else {
                            i11 = 1;
                        }
                        long b10 = v.b(q0Var, A3, A4, i11);
                        q0 q0Var6 = v1Var.f2766d;
                        if (q0Var6 != null) {
                            q0Var6.f(b10);
                        }
                        q0 q0Var7 = v1Var.f2766d;
                        if (q0Var7 != null) {
                            q0Var7.e(o0.f4776b);
                        }
                        if (!o0.c(b10)) {
                            v1Var.t(false);
                            v1Var.q(f0.P);
                        }
                    }
                } else if (p.D(previewableHandwritingGesture)) {
                    DeleteRangeGesture p5 = p.p(previewableHandwritingGesture);
                    if (v1Var != null) {
                        deletionStartArea = p5.getDeletionStartArea();
                        e3.c A5 = f3.y.A(deletionStartArea);
                        deletionEndArea = p5.getDeletionEndArea();
                        e3.c A6 = f3.y.A(deletionEndArea);
                        granularity = p5.getGranularity();
                        if (granularity != 1) {
                            i10 = 0;
                        } else {
                            i10 = 1;
                        }
                        long b11 = v.b(q0Var, A5, A6, i10);
                        q0 q0Var8 = v1Var.f2766d;
                        if (q0Var8 != null) {
                            q0Var8.e(b11);
                        }
                        q0 q0Var9 = v1Var.f2766d;
                        if (q0Var9 != null) {
                            q0Var9.f(o0.f4776b);
                        }
                        if (!o0.c(b11)) {
                            v1Var.t(false);
                            v1Var.q(f0.P);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new q(0, v1Var));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z3) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestCursorUpdates(int r10) {
        /*
            r9 = this;
            boolean r0 = r9.f727k
            if (r0 == 0) goto L77
            r0 = r10 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r3 = r10 & 2
            if (r3 == 0) goto L13
            r3 = r2
            goto L14
        L13:
            r3 = r1
        L14:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L4d
            r5 = r10 & 16
            if (r5 == 0) goto L20
            r5 = r2
            goto L21
        L20:
            r5 = r1
        L21:
            r6 = r10 & 8
            if (r6 == 0) goto L27
            r6 = r2
            goto L28
        L27:
            r6 = r1
        L28:
            r7 = r10 & 4
            if (r7 == 0) goto L2e
            r7 = r2
            goto L2f
        L2e:
            r7 = r1
        L2f:
            r8 = 34
            if (r4 < r8) goto L38
            r10 = r10 & 32
            if (r10 == 0) goto L38
            r1 = r2
        L38:
            if (r5 != 0) goto L4a
            if (r6 != 0) goto L4a
            if (r7 != 0) goto L4a
            if (r1 != 0) goto L4a
            if (r4 < r8) goto L47
            r10 = r2
            r1 = r10
        L44:
            r5 = r1
        L45:
            r6 = r5
            goto L50
        L47:
            r10 = r1
            r1 = r2
            goto L44
        L4a:
            r10 = r1
            r1 = r7
            goto L50
        L4d:
            r10 = r1
            r5 = r2
            goto L45
        L50:
            a1.p1 r9 = r9.f718a
            java.lang.Object r9 = r9.Q
            b2.z r9 = (b2.z) r9
            b2.w r9 = r9.f788m
            java.lang.Object r4 = r9.f762c
            monitor-enter(r4)
            r9.f764f = r5     // Catch: java.lang.Throwable -> L6f
            r9.f765g = r6     // Catch: java.lang.Throwable -> L6f
            r9.f766h = r1     // Catch: java.lang.Throwable -> L6f
            r9.f767i = r10     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L71
            r9.e = r2     // Catch: java.lang.Throwable -> L6f
            n4.v r10 = r9.f768j     // Catch: java.lang.Throwable -> L6f
            if (r10 == 0) goto L71
            r9.a()     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r9 = move-exception
            goto L75
        L71:
            r9.f763d = r3     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r4)
            return r2
        L75:
            monitor-exit(r4)
            throw r9
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.a0.requestCursorUpdates(int):boolean");
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [c8.g, java.lang.Object] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z3 = this.f727k;
        if (z3) {
            ((BaseInputConnection) ((z) this.f718a.Q).f786k.getValue()).sendKeyEvent(keyEvent);
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        boolean z3 = this.f727k;
        if (z3) {
            a(new n4.s(i10, i11));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z3 = this.f727k;
        if (z3) {
            a(new n4.t(String.valueOf(charSequence), i10));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        boolean z3 = this.f727k;
        if (z3) {
            a(new n4.u(i10, i11));
            return true;
        }
        return z3;
    }
}
