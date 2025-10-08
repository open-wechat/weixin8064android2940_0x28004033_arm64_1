package zi2;

import ah0.v;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.FinderCdnTaskEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ra;
import dl2.w;
import dz0.w6;
import gb0.z0;
import hb0.m0;
import oe2.p4;
import sf2.d3;
import wq4.oi2;
import wq4.pi2;
import wq4.q04;
import wq4.v72;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a */
    public static final d f445007a = new d();

    public final dm.n a(int i16, long j16, String originMediaId, String mediaId, String url, String path, int i17, String fileFormat, String urlToken, String str, boolean z16, dm.m videoCallback, int i18, String tag, f fVar, byte[] bArr) {
        v72 v72Var;
        pi2 pi2Var;
        kotlin.jvm.internal.o.g(originMediaId, "originMediaId");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        kotlin.jvm.internal.o.g(urlToken, "urlToken");
        kotlin.jvm.internal.o.g(videoCallback, "videoCallback");
        kotlin.jvm.internal.o.g(tag, "tag");
        boolean zP1 = a20.f118939a.p1();
        dj2.i iVar = new dj2.i(j16, i16);
        iVar.f214968u = v.t(j16);
        iVar.f214947d = "task_FinderUtil";
        iVar.field_mediaId = mediaId;
        iVar.D1 = url.concat(urlToken);
        iVar.A = 60;
        iVar.B = 60;
        iVar.f214980y1 = 1;
        iVar.W = 8;
        iVar.U = 0L;
        if (zP1) {
            iVar.field_requestVideoFormat = i17;
            iVar.O1 = fileFormat;
        } else {
            iVar.field_requestVideoFormat = i17 <= 0 ? ((z0) ((m0) n0.c(m0.class))).da(1, path) : i17;
        }
        iVar.field_fullpath = path;
        iVar.Z = pp2.q.f329547a;
        iVar.Y = ((w6) n0.c(w6.class)).Qd().f445035h;
        iVar.P1 = str;
        iVar.f214960q = z16;
        iVar.T1 = videoCallback;
        iVar.K1 = String.valueOf(i18);
        iVar.Q = 24;
        iVar.B = 86400;
        oi2 oi2Var = (oi2) ((w6) n0.c(w6.class)).Qd().f445043p.get(originMediaId);
        boolean z17 = false;
        Integer numValueOf = (oi2Var == null || (pi2Var = (pi2) oi2Var.getCustom(2)) == null) ? null : Integer.valueOf(pi2Var.getInteger(0));
        if (numValueOf != null && numValueOf.intValue() == 1) {
            z17 = true;
        }
        iVar.R = z17;
        f fVar2 = fVar;
        if (fVar2 != null) {
            if (!fVar2.f445015c) {
                fVar2 = null;
            }
            if (fVar2 != null) {
                iVar.field_aesKey = fVar2.f445013a;
                iVar.f214950g = fVar2.f445014b;
                iVar.f214962r = fVar2.f445015c;
            }
        }
        oh5.o oVar = (oh5.o) ((w6) n0.c(w6.class)).Qd().f445045r.get(originMediaId);
        if (oVar != null && (v72Var = (v72) oVar.f319915d) != null) {
            String string = v72Var.getString(15);
            if (string == null) {
                string = "";
            }
            iVar.f214966t = string;
        }
        iVar.S = bArr;
        m2.j(tag, "createOnlineTask, isHot=" + z16 + " reqFormat=" + i17 + " fileFormat=" + fileFormat + ", isOpenMultiBitRateDownload=" + zP1 + ", decodeKey=" + str + ' ' + urlToken + " ediaId=" + mediaId + " url=" + iVar.D1 + " originMediaId:" + originMediaId + " cdn_sharding_download_info:" + numValueOf + " reportDetailPacketTransInfo:" + iVar.R + " finderMediaCdnInfo:" + iVar.S, null);
        FinderCdnTaskEvent finderCdnTaskEvent = new FinderCdnTaskEvent();
        ra raVar = finderCdnTaskEvent.f51607g;
        raVar.f213985a = 1;
        raVar.f213986b = iVar;
        finderCdnTaskEvent.e();
        return iVar;
    }

    public final dj2.m b(i detail, long j16, int i16, int i17, dm.j taskCallback, dm.k preloadCallback, String tag) {
        v72 v72Var;
        pi2 pi2Var;
        kotlin.jvm.internal.o.g(detail, "detail");
        kotlin.jvm.internal.o.g(taskCallback, "taskCallback");
        kotlin.jvm.internal.o.g(preloadCallback, "preloadCallback");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.b(detail.f445020e, "h265");
        s64.b bVarA = s64.b.a(detail.f445016a, 0, 0, 0, 0, 0L, null, 0, 127, null);
        p4 p4Var = detail.f445021f;
        dj2.m mVar = new dj2.m(bVarA, p4Var);
        dj2.k kVar = detail.f445024i;
        kotlin.jvm.internal.o.g(kVar, "<set-?>");
        mVar.f211933c2 = kVar;
        mVar.f211932b2 = i17;
        mVar.W1 = j16;
        mVar.f214947d = "task_VideoPreloadWorker";
        mVar.f214968u = v.t(j16);
        mVar.field_mediaId = p4Var.m();
        mVar.D1 = p4Var.getUrl().concat(p4Var.i());
        mVar.field_fullpath = p4Var.getPath();
        mVar.P1 = p4Var.h();
        q04 q04Var = p4Var.f319079e;
        boolean z16 = false;
        mVar.f214960q = q04Var.getInteger(39) == 1;
        mVar.V = 2;
        mVar.f214980y1 = 2;
        mVar.W = 8;
        int i18 = detail.f445017b;
        mVar.M1 = i18;
        mVar.field_preloadRatio = i18;
        mVar.U = 0L;
        mVar.Z = pp2.q.f329547a;
        mVar.Y = ((w6) n0.c(w6.class)).Qd().f445034g;
        mVar.f214949f = taskCallback;
        mVar.X = preloadCallback;
        mVar.field_fileType = CdnLogic.kMediaTypeAppVideo;
        long j17 = detail.f445018c;
        mVar.f214971x = j17;
        mVar.field_requestVideoFormat = 0;
        String value = detail.f445019d;
        kotlin.jvm.internal.o.g(value, "value");
        mVar.O1 = value;
        mVar.K1 = String.valueOf(i16);
        mVar.Q = 24;
        String string = q04Var.getString(9);
        oi2 oi2Var = (oi2) ((w6) n0.c(w6.class)).Qd().f445043p.get(string);
        Integer numValueOf = (oi2Var == null || (pi2Var = (pi2) oi2Var.getCustom(2)) == null) ? null : Integer.valueOf(pi2Var.getInteger(0));
        if (numValueOf != null && numValueOf.intValue() == 1) {
            z16 = true;
        }
        mVar.R = z16;
        if (detail.f445023h) {
            mVar.f214962r = true;
            mVar.field_aesKey = q04Var.getString(54);
            mVar.f214950g = q04Var.getString(55);
        }
        oh5.o oVar = (oh5.o) ((w6) n0.c(w6.class)).Qd().f445045r.get(string);
        if (oVar != null && (v72Var = (v72) oVar.f319915d) != null) {
            String string2 = v72Var.getString(15);
            if (string2 == null) {
                string2 = "";
            }
            mVar.f214966t = string2;
        }
        com.tencent.mm.protobuf.g byteString = q04Var.getByteString(66);
        mVar.S = byteString != null ? byteString.f181696a : null;
        d3 d3VarC = w.c(w.f214876a, p4Var.m(), false, false, false, 14, null);
        if (kVar == dj2.k.f211924e) {
            d3VarC.field_firstStagePreloadSize = j17;
        } else if (kVar == dj2.k.f211925f) {
            d3VarC.field_twoStagePreloadPercent = i18;
        }
        m2.j(tag, "[createPreloadCDNTask] isHot=" + mVar.f214960q + " mediaId=" + p4Var.m() + " feedId:" + v.t(mVar.W1) + mVar, null);
        FinderCdnTaskEvent finderCdnTaskEvent = new FinderCdnTaskEvent();
        ra raVar = finderCdnTaskEvent.f51607g;
        raVar.f213985a = 1;
        raVar.f213986b = mVar;
        finderCdnTaskEvent.e();
        return mVar;
    }
}
