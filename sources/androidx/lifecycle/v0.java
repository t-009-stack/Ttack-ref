package androidx.lifecycle;

import androidx.sqlite.driver.bundled.BundledSQLiteConnectionKt;
import androidx.sqlite.driver.bundled.BundledSQLiteDriverKt;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f501a;

    public v0(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f501a = new LinkedHashMap();
                return;
            case Logger.VERBOSE /* 2 */:
                this.f501a = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.f501a = new LinkedHashMap();
                return;
        }
    }

    public i6.a a(int i10, String str) {
        long nativeOpen;
        s8.j.f("fileName", str);
        int i11 = i6.b.f4847a;
        nativeOpen = BundledSQLiteDriverKt.nativeOpen(str, i10);
        i6.a aVar = new i6.a(nativeOpen, 0);
        try {
            for (Map.Entry entry : this.f501a.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                s8.j.f("fileName", str2);
                if (!aVar.R) {
                    BundledSQLiteConnectionKt.nativeLoadExtension(aVar.Q, str2, str3);
                } else {
                    f2.e.R("connection is closed");
                    throw null;
                }
            }
            return aVar;
        } catch (Throwable th) {
            aVar.close();
            throw th;
        }
    }
}
