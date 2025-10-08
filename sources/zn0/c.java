package zn0;

import android.content.Context;
import android.os.Bundle;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.c40;
import wq4.vt2;
import wq4.wa6;
import yi3.h;

/* loaded from: classes6.dex */
public final class c {
    public final void a(Context context, double d16, RecordConfigProvider configProvider, vt2 vt2Var, boolean z16, g postSource, MJTime mJTime, String str, String str2, Boolean bool, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, com.tencent.mm.protobuf.g gVar3) {
        o.g(context, "context");
        o.g(configProvider, "configProvider");
        o.g(postSource, "postSource");
        VideoCaptureReportInfo videoCaptureReportInfo = configProvider.I;
        if (videoCaptureReportInfo != null) {
            gi3.e.f247261c.f247263b.putLong("key_ref_feed_id", videoCaptureReportInfo.f146480h);
        }
        VideoCaptureReportInfo videoCaptureReportInfo2 = configProvider.I;
        if (videoCaptureReportInfo2 != null) {
            gi3.e.f247261c.f247263b.putInt("key_ref_enter_scene", videoCaptureReportInfo2.f146479g);
        }
        Bundle bundle = gi3.e.f247261c.f247263b;
        Object obj = null;
        bundle.putByteArray("KEY_POST_VIDEO_TEMPLATE", vt2Var != null ? vt2Var.toByteArray() : null);
        bundle.putDouble("KEY_POST_VIDEO_COVER_START_TIME", mJTime != null ? mJTime.toSeconds() : 0.0d);
        bundle.putBoolean("KEY_DELAY_ENTER_POST_UI", z16);
        bundle.putByteArray("KEY_POST_VIDEO_CLIP_BUNDLE_JSON", gVar != null ? gVar.g() : null);
        bundle.putByteArray("KEY_POST_VIDEO_CLIP_BUNDLE_TIMELIE", gVar2 != null ? gVar2.g() : null);
        bundle.putByteArray("KEY_POST_ASSET_INFO", gVar3 != null ? gVar3.g() : null);
        bundle.putBoolean("isLongVideoPost", postSource instanceof d);
        if (postSource instanceof f) {
            c40 c40Var = ((f) postSource).f446355b;
            bundle.putByteArray("video_composition", c40Var.toByteArray());
            LinkedList tracks = c40Var.f396126d;
            o.f(tracks, "tracks");
            if (!tracks.isEmpty()) {
                o.f(tracks, "tracks");
                Iterator it = tracks.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((wa6) next).f413245e == 2) {
                        obj = next;
                        break;
                    }
                }
                wa6 wa6Var = (wa6) obj;
                if (wa6Var != null) {
                    bundle.putString("KEY_POST_ORIGIN_FILE_PATH", wa6Var.f413244d);
                }
            }
        }
        VideoCaptureReportInfo videoCaptureReportInfo3 = configProvider.I;
        bundle.putInt("key_ref_enter_scene", videoCaptureReportInfo3 != null ? videoCaptureReportInfo3.f146481i : 0);
        VideoCaptureReportInfo videoCaptureReportInfo4 = configProvider.I;
        bundle.putLong("key_ref_feed_id", videoCaptureReportInfo4 != null ? videoCaptureReportInfo4.f146480h : 0L);
        if (!(str == null || str.length() == 0)) {
            bundle.putString("KEY_POST_MIAOJIAN_TONGKUAN_META", str);
        }
        if (!(str2 == null || str2.length() == 0)) {
            bundle.putString("KEY_POST_VIDEO_TITLE", str2);
        }
        if (bool != null) {
            bundle.putBoolean("KEY_POST_ASSETS_IS_REAL_SHOOT", bool.booleanValue());
        }
        Boolean bool2 = Boolean.TRUE;
        String strA = postSource.a();
        long j16 = (long) d16;
        Long lValueOf = Long.valueOf(j16);
        Boolean bool3 = Boolean.FALSE;
        h hVar = h.f437076a;
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool2, strA, "", lValueOf, bool3, hVar.l());
        hVar.n("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", Long.valueOf(j16));
        hVar.n("KEY_VIDEO_CROP_DURATION_MS_INT", Long.valueOf(j16));
        gi3.e eVar = gi3.e.f247261c;
        eVar.a(context, captureDataManager$CaptureVideoNormalModel);
        eVar.d(true, hVar.l());
    }

    public final void b(b bVar) {
        if (bVar == null) {
            m2.j("MicroMsg.MovieComposingJumper", "fillMusicInfo: musicInfo null", null);
            return;
        }
        byte[] bArr = bVar.f446349b;
        byte[] bArr2 = bVar.f446351d;
        Integer num = bVar.f446350c;
        if (num != null) {
            gi3.e.f247261c.e(num.intValue());
        }
        gi3.e eVar = gi3.e.f247261c;
        eVar.f247263b.putString("ORIGIN_MUSIC_ID", bVar.f446348a);
        eVar.f247263b.putByteArray("ORIGIN_MUSIC_INFO", bArr);
        eVar.f247263b.putByteArray("MEDIA_EXTRA_MUSIC", bArr2);
    }
}
