package y3;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements ViewTranslationCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f9675a = new Object();

    public final boolean onClearTranslation(View view) {
        r8.a aVar;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        a3.h contentCaptureManager$ui = ((t) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.U = a3.b.P;
        y0.k c10 = contentCaptureManager$ui.c();
        Object[] objArr = c10.f9586c;
        long[] jArr = c10.f9584a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            y0.h0 h0Var = ((f4.s) objArr[(i10 << 3) + i12]).f3670a.f3667d.P;
                            Object g5 = h0Var.g(f4.v.D);
                            Object obj = null;
                            if (g5 == null) {
                                g5 = null;
                            }
                            if (g5 != null) {
                                Object g10 = h0Var.g(f4.m.f3649n);
                                if (g10 != null) {
                                    obj = g10;
                                }
                                f4.a aVar2 = (f4.a) obj;
                                if (aVar2 != null && (aVar = (r8.a) aVar2.f3605b) != null) {
                                }
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return true;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return true;
                }
            }
        } else {
            return true;
        }
    }

    public final boolean onHideTranslation(View view) {
        r8.c cVar;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        a3.h contentCaptureManager$ui = ((t) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.U = a3.b.P;
        y0.k c10 = contentCaptureManager$ui.c();
        Object[] objArr = c10.f9586c;
        long[] jArr = c10.f9584a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            y0.h0 h0Var = ((f4.s) objArr[(i10 << 3) + i12]).f3670a.f3667d.P;
                            Object g5 = h0Var.g(f4.v.D);
                            Object obj = null;
                            if (g5 == null) {
                                g5 = null;
                            }
                            if (s8.j.b(g5, Boolean.TRUE)) {
                                Object g10 = h0Var.g(f4.m.f3648m);
                                if (g10 != null) {
                                    obj = g10;
                                }
                                f4.a aVar = (f4.a) obj;
                                if (aVar != null && (cVar = (r8.c) aVar.f3605b) != null) {
                                }
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return true;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return true;
                }
            }
        } else {
            return true;
        }
    }

    public final boolean onShowTranslation(View view) {
        r8.c cVar;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        a3.h contentCaptureManager$ui = ((t) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.U = a3.b.Q;
        y0.k c10 = contentCaptureManager$ui.c();
        Object[] objArr = c10.f9586c;
        long[] jArr = c10.f9584a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            y0.h0 h0Var = ((f4.s) objArr[(i10 << 3) + i12]).f3670a.f3667d.P;
                            Object g5 = h0Var.g(f4.v.D);
                            Object obj = null;
                            if (g5 == null) {
                                g5 = null;
                            }
                            if (s8.j.b(g5, Boolean.FALSE)) {
                                Object g10 = h0Var.g(f4.m.f3648m);
                                if (g10 != null) {
                                    obj = g10;
                                }
                                f4.a aVar = (f4.a) obj;
                                if (aVar != null && (cVar = (r8.c) aVar.f3605b) != null) {
                                }
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return true;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return true;
                }
            }
        } else {
            return true;
        }
    }
}
