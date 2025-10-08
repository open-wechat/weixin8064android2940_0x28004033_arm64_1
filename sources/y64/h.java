package y64;

import android.os.SystemClock;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.datatransport.resourceloader.AbsTPAssetResourceLoader;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import fn2.m0;

/* loaded from: classes14.dex */
public final class h extends AbsTPAssetResourceLoader implements dm.m {

    /* renamed from: d */
    public final String f432426d;

    /* renamed from: e */
    public final String f432427e;

    /* renamed from: f */
    public boolean f432428f;

    /* renamed from: g */
    public boolean f432429g;

    /* renamed from: h */
    public boolean f432430h;

    /* renamed from: i */
    public int f432431i;

    /* renamed from: m */
    public di5.p f432432m;

    /* renamed from: n */
    public final long f432433n;

    /* renamed from: o */
    public final /* synthetic */ v f432434o;

    public h(v vVar, String mediaId, String mediaPath) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(mediaPath, "mediaPath");
        this.f432434o = vVar;
        this.f432426d = mediaId;
        this.f432427e = mediaPath;
        this.f432433n = 1048576L;
    }

    public final String a() {
        return this.f432434o.w() + " isMoovReady:" + this.f432428f + " isAllComplete:" + this.f432429g + " isRequestingData:" + this.f432430h;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        this.f432429g = true;
        di5.p pVar = this.f432432m;
        if (pVar != null) {
            pVar.invoke(str, Integer.valueOf(i16));
        }
        v vVar = this.f432434o;
        dm.n nVar = vVar.f432464g;
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar != null) {
            if (i16 == 0 && gVar != null) {
                long j16 = gVar.field_fileLength;
                bVar.f333497g2 = j16;
                bVar.f333498h2 = j16;
                v.j(vVar);
            }
            b74.r rVar = vVar.f432471n;
            if (rVar != null) {
                dm.n nVar2 = vVar.f432464g;
                q64.b bVar2 = nVar2 instanceof q64.b ? (q64.b) nVar2 : null;
                ((m0) rVar).m(new b74.f(bVar2 != null ? bVar2.U1 : 0L, gVar, SystemClock.uptimeMillis()));
            }
        }
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        v vVar = this.f432434o;
        m2.j(vVar.f432459b, "onProgress mediaId:" + str + " offset:" + j16 + " total:" + j17 + ' ' + a(), null);
        vVar.O = j17;
        dm.n nVar = vVar.f432464g;
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar != null) {
            bVar.f333497g2 = j16;
            bVar.f333498h2 = j17;
            v.j(vVar);
            b74.r rVar = vVar.f432471n;
            if (rVar != null) {
                dm.n nVar2 = vVar.f432464g;
                q64.b bVar2 = nVar2 instanceof q64.b ? (q64.b) nVar2 : null;
                ((m0) rVar).n(new b74.g(bVar2 != null ? bVar2.U1 : 0L, j16, j17, SystemClock.uptimeMillis()));
            }
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getContentType(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        m2.j(this.f432434o.f432459b, "getContentType() fileId:" + i16 + ", fileKey:" + str + " contentType:video/mp4 " + a(), null);
        return MimeTypes.VIDEO_MP4;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getDataFilePath(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        return w6.i(this.f432427e, false);
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public long getDataTotalSize(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        v vVar = this.f432434o;
        long jL = vVar.O;
        if (jL <= 0) {
            jL = w6.l(this.f432427e);
        }
        m2.j(vVar.f432459b, "getDataTotalSize() fileId:" + i16 + ", fileKey:" + str + " fileLength:" + jL + ' ' + a(), null);
        return jL;
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        m2.j(this.f432434o.f432459b, "onDataAvailable mediaId:" + str + " offset:" + j16 + ' ' + a(), null);
        this.f432430h = false;
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f432428f = true;
        v vVar = this.f432434o;
        dm.n nVar = vVar.f432464g;
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar != null) {
            bVar.f333496f2 = true;
            v.j(vVar);
            b74.r rVar = vVar.f432471n;
            if (rVar != null) {
                dm.n nVar2 = vVar.f432464g;
                q64.b bVar2 = nVar2 instanceof q64.b ? (q64.b) nVar2 : null;
                ((m0) rVar).r(new b74.k(bVar2 != null ? bVar2.U1 : 0L, SystemClock.uptimeMillis(), j16, j17));
            }
        }
        vVar.y(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x002d  */
    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onReadData(int r21, java.lang.String r22, java.lang.String r23, long r24, long r26) {
        /*
            r20 = this;
            r0 = r20
            r9 = r24
            r11 = r26
            java.lang.String r1 = "fileName"
            r2 = r22
            kotlin.jvm.internal.o.g(r2, r1)
            boolean r1 = r0.f432429g
            r2 = 0
            if (r1 == 0) goto L15
            r13 = r11
            goto L2e
        L15:
            r1 = 2
            long[] r1 = new long[r1]
            java.lang.String r4 = r0.f432426d
            int r4 = com.tencent.mars.cdn.CdnLogic.queryContinuousSize(r4, r9, r1)
            if (r4 != 0) goto L2d
            r4 = 0
            r4 = r1[r4]
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 <= 0) goto L2d
            long r4 = java.lang.Math.min(r4, r11)
            r13 = r4
            goto L2e
        L2d:
            r13 = r2
        L2e:
            int r15 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            r8 = 0
            y64.v r7 = r0.f432434o
            if (r15 != 0) goto L95
            boolean r1 = r0.f432430h
            if (r1 != 0) goto L95
            boolean r1 = r0.f432428f
            if (r1 == 0) goto L95
            boolean r1 = r7.f432465h
            if (r1 == 0) goto L95
            long r1 = r0.f432433n
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r3 <= 0) goto L49
            r5 = r1
            goto L4a
        L49:
            r5 = r11
        L4a:
            java.lang.Class<na0.z> r1 = na0.z.class
            bv4.m r1 = bv4.n0.c(r1)
            na0.z r1 = (na0.z) r1
            s64.r r1 = r1.ga()
            java.lang.String r2 = r0.f432426d
            r16 = 3000(0xbb8, float:4.204E-42)
            y64.g r3 = new y64.g
            r3.<init>(r7, r0, r5)
            r17 = r3
            r3 = r24
            r21 = r5
            r18 = r13
            r13 = r7
            r7 = r16
            r14 = r8
            r8 = r17
            int r1 = r1.e(r2, r3, r5, r7, r8)
            if (r1 <= 0) goto L76
            r2 = 1
            r0.f432430h = r2
        L76:
            java.lang.String r2 = r13.f432459b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "requestVideoData requestDataRet:"
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " requestLength:"
            r3.append(r1)
            r4 = r21
            r3.append(r4)
            java.lang.String r1 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r14)
            goto L99
        L95:
            r18 = r13
            r13 = r7
            r14 = r8
        L99:
            if (r15 <= 0) goto Lce
            java.lang.String r1 = r13.f432459b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onReadData() offset:"
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r3 = " length:"
            r2.append(r3)
            r2.append(r11)
            java.lang.String r3 = " returnLength:"
            r2.append(r3)
            r11 = r18
            r2.append(r11)
            r3 = 32
            r2.append(r3)
            java.lang.String r3 = r20.a()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r14)
            goto Ld3
        Lce:
            r11 = r18
            r13.getClass()
        Ld3:
            int r1 = (int) r11
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y64.h.onReadData(int, java.lang.String, java.lang.String, long, long):int");
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStartReadData(int i16, String fileName, String str, long j16, long j17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        m2.j(this.f432434o.f432459b, "onStartReadData() fileId:" + i16 + ", fileKey:" + str + " requestStart:" + j16 + " requestEnd:" + j17 + ' ' + a(), null);
        int i17 = this.f432431i;
        this.f432431i = i17 + 1;
        return i17;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStopReadData(int i16, String fileName, String str, int i17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        m2.j(this.f432434o.f432459b, "onStopReadData() fileId:" + i16 + ", fileKey:" + str + " requestId:" + i17 + ' ' + a(), null);
        return this.f432431i;
    }
}
