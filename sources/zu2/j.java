package zu2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.o5;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;
import vt2.s1;

/* loaded from: classes9.dex */
public final class j extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f447573e = {l0.getCreateSQLs(a.F, "GameResourceDownload")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f447574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(i0 db6) {
        super(db6, a.F, "GameResourceDownload", o5.f251469r);
        o.g(db6, "db");
        e0 e0Var = a.F;
        this.f447574d = db6;
    }

    public final a G0(String packageName) {
        o.g(packageName, "packageName");
        a aVar = null;
        if (packageName.length() == 0) {
            return null;
        }
        String str = "select * from GameResourceDownload where packageName=\"" + packageName + '\"';
        m2.j("MicroMsg.GameResourceDownloadStorage", "getDownloadStage, sql : %s", str);
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToNext()) {
            aVar = new a();
            aVar.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return aVar;
    }

    public final void O0(String packageName, String appId, int i16, int i17, long j16, int i18, wt2.d gameResDownloadList) {
        o.g(packageName, "packageName");
        o.g(appId, "appId");
        o.g(gameResDownloadList, "gameResDownloadList");
        a aVar = new a();
        aVar.field_packageName = packageName;
        aVar.field_appId = appId;
        aVar.field_intervalSeconds = i16;
        aVar.field_expiredSeconds = i17;
        aVar.field_taskExpiredSeconds = j16;
        aVar.field_scene = i18;
        aVar.field_createTime = x8.i1();
        aVar.field_checkCgiTime = x8.i1();
        aVar.field_finishDownloadTime = x8.i1();
        aVar.field_downloadItemList = gameResDownloadList.toByteArray();
        m2.j("MicroMsg.GameResourceDownloadStorage", "insert db ret:" + ((p1) ((s1) n0.c(s1.class))).Ba().insert(aVar) + ", packageName:" + packageName + ", interval:" + i16 + ", expiredTime:" + i17, null);
        g.f447568a.g();
    }

    public final void R0(String packageName, int i16, int i17, wt2.d gameResDownloadList) {
        o.g(packageName, "packageName");
        o.g(gameResDownloadList, "gameResDownloadList");
        m2.j("MicroMsg.GameResourceDownloadStorage", "updateItemTime, packageName:".concat(packageName), null);
        a aVarG0 = G0(packageName);
        if (aVarG0 != null) {
            aVarG0.field_checkCgiTime = x8.i1();
            aVarG0.field_intervalSeconds = i16;
            aVarG0.field_downloadItemList = gameResDownloadList.toByteArray();
            aVarG0.field_expiredSeconds = i17;
            update(aVarG0, new String[0]);
        }
        g.f447568a.g();
    }

    public final void S0(String packageName, int i16, long j16, int i17) {
        o.g(packageName, "packageName");
        m2.j("MicroMsg.GameResourceDownloadStorage", "updateItemTime, packageName:".concat(packageName), null);
        a aVarG0 = G0(packageName);
        if (aVarG0 != null) {
            aVarG0.field_checkCgiTime = j16;
            aVarG0.field_intervalSeconds = i16;
            aVarG0.field_expiredSeconds = i17;
            update(aVarG0, new String[0]);
        }
        g.f447568a.g();
    }

    public final boolean x0(String packageName) {
        o.g(packageName, "packageName");
        String str = "delete from GameResourceDownload where packageName=\"" + packageName + '\"';
        boolean zExecSQL = execSQL("GameResourceDownload", str);
        m2.j("MicroMsg.GameResourceDownloadStorage", "delDownloadInfo, sql:" + str + ", ret:" + zExecSQL, null);
        g.f447568a.g();
        return zExecSQL;
    }
}
