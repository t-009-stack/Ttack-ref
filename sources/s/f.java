package s;

import android.os.Build;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int P;

    public /* synthetic */ f(int i10) {
        this.P = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                return;
            default:
                y0.d0 d0Var = y3.t.C1;
                synchronized (d0Var) {
                    try {
                        int i10 = 0;
                        if (Build.VERSION.SDK_INT < 30) {
                            Object[] objArr = d0Var.f9559a;
                            int i11 = d0Var.f9560b;
                            while (i10 < i11) {
                                y3.t tVar = (y3.t) objArr[i10];
                                boolean showLayoutBounds = tVar.getShowLayoutBounds();
                                Class cls = y3.t.f9787z1;
                                tVar.setShowLayoutBounds(y3.f0.j());
                                if (showLayoutBounds != tVar.getShowLayoutBounds()) {
                                    y3.t.j(tVar.getRoot());
                                }
                                i10++;
                            }
                        } else {
                            Object[] objArr2 = d0Var.f9559a;
                            int i12 = d0Var.f9560b;
                            while (i10 < i12) {
                                y3.t.j(((y3.t) objArr2[i10]).getRoot());
                                i10++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    private final void a() {
    }
}
