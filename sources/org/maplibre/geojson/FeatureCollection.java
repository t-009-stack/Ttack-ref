package org.maplibre.geojson;

import com.github.luben.zstd.BuildConfig;
import h.a;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.maplibre.android.log.Logger;
import org.maplibre.geojson.gson.BoundingBoxTypeAdapter;
import org.maplibre.geojson.gson.GeoJsonAdapterFactory;
import r6.l;
import r6.m;
import r6.u;
import z6.b;
import z6.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class FeatureCollection implements GeoJson {
    private static final String TYPE = "FeatureCollection";

    @s6.a(BoundingBoxTypeAdapter.class)
    private final BoundingBox bbox;
    private final List<Feature> features;
    private final String type;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static final class GsonTypeAdapter extends u {
        private volatile u boundingBoxAdapter;
        private final l gson;
        private volatile u listFeatureAdapter;
        private volatile u stringAdapter;

        public GsonTypeAdapter(l lVar) {
            this.gson = lVar;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0030. Please report as an issue. */
        @Override // r6.u
        public FeatureCollection read(b bVar) throws IOException {
            String str = null;
            if (bVar.O() == 9) {
                bVar.K();
                return null;
            }
            bVar.e();
            BoundingBox boundingBox = null;
            List list = null;
            while (bVar.v()) {
                String I = bVar.I();
                if (bVar.O() == 9) {
                    bVar.K();
                } else {
                    I.getClass();
                    char c10 = 65535;
                    switch (I.hashCode()) {
                        case -290659267:
                            if (I.equals("features")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case 3017257:
                            if (I.equals("bbox")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 3575610:
                            if (I.equals("type")) {
                                c10 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            u uVar = this.listFeatureAdapter;
                            if (uVar == null) {
                                uVar = this.gson.c(y6.a.a(Feature.class));
                                this.listFeatureAdapter = uVar;
                            }
                            list = (List) uVar.read(bVar);
                            break;
                        case BuildConfig.VERSION_CODE /* 1 */:
                            u uVar2 = this.boundingBoxAdapter;
                            if (uVar2 == null) {
                                uVar2 = e2.a.n(this.gson, BoundingBox.class);
                                this.boundingBoxAdapter = uVar2;
                            }
                            boundingBox = (BoundingBox) uVar2.read(bVar);
                            break;
                        case Logger.VERBOSE /* 2 */:
                            u uVar3 = this.stringAdapter;
                            if (uVar3 == null) {
                                uVar3 = e2.a.n(this.gson, String.class);
                                this.stringAdapter = uVar3;
                            }
                            str = (String) uVar3.read(bVar);
                            break;
                        default:
                            bVar.U();
                            break;
                    }
                }
            }
            bVar.m();
            return new FeatureCollection(str, boundingBox, list);
        }

        @Override // r6.u
        public void write(c cVar, FeatureCollection featureCollection) throws IOException {
            if (featureCollection == null) {
                cVar.p();
                return;
            }
            cVar.g();
            cVar.n("type");
            if (featureCollection.type() == null) {
                cVar.p();
            } else {
                u uVar = this.stringAdapter;
                if (uVar == null) {
                    uVar = e2.a.n(this.gson, String.class);
                    this.stringAdapter = uVar;
                }
                uVar.write(cVar, featureCollection.type());
            }
            cVar.n("bbox");
            if (featureCollection.bbox() == null) {
                cVar.p();
            } else {
                u uVar2 = this.boundingBoxAdapter;
                if (uVar2 == null) {
                    uVar2 = e2.a.n(this.gson, BoundingBox.class);
                    this.boundingBoxAdapter = uVar2;
                }
                uVar2.write(cVar, featureCollection.bbox());
            }
            cVar.n("features");
            if (featureCollection.features() == null) {
                cVar.p();
            } else {
                u uVar3 = this.listFeatureAdapter;
                if (uVar3 == null) {
                    uVar3 = this.gson.c(y6.a.a(Feature.class));
                    this.listFeatureAdapter = uVar3;
                }
                uVar3.write(cVar, featureCollection.features());
            }
            cVar.m();
        }
    }

    public FeatureCollection(String str, BoundingBox boundingBox, List<Feature> list) {
        if (str != null) {
            this.type = str;
            this.bbox = boundingBox;
            this.features = list;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public static FeatureCollection fromFeature(Feature feature) {
        return new FeatureCollection(TYPE, null, Arrays.asList(feature));
    }

    public static FeatureCollection fromFeatures(Feature[] featureArr) {
        return new FeatureCollection(TYPE, null, Arrays.asList(featureArr));
    }

    public static FeatureCollection fromJson(String str) {
        m mVar = new m();
        mVar.c(GeoJsonAdapterFactory.create());
        mVar.c(GeometryAdapterFactory.create());
        return (FeatureCollection) mVar.a().b(FeatureCollection.class, str);
    }

    public static u typeAdapter(l lVar) {
        return new GsonTypeAdapter(lVar);
    }

    @Override // org.maplibre.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    public boolean equals(Object obj) {
        BoundingBox boundingBox;
        List<Feature> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof FeatureCollection) {
            FeatureCollection featureCollection = (FeatureCollection) obj;
            if (this.type.equals(featureCollection.type()) && ((boundingBox = this.bbox) != null ? boundingBox.equals(featureCollection.bbox()) : featureCollection.bbox() == null) && ((list = this.features) != null ? list.equals(featureCollection.features()) : featureCollection.features() == null)) {
                return true;
            }
        }
        return false;
    }

    public List<Feature> features() {
        return this.features;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.type.hashCode() ^ 1000003) * 1000003;
        BoundingBox boundingBox = this.bbox;
        int i10 = 0;
        if (boundingBox == null) {
            hashCode = 0;
        } else {
            hashCode = boundingBox.hashCode();
        }
        int i11 = (hashCode2 ^ hashCode) * 1000003;
        List<Feature> list = this.features;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 ^ i10;
    }

    @Override // org.maplibre.geojson.GeoJson
    public String toJson() {
        m mVar = new m();
        mVar.c(GeoJsonAdapterFactory.create());
        mVar.c(GeometryAdapterFactory.create());
        return mVar.a().f(this);
    }

    public String toString() {
        return "FeatureCollection{type=" + this.type + ", bbox=" + this.bbox + ", features=" + this.features + "}";
    }

    @Override // org.maplibre.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static FeatureCollection fromFeatures(List<Feature> list) {
        return new FeatureCollection(TYPE, null, list);
    }

    public static FeatureCollection fromFeature(Feature feature, BoundingBox boundingBox) {
        return new FeatureCollection(TYPE, boundingBox, Arrays.asList(feature));
    }

    public static FeatureCollection fromFeatures(Feature[] featureArr, BoundingBox boundingBox) {
        return new FeatureCollection(TYPE, boundingBox, Arrays.asList(featureArr));
    }

    public static FeatureCollection fromFeatures(List<Feature> list, BoundingBox boundingBox) {
        return new FeatureCollection(TYPE, boundingBox, list);
    }
}
