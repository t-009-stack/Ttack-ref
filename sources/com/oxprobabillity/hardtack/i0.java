package com.oxprobabillity.hardtack;

import java.io.ByteArrayInputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i0 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ byte[] Q;

    public /* synthetic */ i0(byte[] bArr, int i10) {
        this.P = i10;
        this.Q = bArr;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                return new ByteArrayInputStream(this.Q);
            default:
                return new ByteArrayInputStream(this.Q);
        }
    }
}
