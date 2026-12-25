package u0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ v P;

    public u(v vVar) {
        this.P = vVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        f2.c.q("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
        v vVar = this.P;
        vVar.f8660f = surfaceTexture;
        if (vVar.f8661g != null) {
            vVar.f8662h.getClass();
            f2.c.q("TextureViewImpl", "Surface invalidated " + vVar.f8662h);
            vVar.f8662h.f10510k.a();
            return;
        }
        vVar.h();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        v vVar = this.P;
        vVar.f8660f = null;
        z4.l lVar = vVar.f8661g;
        if (lVar != null) {
            l0.a aVar = new l0.a(23, this, surfaceTexture, false);
            lVar.a(new i0.h(0, lVar, aVar), vVar.e.getContext().getMainExecutor());
            vVar.f8664j = surfaceTexture;
            return false;
        }
        f2.c.q("TextureViewImpl", "SurfaceTexture about to be destroyed");
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        f2.c.q("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        z4.i iVar = (z4.i) this.P.f8665k.getAndSet(null);
        if (iVar != null) {
            iVar.a(null);
        }
    }
}
