package z15;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.xcompat.recyclerview.widget.v0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import k43.y;
import l43.s;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f441114d;

    public o(q qVar) {
        this.f441114d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f441114d;
        long j16 = qVar.f441116d;
        int i16 = qVar.f441123n;
        qVar.f441121i = qVar.f441124o;
        qVar.f441122m = qVar.f441125p;
        m2.j("MediaGallery.MsgRangeList", "totalCount %s min %s start %s", Integer.valueOf(i16), Integer.valueOf(qVar.f441121i), Integer.valueOf(qVar.f441122m));
        m2.j("MediaGallery.MsgRangeList", "min spent : %s", Long.valueOf(System.currentTimeMillis() - System.currentTimeMillis()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        List listA = qVar.a(j16, true);
        m2.j("MediaGallery.MsgRangeList", "loadMsgInfo spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        List listA2 = qVar.a(j16, false);
        m2.j("MediaGallery.MsgRangeList", "loadMsgInfo spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
        ((LinkedList) qVar.f441120h).addAll(0, listA2);
        o43.a aVar = qVar.f441119g;
        if (aVar != null) {
            List listB = qVar.b(listA2);
            s sVar = ((y) aVar).f286280e;
            sVar.getClass();
            sVar.f295714c = qVar;
            String str = z.f182616a;
            ArrayList arrayList = (ArrayList) listB;
            boolean zIsEmpty = arrayList.isEmpty();
            v0 v0Var = sVar.f201266a;
            if (zIsEmpty) {
                v0Var.a();
            } else {
                v0Var.b(0, arrayList.size());
            }
        }
        ((LinkedList) qVar.f441120h).addAll(listA);
        o43.a aVar2 = qVar.f441119g;
        if (aVar2 != null) {
            List listB2 = qVar.b(listA);
            s sVar2 = ((y) aVar2).f286280e;
            sVar2.getClass();
            sVar2.f295714c = qVar;
            String str2 = z.f182616a;
            ArrayList arrayList2 = (ArrayList) listB2;
            boolean zIsEmpty2 = arrayList2.isEmpty();
            v0 v0Var2 = sVar2.f201266a;
            if (zIsEmpty2) {
                v0Var2.a();
            } else {
                v0Var2.b(qVar.d() - arrayList2.size(), arrayList2.size());
            }
        }
        o43.a aVar3 = qVar.f441119g;
        if (aVar3 != null) {
            ((y) aVar3).L3(listA2.size());
        }
        o43.a aVar4 = qVar.f441119g;
        if (aVar4 != null) {
            ((y) aVar4).M3(qVar, false);
        }
    }
}
