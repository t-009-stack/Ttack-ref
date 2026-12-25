package b2;

import com.github.luben.zstd.BuildConfig;
import f0.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.IntConsumer;
import org.maplibre.android.log.Logger;
import s.k1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ g(Object obj, int i10, int i11) {
        this.P = i11;
        this.R = obj;
        this.Q = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                ((IntConsumer) this.R).accept(this.Q);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((d5.b) this.R).g(this.Q);
                return;
            case Logger.VERBOSE /* 2 */:
                ((f0.n) this.R).a(this.Q);
                return;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.R;
                int i10 = this.Q;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    k1 k1Var = (k1) it.next();
                    if (i10 == 5) {
                        synchronized (k1Var.f8171o) {
                            try {
                                if (k1Var.l() && k1Var.f8172p != null) {
                                    k1Var.k("Close DeferrableSurfaces for CameraDevice error.");
                                    ArrayList arrayList = k1Var.f8172p;
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ((w0) obj).a();
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        k1Var.getClass();
                    }
                }
                return;
        }
    }
}
