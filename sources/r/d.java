package r;

import android.hardware.camera2.params.OutputConfiguration;
import android.media.ImageReader;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements AutoCloseable {
    public final OutputConfiguration P;
    public final ImageReader Q;

    public d(OutputConfiguration outputConfiguration, ImageReader imageReader) {
        this.P = outputConfiguration;
        this.Q = imageReader;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ImageReader imageReader = this.Q;
        if (imageReader != null) {
            imageReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (j.b(this.P, dVar.P) && j.b(this.Q, dVar.Q)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.P.hashCode() * 31;
        ImageReader imageReader = this.Q;
        if (imageReader == null) {
            hashCode = 0;
        } else {
            hashCode = imageReader.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "CloseableOutputConfiguration(value=" + this.P + ", backingImageReader=" + this.Q + ')';
    }
}
