package b;

import android.content.Intent;
import android.content.IntentSender;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ j(Object obj, int i10, Object obj2, int i11) {
        this.P = i11;
        this.Q = obj;
        this.R = i10;
        this.S = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar;
        switch (this.P) {
            case 0:
                k kVar = (k) this.Q;
                Object obj = ((g.a) this.S).f3743a;
                String str = (String) kVar.f531a.get(Integer.valueOf(this.R));
                if (str != null) {
                    f.d dVar = (f.d) kVar.e.get(str);
                    if (dVar != null) {
                        yVar = dVar.f3116a;
                    } else {
                        yVar = null;
                    }
                    if (yVar == null) {
                        kVar.f536g.remove(str);
                        kVar.f535f.put(str, obj);
                        return;
                    } else {
                        y yVar2 = dVar.f3116a;
                        if (kVar.f534d.remove(str)) {
                            yVar2.e(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((k) this.Q).a(this.R, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.S));
                return;
            case Logger.VERBOSE /* 2 */:
                ((d6.d) ((d6.a) this.Q).R).u(this.R, this.S);
                return;
            case Logger.DEBUG /* 3 */:
                ((f0.n) this.Q).c(this.R, (e0.g) this.S);
                return;
            default:
                ((f0.n) this.Q).b(this.R, (f0.t) this.S);
                return;
        }
    }
}
