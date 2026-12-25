package y7;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, int i10) {
        super(j.o("The map came in a form Hardtack can't read.", new String[0]), str, 4);
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                super(j.o("The map data is damaged.", new String[0]), str, 4);
                return;
            default:
                s8.j.f("detail", str);
                return;
        }
    }

    public a(RuntimeException runtimeException, String str) {
        super(j.o("The saved map has a problem: {0}", str), str, runtimeException);
    }

    public a() {
        super(j.o("There isn’t enough free space for this map.", new String[0]), (String) null, 6);
    }
}
