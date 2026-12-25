package j0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import b1.i2;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements k5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4907a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4908b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4909c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f4907a = i10;
        this.f4908b = obj;
        this.f4909c = obj2;
    }

    @Override // k5.a
    public final void accept(Object obj) {
        switch (this.f4907a) {
            case 0:
                Surface surface = (Surface) this.f4908b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f4909c;
                surface.release();
                surfaceTexture.release();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                n0.d dVar = (n0.d) this.f4908b;
                n0.l lVar = (n0.l) this.f4909c;
                lVar.close();
                Surface surface2 = (Surface) dVar.f6685h.remove(lVar);
                if (surface2 != null) {
                    i2 i2Var = dVar.f6679a;
                    p0.i.d((AtomicBoolean) i2Var.R, true);
                    p0.i.c((Thread) i2Var.T);
                    i2Var.p(surface2, true);
                    return;
                }
                return;
            default:
                o0.e eVar = (o0.e) this.f4908b;
                n0.l lVar2 = (n0.l) this.f4909c;
                lVar2.close();
                Surface surface3 = (Surface) eVar.f6941h.remove(lVar2);
                if (surface3 != null) {
                    o0.c cVar = eVar.f6935a;
                    p0.i.d((AtomicBoolean) cVar.R, true);
                    p0.i.c((Thread) cVar.T);
                    cVar.p(surface3, true);
                    return;
                }
                return;
        }
    }
}
