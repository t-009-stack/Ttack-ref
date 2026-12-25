package t6;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import androidx.camera.camera2.internal.compat.quirk.UseTorchAsFlashQuirk;
import b1.z;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.i1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import org.maplibre.android.log.Logger;
import z.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements p, h8.g, za.c {
    public static e Q;
    public final /* synthetic */ int P;

    public /* synthetic */ e(int i10) {
        this.P = i10;
    }

    public static final float a(float f10, float[] fArr, float[] fArr2) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float abs = Math.abs(f10);
        float signum = Math.signum(f10);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            return signum * fArr2[binarySearch];
        }
        int i10 = -(binarySearch + 1);
        int i11 = i10 - 1;
        if (i11 >= fArr.length - 1) {
            float f16 = fArr[fArr.length - 1];
            float f17 = fArr2[fArr.length - 1];
            if (f16 == 0.0f) {
                return 0.0f;
            }
            return (f17 / f16) * f10;
        }
        if (i11 == -1) {
            float f18 = fArr[0];
            f13 = fArr2[0];
            f14 = f18;
            f12 = 0.0f;
            f11 = 0.0f;
        } else {
            float f19 = fArr[i11];
            float f20 = fArr[i10];
            f11 = fArr2[i11];
            f12 = f19;
            f13 = fArr2[i10];
            f14 = f20;
        }
        if (f12 == f14) {
            f15 = 0.0f;
        } else {
            f15 = (abs - f12) / (f14 - f12);
        }
        return (((f13 - f11) * Math.max(0.0f, Math.min(1.0f, f15))) + f11) * signum;
    }

    @Override // t6.p
    public Object A() {
        switch (this.P) {
            case 0:
                return new TreeSet();
            case BuildConfig.VERSION_CODE /* 1 */:
                return new LinkedHashSet();
            case Logger.VERBOSE /* 2 */:
                return new ArrayDeque();
            case Logger.DEBUG /* 3 */:
                return new ArrayList();
            case Logger.INFO /* 4 */:
                return new ConcurrentSkipListMap();
            case 5:
                return new ConcurrentHashMap();
            case 6:
                return new TreeMap();
            case 7:
                return new LinkedHashMap();
            default:
                return new n(true);
        }
    }

    public String toString() {
        switch (this.P) {
            case 18:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    public e(i1 i1Var) {
        this.P = 17;
        i1Var.g(UseTorchAsFlashQuirk.class);
    }

    public e(Context context, z zVar) {
        this.P = 12;
        s8.j.f("context", context);
        ViewConfiguration.get(context).getScaledTouchSlop();
        new GestureDetector(context, new gb.p(1, this));
    }

    public e(r0 r0Var) {
        this.P = 19;
    }
}
