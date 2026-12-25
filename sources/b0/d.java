package b0;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;
import f2.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {
    public static final a4.a Q;
    public static final d R;
    public static final d S;
    public static final d T;
    public static final d U;
    public static final d V;
    public static final /* synthetic */ d[] W;
    public final Class P;

    static {
        d dVar = new d("PREVIEW", 0, SurfaceHolder.class);
        R = dVar;
        d dVar2 = new d("IMAGE_CAPTURE", 1, null);
        S = dVar2;
        d dVar3 = new d("VIDEO_CAPTURE", 2, MediaCodec.class);
        T = dVar3;
        d dVar4 = new d("STREAM_SHARING", 3, SurfaceTexture.class);
        U = dVar4;
        d dVar5 = new d("UNDEFINED", 4, null);
        V = dVar5;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5};
        W = dVarArr;
        e.t(dVarArr);
        Q = new a4.a(13);
    }

    public d(String str, int i10, Class cls) {
        this.P = cls;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) W.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            return "Undefined";
                        }
                        throw new RuntimeException();
                    }
                    return "StreamSharing";
                }
                return "VideoCapture";
            }
            return "ImageCapture";
        }
        return "Preview";
    }
}
