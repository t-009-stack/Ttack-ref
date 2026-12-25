package n0;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ j Q;

    public /* synthetic */ f(j jVar, int i10) {
        this.P = i10;
        this.Q = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                this.Q.a();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.b();
                return;
            default:
                j jVar = this.Q;
                l lVar = jVar.f6692r;
                if (lVar != null) {
                    lVar.g();
                }
                if (jVar.f6691q == null) {
                    z4.i iVar = jVar.f6690p;
                    iVar.f10613d = true;
                    z4.l lVar2 = iVar.f10611b;
                    if (lVar2 != null && lVar2.Q.cancel(true)) {
                        iVar.f10610a = null;
                        iVar.f10611b = null;
                        iVar.f10612c = null;
                    }
                }
                jVar.f6691q = null;
                return;
        }
    }
}
