package org.maplibre.geojson;

import h.a;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.maplibre.geojson.gson.GeoJsonAdapterFactory;
import r6.l;
import r6.m;
import r6.u;
import z6.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class GeometryCollection implements Geometry {
    private static final String TYPE = "GeometryCollection";
    private final BoundingBox bbox;
    private final List<Geometry> geometries;
    private final String type;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static final class GsonTypeAdapter extends u {
        private volatile u boundingBoxTypeAdapter;
        private final l gson;
        private volatile u listGeometryAdapter;
        private volatile u stringTypeAdapter;

        public GsonTypeAdapter(l lVar) {
            this.gson = lVar;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
        
            switch(r8) {
                case 0: goto L51;
                case 1: goto L50;
                case 2: goto L49;
                default: goto L52;
            };
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
        
            r3 = r9.listGeometryAdapter;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
        
            if (r3 != null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
        
            r3 = r9.gson.c(y6.a.a(org.maplibre.geojson.Geometry.class));
            r9.listGeometryAdapter = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
        
            r3 = (java.util.List) r3.read(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
        
            r1 = r9.stringTypeAdapter;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
        
            if (r1 != null) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
        
            r1 = e2.a.n(r9.gson, java.lang.String.class);
            r9.stringTypeAdapter = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
        
            r1 = (java.lang.String) r1.read(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
        
            r0 = r9.boundingBoxTypeAdapter;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x008f, code lost:
        
            if (r0 != null) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
        
            r0 = e2.a.n(r9.gson, org.maplibre.geojson.BoundingBox.class);
            r9.boundingBoxTypeAdapter = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
        
            r0 = (org.maplibre.geojson.BoundingBox) r0.read(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0057, code lost:
        
            r10.U();
         */
        @Override // r6.u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.maplibre.geojson.GeometryCollection read(z6.b r10) throws java.io.IOException {
            /*
                r9 = this;
                int r0 = r10.O()
                r1 = 0
                r2 = 9
                if (r0 != r2) goto Ld
                r10.K()
                return r1
            Ld:
                r10.e()
                r0 = r1
                r3 = r0
            L12:
                boolean r4 = r10.v()
                if (r4 == 0) goto La3
                java.lang.String r4 = r10.I()
                int r5 = r10.O()
                if (r5 != r2) goto L26
                r10.K()
                goto L12
            L26:
                r4.getClass()
                int r5 = r4.hashCode()
                r6 = 1
                r7 = 0
                r8 = -1
                switch(r5) {
                    case 3017257: goto L4a;
                    case 3575610: goto L3f;
                    case 203916432: goto L34;
                    default: goto L33;
                }
            L33:
                goto L54
            L34:
                java.lang.String r5 = "geometries"
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L3d
                goto L54
            L3d:
                r8 = 2
                goto L54
            L3f:
                java.lang.String r5 = "type"
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L48
                goto L54
            L48:
                r8 = r6
                goto L54
            L4a:
                java.lang.String r5 = "bbox"
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L53
                goto L54
            L53:
                r8 = r7
            L54:
                switch(r8) {
                    case 0: goto L8d;
                    case 1: goto L78;
                    case 2: goto L5b;
                    default: goto L57;
                }
            L57:
                r10.U()
                goto L12
            L5b:
                r6.u r3 = r9.listGeometryAdapter
                if (r3 != 0) goto L71
                java.lang.reflect.Type[] r3 = new java.lang.reflect.Type[r6]
                java.lang.Class<org.maplibre.geojson.Geometry> r4 = org.maplibre.geojson.Geometry.class
                r3[r7] = r4
                y6.a r3 = y6.a.a(r3)
                r6.l r4 = r9.gson
                r6.u r3 = r4.c(r3)
                r9.listGeometryAdapter = r3
            L71:
                java.lang.Object r3 = r3.read(r10)
                java.util.List r3 = (java.util.List) r3
                goto L12
            L78:
                r6.u r1 = r9.stringTypeAdapter
                if (r1 != 0) goto L86
                r6.l r1 = r9.gson
                java.lang.Class<java.lang.String> r4 = java.lang.String.class
                r6.u r1 = e2.a.n(r1, r4)
                r9.stringTypeAdapter = r1
            L86:
                java.lang.Object r1 = r1.read(r10)
                java.lang.String r1 = (java.lang.String) r1
                goto L12
            L8d:
                r6.u r0 = r9.boundingBoxTypeAdapter
                if (r0 != 0) goto L9b
                r6.l r0 = r9.gson
                java.lang.Class<org.maplibre.geojson.BoundingBox> r4 = org.maplibre.geojson.BoundingBox.class
                r6.u r0 = e2.a.n(r0, r4)
                r9.boundingBoxTypeAdapter = r0
            L9b:
                java.lang.Object r0 = r0.read(r10)
                org.maplibre.geojson.BoundingBox r0 = (org.maplibre.geojson.BoundingBox) r0
                goto L12
            La3:
                r10.m()
                org.maplibre.geojson.GeometryCollection r9 = new org.maplibre.geojson.GeometryCollection
                if (r1 != 0) goto Lac
                java.lang.String r1 = "GeometryCollection"
            Lac:
                r9.<init>(r1, r0, r3)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: org.maplibre.geojson.GeometryCollection.GsonTypeAdapter.read(z6.b):org.maplibre.geojson.GeometryCollection");
        }

        @Override // r6.u
        public void write(c cVar, GeometryCollection geometryCollection) throws IOException {
            if (geometryCollection == null) {
                cVar.p();
                return;
            }
            cVar.g();
            cVar.n("type");
            if (geometryCollection.type() == null) {
                cVar.p();
            } else {
                u uVar = this.stringTypeAdapter;
                if (uVar == null) {
                    uVar = e2.a.n(this.gson, String.class);
                    this.stringTypeAdapter = uVar;
                }
                uVar.write(cVar, geometryCollection.type());
            }
            cVar.n("bbox");
            if (geometryCollection.bbox() == null) {
                cVar.p();
            } else {
                u uVar2 = this.boundingBoxTypeAdapter;
                if (uVar2 == null) {
                    uVar2 = e2.a.n(this.gson, BoundingBox.class);
                    this.boundingBoxTypeAdapter = uVar2;
                }
                uVar2.write(cVar, geometryCollection.bbox());
            }
            cVar.n("geometries");
            if (geometryCollection.geometries() == null) {
                cVar.p();
            } else {
                u uVar3 = this.listGeometryAdapter;
                if (uVar3 == null) {
                    uVar3 = this.gson.c(y6.a.a(Geometry.class));
                    this.listGeometryAdapter = uVar3;
                }
                uVar3.write(cVar, geometryCollection.geometries());
            }
            cVar.m();
        }
    }

    public GeometryCollection(String str, BoundingBox boundingBox, List<Geometry> list) {
        if (str != null) {
            this.type = str;
            this.bbox = boundingBox;
            if (list != null) {
                this.geometries = list;
                return;
            }
            throw new NullPointerException("Null geometries");
        }
        throw new NullPointerException("Null type");
    }

    public static GeometryCollection fromGeometries(List<Geometry> list) {
        return new GeometryCollection(TYPE, null, list);
    }

    public static GeometryCollection fromGeometry(Geometry geometry) {
        return new GeometryCollection(TYPE, null, Arrays.asList(geometry));
    }

    public static GeometryCollection fromJson(String str) {
        m mVar = new m();
        mVar.c(GeoJsonAdapterFactory.create());
        mVar.c(GeometryAdapterFactory.create());
        return (GeometryCollection) mVar.a().b(GeometryCollection.class, str);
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
        if (obj == this) {
            return true;
        }
        if (obj instanceof GeometryCollection) {
            GeometryCollection geometryCollection = (GeometryCollection) obj;
            if (this.type.equals(geometryCollection.type()) && ((boundingBox = this.bbox) != null ? boundingBox.equals(geometryCollection.bbox()) : geometryCollection.bbox() == null) && this.geometries.equals(geometryCollection.geometries())) {
                return true;
            }
        }
        return false;
    }

    public List<Geometry> geometries() {
        return this.geometries;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.type.hashCode() ^ 1000003) * 1000003;
        BoundingBox boundingBox = this.bbox;
        if (boundingBox == null) {
            hashCode = 0;
        } else {
            hashCode = boundingBox.hashCode();
        }
        return this.geometries.hashCode() ^ ((hashCode2 ^ hashCode) * 1000003);
    }

    @Override // org.maplibre.geojson.GeoJson
    public String toJson() {
        m mVar = new m();
        mVar.c(GeoJsonAdapterFactory.create());
        mVar.c(GeometryAdapterFactory.create());
        return mVar.a().f(this);
    }

    public String toString() {
        return "GeometryCollection{type=" + this.type + ", bbox=" + this.bbox + ", geometries=" + this.geometries + "}";
    }

    @Override // org.maplibre.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static GeometryCollection fromGeometries(List<Geometry> list, BoundingBox boundingBox) {
        return new GeometryCollection(TYPE, boundingBox, list);
    }

    public static GeometryCollection fromGeometry(Geometry geometry, BoundingBox boundingBox) {
        return new GeometryCollection(TYPE, boundingBox, Arrays.asList(geometry));
    }
}
