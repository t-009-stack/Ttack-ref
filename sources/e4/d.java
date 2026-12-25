package e4;

import a1.p1;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import b2.q;
import d9.l1;
import d9.z;
import f3.y;
import f4.r;
import java.util.function.Consumer;
import k2.j1;
import u4.k;
import y3.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements ScrollCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final r f3054a;

    /* renamed from: b, reason: collision with root package name */
    public final k f3055b;

    /* renamed from: c, reason: collision with root package name */
    public final p1 f3056c;

    /* renamed from: d, reason: collision with root package name */
    public final t f3057d;
    public final i9.d e;

    /* renamed from: f, reason: collision with root package name */
    public final g f3058f;

    public d(r rVar, k kVar, i9.d dVar, p1 p1Var, t tVar) {
        this.f3054a = rVar;
        this.f3055b = kVar;
        this.f3056c = p1Var;
        this.f3057d = tVar;
        this.e = new i9.d(dVar.P.G(e.P));
        this.f3058f = new g(kVar.b(), new c(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        if (r10 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(e4.d r12, android.view.ScrollCaptureSession r13, u4.k r14, j8.c r15) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.d.a(e4.d, android.view.ScrollCaptureSession, u4.k, j8.c):java.lang.Object");
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        z.r(this.e, l1.Q, null, new b2.c(this, runnable, (h8.c) null, 19), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        d9.p1 r4 = z.r(this.e, null, null, new b1.f(this, scrollCaptureSession, rect, consumer, null, 14), 3);
        r4.m(new a1.h(7, cancellationSignal));
        cancellationSignal.setOnCancelListener(new q(1, r4));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(y.v(this.f3055b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f3058f.f3060b = 0.0f;
        ((j1) this.f3056c.Q).setValue(Boolean.TRUE);
        runnable.run();
    }
}
