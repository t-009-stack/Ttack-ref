package org.maplibre.android.maps;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class RenderingStats {
    private Map<SourceLayerID, List<FeatureInfo>> renderedFeatures;
    public double encodingTime = 0.0d;
    public double renderingTime = 0.0d;
    public int numFrames = 0;
    public int numDrawCalls = 0;
    public int totalDrawCalls = 0;
    public int numCreatedTextures = 0;
    public int numActiveTextures = 0;
    public int numTextureBindings = 0;
    public int numTextureUpdates = 0;
    public long textureUpdateBytes = 0;
    public long totalBuffers = 0;
    public long totalBufferObjs = 0;
    public long bufferUpdates = 0;
    public long bufferObjUpdates = 0;
    public long bufferUpdateBytes = 0;
    public int numBuffers = 0;
    public int numFrameBuffers = 0;
    public int numIndexBuffers = 0;
    public long indexUpdateBytes = 0;
    public int numVertexBuffers = 0;
    public long vertexUpdateBytes = 0;
    public int numUniformBuffers = 0;
    public int numUniformUpdates = 0;
    public long uniformUpdateBytes = 0;
    public int memTextures = 0;
    public int memBuffers = 0;
    public int memIndexBuffers = 0;
    public int memVertexBuffers = 0;
    public int memUniformBuffers = 0;
    public int stencilClears = 0;
    public int stencilUpdates = 0;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static class FeatureInfo {
        public final String featureID;
        public final NDCBound ndcBound;
        public final Set<TileID> tileIDs;

        public FeatureInfo(String str, NDCBound nDCBound, Set<TileID> set) {
            this.featureID = str;
            this.ndcBound = nDCBound;
            this.tileIDs = set;
        }
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static class NDCBound {
        public final double maxX;
        public final double maxY;
        public final double minX;
        public final double minY;

        public NDCBound(double d10, double d11, double d12, double d13) {
            this.minX = d10;
            this.maxX = d11;
            this.minY = d12;
            this.maxY = d13;
        }

        public double getMidX() {
            return (this.minX + this.maxX) / 2.0d;
        }

        public double getMidY() {
            return (this.minY + this.maxY) / 2.0d;
        }
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static class SourceLayerID {
        public final String layerID;
        public final String sourceID;

        public SourceLayerID(String str, String str2) {
            this.sourceID = str;
            this.layerID = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                SourceLayerID sourceLayerID = (SourceLayerID) obj;
                if (this.sourceID.equals(sourceLayerID.sourceID) && this.layerID.equals(sourceLayerID.layerID)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.layerID.hashCode() + (this.sourceID.hashCode() * 31);
        }

        public String toString() {
            return this.sourceID + '/' + this.layerID;
        }
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static class TileID {
        public final int overscaledZ;
        public final int wrap;

        /* renamed from: x, reason: collision with root package name */
        public final int f7313x;

        /* renamed from: y, reason: collision with root package name */
        public final int f7314y;

        /* renamed from: z, reason: collision with root package name */
        public final int f7315z;

        public TileID(int i10, int i11, int i12, int i13, int i14) {
            this.f7315z = i10;
            this.f7313x = i11;
            this.f7314y = i12;
            this.overscaledZ = i13;
            this.wrap = i14;
        }
    }

    public Map<SourceLayerID, List<FeatureInfo>> getRenderedFeatures() {
        return this.renderedFeatures;
    }
}
