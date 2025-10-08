package yi3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.EditImageReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsChoosePostBussinessReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsClipPageEntranceExposeReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryQuitPublishStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import q90.t4;
import r90.p4;
import wk5.h0;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a */
    public static final h f437076a = new h();

    /* renamed from: b */
    public static RecordMediaReportInfo f437077b = new RecordMediaReportInfo();

    /* renamed from: c */
    public static a f437078c = new a();

    /* renamed from: d */
    public static StoryDoPublishStruct f437079d = new StoryDoPublishStruct();

    /* renamed from: e */
    public static a f437080e = new a();

    /* renamed from: f */
    public static int f437081f = -1;

    /* renamed from: g */
    public static StoryQuitPublishStruct f437082g = new StoryQuitPublishStruct();

    /* renamed from: h */
    public static a f437083h = new a();

    /* renamed from: i */
    public static String f437084i = "";

    /* renamed from: j */
    public static String f437085j = "";

    public static void c(h hVar, String key, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 1;
        }
        hVar.getClass();
        o.g(key, "key");
        f437077b.c(key, Integer.valueOf(((Integer) f437077b.b(key, 0)).intValue() + i16));
    }

    public final void a(String key, long j16) {
        o.g(key, "key");
        f437077b.c(key, Long.valueOf(((Long) f437077b.b(key, 0L)).longValue() + j16));
    }

    public final void b(int i16) {
        f437078c.a(i16);
    }

    public final void d(int i16) throws JSONException {
        int i17;
        if (i16 == 15 && ((i17 = f437081f) == 4 || i17 == 10)) {
            f437081f = i16;
            return;
        }
        f437081f = i16;
        f437080e.a(i16);
        f437083h.a(i16);
    }

    public final void e(String key, String value) {
        o.g(key, "key");
        o.g(value, "value");
        String str = (String) f437077b.b(key, "");
        if (!TextUtils.isEmpty(str)) {
            value = str + '#' + value;
        }
        f437077b.c(key, value);
    }

    public final void f(String key) {
        o.g(key, "key");
        f437077b.f146475d.remove(key);
    }

    public final void g(int i16) {
        if (i16 == 3) {
            RecordMediaReportInfo recordMediaReportInfoL = l();
            StoryDoPublishStruct storyDoPublishStruct = f437079d;
            storyDoPublishStruct.f57958n = storyDoPublishStruct.b("MusicId", (String) recordMediaReportInfoL.b("KEY_MUSIC_ID_STRING", ""), true);
            StoryDoPublishStruct storyDoPublishStruct2 = f437079d;
            Object objB = recordMediaReportInfoL.b("KEY_MUSIC_INDEX_INT", 0L);
            o.f(objB, "getReportValue(...)");
            storyDoPublishStruct2.f57959o = ((Number) objB).longValue();
            StoryDoPublishStruct storyDoPublishStruct3 = f437079d;
            Object objB2 = recordMediaReportInfoL.b("KEY_MUSIC_REQ_ID_INT", 0L);
            o.f(objB2, "getReportValue(...)");
            storyDoPublishStruct3.f57961q = ((Number) objB2).longValue();
            StoryDoPublishStruct storyDoPublishStruct4 = f437079d;
            Object objB3 = recordMediaReportInfoL.b("KEY_SEARCH_MUSIC_INT", 0L);
            o.f(objB3, "getReportValue(...)");
            storyDoPublishStruct4.f57967w = ((Number) objB3).longValue();
            StoryDoPublishStruct storyDoPublishStruct5 = f437079d;
            storyDoPublishStruct5.f57964t = storyDoPublishStruct5.b("ActionTrace", f437080e.b(), true);
            f437079d.k();
            f437081f = -1;
        }
        f437079d = new StoryDoPublishStruct();
        f437080e = new a();
    }

    public final void h() {
        EditImageReportStruct editImageReportStruct = new EditImageReportStruct();
        RecordMediaReportInfo recordMediaReportInfoL = l();
        Object objB = recordMediaReportInfoL.b("KEY_NET_TYPE_INT", -1L);
        o.f(objB, "getReportValue(...)");
        editImageReportStruct.f53172d = ((Number) objB).longValue();
        Object objB2 = recordMediaReportInfoL.b("KEY_FROM_SCENE_INT", -1L);
        o.f(objB2, "getReportValue(...)");
        editImageReportStruct.f53174e = ((Number) objB2).longValue();
        Object objB3 = recordMediaReportInfoL.b("KEY_ENTER_TIME_MS_LONG", -1L);
        o.f(objB3, "getReportValue(...)");
        editImageReportStruct.f53176f = ((Number) objB3).longValue();
        Object objB4 = recordMediaReportInfoL.b("KEY_EXIT_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
        o.f(objB4, "getReportValue(...)");
        editImageReportStruct.f53178g = ((Number) objB4).longValue();
        Object objB5 = recordMediaReportInfoL.b("KEY_MEDIA_SOURCE_INT", -1L);
        o.f(objB5, "getReportValue(...)");
        editImageReportStruct.f53180h = ((Number) objB5).longValue();
        Object objB6 = recordMediaReportInfoL.b("KEY_MEDIA_TYPE_INT", -1L);
        o.f(objB6, "getReportValue(...)");
        editImageReportStruct.f53182i = ((Number) objB6).longValue();
        Object objB7 = recordMediaReportInfoL.b("KEY_START_RECORD_MS_LONG", -1L);
        o.f(objB7, "getReportValue(...)");
        editImageReportStruct.f53184j = ((Number) objB7).longValue();
        Object objB8 = recordMediaReportInfoL.b("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", -1L);
        o.f(objB8, "getReportValue(...)");
        editImageReportStruct.f53186k = ((Number) objB8).longValue();
        Object objB9 = recordMediaReportInfoL.b("KEY_ORIGIN_MEDIA_WIDTH_INT", -1L);
        o.f(objB9, "getReportValue(...)");
        editImageReportStruct.f53188l = ((Number) objB9).longValue();
        Object objB10 = recordMediaReportInfoL.b("KEY_ORIGIN_MEDIA_HEIGHT_INT", -1L);
        o.f(objB10, "getReportValue(...)");
        editImageReportStruct.f53190m = ((Number) objB10).longValue();
        Object objB11 = recordMediaReportInfoL.b("KEY_ENTER_CROP_PAGE_TIME_MS_LONG", -1L);
        o.f(objB11, "getReportValue(...)");
        editImageReportStruct.f53192n = ((Number) objB11).longValue();
        Object objB12 = recordMediaReportInfoL.b("KEY_EXIT_CROP_PAGE_TIME_MS_LONG", -1L);
        o.f(objB12, "getReportValue(...)");
        editImageReportStruct.f53194o = ((Number) objB12).longValue();
        Object objB13 = recordMediaReportInfoL.b("KEY_ENTER_EDIT_PAGE_TIME_MS_LONG", -1L);
        o.f(objB13, "getReportValue(...)");
        editImageReportStruct.f53196p = ((Number) objB13).longValue();
        Object objB14 = recordMediaReportInfoL.b("KEY_CLICK_EMOJI_COUNT_INT", 0L);
        o.f(objB14, "getReportValue(...)");
        editImageReportStruct.f53198q = ((Number) objB14).longValue();
        Object objB15 = recordMediaReportInfoL.b("KEY_ADD_EMOJI_COUNT_INT", 0L);
        o.f(objB15, "getReportValue(...)");
        editImageReportStruct.f53200r = ((Number) objB15).longValue();
        Object objB16 = recordMediaReportInfoL.b("KEY_CLICK_TEXT_COUNT_INT", 0L);
        o.f(objB16, "getReportValue(...)");
        editImageReportStruct.f53202s = ((Number) objB16).longValue();
        Object objB17 = recordMediaReportInfoL.b("KEY_ADD_TEXT_COUNT_INT", 0L);
        o.f(objB17, "getReportValue(...)");
        editImageReportStruct.f53204t = ((Number) objB17).longValue();
        Object objB18 = recordMediaReportInfoL.b("KEY_CLICK_DOODLE_COUNT_INT", 0L);
        o.f(objB18, "getReportValue(...)");
        editImageReportStruct.f53205u = ((Number) objB18).longValue();
        Object objB19 = recordMediaReportInfoL.b("KEY_ADD_DOODLE_COUNT_INT", 0L);
        o.f(objB19, "getReportValue(...)");
        editImageReportStruct.f53206v = ((Number) objB19).longValue();
        Object objB20 = recordMediaReportInfoL.b("KEY_ADD_DOODLE_COLOR_COUNT_INT", 0L);
        o.f(objB20, "getReportValue(...)");
        editImageReportStruct.f53207w = ((Number) objB20).longValue();
        Object objB21 = recordMediaReportInfoL.b("KEY_CLICK_MOSAIC_COUNT_INT", 0L);
        o.f(objB21, "getReportValue(...)");
        editImageReportStruct.f53208x = ((Number) objB21).longValue();
        Object objB22 = recordMediaReportInfoL.b("KEY_CLICK_BRUSH_COUNT_INT", 0L);
        o.f(objB22, "getReportValue(...)");
        editImageReportStruct.f53209y = ((Number) objB22).longValue();
        Object objB23 = recordMediaReportInfoL.b("KEY_ADD_MOSAIC_COUNT_INT", 0L);
        o.f(objB23, "getReportValue(...)");
        editImageReportStruct.f53210z = ((Number) objB23).longValue();
        Object objB24 = recordMediaReportInfoL.b("KEY_CLICK_CROP_COUNT_INT", 0L);
        o.f(objB24, "getReportValue(...)");
        editImageReportStruct.A = ((Number) objB24).longValue();
        Object objB25 = recordMediaReportInfoL.b("KEY_CROP_MEDIA_HEIGHT_INT", -1L);
        o.f(objB25, "getReportValue(...)");
        editImageReportStruct.C = ((Number) objB25).longValue();
        Object objB26 = recordMediaReportInfoL.b("KEY_CROP_MEDIA_WIDTH_INT", -1L);
        o.f(objB26, "getReportValue(...)");
        editImageReportStruct.B = ((Number) objB26).longValue();
        Object objB27 = recordMediaReportInfoL.b("KEY_ROTATE_INT", -1L);
        o.f(objB27, "getReportValue(...)");
        editImageReportStruct.D = ((Number) objB27).longValue();
        Object objB28 = recordMediaReportInfoL.b("KEY_CLICK_MUSIC_COUNT_INT", 0L);
        o.f(objB28, "getReportValue(...)");
        editImageReportStruct.E = ((Number) objB28).longValue();
        Object objB29 = recordMediaReportInfoL.b("KEY_MUSIC_ID_STRING", "");
        o.f(objB29, "getReportValue(...)");
        Long lH = h0.h((String) objB29);
        editImageReportStruct.F = lH != null ? lH.longValue() : 0L;
        Object objB30 = recordMediaReportInfoL.b("KEY_MUSIC_INDEX_INT", -1L);
        o.f(objB30, "getReportValue(...)");
        editImageReportStruct.G = ((Number) objB30).longValue();
        Object objB31 = recordMediaReportInfoL.b("KEY_SELECT_MUSIC_INT", -1L);
        o.f(objB31, "getReportValue(...)");
        editImageReportStruct.H = ((Number) objB31).longValue();
        Object objB32 = recordMediaReportInfoL.b("KEY_SELECT_ORIGIN_INT", -1L);
        o.f(objB32, "getReportValue(...)");
        editImageReportStruct.I = ((Number) objB32).longValue();
        Object objB33 = recordMediaReportInfoL.b("KEY_MUSIC_REQ_ID_INT", -1L);
        o.f(objB33, "getReportValue(...)");
        editImageReportStruct.f53168J = ((Number) objB33).longValue();
        Object objB34 = recordMediaReportInfoL.b("KEY_SEARCH_MUSIC_INT", -1L);
        o.f(objB34, "getReportValue(...)");
        editImageReportStruct.K = ((Number) objB34).longValue();
        Object objB35 = recordMediaReportInfoL.b("KEY_CLICK_VIDEO_CROP_COUNT_INT", 0L);
        o.f(objB35, "getReportValue(...)");
        editImageReportStruct.L = ((Number) objB35).longValue();
        Object objB36 = recordMediaReportInfoL.b("KEY_VIDEO_CROP_DURATION_MS_INT", -1L);
        o.f(objB36, "getReportValue(...)");
        editImageReportStruct.M = ((Number) objB36).longValue();
        Object objB37 = recordMediaReportInfoL.b("KEY_AFTER_EDIT_INT", -1L);
        o.f(objB37, "getReportValue(...)");
        editImageReportStruct.N = ((Number) objB37).longValue();
        Object objB38 = recordMediaReportInfoL.b("KEY_EDIT_PUBLISHID_INT", -1L);
        o.f(objB38, "getReportValue(...)");
        editImageReportStruct.O = ((Number) objB38).longValue();
        Object objB39 = recordMediaReportInfoL.b("KEY_IS_SHOW_WESEE_BTN", 0L);
        o.f(objB39, "getReportValue(...)");
        editImageReportStruct.Q = ((Number) objB39).longValue();
        Object objB40 = recordMediaReportInfoL.b("KEY_IS_CLICK_WESEE_BTN", 0L);
        o.f(objB40, "getReportValue(...)");
        editImageReportStruct.R = ((Number) objB40).longValue();
        Object objB41 = recordMediaReportInfoL.b("KEY_IS_INSTALL_WESEE", 0L);
        o.f(objB41, "getReportValue(...)");
        editImageReportStruct.S = ((Number) objB41).longValue();
        Object objB42 = recordMediaReportInfoL.b("KEY_WESEE_DIALOG_OPERATION", 0L);
        o.f(objB42, "getReportValue(...)");
        editImageReportStruct.T = ((Number) objB42).longValue();
        editImageReportStruct.P = editImageReportStruct.b("ActionTrace", f437078c.b(), true);
        Object objB43 = recordMediaReportInfoL.b("KEY_SEARCH_MUSIC_COUNT_INT", 0L);
        o.f(objB43, "getReportValue(...)");
        editImageReportStruct.U = ((Number) objB43).longValue();
        editImageReportStruct.V = editImageReportStruct.b("SearchMusicList", (String) recordMediaReportInfoL.b("KEY_SEARCH_MUSIC_LIST_STRING", ""), true);
        editImageReportStruct.W = editImageReportStruct.b("TextWidgetContentList", (String) recordMediaReportInfoL.b("KEY_TEXT_WIDGET_CONTENT_STRING", ""), true);
        editImageReportStruct.Y = editImageReportStruct.b("moment_sessionid", (String) recordMediaReportInfoL.b("moment_sessionid_", ((t4) ((p4) n0.c(p4.class))).fa()), true);
        editImageReportStruct.f53169a0 = editImageReportStruct.b("CameraSessionID", (String) recordMediaReportInfoL.b("KEY_CAMERA_SESSION_ID", ""), true);
        Object objB44 = recordMediaReportInfoL.b("KEY_ZOOM_IN_OUT_COUNT", 0L);
        o.f(objB44, "getReportValue(...)");
        editImageReportStruct.Z = ((Number) objB44).longValue();
        Object objB45 = recordMediaReportInfoL.b("KEY_CLICK_PEN_ERASER", 0L);
        o.f(objB45, "getReportValue(...)");
        editImageReportStruct.f53177f0 = ((Number) objB45).longValue();
        Object objB46 = recordMediaReportInfoL.b("KEY_PEN_ERASER_WIDGET_COUNT", 0L);
        o.f(objB46, "getReportValue(...)");
        editImageReportStruct.f53179g0 = ((Number) objB46).longValue();
        Object objB47 = recordMediaReportInfoL.b("KEY_PEN_ERASER_TRACE_COUNT", 0L);
        o.f(objB47, "getReportValue(...)");
        editImageReportStruct.f53181h0 = ((Number) objB47).longValue();
        Object objB48 = recordMediaReportInfoL.b("KEY_CLICK_MOSAIC_COUNT", 0L);
        o.f(objB48, "getReportValue(...)");
        editImageReportStruct.f53183i0 = ((Number) objB48).longValue();
        Object objB49 = recordMediaReportInfoL.b("KEY_MOSAIC_ERASER_WIDGET_COUNT", 0L);
        o.f(objB49, "getReportValue(...)");
        editImageReportStruct.f53185j0 = ((Number) objB49).longValue();
        Object objB50 = recordMediaReportInfoL.b("KEY_MOSAIC_ERASER_TRACE_COUNT", 0L);
        o.f(objB50, "getReportValue(...)");
        editImageReportStruct.f53187k0 = ((Number) objB50).longValue();
        StringBuilder sb6 = new StringBuilder();
        Object objB51 = recordMediaReportInfoL.b("KEY_CLICK_UNDO_PEN", 0);
        o.f(objB51, "getReportValue(...)");
        sb6.append(((Number) objB51).intValue());
        sb6.append("#");
        Object objB52 = recordMediaReportInfoL.b("KEY_CLICK_UNDO_PEN_ERASER", 0);
        o.f(objB52, "getReportValue(...)");
        sb6.append(((Number) objB52).intValue());
        sb6.append("#");
        Object objB53 = recordMediaReportInfoL.b("KEY_CLICK_UNDO_EMOJI", 0);
        o.f(objB53, "getReportValue(...)");
        sb6.append(((Number) objB53).intValue());
        sb6.append("#");
        Object objB54 = recordMediaReportInfoL.b("KEY_CLICK_UNDO_TEXT", 0);
        o.f(objB54, "getReportValue(...)");
        sb6.append(((Number) objB54).intValue());
        sb6.append("#");
        Object objB55 = recordMediaReportInfoL.b("KEY_CLICK_UNDO_CROP", 0);
        o.f(objB55, "getReportValue(...)");
        sb6.append(((Number) objB55).intValue());
        sb6.append("#");
        Object objB56 = recordMediaReportInfoL.b("KEY_CLICK_UNDO_MOSAIC", 0);
        o.f(objB56, "getReportValue(...)");
        sb6.append(((Number) objB56).intValue());
        sb6.append("#");
        Object objB57 = recordMediaReportInfoL.b("KEY_CLICK_UNDO_MOSAIC_ERASER", 0);
        o.f(objB57, "getReportValue(...)");
        sb6.append(((Number) objB57).intValue());
        String string = sb6.toString();
        o.f(string, "toString(...)");
        editImageReportStruct.f53189l0 = editImageReportStruct.b("ClickWithdrawCnt", string, true);
        StringBuilder sb7 = new StringBuilder();
        Object objB58 = recordMediaReportInfoL.b("KEY_CLICK_REDO_PEN", 0);
        o.f(objB58, "getReportValue(...)");
        sb7.append(((Number) objB58).intValue());
        sb7.append("#");
        Object objB59 = recordMediaReportInfoL.b("KEY_CLICK_REDO_PEN_ERASER", 0);
        o.f(objB59, "getReportValue(...)");
        sb7.append(((Number) objB59).intValue());
        sb7.append("#");
        Object objB60 = recordMediaReportInfoL.b("KEY_CLICK_REDO_EMOJI", 0);
        o.f(objB60, "getReportValue(...)");
        sb7.append(((Number) objB60).intValue());
        sb7.append("#");
        Object objB61 = recordMediaReportInfoL.b("KEY_CLICK_REDO_TEXT", 0);
        o.f(objB61, "getReportValue(...)");
        sb7.append(((Number) objB61).intValue());
        sb7.append("#");
        Object objB62 = recordMediaReportInfoL.b("KEY_CLICK_REDO_CROP", 0);
        o.f(objB62, "getReportValue(...)");
        sb7.append(((Number) objB62).intValue());
        sb7.append("#");
        Object objB63 = recordMediaReportInfoL.b("KEY_CLICK_REDO_MOSAIC", 0);
        o.f(objB63, "getReportValue(...)");
        sb7.append(((Number) objB63).intValue());
        sb7.append("#");
        Object objB64 = recordMediaReportInfoL.b("KEY_CLICK_REDO_MOSAIC_ERASER", 0);
        o.f(objB64, "getReportValue(...)");
        sb7.append(((Number) objB64).intValue());
        String string2 = sb7.toString();
        o.f(string2, "toString(...)");
        editImageReportStruct.f53191m0 = editImageReportStruct.b("ClickRedoCnt", string2, true);
        Object objB65 = recordMediaReportInfoL.b("KEY_CLICK_NEW_LINE_COUNT", 0L);
        o.f(objB65, "getReportValue(...)");
        editImageReportStruct.f53193n0 = ((Number) objB65).longValue();
        editImageReportStruct.f53197p0 = editImageReportStruct.b("ChatUserName", (String) recordMediaReportInfoL.b("KEY_CHAT_USERNAME", ""), true);
        Object objB66 = recordMediaReportInfoL.b("KEY_ROOM_SIZE", 0);
        o.f(objB66, "getReportValue(...)");
        editImageReportStruct.f53199q0 = ((Number) objB66).intValue();
        editImageReportStruct.f53195o0 = editImageReportStruct.b("CameraEnterSessionID", (String) recordMediaReportInfoL.b("KEY_CAMERA_ENTER_SESSION_ID", ""), true);
        editImageReportStruct.f53201r0 = System.currentTimeMillis();
        editImageReportStruct.f53203s0 = editImageReportStruct.b("EditSessionID", String.valueOf(recordMediaReportInfoL.b("KEY_EDIT_SESSION_ID", 0)), true);
        editImageReportStruct.k();
        int i16 = (int) editImageReportStruct.f53174e;
        f437077b = new RecordMediaReportInfo();
        f437078c = new a();
        f437076a.n("KEY_FROM_SCENE_INT", Integer.valueOf(i16));
    }

    public final void i(int i16) {
        if (i16 == 3) {
            f437082g.f58027h = System.currentTimeMillis();
            StoryQuitPublishStruct storyQuitPublishStruct = f437082g;
            storyQuitPublishStruct.f58034o = storyQuitPublishStruct.b("NewActionTrace", f437083h.b(), true);
            f437082g.k();
        }
        f437082g = new StoryQuitPublishStruct();
        f437083h = new a();
    }

    public final void j(long j16) {
        SnsChoosePostBussinessReportStruct snsChoosePostBussinessReportStruct = new SnsChoosePostBussinessReportStruct();
        snsChoosePostBussinessReportStruct.f57553e = 2L;
        snsChoosePostBussinessReportStruct.f57554f = j16;
        snsChoosePostBussinessReportStruct.f57552d = snsChoosePostBussinessReportStruct.b("sessionid", f437085j, true);
        snsChoosePostBussinessReportStruct.k();
    }

    public final void k(long j16) {
        SnsClipPageEntranceExposeReportStruct snsClipPageEntranceExposeReportStruct = new SnsClipPageEntranceExposeReportStruct();
        snsClipPageEntranceExposeReportStruct.f57574e = j16;
        snsClipPageEntranceExposeReportStruct.f57573d = snsClipPageEntranceExposeReportStruct.b("sessionid", f437084i, true);
        snsClipPageEntranceExposeReportStruct.k();
    }

    public final RecordMediaReportInfo l() {
        f437077b.c("KEY_ACTION_TRACE_STRING", f437078c.b());
        return f437077b;
    }

    public final void m(VideoCaptureReportInfo videoCaptureReportInfo) {
        f437077b = new RecordMediaReportInfo();
        f437078c = new a();
        f437076a.n("KEY_FROM_SCENE_INT", Integer.valueOf(videoCaptureReportInfo != null ? videoCaptureReportInfo.f146476d : -1));
    }

    public final void n(String key, Object value) {
        o.g(key, "key");
        o.g(value, "value");
        f437077b.c(key, value);
    }
}
