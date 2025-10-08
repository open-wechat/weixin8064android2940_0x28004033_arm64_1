package zu2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import gx.v1;
import hx.q1;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.s1;

/* loaded from: classes9.dex */
public final class g {

    /* renamed from: a */
    public static final g f447568a = new g();

    /* renamed from: b */
    public static final e4 f447569b = new e4("GameResourceDownloadManager", (d4) b.f447556d, true);

    /* renamed from: c */
    public static int f447570c = 1;

    public static final void a(g gVar) {
        ArrayList<a> arrayList;
        gVar.getClass();
        Cursor cursorRawQuery = ((p1) ((s1) n0.c(s1.class))).Ba().rawQuery("select * from GameResourceDownload", new String[0]);
        if (cursorRawQuery == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            if (cursorRawQuery.moveToFirst()) {
                do {
                    a aVar = new a();
                    aVar.convertFrom(cursorRawQuery);
                    arrayList2.add(aVar);
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (Math.abs(x8.i1() - aVar2.field_checkCgiTime) >= aVar2.field_intervalSeconds) {
                    arrayList.add(aVar2);
                }
            }
            m2.j("MicroMsg.GameResourceDownloadStorage", "getNeedCheckItems, allItemsSize:" + arrayList2.size() + ", needCheckItemsSize:" + arrayList.size(), null);
        }
        if (arrayList != null) {
            for (a aVar3 : arrayList) {
                m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , loopDownload, appId:" + aVar3.field_appId, null);
                f447568a.h(aVar3.field_appId, aVar3.field_scene, aVar3.field_taskExpiredSeconds);
            }
        }
    }

    public final void b(String packageName) {
        o.g(packageName, "packageName");
        if (packageName.length() == 0) {
            return;
        }
        a aVarG0 = ((p1) ((s1) n0.c(s1.class))).Ba().G0(packageName);
        if (aVarG0 != null) {
            wt2.d dVar = new wt2.d();
            try {
                dVar.parseFrom(aVarG0.field_downloadItemList);
                LinkedList<wt2.c> linkedList = dVar.f417179d;
                if (linkedList != null) {
                    for (wt2.c cVar : linkedList) {
                        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                        m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , cancelDownloadTask, downloadId:" + cVar.f417170d + " ret:" + r0.i().t(cVar.f417170d), null);
                    }
                }
            } catch (Exception e16) {
                m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , cancelDownloadTask, catch err:" + e16.getMessage(), null);
            }
        }
        m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , cancelDownloadTask, packageName:" + packageName + ", delDownloadInfo: " + ((p1) ((s1) n0.c(s1.class))).Ba().x0(packageName), null);
    }

    public final String c(String str) {
        return str + "_gameres_1";
    }

    public final String d(String pkgName) {
        o.g(pkgName, "pkgName");
        return q7.b("gameDownload") + "/gameRes/" + pkgName + '/';
    }

    public final String e(String str) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, str);
        try {
            String strEncode = URLEncoder.encode(jSONObject.toString(), ProtocolPackage.ServerEncoding);
            o.f(strEncode, "encode(...)");
            return strEncode;
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public final void f(String packageName) {
        o.g(packageName, "packageName");
        a aVarG0 = ((p1) ((s1) n0.c(s1.class))).Ba().G0(packageName);
        if (aVarG0 != null) {
            wt2.d dVar = new wt2.d();
            try {
                dVar.parseFrom(aVarG0.field_downloadItemList);
                LinkedList<wt2.c> linkedList = dVar.f417179d;
                if (linkedList != null) {
                    for (wt2.c cVar : linkedList) {
                        if (!cVar.f417171e) {
                            t0 t0Var = new t0(null);
                            t0Var.f91787a = cVar.f417172f;
                            t0Var.f91789c = cVar.f417173g;
                            t0Var.A = cVar.f417174h;
                            t0Var.f91791e = cVar.f417175i;
                            t0Var.f91793g = cVar.f417176m;
                            t0Var.f91798l = 33;
                            t0Var.f91794h = cVar.f417177n;
                            t0Var.f91795i = false;
                            t0Var.f91792f = 3;
                            t0Var.f91800n = true;
                            t0Var.f91812z = cVar.f417178o;
                            q1 q1Var = (q1) n0.c(q1.class);
                            String str = cVar.f417172f;
                            ((gx.p1) q1Var).getClass();
                            m0.j(str);
                            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                            long jC = r0.i().c(t0Var);
                            m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , add download task[packageName:" + cVar.f417177n + ", downloadUrl:" + cVar.f417172f + ", downloadPath:" + cVar.f417178o + "], size:" + cVar.f417173g + ", md5:" + cVar.f417175i + ", downloadId:" + jC, null);
                            cVar.f417170d = jC;
                            cVar.f417171e = true;
                            if (jC > 0) {
                                break;
                            }
                        }
                    }
                }
                aVarG0.field_downloadItemList = dVar.toByteArray();
                m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , performNextDownload, updateRet:" + ((p1) ((s1) n0.c(s1.class))).Ba().update(aVarG0, new String[0]), null);
            } catch (Exception e16) {
                m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , performNextDownload, catch err:" + e16.getMessage(), null);
            }
        }
    }

    public final void g() {
        ((rd5.t0) rd5.t0.f344539d).h(c.f447557d, "GameResourceDownloadRequest_resetCheckTimer");
    }

    public final void h(String str, int i16, long j16) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , appId is null", null);
            return;
        }
        m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , appId is " + str + " scene = " + i16, null);
        ((rd5.t0) rd5.t0.f344539d).h(new f(str, i16, j16), "GameResourceDownloadRequest_tryDownload");
    }
}
