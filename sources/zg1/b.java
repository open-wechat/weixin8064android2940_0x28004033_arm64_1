package zg1;

import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.u;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.core.Database;
import com.tencent.wechat.aff.affroam.f0;
import com.tencent.wechat.aff.affroam.g;
import com.tencent.wechat.aff.affroam.i;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.l;
import rg0.j1;
import rg1.m;

/* loaded from: classes7.dex */
public final class b implements Callable {

    /* renamed from: d */
    public final /* synthetic */ long f444639d;

    /* renamed from: e */
    public final /* synthetic */ long f444640e;

    public b(long j16, long j17) {
        this.f444639d = j16;
        this.f444640e = j17;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
        int i16;
        String str;
        HashMap map;
        String str2;
        long j16;
        long jMin;
        q0 q0Var = q0.f87256a;
        long j17 = this.f444639d;
        g gVarK = q0Var.k(j17);
        if (gVarK == null) {
            throw new InterruptedException("Fail to get package by id=" + j17);
        }
        m mVar = new m();
        HashMap map2 = new HashMap();
        ih1.a aVar = BackupRangeInfo.CREATOR;
        i iVar = gVarK.f202445i;
        o.f(iVar, "getBackupRange(...)");
        BackupRangeInfo backupRangeInfoA = aVar.a(iVar);
        long jC = kc.c();
        long j18 = backupRangeInfoA.f87307h;
        long jMin2 = jC - this.f444640e;
        if (j18 > 0) {
            jMin2 = Math.min(jMin2, j18);
        }
        hh1.g gVar = new hh1.g();
        gVar.c(backupRangeInfoA.f87306g, jMin2);
        String str3 = "BackupPackageHelper";
        m2.j("BackupPackageHelper", "prepare media info completed, range.endTime = " + backupRangeInfoA.f87307h + ", endTime = " + jMin2 + ", timeInfo = " + mVar, null);
        LinkedList linkedList = u.f87310a.d().e(j17).f202507e;
        o.f(linkedList, "getConvItem(...)");
        HashMap map3 = new HashMap();
        Iterator it = linkedList.iterator();
        while (true) {
            i16 = 1;
            if (!it.hasNext()) {
                break;
            }
            f0 f0Var = (f0) it.next();
            String str4 = f0Var.f202437d;
            if (str4 != null && str4.length() != 0) {
                i16 = 0;
            }
            l lVar = i16 != 0 ? null : new l(f0Var.f202437d, Long.valueOf(f0Var.f202438e));
            if (lVar != null) {
                map3.put(lVar.f319907d, lVar.f319908e);
            }
        }
        Collection<String> collectionA = backupRangeInfoA.a();
        m2.j("BackupPackageHelper", "get all records(" + map3.size() + ") and conversations(" + collectionA.size() + ") complete, timeInfo=" + mVar, null);
        for (String talker : collectionA) {
            Long l16 = (Long) map3.get(talker);
            if (l16 != null) {
                long jLongValue = l16.longValue();
                long j19 = jLongValue - 1296000000;
                if (j19 <= jMin2) {
                    map = map3;
                    str2 = str3;
                    jMin = jLongValue - gVar.a(talker, j19, jLongValue);
                } else {
                    map = map3;
                    str2 = str3;
                    jMin = 0;
                }
                o.g(talker, "talker");
                str = talker;
                long jP = r4.E("RoamMediaTime", j1.b().h(), i16).p(j17 + '_' + talker, Database.DictDefaultMatchValue);
                if (jP >= backupRangeInfoA.f87306g && jP <= jLongValue) {
                    jMin = Math.min(jMin, jLongValue - jP);
                }
                j16 = jMin;
            } else {
                str = talker;
                map = map3;
                str2 = str3;
                j16 = 0;
            }
            long jLongValue2 = ((Number) gVar.b(str, backupRangeInfoA.f87306g, jMin2).f319915d).longValue();
            if (jLongValue2 <= 0) {
                jLongValue2 = 1024;
            }
            map2.put(str, new a(str, backupRangeInfoA.f87306g, jMin2, jLongValue2, j16));
            map3 = map;
            str3 = str2;
            i16 = 1;
        }
        m2.j(str3, "resultMap = " + map2.size() + ", timeInfo=" + mVar, null);
        return map2;
    }
}
