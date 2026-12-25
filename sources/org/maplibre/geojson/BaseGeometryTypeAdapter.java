package org.maplibre.geojson;

import h.a;
import java.io.IOException;
import org.maplibre.geojson.exception.GeoJsonException;
import org.maplibre.geojson.gson.BoundingBoxTypeAdapter;
import r6.l;
import r6.u;
import z6.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class BaseGeometryTypeAdapter<G, T> extends u {
    private volatile u boundingBoxAdapter = new BoundingBoxTypeAdapter();
    private volatile u coordinatesAdapter;
    private final l gson;
    private volatile u stringAdapter;

    public BaseGeometryTypeAdapter(l lVar, u uVar) {
        this.gson = lVar;
        this.coordinatesAdapter = uVar;
    }

    public abstract CoordinateContainer<T> createCoordinateContainer(String str, BoundingBox boundingBox, T t3);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        switch(r6) {
            case 0: goto L49;
            case 1: goto L48;
            case 2: goto L47;
            default: goto L50;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        r3 = r7.coordinatesAdapter;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        if (r3 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r3 = r3.read(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
    
        throw new org.maplibre.geojson.exception.GeoJsonException("Coordinates type adapter is null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        r1 = r7.stringAdapter;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006e, code lost:
    
        r1 = e2.a.n(r7.gson, java.lang.String.class);
        r7.stringAdapter = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0078, code lost:
    
        r1 = (java.lang.String) r1.read(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007f, code lost:
    
        r0 = r7.boundingBoxAdapter;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        if (r0 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        r0 = e2.a.n(r7.gson, org.maplibre.geojson.BoundingBox.class);
        r7.boundingBoxAdapter = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008d, code lost:
    
        r0 = (org.maplibre.geojson.BoundingBox) r0.read(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0055, code lost:
    
        r8.U();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.maplibre.geojson.CoordinateContainer<T> readCoordinateContainer(z6.b r8) throws java.io.IOException {
        /*
            r7 = this;
            int r0 = r8.O()
            r1 = 0
            r2 = 9
            if (r0 != r2) goto Ld
            r8.K()
            return r1
        Ld:
            r8.e()
            r0 = r1
            r3 = r0
        L12:
            boolean r4 = r8.v()
            if (r4 == 0) goto L95
            java.lang.String r4 = r8.I()
            int r5 = r8.O()
            if (r5 != r2) goto L26
            r8.K()
            goto L12
        L26:
            r4.getClass()
            int r5 = r4.hashCode()
            r6 = -1
            switch(r5) {
                case 3017257: goto L48;
                case 3575610: goto L3d;
                case 1871919611: goto L32;
                default: goto L31;
            }
        L31:
            goto L52
        L32:
            java.lang.String r5 = "coordinates"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3b
            goto L52
        L3b:
            r6 = 2
            goto L52
        L3d:
            java.lang.String r5 = "type"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L46
            goto L52
        L46:
            r6 = 1
            goto L52
        L48:
            java.lang.String r5 = "bbox"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L51
            goto L52
        L51:
            r6 = 0
        L52:
            switch(r6) {
                case 0: goto L7f;
                case 1: goto L6a;
                case 2: goto L59;
                default: goto L55;
            }
        L55:
            r8.U()
            goto L12
        L59:
            r6.u r3 = r7.coordinatesAdapter
            if (r3 == 0) goto L62
            java.lang.Object r3 = r3.read(r8)
            goto L12
        L62:
            org.maplibre.geojson.exception.GeoJsonException r7 = new org.maplibre.geojson.exception.GeoJsonException
            java.lang.String r8 = "Coordinates type adapter is null"
            r7.<init>(r8)
            throw r7
        L6a:
            r6.u r1 = r7.stringAdapter
            if (r1 != 0) goto L78
            r6.l r1 = r7.gson
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r6.u r1 = e2.a.n(r1, r4)
            r7.stringAdapter = r1
        L78:
            java.lang.Object r1 = r1.read(r8)
            java.lang.String r1 = (java.lang.String) r1
            goto L12
        L7f:
            r6.u r0 = r7.boundingBoxAdapter
            if (r0 != 0) goto L8d
            r6.l r0 = r7.gson
            java.lang.Class<org.maplibre.geojson.BoundingBox> r4 = org.maplibre.geojson.BoundingBox.class
            r6.u r0 = e2.a.n(r0, r4)
            r7.boundingBoxAdapter = r0
        L8d:
            java.lang.Object r0 = r0.read(r8)
            org.maplibre.geojson.BoundingBox r0 = (org.maplibre.geojson.BoundingBox) r0
            goto L12
        L95:
            r8.m()
            org.maplibre.geojson.CoordinateContainer r7 = r7.createCoordinateContainer(r1, r0, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.maplibre.geojson.BaseGeometryTypeAdapter.readCoordinateContainer(z6.b):org.maplibre.geojson.CoordinateContainer");
    }

    public void writeCoordinateContainer(c cVar, CoordinateContainer<T> coordinateContainer) throws IOException {
        if (coordinateContainer == null) {
            cVar.p();
            return;
        }
        cVar.g();
        cVar.n("type");
        if (coordinateContainer.type() == null) {
            cVar.p();
        } else {
            u uVar = this.stringAdapter;
            if (uVar == null) {
                uVar = e2.a.n(this.gson, String.class);
                this.stringAdapter = uVar;
            }
            uVar.write(cVar, coordinateContainer.type());
        }
        cVar.n("bbox");
        if (coordinateContainer.bbox() == null) {
            cVar.p();
        } else {
            u uVar2 = this.boundingBoxAdapter;
            if (uVar2 == null) {
                uVar2 = e2.a.n(this.gson, BoundingBox.class);
                this.boundingBoxAdapter = uVar2;
            }
            uVar2.write(cVar, coordinateContainer.bbox());
        }
        cVar.n("coordinates");
        if (coordinateContainer.coordinates() == null) {
            cVar.p();
        } else {
            u uVar3 = this.coordinatesAdapter;
            if (uVar3 != null) {
                uVar3.write(cVar, coordinateContainer.coordinates());
            } else {
                throw new GeoJsonException("Coordinates type adapter is null");
            }
        }
        cVar.m();
    }
}
