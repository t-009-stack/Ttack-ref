package org.maplibre.android.maps;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@h.a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class Image {
    private final byte[] buffer;
    private final float[] content;
    private final int height;
    private final String name;
    private final float pixelRatio;
    private final boolean sdf;
    private final float[] stretchX;
    private final float[] stretchY;
    private final int width;

    public Image(byte[] bArr, float f10, String str, int i10, int i11, boolean z3) {
        this(bArr, f10, str, i10, i11, z3, null, null, null);
    }

    public Image(byte[] bArr, float f10, String str, int i10, int i11, boolean z3, float[] fArr, float[] fArr2, float[] fArr3) {
        this.buffer = bArr;
        this.pixelRatio = f10;
        this.name = str;
        this.width = i10;
        this.height = i11;
        this.sdf = z3;
        this.content = fArr3;
        this.stretchX = fArr;
        this.stretchY = fArr2;
    }
}
