package org.maplibre.geojson;

import com.github.luben.zstd.BuildConfig;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import h.a;
import java.io.IOException;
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
public final class Feature implements GeoJson {
    private static final String TYPE = "Feature";

    @s6.a(BoundingBoxTypeAdapter.class)
    private final BoundingBox bbox;
    private final Geometry geometry;
    private final String id;
    private final JsonObject properties;
    private final String type;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static final class GsonTypeAdapter extends u {
        private volatile u boundingBoxTypeAdapter;
        private volatile u geometryTypeAdapter;
        private final l gson;
        private volatile u jsonObjectTypeAdapter;
        private volatile u stringTypeAdapter;

        public GsonTypeAdapter(l lVar) {
            this.gson = lVar;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0031. Please report as an issue. */
        @Override // r6.u
        public Feature read(b bVar) throws IOException {
            if (bVar.O() == 9) {
                bVar.K();
                return null;
            }
            bVar.e();
            String str = null;
            BoundingBox boundingBox = null;
            String str2 = null;
            Geometry geometry = null;
            JsonObject jsonObject = null;
            while (bVar.v()) {
                String I = bVar.I();
                if (bVar.O() == 9) {
                    bVar.K();
                } else {
                    I.getClass();
                    char c10 = 65535;
                    switch (I.hashCode()) {
                        case -926053069:
                            if (I.equals("properties")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case 3355:
                            if (I.equals("id")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 3017257:
                            if (I.equals("bbox")) {
                                c10 = 2;
                                break;
                            }
                            break;
                        case 3575610:
                            if (I.equals("type")) {
                                c10 = 3;
                                break;
                            }
                            break;
                        case 1846020210:
                            if (I.equals("geometry")) {
                                c10 = 4;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            u uVar = this.jsonObjectTypeAdapter;
                            if (uVar == null) {
                                uVar = e2.a.n(this.gson, JsonObject.class);
                                this.jsonObjectTypeAdapter = uVar;
                            }
                            jsonObject = (JsonObject) uVar.read(bVar);
                            break;
                        case BuildConfig.VERSION_CODE /* 1 */:
                            u uVar2 = this.stringTypeAdapter;
                            if (uVar2 == null) {
                                uVar2 = e2.a.n(this.gson, String.class);
                                this.stringTypeAdapter = uVar2;
                            }
                            str2 = (String) uVar2.read(bVar);
                            break;
                        case Logger.VERBOSE /* 2 */:
                            u uVar3 = this.boundingBoxTypeAdapter;
                            if (uVar3 == null) {
                                uVar3 = e2.a.n(this.gson, BoundingBox.class);
                                this.boundingBoxTypeAdapter = uVar3;
                            }
                            boundingBox = (BoundingBox) uVar3.read(bVar);
                            break;
                        case Logger.DEBUG /* 3 */:
                            u uVar4 = this.stringTypeAdapter;
                            if (uVar4 == null) {
                                uVar4 = e2.a.n(this.gson, String.class);
                                this.stringTypeAdapter = uVar4;
                            }
                            str = (String) uVar4.read(bVar);
                            break;
                        case Logger.INFO /* 4 */:
                            u uVar5 = this.geometryTypeAdapter;
                            if (uVar5 == null) {
                                uVar5 = e2.a.n(this.gson, Geometry.class);
                                this.geometryTypeAdapter = uVar5;
                            }
                            geometry = (Geometry) uVar5.read(bVar);
                            break;
                        default:
                            bVar.U();
                            break;
                    }
                }
            }
            bVar.m();
            return new Feature(str, boundingBox, str2, geometry, jsonObject);
        }

        @Override // r6.u
        public void write(c cVar, Feature feature) throws IOException {
            if (feature == null) {
                cVar.p();
                return;
            }
            cVar.g();
            cVar.n("type");
            u uVar = this.stringTypeAdapter;
            if (uVar == null) {
                uVar = e2.a.n(this.gson, String.class);
                this.stringTypeAdapter = uVar;
            }
            uVar.write(cVar, feature.type());
            cVar.n("bbox");
            if (feature.bbox() == null) {
                cVar.p();
            } else {
                u uVar2 = this.boundingBoxTypeAdapter;
                if (uVar2 == null) {
                    uVar2 = e2.a.n(this.gson, BoundingBox.class);
                    this.boundingBoxTypeAdapter = uVar2;
                }
                uVar2.write(cVar, feature.bbox());
            }
            cVar.n("id");
            if (feature.id() == null) {
                cVar.p();
            } else {
                u uVar3 = this.stringTypeAdapter;
                if (uVar3 == null) {
                    uVar3 = e2.a.n(this.gson, String.class);
                    this.stringTypeAdapter = uVar3;
                }
                uVar3.write(cVar, feature.id());
            }
            cVar.n("geometry");
            if (feature.geometry() == null) {
                cVar.p();
            } else {
                u uVar4 = this.geometryTypeAdapter;
                if (uVar4 == null) {
                    uVar4 = e2.a.n(this.gson, Geometry.class);
                    this.geometryTypeAdapter = uVar4;
                }
                uVar4.write(cVar, feature.geometry());
            }
            cVar.n("properties");
            if (feature.properties == null) {
                cVar.p();
            } else {
                u uVar5 = this.jsonObjectTypeAdapter;
                if (uVar5 == null) {
                    uVar5 = e2.a.n(this.gson, JsonObject.class);
                    this.jsonObjectTypeAdapter = uVar5;
                }
                uVar5.write(cVar, feature.properties());
            }
            cVar.m();
        }
    }

    public Feature(String str, BoundingBox boundingBox, String str2, Geometry geometry, JsonObject jsonObject) {
        if (str != null) {
            this.type = str;
            this.bbox = boundingBox;
            this.id = str2;
            this.geometry = geometry;
            this.properties = jsonObject;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public static Feature fromGeometry(Geometry geometry) {
        return new Feature(TYPE, null, null, geometry, new JsonObject());
    }

    public static Feature fromJson(String str) {
        m mVar = new m();
        mVar.c(GeoJsonAdapterFactory.create());
        mVar.c(GeometryAdapterFactory.create());
        Feature feature = (Feature) mVar.a().b(Feature.class, str);
        if (feature.properties != null) {
            return feature;
        }
        return new Feature(TYPE, feature.bbox(), feature.id(), feature.geometry(), new JsonObject());
    }

    public static u typeAdapter(l lVar) {
        return new GsonTypeAdapter(lVar);
    }

    public void addBooleanProperty(String str, Boolean bool) {
        properties().addProperty(str, bool);
    }

    public void addCharacterProperty(String str, Character ch) {
        properties().addProperty(str, ch);
    }

    public void addNumberProperty(String str, Number number) {
        properties().addProperty(str, number);
    }

    public void addProperty(String str, JsonElement jsonElement) {
        properties().add(str, jsonElement);
    }

    public void addStringProperty(String str, String str2) {
        properties().addProperty(str, str2);
    }

    @Override // org.maplibre.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    public boolean equals(Object obj) {
        BoundingBox boundingBox;
        String str;
        Geometry geometry;
        JsonObject jsonObject;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (this.type.equals(feature.type()) && ((boundingBox = this.bbox) != null ? boundingBox.equals(feature.bbox()) : feature.bbox() == null) && ((str = this.id) != null ? str.equals(feature.id()) : feature.id() == null) && ((geometry = this.geometry) != null ? geometry.equals(feature.geometry()) : feature.geometry() == null) && ((jsonObject = this.properties) != null ? jsonObject.equals(feature.properties()) : feature.properties == null)) {
                return true;
            }
        }
        return false;
    }

    public Geometry geometry() {
        return this.geometry;
    }

    public Boolean getBooleanProperty(String str) {
        JsonElement jsonElement = properties().get(str);
        if (jsonElement == null) {
            return null;
        }
        return Boolean.valueOf(jsonElement.getAsBoolean());
    }

    @Deprecated
    public Character getCharacterProperty(String str) {
        JsonElement jsonElement = properties().get(str);
        if (jsonElement == null) {
            return null;
        }
        return Character.valueOf(jsonElement.getAsCharacter());
    }

    public Number getNumberProperty(String str) {
        JsonElement jsonElement = properties().get(str);
        if (jsonElement == null) {
            return null;
        }
        return jsonElement.getAsNumber();
    }

    public JsonElement getProperty(String str) {
        return properties().get(str);
    }

    public String getStringProperty(String str) {
        JsonElement jsonElement = properties().get(str);
        if (jsonElement == null) {
            return null;
        }
        return jsonElement.getAsString();
    }

    public boolean hasNonNullValueForProperty(String str) {
        if (hasProperty(str) && !getProperty(str).isJsonNull()) {
            return true;
        }
        return false;
    }

    public boolean hasProperty(String str) {
        return properties().has(str);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = (this.type.hashCode() ^ 1000003) * 1000003;
        BoundingBox boundingBox = this.bbox;
        int i10 = 0;
        if (boundingBox == null) {
            hashCode = 0;
        } else {
            hashCode = boundingBox.hashCode();
        }
        int i11 = (hashCode4 ^ hashCode) * 1000003;
        String str = this.id;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        Geometry geometry = this.geometry;
        if (geometry == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = geometry.hashCode();
        }
        int i13 = (i12 ^ hashCode3) * 1000003;
        JsonObject jsonObject = this.properties;
        if (jsonObject != null) {
            i10 = jsonObject.hashCode();
        }
        return i13 ^ i10;
    }

    public String id() {
        return this.id;
    }

    public JsonObject properties() {
        return this.properties;
    }

    public JsonElement removeProperty(String str) {
        return properties().remove(str);
    }

    @Override // org.maplibre.geojson.GeoJson
    public String toJson() {
        m mVar = new m();
        mVar.c(GeoJsonAdapterFactory.create());
        mVar.c(GeometryAdapterFactory.create());
        l a10 = mVar.a();
        if (properties().size() == 0) {
            this = new Feature(TYPE, bbox(), id(), geometry(), null);
        }
        return a10.f(this);
    }

    public String toString() {
        return "Feature{type=" + this.type + ", bbox=" + this.bbox + ", id=" + this.id + ", geometry=" + this.geometry + ", properties=" + this.properties + "}";
    }

    @Override // org.maplibre.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static Feature fromGeometry(Geometry geometry, BoundingBox boundingBox) {
        return new Feature(TYPE, boundingBox, null, geometry, new JsonObject());
    }

    public static Feature fromGeometry(Geometry geometry, JsonObject jsonObject) {
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        return new Feature(TYPE, null, null, geometry, jsonObject);
    }

    public static Feature fromGeometry(Geometry geometry, JsonObject jsonObject, BoundingBox boundingBox) {
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        return new Feature(TYPE, boundingBox, null, geometry, jsonObject);
    }

    public static Feature fromGeometry(Geometry geometry, JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        return new Feature(TYPE, null, str, geometry, jsonObject);
    }

    public static Feature fromGeometry(Geometry geometry, JsonObject jsonObject, String str, BoundingBox boundingBox) {
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        return new Feature(TYPE, boundingBox, str, geometry, jsonObject);
    }
}
