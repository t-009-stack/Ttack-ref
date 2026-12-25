package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class rh extends j8.i implements r8.e {
    public l9.c T;
    public sh U;
    public int V;
    public int W;
    public int X;
    public final /* synthetic */ sh Y;
    public final /* synthetic */ int Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ int f2140a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh(sh shVar, int i10, int i11, h8.c cVar) {
        super(2, cVar);
        this.Y = shVar;
        this.Z = i10;
        this.f2140a0 = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((rh) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new rh(this.Y, this.Z, this.f2140a0, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        sh shVar;
        int i10;
        l9.c cVar;
        int i11;
        Bitmap createBitmap;
        i8.a aVar = i8.a.P;
        int i12 = this.X;
        if (i12 != 0) {
            if (i12 == 1) {
                i11 = this.W;
                i10 = this.V;
                shVar = this.U;
                cVar = this.T;
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            shVar = this.Y;
            l9.c cVar2 = shVar.R;
            this.T = cVar2;
            this.U = shVar;
            i10 = this.Z;
            this.V = i10;
            int i13 = this.f2140a0;
            this.W = i13;
            this.X = 1;
            if (cVar2.d(this) == aVar) {
                return aVar;
            }
            cVar = cVar2;
            i11 = i13;
        }
        try {
            if (shVar.T) {
                createBitmap = null;
            } else {
                PdfRenderer.Page openPage = shVar.Q.openPage(i10);
                try {
                    int l10 = f2.e.l(i11, 200, 3000);
                    createBitmap = Bitmap.createBitmap(l10, f2.e.l((int) ((l10 * openPage.getHeight()) / openPage.getWidth()), 1, 6000), Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(-1);
                    openPage.render(createBitmap, null, null, 1);
                    f2.g.q(openPage, null);
                } finally {
                }
            }
            return createBitmap;
        } finally {
            cVar.f(null);
        }
    }
}
