package zu1;

import bv4.n0;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import hj3.v1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class m extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final g f447503f;

    /* renamed from: g, reason: collision with root package name */
    public final String f447504g;

    /* renamed from: h, reason: collision with root package name */
    public final long f447505h;

    /* renamed from: i, reason: collision with root package name */
    public long f447506i;

    public m(g mixInfo) {
        kotlin.jvm.internal.o.g(mixInfo, "mixInfo");
        this.f447503f = mixInfo;
        this.f447504g = "MicroMsg.EmojiMixTask";
        this.f447505h = mixInfo.f447485b;
    }

    public static final void e(m mVar, boolean z16) {
        g gVar = mVar.f447503f;
        boolean z17 = false;
        if (!z16) {
            kq.e.f293510a.a(gVar.f447485b, false, null);
            EmojiInfo emojiInfo = gVar.f447493j;
            emojiInfo.getClass();
            emojiInfo.field_captureUploadErrCode = 11;
            emojiInfo.field_captureStatus = 2;
            m2.j("MicroMsg.EmojiCapture", "updateEmojiInfo: " + emojiInfo.getMd5(), null);
            ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).m(emojiInfo);
            EmojiCaptureReporter.d(mVar.f447505h, 3, gVar.f447484a);
            return;
        }
        int i16 = gVar.f447484a;
        if ((i16 == 3 || i16 == 4 || i16 == 5) && (i16 == 4 || i16 == 5)) {
            z17 = true;
        }
        if (!z17) {
            kq.e.f293510a.a(gVar.f447485b, true, null);
        }
        String md52 = gVar.f447493j.getMd5();
        kotlin.jvm.internal.o.f(md52, "getMd5(...)");
        String filePath = gVar.f447487d;
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j("MicroMsg.EmojiCapture", "postUploadTask: " + filePath + ", " + md52, null);
        int iL = (int) w6.l(filePath);
        EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).N(md52);
        if (emojiInfoN != null) {
            if (iL <= 0) {
                emojiInfoN.field_captureUploadErrCode = 12;
                emojiInfoN.field_captureStatus = 2;
                ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).m(emojiInfoN);
                EmojiCaptureReporter.d(emojiInfoN.field_captureEnterTime, 4, emojiInfoN.field_captureScene);
            } else {
                String strQ = w6.q(filePath);
                String str = lq.s.f299225a.c() + strQ;
                w6.x(filePath, str);
                m2.j("MicroMsg.EmojiCapture", "upload file " + str + " length is " + iL, null);
                ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().r1(emojiInfoN.getMd5());
                emojiInfoN.field_md5 = strQ;
                emojiInfoN.field_captureStatus = 3;
                emojiInfoN.field_size = (int) w6.l(str);
                if (y1.g(str)) {
                    emojiInfoN.field_wxamMd5 = strQ;
                    emojiInfoN.field_externMd5 = strQ;
                }
                ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().R0(emojiInfoN);
                kq.x.f293541a.a(emojiInfoN);
            }
        }
        EmojiCaptureReporter.b(19, mVar.f447505h, 0L, 0L, 0L, mVar.f447506i, 0L, 0, 0, gVar.f447484a);
        EmojiCaptureReporter.c(1, 1);
        EmojiCaptureReporter.c(38, (int) mVar.f447506i);
    }

    @Override // pj0.d
    public void a() {
        g gVar = this.f447503f;
        z zVar = new z(gVar.f447486c, gVar.f447488e, gVar.f447487d, gVar.f447489f, gVar.f447490g, gVar.f447491h, gVar.f447492i, gVar.f447485b);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((ArrayList) gVar.f447488e.f447464a).iterator();
        while (it.hasNext()) {
            ((lj3.a) it.next()).d();
        }
        EmojiCaptureReporter.c(37, 1);
        l lVar = new l(this, jCurrentTimeMillis);
        zVar.f447555o = System.currentTimeMillis();
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        String str = zVar.f447541a;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        double d16 = (bVarC != null ? Integer.valueOf(bVarC.f152634e) : null) != null ? 1000.0d / bVarC.f152634e : 0.0d;
        zVar.f447553m = lVar;
        StringBuilder sb6 = new StringBuilder("start decode ");
        sb6.append(Thread.currentThread().getId());
        sb6.append(", fps: ");
        sb6.append(bVarC != null ? Integer.valueOf(bVarC.f152634e) : null);
        sb6.append(", duration: ");
        sb6.append(bVarC != null ? Integer.valueOf(bVarC.f152630a) : null);
        sb6.append(", videoFrameDuration: ");
        sb6.append(d16);
        sb6.append(", removeBackground:");
        boolean z17 = zVar.f447545e;
        sb6.append(z17);
        sb6.append(", path: ");
        sb6.append(str);
        m2.j("MicroMsg.EmojiMixer", sb6.toString(), null);
        zVar.f447550j = 0;
        ou4.j jVar = zVar.f447546f;
        boolean z18 = jVar != null;
        int i16 = zVar.f447544d;
        boolean z19 = i16 > 1;
        int i17 = bVarC != null ? bVarC.f152630a : 0;
        m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markStartEmojiMix, removeBackground:" + z17 + ", hasSticker:" + z18 + ", speedUp:" + z19 + ", videoDuration:" + i17, null);
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1012L, 17L, 1L);
        if (z17) {
            g0Var.B(1012L, 18L, 1L);
        }
        if (z18) {
            g0Var.B(1012L, 19L, 1L);
        }
        if (z19) {
            g0Var.B(1012L, 20L, 1L);
        }
        if (i17 > 0) {
            g0Var.B(1012L, 36L, i17);
        }
        boolean z26 = zVar.f447547g;
        if (z26) {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markUseGif", null);
            g0Var.B(1012L, 31L, 1L);
        } else {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markUseWxam", null);
            g0Var.B(1012L, 30L, 1L);
        }
        zVar.f447551k = new b(str, zVar.f447542b, i16);
        if (!x8.K0(zVar.f447543c)) {
            String str2 = zVar.f447543c;
            v1 v1Var = zVar.f447551k;
            if (v1Var == null) {
                kotlin.jvm.internal.o.o("syncMgr");
                throw null;
            }
            zVar.f447552l = new f(str2, km.f31538e, km.f31538e, (long) v1Var.f262254m, zVar.f447547g);
        }
        hv1.j jVar2 = new hv1.j(km.f31538e, km.f31538e, !z26, jVar);
        zVar.f447549i = jVar2;
        jVar2.f265283m = new u(zVar);
        jVar2.f265281k.post(new hv1.f(jVar2, z17, new y(zVar, bVarC)));
    }

    @Override // pj0.d
    public String d() {
        return String.valueOf(this.f447505h);
    }
}
