package yu2;

import com.tencent.wcdb.database.SQLiteStatement;
import kotlin.jvm.internal.o;
import xu4.a0;

/* loaded from: classes9.dex */
public final class c extends su2.a {

    /* renamed from: d */
    public final /* synthetic */ d f439782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, a0 a0Var) {
        super(a0Var);
        this.f439782d = dVar;
    }

    @Override // su2.d
    public String a() {
        return "INSERT OR REPLACE INTO `GameLocalVideoInfo` (`fileId`,`userId`,`appId`,`appName`,`filePath`,`orgFilePath`,`coverPath`,`extJsonData`,`createTime`,`durationSec`,`title`,`desc`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
    }

    @Override // su2.a
    public void b(SQLiteStatement stmt, Object obj) {
        a entity = (a) obj;
        o.g(stmt, "stmt");
        o.g(entity, "entity");
        String str = entity.field_fileId;
        d dVar = this.f439782d;
        d.x0(dVar, stmt, 1, str);
        d.x0(dVar, stmt, 2, entity.field_userId);
        d.x0(dVar, stmt, 3, entity.field_appId);
        d.x0(dVar, stmt, 4, entity.field_appName);
        d.x0(dVar, stmt, 5, entity.field_filePath);
        d.x0(dVar, stmt, 6, entity.field_orgFilePath);
        d.x0(dVar, stmt, 7, entity.field_coverPath);
        d.x0(dVar, stmt, 8, entity.field_extJsonData);
        stmt.bindLong(9, entity.field_createTime);
        stmt.bindLong(10, entity.field_durationSec);
        d.x0(dVar, stmt, 11, entity.field_title);
        d.x0(dVar, stmt, 12, entity.field_desc);
    }
}
