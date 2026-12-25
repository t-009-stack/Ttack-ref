package j1;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements g, i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4963a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4964b;

    public f(int i10) {
        this.f4963a = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f4964b = 0;
                return;
            case Logger.VERBOSE /* 2 */:
                this.f4964b = 0;
                return;
            case Logger.DEBUG /* 3 */:
                this.f4964b = 0;
                return;
            default:
                this.f4964b = 0;
                return;
        }
    }

    @Override // j1.g, j1.i
    public final float a() {
        switch (this.f4963a) {
            case 0:
                return this.f4964b;
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.f4964b;
            case Logger.VERBOSE /* 2 */:
                return this.f4964b;
            default:
                return this.f4964b;
        }
    }

    @Override // j1.g
    public final void b(u4.c cVar, int i10, int[] iArr, u4.m mVar, int[] iArr2) {
        switch (this.f4963a) {
            case 0:
                if (mVar == u4.m.P) {
                    j.a(i10, iArr, iArr2, false);
                    return;
                } else {
                    j.a(i10, iArr, iArr2, true);
                    return;
                }
            case BuildConfig.VERSION_CODE /* 1 */:
                if (mVar == u4.m.P) {
                    j.d(i10, iArr, iArr2, false);
                    return;
                } else {
                    j.d(i10, iArr, iArr2, true);
                    return;
                }
            case Logger.VERBOSE /* 2 */:
                if (mVar == u4.m.P) {
                    j.e(i10, iArr, iArr2, false);
                    return;
                } else {
                    j.e(i10, iArr, iArr2, true);
                    return;
                }
            default:
                if (mVar == u4.m.P) {
                    j.f(i10, iArr, iArr2, false);
                    return;
                } else {
                    j.f(i10, iArr, iArr2, true);
                    return;
                }
        }
    }

    @Override // j1.i
    public final void c(u4.c cVar, int i10, int[] iArr, int[] iArr2) {
        switch (this.f4963a) {
            case 0:
                j.a(i10, iArr, iArr2, false);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                j.d(i10, iArr, iArr2, false);
                return;
            case Logger.VERBOSE /* 2 */:
                j.e(i10, iArr, iArr2, false);
                return;
            default:
                j.f(i10, iArr, iArr2, false);
                return;
        }
    }

    public final String toString() {
        switch (this.f4963a) {
            case 0:
                return "Arrangement#Center";
            case BuildConfig.VERSION_CODE /* 1 */:
                return "Arrangement#SpaceAround";
            case Logger.VERBOSE /* 2 */:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
