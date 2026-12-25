package org.maplibre.android.maps.renderer.egl;

import javax.microedition.khronos.egl.EGLConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Comparable {
    public final b P;
    public final c Q;
    public final boolean R;
    public final int S;
    public final EGLConfig T;

    public a(b bVar, c cVar, boolean z3, int i10, EGLConfig eGLConfig) {
        this.P = bVar;
        this.Q = cVar;
        this.R = z3;
        this.S = i10;
        this.T = eGLConfig;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i10;
        int i11;
        int i12;
        a aVar = (a) obj;
        int i13 = this.P.value;
        int i14 = aVar.P.value;
        int i15 = 1;
        if (i13 < i14) {
            i10 = -1;
        } else if (i13 == i14) {
            i10 = 0;
        } else {
            i10 = 1;
        }
        if (i10 != 0) {
            return i10;
        }
        int i16 = this.Q.value;
        int i17 = aVar.Q.value;
        if (i16 < i17) {
            i11 = -1;
        } else if (i16 == i17) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        if (i11 != 0) {
            return i11;
        }
        boolean z3 = aVar.R;
        boolean z10 = this.R;
        if (z10 == z3) {
            i12 = 0;
        } else if (z10) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        if (i12 != 0) {
            return i12;
        }
        int i18 = aVar.S;
        int i19 = this.S;
        if (i19 < i18) {
            i15 = -1;
        } else if (i19 == i18) {
            i15 = 0;
        }
        if (i15 == 0) {
            return 0;
        }
        return i15;
    }
}
