package a7;

import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends Exception {
    public final /* synthetic */ int P;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(String str, int i10) {
        super(str);
        this.P = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(String str, Throwable th) {
        super(str, th);
        this.P = 5;
    }
}
