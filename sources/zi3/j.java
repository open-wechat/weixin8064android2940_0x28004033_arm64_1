package zi3;

import android.content.res.AssetManager;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a */
    public static final j f445084a = new j();

    /* renamed from: b */
    public static final String f445085b = q7.b("PublicResource") + "/professional/filter";

    public final void a(AssetManager assetManager, String str, String str2) throws IOException {
        m2.j("MicroMsg.ProfessionalRecordMaasFilterResManager", "copyAssets assetsPath:" + str + " localPath:" + str2, null);
        try {
            String[] list = assetManager.list(str);
            if (list == null) {
                return;
            }
            if (!(list.length == 0)) {
                w6.v(str2);
                for (String str3 : list) {
                    f445084a.a(assetManager, str + '/' + str3, str2 + '/' + str3);
                }
                return;
            }
            InputStream inputStreamOpen = assetManager.open(str);
            try {
                OutputStream outputStreamL = w6.L(str2, false);
                try {
                    kotlin.jvm.internal.o.d(inputStreamOpen);
                    kotlin.jvm.internal.o.d(outputStreamL);
                    ai5.a.b(inputStreamOpen, outputStreamL, 0, 2, null);
                    ai5.b.a(outputStreamL, null);
                    ai5.b.a(inputStreamOpen, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ProfessionalRecordMaasFilterResManager", e16, "copyAssets", new Object[0]);
        }
    }

    public final ImproveRecordMaasFilterItem b(h type) throws Resources.NotFoundException {
        ImproveRecordMaasFilterItem improveRecordMaasFilterItem;
        kotlin.jvm.internal.o.g(type, "type");
        int i16 = type.f445082d;
        h hVar = h.f445070e;
        if (i16 == 0) {
            return new ImproveRecordMaasFilterItem(hi3.l.f261949e, i16, "", "", 0, 0.0f, 32, null);
        }
        h hVar2 = h.f445070e;
        String str = f445085b;
        if (i16 == 1) {
            String string = a3.f181960a.getResources().getString(R.string.htt);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string, str + "/ziran/live_filter_zr.astc", a3.f181960a.getResources().getColor(R.color.a2u), 0.0f, 33, null);
        } else {
            h hVar3 = h.f445070e;
            if (i16 == 2) {
                String string2 = a3.f181960a.getResources().getString(R.string.htk);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string2, str + "/baixi/live_filter_bx.astc", a3.f181960a.getResources().getColor(R.color.a2l), 0.0f, 33, null);
            } else {
                h hVar4 = h.f445070e;
                if (i16 == 3) {
                    String string3 = a3.f181960a.getResources().getString(R.string.hts);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string3, str + "/yuanqi/live_filter_yq.astc", a3.f181960a.getResources().getColor(R.color.a2t), 0.0f, 33, null);
                } else {
                    h hVar5 = h.f445070e;
                    if (i16 == 4) {
                        String string4 = a3.f181960a.getResources().getString(R.string.htm);
                        kotlin.jvm.internal.o.f(string4, "getString(...)");
                        improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string4, str + "/fennen/live_filter_fn.astc", a3.f181960a.getResources().getColor(R.color.a2n), 0.0f, 33, null);
                    } else {
                        h hVar6 = h.f445070e;
                        if (i16 == 5) {
                            String string5 = a3.f181960a.getResources().getString(R.string.htp);
                            kotlin.jvm.internal.o.f(string5, "getString(...)");
                            improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string5, str + "/qingche/live_filter_qc.astc", a3.f181960a.getResources().getColor(R.color.a2q), 0.0f, 33, null);
                        } else {
                            h hVar7 = h.f445070e;
                            if (i16 == 6) {
                                String string6 = a3.f181960a.getResources().getString(R.string.htn);
                                kotlin.jvm.internal.o.f(string6, "getString(...)");
                                improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string6, str + "/luori/live_filter_lr.astc", a3.f181960a.getResources().getColor(R.color.a2o), 0.0f, 33, null);
                            } else {
                                h hVar8 = h.f445070e;
                                if (i16 == 7) {
                                    String string7 = a3.f181960a.getResources().getString(R.string.htr);
                                    kotlin.jvm.internal.o.f(string7, "getString(...)");
                                    improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string7, str + "/shensui/live_filter_ss.astc", a3.f181960a.getResources().getColor(R.color.a2s), 0.0f, 33, null);
                                } else {
                                    h hVar9 = h.f445070e;
                                    if (i16 == 8) {
                                        String string8 = a3.f181960a.getResources().getString(R.string.htq);
                                        kotlin.jvm.internal.o.f(string8, "getString(...)");
                                        improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string8, str + "/qiuri/qiuri.astc", a3.f181960a.getResources().getColor(R.color.a2r), 0.0f, 33, null);
                                    } else {
                                        h hVar10 = h.f445070e;
                                        if (i16 == 9) {
                                            String string9 = a3.f181960a.getResources().getString(R.string.hto);
                                            kotlin.jvm.internal.o.f(string9, "getString(...)");
                                            improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string9, str + "/meishi/meishi.astc", a3.f181960a.getResources().getColor(R.color.a2p), 0.0f, 33, null);
                                        } else {
                                            String string10 = a3.f181960a.getResources().getString(R.string.htl);
                                            kotlin.jvm.internal.o.f(string10, "getString(...)");
                                            improveRecordMaasFilterItem = new ImproveRecordMaasFilterItem(null, i16, string10, str + "/fanchaleng/fanchaleng.astc", a3.f181960a.getResources().getColor(R.color.a2m), 0.0f, 33, null);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return improveRecordMaasFilterItem;
    }
}
