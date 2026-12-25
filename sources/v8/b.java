package v8;

import java.util.Random;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends a {
    public final h0.b R = new h0.b(1);

    @Override // v8.a
    public final Random f() {
        Object obj = this.R.get();
        j.e("get(...)", obj);
        return (Random) obj;
    }
}
