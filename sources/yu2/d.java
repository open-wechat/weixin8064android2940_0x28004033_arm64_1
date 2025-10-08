package yu2;

import android.database.Cursor;
import bu2.y;
import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.vfs.w6;
import com.tencent.stubs.logger.Log;
import com.tencent.wcdb.database.SQLiteStatement;
import gl.j5;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import ph5.h0;
import ph5.p0;
import rv2.j4;
import xu4.a0;
import z30.i;

/* loaded from: classes9.dex */
public final class d extends l0 implements b {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f439783f;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f439784d;

    /* renamed from: e, reason: collision with root package name */
    public final su2.a f439785e;

    static {
        ArrayList arrayListD = c0.d(l0.getCreateSQLs(a.f439781J, "GameLocalVideoInfo"));
        String[] INDEX_CREATE = j5.f250319t;
        o.f(INDEX_CREATE, "INDEX_CREATE");
        h0.v(arrayListD, INDEX_CREATE);
        f439783f = (String[]) arrayListD.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a0 storage) {
        super(storage, a.f439781J, "GameLocalVideoInfo", j5.f250319t);
        o.g(storage, "storage");
        this.f439784d = storage;
        this.f439785e = new c(this, storage);
    }

    public static final void x0(d dVar, SQLiteStatement sQLiteStatement, int i16, String str) {
        dVar.getClass();
        if (str == null) {
            sQLiteStatement.bindNull(i16);
        } else {
            sQLiteStatement.bindString(i16, str);
        }
    }

    public void G0(List fileIds) {
        Iterable<a> iterable;
        o.g(fileIds, "fileIds");
        if (!fileIds.isEmpty()) {
            ArrayList arrayList = new ArrayList(d0.q(fileIds, 10));
            Iterator it = fileIds.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                zt2.c cVar = new zt2.c();
                cVar.f447385d = str;
                arrayList.add(cVar);
            }
            zt2.d dVar = new zt2.d();
            dVar.f447388d = 2;
            dVar.f447389e = new LinkedList(arrayList);
            l lVar = new l();
            lVar.f66574a = dVar;
            lVar.f66575b = new zt2.e();
            lVar.f66576c = "/cgi-bin/mmgame-bin/reportlocalwxagvideo";
            lVar.f66577d = 25686;
            ((i) ((x) n0.c(x.class))).aa(lVar.a(), new j4(dVar));
        }
        boolean z16 = fileIds.isEmpty();
        a0 a0Var = this.f439784d;
        if (z16) {
            iterable = p0.f327427d;
        } else {
            String str2 = "SELECT * FROM GameLocalVideoInfo WHERE fileId IN " + y.d(fileIds);
            ArrayList arrayList2 = new ArrayList();
            Cursor cursorA = a0Var.a(str2, null, 2);
            try {
                if (cursorA.moveToFirst()) {
                    while (!cursorA.isAfterLast()) {
                        a aVar = new a();
                        aVar.convertFrom(cursorA);
                        arrayList2.add(aVar);
                        cursorA.moveToNext();
                    }
                }
                ai5.b.a(cursorA, null);
                iterable = arrayList2;
            } finally {
            }
        }
        for (a aVar2 : iterable) {
            w6.h(aVar2.field_filePath);
            w6.h(aVar2.field_coverPath);
        }
        Log.i("GameLocalVideoInfoDaoImpl", "deleteByUserId fileIdsSize = " + fileIds.size() + "  result = " + a0Var.delete("GameLocalVideoInfo", "fileId IN " + y.d(fileIds), new String[0]));
    }

    public void O0(List videoFiles) {
        o.g(videoFiles, "videoFiles");
        if (videoFiles.isEmpty()) {
            Log.e("GameLocalVideoInfoDaoImpl", "insertAll not   size = 0");
            return;
        }
        int size = videoFiles.size();
        long jCurrentTimeMillis = System.currentTimeMillis();
        a0 a0Var = this.f439784d;
        long jN = a0Var.n();
        try {
            this.f439785e.c(videoFiles);
            a0Var.h(jN);
            Log.i("GameLocalVideoInfoDaoImpl", "insertAll videoFiles insertDataSize = " + size + "  cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th6) {
            a0Var.h(jN);
            throw th6;
        }
    }

    public List R0(String userId) {
        o.g(userId, "userId");
        String str = "SELECT * FROM GameLocalVideoInfo WHERE userId = " + a0.q(userId) + " ORDER BY createTime DESC";
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f439784d.a(str, null, 2);
        try {
            if (cursorA.moveToFirst()) {
                while (!cursorA.isAfterLast()) {
                    a aVar = new a();
                    aVar.convertFrom(cursorA);
                    arrayList.add(aVar);
                    cursorA.moveToNext();
                }
            }
            ai5.b.a(cursorA, null);
            return arrayList;
        } finally {
        }
    }
}
