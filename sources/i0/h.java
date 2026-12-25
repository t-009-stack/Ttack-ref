package i0;

import a1.p1;
import android.graphics.Typeface;
import androidx.appcompat.widget.ActionMenuView;
import com.github.luben.zstd.BuildConfig;
import d9.v0;
import d9.z;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import m.t;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements Runnable {
    public final /* synthetic */ int P;
    public Object Q;
    public final Object R;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [i0.b] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                c cVar = (c) this.R;
                try {
                    cVar.x(i.a((Future) this.Q));
                    return;
                } catch (Error | RuntimeException e) {
                    cVar.v(e);
                    return;
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    if (cause == null) {
                        cVar.v(e10);
                        return;
                    } else {
                        cVar.v(cause);
                        return;
                    }
                }
            case BuildConfig.VERSION_CODE /* 1 */:
                ((d9.k) this.R).E((v0) this.Q);
                return;
            case Logger.VERBOSE /* 2 */:
                try {
                    try {
                        b bVar = (b) this.R;
                        Object b10 = i.b((q6.a) this.Q);
                        z4.i iVar = bVar.Q;
                        if (iVar != null) {
                            iVar.a(b10);
                        }
                    } catch (CancellationException unused) {
                        ((b) this.R).cancel(false);
                    } catch (ExecutionException e11) {
                        b bVar2 = (b) this.R;
                        Throwable cause2 = e11.getCause();
                        z4.i iVar2 = bVar2.Q;
                        if (iVar2 != null) {
                            iVar2.b(cause2);
                        }
                    }
                    return;
                } finally {
                    ((b) this.R).V = null;
                }
            case Logger.DEBUG /* 3 */:
                p1 p1Var = (p1) this.Q;
                Typeface typeface = (Typeface) this.R;
                d5.b bVar3 = (d5.b) p1Var.Q;
                if (bVar3 != null) {
                    bVar3.h(typeface);
                    return;
                }
                return;
            case Logger.INFO /* 4 */:
                ((i5.f) this.Q).accept(this.R);
                return;
            case 5:
                int i10 = 0;
                while (true) {
                    try {
                        ((Runnable) this.Q).run();
                    } catch (Throwable th) {
                        try {
                            z.n(h8.i.P, th);
                        } catch (Throwable th2) {
                            i9.h hVar = (i9.h) this.R;
                            synchronized (hVar.V) {
                                i9.h.W.decrementAndGet(hVar);
                                throw th2;
                            }
                        }
                    }
                    Runnable M = ((i9.h) this.R).M();
                    if (M != null) {
                        this.Q = M;
                        i10++;
                        if (i10 >= 16) {
                            i9.h hVar2 = (i9.h) this.R;
                            if (i9.b.j(hVar2.S, hVar2)) {
                                i9.h hVar3 = (i9.h) this.R;
                                i9.b.i(hVar3.S, hVar3, this);
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
            case 6:
                m.f fVar = (m.f) this.Q;
                m.i iVar3 = (m.i) this.R;
                ActionMenuView actionMenuView = iVar3.V;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    if (!fVar.b()) {
                        if (fVar.e != null) {
                            fVar.d(0, 0, false, false);
                        }
                    }
                    iVar3.f6368g0 = fVar;
                }
                iVar3.f6370i0 = null;
                return;
            default:
                t tVar = (t) ((WeakReference) this.Q).get();
                if (tVar != null) {
                    Typeface typeface2 = (Typeface) this.R;
                    if (tVar.f6446m) {
                        tVar.f6435a.setTypeface(typeface2);
                        tVar.f6445l = typeface2;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public String toString() {
        switch (this.P) {
            case 0:
                return h.class.getSimpleName() + "," + ((c) this.R);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h(int i10, Object obj, Object obj2, boolean z3) {
        this.P = i10;
        this.R = obj;
        this.Q = obj2;
    }
}
